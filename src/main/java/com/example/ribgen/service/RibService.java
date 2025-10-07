package com.example.ribgen.service;

import com.example.ribgen.model.Agence;
import com.example.ribgen.model.Rib;
import com.example.ribgen.repository.AgenceRepository;
import com.example.ribgen.repository.RibRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RibService {

    @Autowired
    private RibRepository ribRepository;

    @Autowired
    private AgenceRepository agenceRepository;

    private final String CODE_BANQUE = "007";

    public Rib genererRib(String codeDevise, String codeAgence, String serieCompte) {

        // 🔒 1. Vérification des champs
        if (!codeDevise.matches("\\d{2}")) {
            throw new IllegalArgumentException("Code devise invalide. Il doit contenir 2 chiffres.");
        }
        if (!codeAgence.matches("\\d{4}")) {
            throw new IllegalArgumentException("Code agence invalide. Il doit contenir 4 chiffres.");
        }
        if (!serieCompte.matches("\\d{9}")) {
            throw new IllegalArgumentException("La série de compte doit contenir 9 chiffres.");
        }

        // 🔍 2. Récupération de l'agence
        Agence agence = agenceRepository.findByCodeAgence(codeAgence);
        if (agence == null) {
            throw new IllegalArgumentException("Aucune agence trouvée avec le code " + codeAgence);
        }
        String codeVille = agence.getCodeVille();

        // 🧠 3. Prétraitement spécifique : Agence
        String complementAgence, reduitAgence;
        if (codeAgence.equals("9999")) {
            complementAgence = "0";
            reduitAgence = "999";
        } else if (codeAgence.startsWith("9")) {
            complementAgence = codeAgence.substring(3);       // dernier chiffre
            reduitAgence = codeAgence.substring(0, 3);         // les 3 premiers
        } else {
            complementAgence = codeAgence.substring(0, 1);     // premier chiffre
            reduitAgence = codeAgence.substring(1);            // 3 derniers
        }

        // 🧠 4. Prétraitement spécifique : Série de compte
        String complementSerie, reduitSerie;
        if (serieCompte.equals("999999999")) {
            complementSerie = "000";
            reduitSerie = "000000";
        } else if (serieCompte.startsWith("92500")) {
            complementSerie = serieCompte.substring(6);        // exemple
            reduitSerie = serieCompte.substring(2, 8);         // exemple
        } else {
            complementSerie = serieCompte.substring(0, 3);
            reduitSerie = serieCompte.substring(3);
        }

        // 🧮 5. Construction du numéro technique (15 chiffres)
        String numeroCompte = codeDevise + reduitAgence + reduitSerie + complementAgence + complementSerie;

        // ➕ 6. Calcul de la somme pondérée
        int[] coeffsDebut = {12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] coeffsFin = {4, 3, 2, 1};
        int somme = 0;

        for (int i = 0; i < 11; i++) {
            int chiffre = Character.getNumericValue(numeroCompte.charAt(i));
            somme += chiffre * coeffsDebut[i];
        }
        for (int i = 11; i < 15; i++) {
            int chiffre = Character.getNumericValue(numeroCompte.charAt(i));
            somme += chiffre * coeffsFin[i - 11];
        }

        // 🔠 7. Calcul de la lettre clé
        int reste = somme % 11;
        int lcInt = 11 - reste;
        if (lcInt == 11) lcInt = 0;
        String lettreCle = (lcInt == 10) ? "A" : String.valueOf(lcInt);

        // 🔢 8. Calcul de la clé RIB
        String bloc = CODE_BANQUE + codeVille + codeDevise + lettreCle + serieCompte;
        long blocNum = Long.parseLong(bloc);
        int cleRib = 97 - (int)(blocNum % 97);

        // 🧾 9. Construction du RIB final
        String ribFinal = CODE_BANQUE + codeVille + codeDevise + lettreCle + serieCompte + String.format("%02d", cleRib);

        // 💾 10. Création de l’objet RIB
        Rib rib = new Rib();
        rib.setCodeDevise(codeDevise);
        rib.setCodeAgence(codeAgence);
        rib.setSerieCompte(serieCompte);
        rib.setLettreCle(lettreCle);
        rib.setCleRib(String.format("%02d", cleRib));
        rib.setRibFinal(ribFinal);

        return ribRepository.save(rib);
    }

    public List<Rib> getAllRibs() {
        return ribRepository.findAll();
    }

    public void deleteRib(Long id) {
        ribRepository.deleteById(id);
    }
    public Rib updateRib(Long id, String codeDevise, String codeAgence, String serieCompte) {
        Rib rib = ribRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("RIB introuvable"));

        rib.setCodeDevise(codeDevise);
        rib.setCodeAgence(codeAgence);
        rib.setSerieCompte(serieCompte);

        // Mise à jour des champs calculés à partir du service lui-même
        rib.genererRibDepuisService(this);


        return ribRepository.save(rib);
    }

}
