package com.example.data

internal val atlasQuestionsFr1To58: Map<Int, QuestionTranslation> = mapOf(
    1 to QuestionTranslation(
        title = "Comptabilité fiscale et comptabilité publique",
        paragraphs = listOf(
            "La comptabilité fiscale part du résultat comptable, réintègre les charges non déductibles, déduit les exonérations et sépare les différences permanentes des différences temporelles. L’impôt exigible couvre la base imposable de la période, tandis que l’impôt différé naît des écarts entre valeurs comptables et bases fiscales selon les règles de reconnaissance. La TVA collectée pour le Trésor est distincte de l’impôt sur les bénéfices.",
            "Un bénéfice de 100 augmenté de 10 de charges définitivement rejetées donne une base imposable de 110. Au taux pédagogique de 20 %, l’impôt exigible est de 22. Si une machine a une valeur comptable de 80 et une base fiscale de 60, un passif d’impôt différé de 4 peut naître au même taux. N’incluez jamais les différences permanentes dans l’impôt différé.",
            "Dans le secteur public, suivez crédit ouvert, engagement, liquidation (service fait), ordonnancement et paiement sur une base comparable. Sur un crédit de 500, engagement 300, service reçu 240 et payé 200, il reste 200 non engagés, 40 liquidés non payés et 60 non exécutés. En Algérie, référez-vous à la loi 23-07 et ses textes d’application. Testez les Labos 64 et 65."
        )
    ),
    2 to QuestionTranslation(
        title = "Le stockage a-t-il une comptabilité spécialisée ?",
        paragraphs = listOf(
            "Oui, généralement via un livre auxiliaire des stocks et la comptabilité de gestion. Le WMS suit l’emplacement, le lot, l’état et les mouvements, tandis que la comptabilité enregistre la propriété, le coût et les dépréciations. Séparez dépôts-vente, stock réservé et avarié du stock disponible à la vente.",
            "Départ 80 unités, entrée 40, sortie 35 : le solde théorique est 85. Si l’inventaire physique donne 82, figez les mouvements pendant le comptage et vérifiez transferts et unités avant d’enregistrer un écart de 3 unités. À un coût unitaire de 12, l’impact est de 36.",
            "Pour les biens fongibles, appliquez FIFO ou coût moyen pondéré selon IAS 2, et comparez le coût à la valeur nette de réalisation (VRN). Le stockage ordinaire est une charge ; le stockage requis pour une étape productive ultérieure peut être incorporé. Voir le Labo 67."
        )
    ),
    3 to QuestionTranslation(
        title = "Comment comptabiliser le fret et la chaîne logistique ?",
        paragraphs = listOf(
            "Partez du contrat et du transfert de contrôle, puis rapprochez bon de commande, connaissement, bon de réception et facture du transporteur. Le coût d’acquisition (landed cost) inclut tout ce qui est nécessaire pour amener le bien à son lieu et état actuels : fret entrant et droits non récupérables. Isolez taxes récupérables, pertes anormales et distribution après-vente.",
            "Deux marchandises pèsent 300 kg et 700 kg. Un fret de 1 000 réparti au poids affecte 300 et 700. Si la première vaut 80 % de la cargaison, sa part d’une assurance de 200 basée sur la valeur est de 160. Une seule clé de répartition fausse les marges.",
            "Quand un fret direct est encouru avant réception de la facture, constatez le stock au débit et une facture non parvenue (fret à payer) au crédit sur estimation documentée. À la facturation, ajustez l’écart entre stock restant et coût des ventes. Pour un commissionnaire, la présentation brute ou nette dépend de l’analyse principal/agent. Testez le Labo 66."
        )
    ),
    4 to QuestionTranslation(
        title = "Comment fonctionne la comptabilité bancaire ?",
        paragraphs = listOf(
            "Le dépôt client est un passif au bilan de la banque, et le prêt accordé un actif. Pour un dépôt en espèces de 10 000, la banque débite Caisse et crédite Dépôts clients. Lors d’un prêt de 6 000 versé sur compte, elle débite Prêts et crédite Dépôts. Les virements interbancaires affectent ensuite liquidité et règlement.",
            "IFRS 9 distingue coût amorti, JVAERG (FVOCI) et JVCR (FVTPL) selon le modèle économique et les flux contractuels. Le taux d’intérêt effectif étale le rendement et les frais intégrés sur la durée, tandis que les commissions de service distinctes sont constatées séparément.",
            "Dans le modèle général ECL, les pertes de crédit attendues passent de 12 mois à toute la durée en cas de hausse significative du risque. Pour les actifs dépréciés, les intérêts se calculent souvent sur la valeur nette. La correction de valeur est une charge en contrepartie d’un compte de dépréciation. Appliquez le Labo 69."
        )
    ),
    5 to QuestionTranslation(
        title = "Que sont les charges et les produits ?",
        paragraphs = listOf(
            "Les charges réduisent le résultat et les produits l’augmentent hors opérations avec les propriétaires. Les produits englobent revenus et gains — pas les marchandises physiques. Séparez exploitation et financement, ainsi que le classement par nature (salaires) et par fonction (coût des ventes).",
            "Une vente à crédit de 1 000 coûtant 600 crée un produit de 1 000 et une charge de 600 sans encaissement. Le règlement ultérieur ne déplace que Banque et Client. Le remboursement du principal réduit la dette ; l’intérêt couru est une charge sauf capitalisation permise.",
            "À la clôture, demandez quel service a été consommé et quelle période en bénéficie. Une assurance annuelle de 1 200 démarrant le 1er octobre impute 300 à l’exercice clos le 31 décembre et laisse 900 en charge constatée d’avance."
        )
    ),
    6 to QuestionTranslation(
        title = "Comment interagissent les règles comptables ?",
        paragraphs = listOf(
            "Définissez l’unité de compte, le contrat et la norme applicable, puis vérifiez les critères de reconnaissance et le transfert de contrôle. Choisissez ensuite la base d’évaluation, passez l’écriture et revoyez la présentation. Une balance équilibrée ne détecte jamais un produit anticipé.",
            "Un stock coûtant 80 se vend 100 et exige 25 de frais de vente. Sa VRN est de 75 : constatez une dépréciation de 5 avant la vente. Si le client verse un acompte de 30 avant transfert de contrôle, c’est un passif sur contrat malgré l’encaissement.",
            "Un litige ne justifie pas une provision arbitraire. Vérifiez obligation actuelle, sortie probable et estimation fiable selon IAS 37, et l’annexe sur passifs éventuels. Documentez les jugements et dates des preuves. Voir le Labo 77."
        )
    ),
    7 to QuestionTranslation(
        title = "Construire un tableau de consolidation étape par étape",
        paragraphs = listOf(
            "Le terme exact est Tableau de consolidation (Consolidation Worksheet), alors que le plan comptable liste les comptes. Définissez le périmètre de contrôle, harmonisez période, méthodes et devise, et mappez chaque compte local vers les postes groupe avec colonnes Mère, Filiale, Ajustements, Éliminations et Consolidé.",
            "Une mère à 100 % vend à sa filiale pour 120 des biens coûtant 90 ; un tiers reste en stock. Éliminez 120 des ventes et du coût des ventes, puis ajoutez 10 au coût des ventes et réduisez le stock de 10 pour annuler le profit interne. Si 50 restent impayés, éliminez les créances et dettes intragroupes pour 50.",
            "Colonnes ventes : Mère 500, Filiale 300, Élimination −120, Consolidé 680. Avec des coûts de 350 et 200, le coût des ventes consolidé est 440 et la marge brute 240. Éliminez la participation face aux capitaux propres à l’acquisition."
        )
    ),
    8 to QuestionTranslation(
        title = "Différence entre facture et système de facturation",
        paragraphs = listOf(
            "La facture est un document de demande de paiement ; le système relie numérotation, clients, conditions, fiscalité, échéances, validations, comptabilisation et recouvrement. Séparez brouillons et factures validées, et corrigez via avoir lié préservant la piste d’audit.",
            "Dix unités à 100 avec remise commerciale de 10 % donnent une base HT de 900. À 20 % de TVA pédagogique, le client est débité de 1 080, le produit crédité de 900 et la TVA de 180 dès la livraison réalisée.",
            "Créez une clé composite fournisseur + n° de facture + année, et vérifiez les quasi-doublons par montant et date. N’inventez jamais un nouveau numéro interne pour masquer un doublon. Testez le Labo 68."
        )
    ),
    9 to QuestionTranslation(
        title = "Situation financière, centre de coût et centre de profit",
        paragraphs = listOf(
            "Le bilan présente actifs, passifs et capitaux propres à une date donnée. Un centre de coût suit les dépenses (maintenance). Un centre de profit suit revenus et coûts (agence). Un centre d’investissement élargit le suivi aux capitaux employés.",
            "Actifs de 900 et passifs de 350 laissent 550 de capitaux propres. Une maintenance de 60 répartie à 40 % à l’Agence A selon les heures affecte 24. Si A vend 200 avec coût direct 130, son résultat après allocation est de 46.",
            "Une écriture peut porter compte de charge et centre de coût, le centre de profit étant dérivé sans double comptage. Évaluez les responsables sur les éléments maîtrisables. Testez le Labo 78."
        )
    ),
    10 to QuestionTranslation(
        title = "Que recouvre le commerce international ?",
        paragraphs = listOf(
            "Les échanges transfrontaliers relient contrat de vente, transport, assurance, douanes, paiement et devises. Précisez spécifications, quantité, lieu de livraison, règle et édition Incoterms, échéance et règlement des litiges.",
            "Le fournisseur A propose 10 000 départ usine et B propose 10 600 transport et assurance inclus. Si les frais annexes de A totalisent 850, B est moins cher de 250 sur une base comparable avant droits.",
            "Vérifiez restrictions, certificats d’origine et conformité avant toute comparaison. Les Incoterms ne règlent pas à eux seuls le transfert de propriété ni les modalités de paiement. Testez le Labo 70."
        )
    ),
    11 to QuestionTranslation(
        title = "Le commerce international a-t-il une comptabilité propre ?",
        paragraphs = listOf(
            "Oui : détermination de la monnaie fonctionnelle, évaluation en devises, marchandises en transit, droits et règlements. Comptabilisez au cours de transaction et réévaluez les dettes monétaires au cours de clôture. Le stock historique reste au coût d’origine.",
            "Une facture de 1 000 € au cours 150 crée une dette de 150 000. À la clôture à 153, une perte de change de 3 000 apparaît. Un paiement à 152 génère un gain de 1 000 par rapport à la clôture, soit une perte nette de 2 000.",
            "Ne capitalisez pas automatiquement l’écart de change dans le stock. Distinguez acomptes non monétaires et couvertures documentées des dettes ordinaires. Conservez source et date des cours. Testez le Labo 71."
        )
    ),
    12 to QuestionTranslation(
        title = "Comment estimer un préjudice commercial ?",
        paragraphs = listOf(
            "Construisez la chronologie (manquement, causalité, conséquence) et comparez les flux réels au scénario sans incident. Appuyez-vous sur contrats, commandes confirmées, marges passées et capacité disponible. Séparez perte directe, manque à gagner et frais raisonnables de mitigation.",
            "Une rupture affecte 100 unités à marge unitaire de 30. Un fournisseur de secours couvre 40 unités avec la même marge et 200 de frais de recherche. Estimation initiale : 60 × 30 + 200 = 2 000. Ne réclamez jamais chiffre d’affaires et marge cumulés.",
            "Testez causalité, prévisibilité, certitude raisonnable et obligation de limiter le dommage selon le droit applicable. Les Principes UNIDROIT sont une référence comparative, pas un jugement. Testez le Labo 76."
        )
    ),
    13 to QuestionTranslation(
        title = "Qu’est-ce que le crédit-bail (leasing) ?",
        paragraphs = listOf(
            "Il confère le droit d’utiliser un actif contre paiements périodiques, souvent avec option d’achat. Vérifiez l’existence d’un actif identifié et le contrôle de son usage. Selon IFRS 16, le preneur comptabilise généralement un actif droit d’utilisation et une dette de location, sauf exemptions court terme ou faible valeur.",
            "Trois loyers annuels de 10 000 à terme échu actualisés à 8 % valent environ 25 770,97. L’intérêt de l’an 1 est 2 061,68 et le remboursement de principal 7 938,32. Acomptes, incitations et coûts directs ajustent le droit d’utilisation.",
            "Intégrez l’option d’achat si son exercice est raisonnablement certain. Séparez amortissement et charge d’intérêts. Le bailleur distingue toujours location-financement et location simple. Comparez au Labo 74."
        )
    ),
    14 to QuestionTranslation(
        title = "Que signifie CIF ?",
        paragraphs = listOf(
            "Selon Incoterms 2020 CIF (Coût, Assurance et Fret), le vendeur paie le transport et une assurance minimale jusqu’au port de destination convenu, mais le risque est transféré à l’acheteur dès la mise à bord au port d’embarquement. Réservé au transport maritime et fluvial.",
            "Si une cargaison expédiée de Marseille vers Alger est endommagée en mer après chargement, vérifiez le certificat d’assurance, les exclusions et le connaissement. Payer le fret ne signifie pas conserver le risque jusqu’à l’arrivée.",
            "Précisez port et édition. La couverture par défaut est limitée (clause C ou équivalent). N’ajoutez pas deux fois fret et assurance à une facture CIF. Pour le multimodal, étudiez CIP. Voir le Labo 74."
        )
    ),
    15 to QuestionTranslation(
        title = "Que sont les engagements de dette ?",
        paragraphs = listOf(
            "Une dette est un engagement contractuel de rembourser un principal et/ou des échéances (prêt, obligation). Examinez échéancier, garanties, séniorité, devise, coupon et clauses d’accélération. C’est un passif pour l’émetteur et un actif pour le prêteur. Un CDO est un produit structuré adossé à des dettes, plus étroit que le terme général.",
            "Une dette de 100 000 au coupon de 6 % exige 6 000 par an avant remboursement in fine. Une hausse de 2 points de taux variable ajoute 2 000 de service annuel.",
            "Comparez les liquidités disponibles au service de la dette : 12 000 contre 10 000 donnent une couverture de 1,2×. Fixez la définition du numérateur dans le contrat. Voir les Labos 83 et 85."
        )
    ),
    16 to QuestionTranslation(
        title = "Flux de trésorerie et fonds de roulement",
        paragraphs = listOf(
            "Le flux mesure un mouvement sur une période ; le fonds de roulement est un solde à une date. En analyse fonctionnelle française : FRNG = ressources stables − emplois stables ; BFR = stocks + créances − dettes d’exploitation ; trésorerie nette = FRNG − BFR.",
            "Ressources 700 et actifs immobilisés 500 donnent un FRNG de 200. Stocks 150 + clients 100 − fournisseurs 80 donnent un BFR de 170 et une trésorerie nette de 30. Une nouvelle vente à crédit gonfle les créances et peut consommer de la trésorerie malgré le profit.",
            "IAS 7 sépare exploitation, investissement et financement. En méthode indirecte, ajustez le résultat des éléments non monétaires et des variations du BFR — jamais du solde final entier. Vérifiez avec le Labo 80."
        )
    ),
    17 to QuestionTranslation(
        title = "Fonds commun (OPCVM) vs ETF",
        paragraphs = listOf(
            "Les deux mutualisent des capitaux dans un portefeuille. Le fonds ouvert traditionnel s’exécute généralement à la prochaine valeur liquidative (VL), tandis que l’ETF se négocie en continu en bourse à un prix pouvant s’écarter de la VL. Chacun peut être indiciel ou actif.",
            "Actifs de 10,2 M moins passifs de 0,2 M pour 1 million de parts donnent une VL de 10. Un cours à 10,20 reflète une prime de 2 % avant courtage et écart acheteur/vendeur.",
            "Comparez politique d’investissement, concentration, frais courants, erreur de suivi, liquidité et risque de change. Multiplier les titres ne garantit pas la diversification si tout est dans un seul secteur. Voir le Labo 87."
        )
    ),
    18 to QuestionTranslation(
        title = "Comment construire un budget d’investissement ?",
        paragraphs = listOf(
            "Définissez l’alternative de référence, puis projetez les flux incrémentaux après impôt sur la durée de vie. L’investissement initial couvre prix, installation, BFR additionnel et coût d’opportunité. Excluez les coûts irrécupérables et intégrez la cannibalisation.",
            "Une machine de 100, installation 10 et stock additionnel 15 exigent 125 au départ. Une économie annuelle de 40, amortissement 20 et impôt 25 % donnent un flux d’exploitation de 35 (EBIT 20, impôt 5). À la sortie, ajoutez récupération du BFR et revente nette.",
            "Ne déduisez pas les intérêts deux fois lorsque vous actualisez les flux désendettés au CMPC. Harmonisez inflation, devise et horizon, puis comparez prévisions et réalisé. Voir les Labos 72 et 73."
        )
    ),
    19 to QuestionTranslation(
        title = "Choisir entre VAN, TRI et délai de récupération",
        paragraphs = listOf(
            "La VAN somme les flux actualisés incluant la dépense initiale négative. Le TRI est le taux qui annule la VAN. Le délai simple mesure le temps de récupération sans actualisation ; le délai actualisé emploie les valeurs actuelles.",
            "Investir 100 pour recevoir 60 en an 1 et 60 en an 2 donne à 10 % une VAN de 4,13 et un TRI d’environ 13,07 %. La récupération simple est de 1,67 an si le flux de l’an 2 arrive régulièrement, ou 2 ans en fin d’année.",
            "Plusieurs racines de TRI apparaissent si le signe des flux change plusieurs fois. Pour des projets exclusifs de tailles différentes, privilégiez la VAN et les flux différentiels. Testez le Labo 73."
        )
    ),
    20 to QuestionTranslation(
        title = "Comment lire les risques d’investissement ?",
        paragraphs = listOf(
            "Le risque est l’écart défavorable par rapport à l’objectif. Distinguez risques de prix, crédit, liquidité, change, concentration, opérationnel et horizon. La volatilité seule ne mesure ni la difficulté de sortie ni la perte permanente.",
            "Une position de 10 000 chutant de 20 % tombe à 8 000 et exige +25 % pour revenir à l’équilibre. Si elle représente 25 % d’un portefeuille dont le reste stagne, le portefeuille recule de 5 % avant frais.",
            "Testez chocs conjoints, hausse des corrélations et assèchement de la liquidité. Fixez votre tolérance de perte en espèces et ne croyez pas que la diversification élimine le risque global. Comparez les Labos 85 et 89."
        )
    ),
    21 to QuestionTranslation(
        title = "Comment concevoir les hypothèses ?",
        paragraphs = listOf(
            "Tenez un registre indiquant définition, unité, source, date de disponibilité, responsable, plage et motif de changement de chaque entrée. Figez un cas de base puis faites varier une hypothèse en sensibilité ou un groupe cohérent en scénario.",
            "Prix 50, coût variable 30 et coûts fixes 10 000 donnent un seuil à 500 unités. Baisser le prix à 45 porte le seuil à 667 unités entières — vérifiez si la capacité industrielle le permet.",
            "Pratiquez l’évaluation inversée pour savoir quelle croissance le prix implique. N’utilisez jamais d’information future dans un modèle antérieur. Voir le Labo 81."
        )
    ),
    22 to QuestionTranslation(
        title = "Moyenne arithmétique et moyenne pondérée",
        paragraphs = listOf(
            "La moyenne simple divise la somme par le nombre d’observations. La moyenne pondérée multiplie chaque valeur par son poids et divise par la somme des poids. Précisez si une observation est une unité, une transaction ou une journée.",
            "Acheter 10 unités à 20 et 90 à 30 donne une moyenne simple des deux achats de 25 mais une moyenne unitaire de 29 (2 900 ÷ 100). La moyenne mobile de stock diffère de la périodique quand achats et sorties s’entremêlent.",
            "Ne faites jamais la moyenne simple des marges d’agences pour obtenir celle du groupe : agrégez résultats et revenus consolidés puis divisez. Utilisez la moyenne géométrique pour les rendements cumulés. Voir le Labo 98."
        )
    ),
    23 to QuestionTranslation(
        title = "L’essentiel des mathématiques financières",
        paragraphs = listOf(
            "Respectez le sens du temps : la valeur future d’un capital P après n périodes au taux r vaut P × (1 + r)ⁿ ; pour actualiser, divisez par le même facteur. Pour une rente à terme échu : paiement × [1 − (1 + r)⁻ⁿ] ÷ r ; à taux nul, multipliez par n.",
            "Un taux nominal de 12 % capitalisé mensuellement équivaut à 1 % par mois et 12,68 % effectif annuel. Un rendement nominal de 8 % avec 5 % d’inflation donne un rendement réel de 1,08 ÷ 1,05 − 1 = 2,86 %.",
            "Tracez toujours une ligne du temps en distinguant début et fin de période. Une marge passant de 10 % à 12 % gagne +2 points de pourcentage et +20 % de croissance relative. Appliquez le Labo 99."
        )
    ),
    24 to QuestionTranslation(
        title = "Comment mener un benchmarking ?",
        paragraphs = listOf(
            "Choisissez un processus améliorable et un pair interne ou sectoriel comparable. Alignez numérateur, dénominateur, période, devise, qualité et volume. Séparez les vrais écarts opérationnels des différences de mix d’activité.",
            "Traiter 1 000 commandes coûte 12 000 contre une référence de 9 par commande — un écart de 3 ou 33,33 %. Si les retours ne sont inclus que chez vous, normalisez avant de juger.",
            "Recherchez les causes via délais d’attente et taux d’erreur. Modifiez un seul levier à la fois avec un indicateur qualité pour éviter de dégrader le service. Voir le Labo 82."
        )
    ),
    25 to QuestionTranslation(
        title = "Comment un particulier investit-il sans société ?",
        paragraphs = listOf(
            "Une personne physique peut investir pour son propre compte. Fixez objectif, horizon, besoin de liquidité et tolérance de perte. En Algérie, consultez les intermédiaires agréés (IOB) auprès de la COSOB pour ouvrir un compte titres et espèces, KYC et tarifs.",
            "Lisez le prospectus et les comptes de l’émetteur. Précisez valeur, quantité, type et validité de l’ordre avant exécution. Rapprochez avis d’opéré, règlements et dividendes. Ne supposez pas qu’un compte local permet des transferts vers l’étranger.",
            "Exemple fictif sur papier : budget 10 000, frais fixes 100 et prix limite 600 autorisent au plus 16 actions avec 300 restants. Simple exercice de dimensionnement, pas une recommandation."
        )
    ),
    26 to QuestionTranslation(
        title = "Action et obligation",
        paragraphs = listOf(
            "L’action est un titre de propriété offrant un droit résiduel sur l’actif net, parfois un droit de vote et un dividende non garanti. L’obligation est une créance contractuelle selon son rang et ses clauses. En liquidation, les créanciers priment les actionnaires ordinaires.",
            "Une action achetée 100, revendue 105 avec 3 de dividende rapporte 8 % avant frais. Une obligation de nominal 1 000 au coupon 50 cotée 950 affiche un rendement courant de 5,26 %, distinct du taux actuariel (YTM).",
            "Suivez taux requis, duration et crédit pour l’obligation ; flux futurs, croissance et dilution pour l’action. Voir le Labo 83."
        )
    ),
    27 to QuestionTranslation(
        title = "Support, résistance et volume",
        paragraphs = listOf(
            "Le support marque une zone d’achat antérieure ; la résistance une zone où l’offre l’a emporté. Séparez volume en titres, valeur échangée et nombre de transactions. Tracez les niveaux uniquement sur des données passées dans un horizon défini.",
            "Résistance 100, clôture 102 et volume 15 000 contre une moyenne de 10 000 forment une cassure descriptive avec volume relatif 1,5×. Si le lendemain clôture à 98, la règle de maintien échoue.",
            "Ne donnez pas à deux indicateurs dérivés du même prix le poids de deux preuves indépendantes. Testez hors échantillon avec frais et écarts. Testez le Labo 84."
        )
    ),
    28 to QuestionTranslation(
        title = "Que désigne le financement cloud / participatif ?",
        paragraphs = listOf(
            "L’expression recouvre soit les logiciels financiers hébergés dans le cloud (facturation, trésorerie), soit la levée de fonds par plateformes de crowdfunding (don, récompense, prêt ou capital). Le premier est un modèle technique, le second un canal de financement.",
            "Vingt utilisateurs à 10/mois coûtent 2 400/an avant migration. Une campagne levant 10 000 avec 4 % de commission laisse 9 600 nets avant autres frais. Si l’objectif n’est pas atteint, les promesses sont souvent remboursées.",
            "Côté cloud, vérifiez localisation des données, droits d’accès, exportabilité et continuité. Côté crowdfunding, contrôlez agrément et droits des contributeurs. Le Labo 86 sépare les deux calculs."
        )
    ),
    29 to QuestionTranslation(
        title = "Que structure-t-on, valorise-t-on et découpe-t-on ?",
        paragraphs = listOf(
            "Identifiez le risque, qui le porte, les flux et déclencheurs, puis évaluez scénarios, actualisation, corrélation et liquidité. Le découpage en tranches change l’ordre d’absorption des pertes sans les supprimer.",
            "Sur un portefeuille de 1 000 (1re perte 80, mezzanine 120, solde sénior), une perte de 150 absorbe 80 en 1re perte et 70 en mezzanine. Une perte de 250 atteint la tranche sénior à hauteur de 50.",
            "La perte attendue seule ne suffit pas à tarifer : ajoutez coût du capital, frais, incertitude et tests de défauts simultanés. Vérifiez toujours que la somme des pertes allouées égale la perte totale. Voir le Labo 85."
        )
    ),
    30 to QuestionTranslation(
        title = "Qu’est-ce qu’un ordre stop-loss ?",
        paragraphs = listOf(
            "Une fois déclenché, l’ordre stop classique devient un ordre au marché selon les règles du courtier, alors que le stop-limite devient un ordre à cours limité. La référence de déclenchement varie entre dernier cours et cotation affichée.",
            "Sur une action à 100 avec stop vente à 95, une ouverture en gap à 89 peut s’exécuter vers 89 ou moins. Un seuil limite à 94 peut laisser la position ouverte faute d’acheteur à ce prix.",
            "Prévoyez d’avance votre action face aux gaps et suspensions. Un prix stop ne garantit jamais une perte maximale. Vérifiez les types d’ordres de votre place."
        )
    ),
    31 to QuestionTranslation(
        title = "Quel est le rôle de l’IFSB et de l’AAOIFI ?",
        paragraphs = listOf(
            "L’IFSB élabore des normes prudentielles, de supervision, de gestion des risques et de gouvernance pour la finance islamique. L’AAOIFI publie des normes charia, comptables, d’audit, de gouvernance et d’éthique pour les institutions islamiques.",
            "Dans une banque islamique, séparez la documentation de conformité du contrat de la mesure quantitative des risques de crédit, de liquidité et de solvabilité. Un dossier conforme sur la forme peut garder un déficit de liquidité.",
            "Partez toujours du régulateur local, de l’édition en vigueur et du périmètre d’activité. Un seul ratio financier ne prouve jamais la conformité charia. Testez le Labo 88."
        )
    ),
    32 to QuestionTranslation(
        title = "Comment fonctionnent marge et effet de levier ?",
        paragraphs = listOf(
            "Dans un achat financé en partie par dette, les capitaux propres valent l’actif moins la dette et frais courus. Le levier simple divise la valeur de la position par les fonds propres — distinct du dépôt de garantie sur dérivés.",
            "Une position de 10 000 financée par 6 000 de dette chute de 20 % à 8 000 : les fonds propres tombent à 2 000 (−50 %, ratio 25 %). À un maintien exigé de 30 %, un déficit de 400 apparaît à valeur d’actif constante.",
            "Le courtier peut relever ses exigences ou liquider contractuellement, et la perte peut dépasser la mise initiale. Voir le Labo 89."
        )
    ),
    33 to QuestionTranslation(
        title = "Comment vendre et régler un portefeuille ?",
        paragraphs = listOf(
            "Séparez saisie de l’ordre, exécution, compensation (netting des obligations) et règlement-livraison (échange titres/espèces). Le rapprochement interne compare aussi vos livres au relevé courtier.",
            "Vendre 30 actions à 80 avec 12 de commission laisse 2 388 à recevoir. Pour un coût de 2 100, la plus-value avant impôt est 288. Transférez la créance en trésorerie disponible à confirmation du règlement seulement.",
            "Aux États-Unis, le cycle T+1 s’applique à la majorité des titres depuis le 28 mai 2024 — ne transposez pas ce délai à l’Algérie. Vérifiez calendriers locaux et exécutions partielles. Testez le Labo 94."
        )
    ),
    34 to QuestionTranslation(
        title = "Qu’est-ce qu’un contrat pour différence (CFD) ?",
        paragraphs = listOf(
            "Un dérivé où deux parties échangent l’écart de prix d’un sous-jacent entre ouverture et clôture selon la taille du contrat. Le trader ne détient pas l’action. Le résultat dépend du sens, du multiplicateur, du spread et du financement.",
            "Une position longue équivalente à 50 unités passant de 100 à 97 perd 150 avant frais. Avec 20 de coûts, le net est −170. Sur une marge de 500, le rendement est −34 %.",
            "Vérifiez risque de contrepartie, clôture forcée et protection contre le solde négatif selon la juridiction. Explication purement mathématique. Voir le Labo 90."
        )
    ),
    35 to QuestionTranslation(
        title = "Comment calculer les moyennes mobiles ?",
        paragraphs = listOf(
            "La moyenne simple (SMA) pondère également les n dernières clôtures. L’exponentielle (EMA) accorde davantage de poids aux récentes avec un facteur fréquent de 2 ÷ (n + 1) et exige une valeur initiale. Les deux retardent le retournement.",
            "Pour 10, 12 et 14, la SMA 3 jours vaut 12. À l’arrivée de 19, 10 sort et la SMA passe à 15. Une EMA amorcée à 12 avec coefficient 0,5 devient 15,5.",
            "Comparez des prix ajustés de façon homogène et séparez la période d’échauffement du test. Les croisements multiplient les faux signaux en marché latéral. Voir le Labo 91."
        )
    ),
    36 to QuestionTranslation(
        title = "Que mesure le RSI ?",
        paragraphs = listOf(
            "Le Relative Strength Index oscille entre 0 et 100 en comparant gains moyens et pertes absolues moyennes. Le lissage de Wilder débute par une moyenne simple puis actualise via (préc. × (n − 1) + courant) ÷ n.",
            "Avec gain moyen 3 et perte moyenne 1, le RS vaut 3 et le RSI = 100 − 100 ÷ 4 = 75. Quatorze variations initiales exigent 15 clôtures. Sans perte avec gains positifs, il atteint 100.",
            "Les bornes 70 et 30 sont des conventions d’analyse. Si tous les prix sont identiques, l’exemple marque la valeur indéfinie. Testez le Labo 92."
        )
    ),
    37 to QuestionTranslation(
        title = "Gérer plusieurs référentiels comptables",
        paragraphs = listOf(
            "Précisez pays, entité et finalité. IFRS couvre le reporting international, US GAAP les États-Unis, PCG la France, CAS ici les normes chinoises des entreprises (ASBE) et AAOIFI la finance islamique.",
            "Reliez chaque compte local à un poste groupe avec devise, nature du solde, entité et date d’effet. Séparez reclassements et ajustements d’évaluation dans un journal de retraitements audité.",
            "Un solde local de 200 avec ajustement de −15 donne 185 en reporting groupe. Ne modifiez jamais la pièce d’origine pour une différence de présentation. Testez le Labo 56."
        )
    ),
    38 to QuestionTranslation(
        title = "Qu’est-ce qu’un filtre d’actions (screener) ?",
        paragraphs = listOf(
            "Un outil qui trie une liste de titres selon des règles précises : capitalisation, liquidité, rentabilité, valorisation ou exclusions d’activité. Figez marché, date, devise et traitement des données manquantes.",
            "Condition : capitalisation ≥ 500 et marge ≥ 10 %. Une société à 600 et 8 % est exclue. Une société à 700 sans marge connue passe en revue manuelle plutôt que de supposer 0 %.",
            "Conservez le motif de sélection ou de rejet et testez la sensibilité des seuils. Réussir un filtre ne remplace pas la recherche fondamentale. Voir le Labo 93."
        )
    ),
    39 to QuestionTranslation(
        title = "Comment lire les codes Bloomberg ?",
        paragraphs = listOf(
            "Identifiez d’abord le titre (nom/ticker, place, classe d’actif), puis appelez une fonction : DES (description), FA (analyse financière), HP (historique des cours) et GO pour exécuter.",
            "Sur papier : saisissez TSLA US Equity, lancez DES pour vérifier l’identité, FA pour noter période et unités, HP pour un jour donné. Précisez si les prix sont ajustés et les rapports retraités.",
            "Vérifiez toujours les droits d’abonnement et l’aide intégrée. Les sigles FA et HP dans Atlas sont purement pédagogiques sans connexion terminal."
        )
    ),
    40 to QuestionTranslation(
        title = "Comment ouvre et clôture une bourse ?",
        paragraphs = listOf(
            "En fixing (enchère périodique), les ordres s’accumulent et le cours choisi maximise le volume exécutable selon des règles de départage. En continu, les ordres s’appairent tout au long de la séance.",
            "À 99 : demande 120, offre 50. À 100 : demande 100, offre 90. À 101 : demande 60, offre 120. Volumes possibles : 50, 90 et 60 — donc 100 remporte ce fixing simplifié.",
            "La Bourse d’Alger décrit la cotation au fixing pour son marché. Consultez toujours le calendrier local et les bornes de fluctuation sans transposer New York."
        )
    ),
    41 to QuestionTranslation(
        title = "Capitalisation, volume et valeur échangée",
        paragraphs = listOf(
            "La capitalisation égale le cours multiplié par le nombre d’actions en circulation de la catégorie. Le volume compte les titres échangés ; la valeur échangée somme les prix × quantités sans double comptage acheteur/vendeur.",
            "Un million d’actions à 50 donnent 50 M de capitalisation. Des transactions de 100 à 49 et 200 à 50 donnent un volume de 300, une valeur de 14 900 et un VWAP de 49,67.",
            "La capitalisation n’est pas de la trésorerie dans l’entreprise. Distinguez actions totales et flottant, marché primaire et secondaire. Voir le Labo 95."
        )
    ),
    42 to QuestionTranslation(
        title = "Disponibilité, tarification et contrôle crédit",
        paragraphs = listOf(
            "Commencez par le stock disponible à la promesse (ATP) après entrées confirmées et réservations. Appliquez prix, remises, transport et taxes, puis comparez l’exposition totale au plafond de crédit avant libération.",
            "Avec 80 disponibles, une commande de 70 à 100 moins 10 % de remise vaut 6 300 nets. Avec 4 000 déjà ouverts et un plafond de 10 000, le dépassement est de 300 malgré le stock suffisant. Bloquez pour revue crédit sans comptabiliser de vente.",
            "Dans le logiciel, revérifiez le stock à l’enregistrement pour éviter la double réservation. Le Labo 42 modélise cette séquence hors taxes."
        )
    ),
    43 to QuestionTranslation(
        title = "Mesurer taille, tendance et cap. moyenne d’un marché",
        paragraphs = listOf(
            "Précisez place, secteur, date et instrument. Séparez actions et obligations, et lisez l’indice avec l’ampleur de la hausse et la liquidité. La capitalisation moyenne divise le total des actions par le nombre de lignes incluses.",
            "Bourse d’Alger : le 15 avril 2025 (bulletin 64), 739 792 671 900 DA sur 8 lignes (~92,47 Md/ligne). Le 13 déc. 2026 (bulletin 217), 687 620 543 940 DA sur 10 lignes (~68,76 Md/ligne), lignes suspendues incluses.",
            "Le 17 déc. 2026 (bulletin 221) : 684 097 143 940 DA sur 10 lignes (~68,41 Md/ligne). DZAIRINDEX clôture à 3 801,12 (−0,26 %/jour) ; 1 692 titres échangés pour 3 308 896 DA. La variation du nombre d’émetteurs limite la comparaison directe. Voir le Labo 95."
        )
    ),
    44 to QuestionTranslation(
        title = "Qu’est-ce que le projet Hujja ?",
        paragraphs = listOf(
            "Il s’agit du projet open source Python halhoulmhamed-droid/hujja. Il traduit des règles de filtrage d’actions en fichiers traçables et produit un résultat indépendant par méthodologie (ex. AAOIFI ou DJIM) avec justificatifs.",
            "Dans l’exemple autonome, une dette de 280 divisée par une capitalisation de 1 000 donne 28 %, contre 35 % divisée par des actifs de 800. L’écart vient du dénominateur. Les seuils par défaut ne sont attribués à aucun référentiel réel.",
            "Consignez activité, source, date des comptes et exceptions. Une ventilation manquante exige une revue manuelle. Le Labo 44 illustre l’idée sans émettre de fatwa ni récupérer de données en ligne."
        )
    ),
    45 to QuestionTranslation(
        title = "Qu’est-ce que la norme charia n° 21 ?",
        paragraphs = listOf(
            "La norme AAOIFI SS 21 couvre les valeurs mobilières (actions et obligations), leur émission et leur négociation. Distinguez normes charia et normes comptables. Analysez l’activité principale, les seuils des sociétés mixtes et la purification le cas échéant.",
            "La section 3/4 mentionne des plafonds distincts de 30 % de la capitalisation pour emprunts et dépôts à intérêt, et ≤ 5 % de revenus non conformes. Ces conditions forment un cadre d’ensemble sans légitimer l’intérêt.",
            "Un revenu illicite de 40 sur 1 000 représente 4 %. Cela ne suffit pas à statuer ni à fixer automatiquement le montant de purification. Vérifiez l’édition en vigueur et le comité compétent. Voir les Labos 44 et 88."
        )
    ),
    46 to QuestionTranslation(
        title = "Flux de trésorerie disponible (FCF) et ROIC",
        paragraphs = listOf(
            "Le FCF usuel égale flux opérationnel moins CapEx. Le FCFF désendetté part du NOPAT, ajoute l’amortissement et déduit CapEx et variation du BFR. Précisez votre définition, notamment pour les intérêts.",
            "Un flux opérationnel de 150 moins 60 de CapEx donne un FCF de 90. Un EBIT de 100 imposé à 20 % donne un NOPAT de 80. Des capitaux investis moyens de 500 (début 450, fin 550) produisent un ROIC de 16 %.",
            "Comparez le ROIC au coût du capital sur un cycle complet. Reporter la maintenance gonfle temporairement le FCF. Ne généralisez pas ce ratio aux banques. Voir le Labo 96."
        )
    ),
    47 to QuestionTranslation(
        title = "Comment évaluer la performance avancée ?",
        paragraphs = listOf(
            "Le prix de cession interne répartit revenus et coûts entre unités liées. En transfrontalier, la fiscalité exige une analyse des fonctions, actifs, risques et comparables. Un tarif interne ne suffit pas à documenter l’administration fiscale.",
            "Un produit coûte 40, se cède à 60 en interne et se vend 100 après 15 de finition : 20 pour la production, 25 pour la vente, total 45. Monter le transfert à 70 déplace 10 entre divisions sans changer le total.",
            "Pondérez finances, clients, processus et apprentissage dans le tableau de bord prospectif (Balanced Scorecard) sans laisser une moyenne masquer un manquement critique. Le Labo 75 calcule les deux."
        )
    ),
    48 to QuestionTranslation(
        title = "Qu’est-ce que la juste valeur ?",
        paragraphs = listOf(
            "Le prix reçu pour vendre un actif ou transférer un passif lors d’une transaction ordonnée entre participants de marché à la date d’évaluation. IFRS 13 fixe la hiérarchie à partir du marché principal accessible.",
            "Priorité aux cours non ajustés d’actifs identiques sur marché actif (Niveau 1), puis données observables (Niveau 2) et non observables (Niveau 3). Un flux unique de 110 dans un an actualisé à 10 % vaut 100.",
            "Documentez le choix de l’approche (marché, revenu ou coût). Ne déduisez pas les frais de transaction de la juste valeur. Voir le Labo 79."
        )
    ),
    49 to QuestionTranslation(
        title = "Le prix de marché est-il toujours la juste valeur ?",
        paragraphs = listOf(
            "Un cours observé est une preuve forte s’il reflète un actif identique sur un marché actif et une transaction ordonnée. Un cours ancien, forcé ou assorti de droits différents exige vérification. La valeur comptable suit la norme applicable.",
            "Un actif comptabilisé à 80 coté 95 sur un marché actif peut valoir 95 en juste valeur sans enregistrer un gain de 15 s’il reste évalué au coût.",
            "Ne choisissez jamais un modèle plus élevé pour embellir le bilan. Notez date, droits, liquidité et source. Le Labo 100 compare cours et modèle sans écriture automatique."
        )
    ),
    50 to QuestionTranslation(
        title = "Contrats au comptant, à terme et futures",
        paragraphs = listOf(
            "Le spot suit le cycle de règlement usuel du marché. Le forward est un accord bilatéral de gré à gré figeant aujourd’hui un prix futur. Le future est standardisé sur marché organisé avec marge et appels quotidiens. L’option donne un droit contre prime.",
            "Un importateur ayant besoin de 1 000 unités de devise fixe un terme à 152. Si le spot à l’échéance atteint 158, il économise 6 000 en monnaie locale ; s’il tombe à 148, le coût d’opportunité est de 4 000.",
            "Vérifiez adéquation des montants, dates et risque de contrepartie. La comptabilité de couverture exige une documentation indépendante. Voir le Labo 101."
        )
    ),
    51 to QuestionTranslation(
        title = "Portefeuille d’analyste vs portefeuille réel",
        paragraphs = listOf(
            "Un portefeuille d’analyste peut désigner une liste de suivi ou un portefeuille modèle horodaté. Un portefeuille réel implique propriété ou mandat, trésorerie, conservation, règlement et frais. Le premier terme n’est pas standardisé.",
            "Un poids proposé de 10 % sur 100 000 mais exécuté seulement à 6 000 laisse une exposition réelle de 6 %. Attribuez les écarts entre décision, exécution, liquidités et frais.",
            "Archivez l’heure de recommandation et le cours alors disponible sans jamais utiliser une clôture future. Distinguez rendement pondéré par le temps et par les flux."
        )
    ),
    52 to QuestionTranslation(
        title = "Qu’est-ce que l’analyse de rentabilité (CO-PA) SAP ?",
        paragraphs = listOf(
            "Elle analyse les résultats par segments (produit, client, canal, région). Sous S/4HANA, Margin Analysis se relie directement aux comptes et au journal universel, contrairement au CO-PA analytique (Costing-based) fondé sur des zones de valeur.",
            "Un client à 1 000 de CA, 100 de remise, 600 de coût des ventes et 80 de fret direct dégage une contribution de 220. Allouer 50 de frais communs abaisse le résultat à 170.",
            "Contrôlez les dérivations et rapprochez la somme des segments du grand livre pour la même période et devise avant d’évaluer un client. Voir le Labo 97."
        )
    ),
    53 to QuestionTranslation(
        title = "Qu’est-ce que l’application guidée ATLAS ?",
        paragraphs = listOf(
            "Une application pédagogique locale conçue pour cette conférence. Sa version guidée rassemble quatre cas en 19 étapes, du financement de l’atelier jusqu’au test du portefeuille, sans authentification institutionnelle. Cette annexe en est indépendante.",
            "Dans le cas 2, un bénéfice de 37 000 moins la hausse des créances (48 000) et des stocks (22 500) explique un flux opérationnel de −33 500. Dans le cas 3, l’ordre reste bloqué car l’ouverture dépasse le cours limite.",
            "Révisez les cas antérieurs en partant du rapprochement, notez tout motif d’attente et ne mélangez pas données pédagogiques et états financiers réels."
        )
    ),
    54 to QuestionTranslation(
        title = "Que signifie l’approche Frappe Framework ?",
        paragraphs = listOf(
            "Un cadriciel piloté par métadonnées. Le DocType décrit la structure, les champs et le comportement d’un document, relié aux droits, workflows et rapports. ERPNext repose sur Frappe — toute application Frappe n’est pas un ERP complet.",
            "Concevez une commande fournisseur avec en-tête (fournisseur, date) et lignes (qté, prix). Calculez côté serveur et passez de Brouillon → Revue → Approuvé en séparant créateur et approbateur.",
            "Appliquez les contrôles et seuils côté serveur à la sauvegarde ; masquer un bouton dans le navigateur n’est jamais une sécurité."
        )
    ),
    55 to QuestionTranslation(
        title = "Extensions utiles sur les trois plateformes ERP",
        paragraphs = listOf(
            "Dans SAP Fiori, organisez les applications par rôle via Spaces et Pages avec tuiles KPI et listes de tâches. Dans Dynamics 365 Finance, paramétrez le rapprochement 3 voies et les tolérances. Dans Odoo, reliez factures, écritures, paiements et banque.",
            "Testez une commande de 100, réception 90 et facture 100 : le réviseur cherche la cause, le comptable le statut d’enregistrement, et la trésorerie le blocage de paiement.",
            "Avant d’installer un module, vérifiez compatibilité, licence, dépendances, droits et plan de migration. Explorez les trois vues dans le Labo 102."
        )
    ),
    56 to QuestionTranslation(
        title = "Conditions de paiement, contrôles, normes et frais",
        paragraphs = listOf(
            "« 2/10 net 30 » signifie 2 % d’escompte si réglé sous 10 jours ; sinon paiement intégral au jour 30. Séparez escompte, frais d’encaissement et écart de change, et vérifiez la contrepartie variable selon la norme IFRS 15.",
            "Une facture de 10 000 payée au jour 8 laisse 9 800 après 2 % d’escompte. Des frais de 1 % prélèvent 98, soit 9 702 reçus en banque. Rapprochez ce montant du relevé bancaire.",
            "Conservez date de référence, calendrier, taux de frais, version des règles et plafond de tolérance. Le Labo 56 teste retards, commissions et rapprochements."
        )
    ),
    57 to QuestionTranslation(
        title = "Où utiliser l’optimisation ?",
        paragraphs = listOf(
            "Formulez un objectif mesurable, des variables de décision et des contraintes. En comptabilité, réduisez le délai de clôture tout en gardant le rapprochement ; en finance, minimisez le coût de financement ; en logiciel, accélérez le calcul sans changer les résultats.",
            "Deux produits dégagent une marge unitaire de 30 et 45 pour 2 et 4 heures respectivement. Avec 8 heures et un plafond de 3 unités pour A, produire 2 A et 1 B rapporte 105 — mieux que 3 unités de A seul.",
            "Contrôlez faisabilité, solutions limites et sensibilité. Le Labo 103 énumère toutes les combinaisons entières admissibles."
        )
    ),
    58 to QuestionTranslation(
        title = "Actifs numériques et marchés en bref",
        paragraphs = listOf(
            "Distinguez monnaies numériques de banque centrale (MNBC) et dépôts bancaires des actifs virtuels privés (cryptomonnaies, jetons, stablecoins). Le risque dépend de l’émetteur, des réserves, de la liquidité, de la conservation et des plateformes.",
            "La capitalisation théorique multiplie un prix marginal par l’offre en circulation, mais toute l’offre peut rarement être vendue à ce prix. Passer de 1,00 à 0,85 implique −15 % de chute et +17,65 % de rebond pour revenir à l’équilibre.",
            "En Algérie, l’article 6 bis de la loi 05-01 (modifiée par la loi 25-10) interdit l’émission, l’achat, la vente, l’utilisation, la détention, l’échange, la promotion et l’exploitation de plateformes d’actifs virtuels. Le Labo 104 est strictement pédagogique et fictif."
        )
    )
)
