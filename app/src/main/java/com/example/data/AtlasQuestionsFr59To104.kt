package com.example.data

internal val atlasQuestionsFr59To104: Map<Int, QuestionTranslation> = mapOf(
    59 to QuestionTranslation(
        title = "Que faut-il retenir de HTML ?",
        paragraphs = listOf(
            "Construisez la page avec titre, formulaire, champs étiquetés clairement, bouton et élément output. Définissez la langue et le sens du document tout en gardant les nombres en LTR. HTML structure, CSS met en forme et JavaScript calcule.",
            "<label for=\"qty\">Quantité</label> <input id=\"qty\" type=\"number\" min=\"0\" step=\"1\" required> <output id=\"net\"></output>",
            "Essayez d’effacer la quantité ou d’entrer un nombre négatif. Validez toujours les champs à l’envoi. Ouvrez basics.html dans Outils pour tester en direct."
        )
    ),
    60 to QuestionTranslation(
        title = "Que faut-il retenir de Python ?",
        paragraphs = listOf(
            "Maîtrisez types de base, listes, dictionnaires, boucles, fonctions, CSV, erreurs et assertions. Utilisez Decimal à partir de chaînes pour la monnaie et précisez explicitement la règle d’arrondi.",
            "from decimal import Decimal as D ; total = D('3') * D('19.90') ; assert total == D('59.70')",
            "Exécutez basics.py localement avec Python 3 pour enregistrer une écriture équilibrée et vérifier la requête SQL. Modifiez un côté dans une copie test pour observer le rollback."
        )
    ),
    61 to QuestionTranslation(
        title = "Comment concevoir une base comptable ?",
        paragraphs = listOf(
            "Définissez entités et liens : un en-tête de facture pour plusieurs lignes ; une pièce de journal pour plusieurs mouvements. La clé primaire identifie la ligne et la clé étrangère protège l’intégrité. Stockez la monnaie en décimal exact ou en centimes entiers.",
            "La pièce J1 contient une ligne client débit 5970 cts et une ligne ventes crédit 5970 cts. Ajoutez une unicité sur (doc, seq) et vérifiez l’équilibre global avant validation.",
            "Activez PRAGMA foreign_keys=ON dans SQLite. Séparez sauvegardes et exports et testez la restauration. Une contrainte sur une seule ligne ne prouve pas l’équilibre de la pièce."
        )
    ),
    62 to QuestionTranslation(
        title = "Quelles requêtes SQL sont essentielles ?",
        paragraphs = listOf(
            "Employez SELECT pour projeter, WHERE pour filtrer avant agrégation, JOIN pour relier, GROUP BY pour regrouper et HAVING pour filtrer les totaux. Surveillez la multiplication des lignes lors des jointures facture-paiements.",
            "SELECT doc, SUM(dr-cr) AS gap FROM lines GROUP BY doc HAVING SUM(dr-cr) <> 0;",
            "Sur des données propres, la requête renvoie zéro ligne — sans prouver qu’aucune pièce ne manque totalement. Rapprochez aussi le nombre d’en-têtes et paramétrez les entrées utilisateur."
        )
    ),
    63 to QuestionTranslation(
        title = "Bases de JavaScript pour le laboratoire",
        paragraphs = listOf(
            "Lisez la valeur numérique, vérifiez finitude, signe et bornes de pourcentage. Séparez la fonction de calcul de la mise à jour du DOM, affichez en texte sûr et isolez les exemples des résultats.",
            "const q = document.getElementById('qty').valueAsNumber; if (Number.isFinite(q)) document.getElementById('net').textContent = (q * 1990 / 100).toFixed(2);",
            "Le script complet refuse les blancs et quantités fractionnaires. Testez q = 3 à 19,90 et comparez 59,70 au résultat Python. Formater à deux décimales ne corrige pas les erreurs flottantes."
        )
    ),
    64 to QuestionTranslation(
        title = "Impôt exigible et différé sur les bénéfices",
        paragraphs = listOf("Ajustez le résultat par réintégrations et déductions. Calculez l’impôt exigible sur une base positive seule. Mesurez le passif différé sur l’écart positif d’actif au même taux de renversement. Exclut reports déficitaires et actifs différés.")
    ),
    65 to QuestionTranslation(
        title = "Exécution du budget d’une entité publique",
        paragraphs = listOf("Vérifiez la décroissance des montants du crédit ouvert au paiement. Retranchez l’engagement du crédit et le payé du service fait. Distinguez décaissement et dépense liquidée non payée.")
    ),
    66 to QuestionTranslation(
        title = "Répartition du fret et de l’assurance",
        paragraphs = listOf("Allouez le fret au poids et l’assurance à la valeur. Affectez chaque quote-part au coût d’acquisition. Vérifiez un écart d’allocation nul avant comptabilisation.")
    ),
    67 to QuestionTranslation(
        title = "Fiche de stock et inventaire physique",
        paragraphs = listOf("Calculez le coût moyen pondéré avant sortie. Comparez le comptage au solde théorique puis testez la dépréciation VRN sur le stock physique. Les excédents exigent aussi une vérification.")
    ),
    68 to QuestionTranslation(
        title = "Préparation d’une facture et créance",
        paragraphs = listOf("Calculez le net HT après remise puis la TVA. Vérifiez l’unicité de la référence. Bloquez la validation sur doublon même si l’arithmétique est exacte ; les montants affichés sont en aperçu.")
    ),
    69 to QuestionTranslation(
        title = "Pertes de crédit attendues simplifiées (ECL)",
        paragraphs = listOf("Multipliez exposition × PD × LGD en test statique sur une période. Soustrayez la dépréciation existante pour doter ou reprendre. Ne reproduit pas les courbes multi-scénarios IFRS 9.")
    ),
    70 to QuestionTranslation(
        title = "Sélection d’une offre d’importation",
        paragraphs = listOf("Alignez d’abord devise et lieu de livraison. Ajoutez fret et assurance à l’offre A seule. Comparez le coût unitaire avant délai, qualité et risques.")
    ),
    71 to QuestionTranslation(
        title = "Clôture et règlement d’une dette en devises",
        paragraphs = listOf("Multipliez la facture en devises par chaque cours local. Perte positive et gain négatif dans la colonne d’écart. Séparez coût historique du stock et réévaluation de la dette.")
    ),
    72 to QuestionTranslation(
        title = "Flux de trésorerie incrémentaux d’un projet",
        paragraphs = listOf("Sommez la mise initiale. Déduisez l’impôt du bénéfice opérationnel positif de l’économie annuelle. Ajoutez revente nette et libération du BFR une seule fois en fin de projet.")
    ),
    73 to QuestionTranslation(
        title = "VAN, TRI et délai de récupération",
        paragraphs = listOf("Actualisez deux flux positifs et déduisez l’investissement. Résolvez la racine quadratique pour le TRI. Le délai simple suppose une arrivée régulière dans l’année.")
    ),
    74 to QuestionTranslation(
        title = "Crédit-bail et offre CIF",
        paragraphs = listOf("Calculez la valeur actuelle des loyers à terme échu et séparez intérêts / principal de la 1re année. Additionnez prix, fret et assurance une fois pour le CIF.")
    ),
    75 to QuestionTranslation(
        title = "Prix de cession interne et tableau de bord prospectif",
        paragraphs = listOf("Calculez les résultats des deux divisions et vérifiez l’annulation du transfert en consolidé. Pondérez les axes à 40 / 30 / 20 / 10 %. Ne concluez pas à l’acceptation fiscale.")
    ),
    76 to QuestionTranslation(
        title = "Estimation du manque à gagner",
        paragraphs = listOf("Déduisez les commandes récupérées puis multipliez les unités restantes par la marge unitaire positive. Ajoutez les frais raisonnables de mitigation prouvés sur une période.")
    ),
    77 to QuestionTranslation(
        title = "Séparation des exercices (cut-off) et revenu",
        paragraphs = listOf("Une obligation unique livrée tout ou rien. Sans transfert de contrôle, l’acompte reste un passif et la VRN est testée. À la livraison, comptabilisez revenu et coût des ventes.")
    ),
    78 to QuestionTranslation(
        title = "Bilan et centres de responsabilité",
        paragraphs = listOf("Calculez les capitaux propres (Actif − Passif), puis allouez la maintenance partagée selon les heures. Comparez la marge de l’agence avant et après allocation.")
    ),
    79 to QuestionTranslation(
        title = "Juste valeur par approche revenu",
        paragraphs = listOf("Employez les flux d’un participant de marché et un taux assorti. Sommez les deux valeurs actuelles. Ne prime jamais sur un cours actif identique Niveau 1.")
    ),
    80 to QuestionTranslation(
        title = "Passage du résultat à la trésorerie",
        paragraphs = listOf("Ajoutez amortissement et variation fournisseurs ; soustrayez variations stocks et clients. Intégrez investissement et financement avec leurs signes.")
    ),
    81 to QuestionTranslation(
        title = "Scénario de seuil de rentabilité",
        paragraphs = listOf("Calculez la marge unitaire et arrondissez le seuil au supérieur. Plafonnez les ventes au minimum de la demande et de la capacité. Vérifiez la rentabilité atteinte.")
    ),
    82 to QuestionTranslation(
        title = "Normalisation d’un benchmark",
        paragraphs = listOf("Excluez les services absents chez le pair. Divisez le coût ajusté par le nombre de commandes, puis exprimez l’écart en pourcentage de la référence.")
    ),
    83 to QuestionTranslation(
        title = "Obligation, rendement action et service dette",
        paragraphs = listOf("Sommez la VA des coupons et du nominal. Mesurez le rendement total de l’action avec dividende. Calculez séparément la couverture de la dette.")
    ),
    84 to QuestionTranslation(
        title = "Test d’un signal prix et volume",
        paragraphs = listOf("Classez la clôture face au support et à la résistance. Dans cet exercice, la cassure haussière se confirme si clôture > moyenne et volume relatif ≥ 1,2.")
    ),
    85 to QuestionTranslation(
        title = "Structuration en cascade des tranches de perte",
        paragraphs = listOf("Allouez la perte séquentiellement depuis la première tranche. Estimez le prix de couverture mezzanine sur deux états (perte donnée ou zéro) plus les frais.")
    ),
    86 to QuestionTranslation(
        title = "Coût cloud et campagne participative",
        paragraphs = listOf("Calculez le coût SaaS de l’an 1 migration comprise. Dans une campagne tout-ou-rien séparée, les contributions ne sont encaissées qu’en cas de succès.")
    ),
    87 to QuestionTranslation(
        title = "VL d’OPCVM contre prix d’ETF",
        paragraphs = listOf("Divisez l’actif net par le nombre de parts pour la VL. Comparez le prix de l’ETF et appliquez la commission fixe à l’opération.")
    ),
    88 to QuestionTranslation(
        title = "Contrôle prudentiel et charia parallèle",
        paragraphs = listOf("Comparez un ratio de solvabilité simplifié au seuil interne tout en vérifiant la documentation charia séparément. Ne remplace pas un audit complet IFSB/AAOIFI.")
    ),
    89 to QuestionTranslation(
        title = "Choc sur une position financée par dette",
        paragraphs = listOf("Gardez la dette fixe et réduisez la valeur d’actif. Calculez nouveaux fonds propres, ROE, ratio réel et appel de marge hors frais.")
    ),
    90 to QuestionTranslation(
        title = "Impact résultat d’un CFD",
        paragraphs = listOf("Multipliez l’écart de prix par les unités équivalentes en inversant le signe pour une vente courte avant frais. Ignore la liquidation intrajournalière.")
    ),
    91 to QuestionTranslation(
        title = "Fenêtre de moyenne mobile à 3 jours",
        paragraphs = listOf("Partez de la moyenne des jours 1 à 3. Retirez J1 pour la SMA ; pour l’EMA, pondérez 50 % clôture J4 et 50 % moyenne initiale.")
    ),
    92 to QuestionTranslation(
        title = "RSI avec lissage de Wilder",
        paragraphs = listOf("Cinq variations initiales puis une sixième mise à jour pédagogique. Séparez gains et pertes absolus ÷ 5, puis actualisez via (4 × préc. + écart) ÷ 5.")
    ),
    93 to QuestionTranslation(
        title = "Filtre de trois sociétés",
        paragraphs = listOf("Exigez capitalisation et marge minimales. Signalez les données manquantes de C avant acceptation. Ne constitue pas une recommandation d’achat.")
    ),
    94 to QuestionTranslation(
        title = "Règlement d’une vente partielle",
        paragraphs = listOf("Multipliez quantité vendue par prix moins commission. Sortez les titres à l’exécution et basculez la créance en trésorerie à confirmation seule.")
    ),
    95 to QuestionTranslation(
        title = "Capitalisation et activité de marché",
        paragraphs = listOf("Multipliez clôture par actions en circulation. Sommez les transactions distinctes, ajoutez le reste du marché et divisez par le nombre total de sociétés.")
    ),
    96 to QuestionTranslation(
        title = "Flux de trésorerie disponible (FCF) et ROIC",
        paragraphs = listOf("Soustrayez CapEx du flux opérationnel. Divisez le NOPAT par le capital investi moyen. L’impôt ne s’applique qu’à un EBIT positif.")
    ),
    97 to QuestionTranslation(
        title = "Rentabilité d’un segment commercial",
        paragraphs = listOf("Isolez un produit, un client et un canal. Séparez coûts directs et frais alloués, puis rapprochez du solde du grand livre correspondant.")
    ),
    98 to QuestionTranslation(
        title = "Quelle moyenne sert la décision ?",
        paragraphs = listOf("Comparez la moyenne simple des prix et la moyenne pondérée par les unités. Constatez la convergence lorsque les poids s’égalisent.")
    ),
    99 to QuestionTranslation(
        title = "Capitalisation, actualisation et rentes",
        paragraphs = listOf("Divisez le taux nominal par les périodes par an et multipliez années par fréquence. Séparez capital unique et VA des rentes. Testez taux zéro.")
    ),
    100 to QuestionTranslation(
        title = "Cours coté, modèle et valeur comptable",
        paragraphs = listOf("Supposez l’accès au marché principal. Vérifiez l’éligibilité du cours avant comparaison au modèle. N’adoptez jamais un modèle automatiquement.")
    ),
    101 to QuestionTranslation(
        title = "Marché au comptant et contrat à terme",
        paragraphs = listOf("Comparez le coût figé à terme d’un importateur à l’achat au comptant à l’échéance. Le spot du jour sert de repère sans coût de portage.")
    ),
    102 to QuestionTranslation(
        title = "Trois vues ERP pour une seule facture",
        paragraphs = listOf("Comparez commande, réception et prix selon une politique stricte. Inspectez la tâche (Fiori), le contrôle 3 voies (Dynamics) et l’écriture brouillon (Odoo).")
    ),
    103 to QuestionTranslation(
        title = "Optimisation d’une ressource limitée",
        paragraphs = listOf("Énumérez les combinaisons entières de deux produits respectant heures et plafonds. Maximisez la contribution ; en cas d’égalité, la première solution est retenue.")
    ),
    104 to QuestionTranslation(
        title = "Lecture d’un choc sur actif virtuel",
        paragraphs = listOf("Exercice de sensibilisation pure sans ordre ni portefeuille. Calculez variation d’indice, rebond nécessaire, valeur théorique et liquidité restante.")
    )
)
