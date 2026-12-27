package com.example.data

import com.example.model.AppLanguage
import com.example.model.LabDefinition
import com.example.model.LabPerspectivePreset

object AtlasLabsFr {
    private fun t(
        title: String,
        fields: String,
        description: String,
        headers: String
    ) = LabTextTranslation(
        title = title,
        fields = fields.split('|'),
        description = description,
        headers = headers.split('|')
    )

    internal val byId: Map<Int, LabTextTranslation> = mapOf(
        42 to t("Déblocage de commande client", "Stock|Entrée confirmée|Réservé|Qté cmd|Prix|Remise %|Exposition|Plafond crédit", "Soustrayez le réservé du stock plus entrées, puis calculez le net après remise. Bloquez si crédit ou stock échoue.", "Disponible|Net commande|Dépassement crédit|Décision"),
        44 to t("Hujja • Deux politiques pédagogiques", "Dette|Capitalisation|Actifs|Seuil A %|Seuil B %|Activité éligible (1/0)|Source dispo (1/0)", "Divisez la dette par la capitalisation (A) et par les actifs (B). Contrôlez preuve et activité avant les ratios.", "A %|B %|Politique A|Politique B"),
        56 to t("Rapprochement, frais & groupe", "Facture|Jour règlement|Délai escompte|Échéance|Escompte %|Frais %|Encaissé banque|Ajust. groupe ±", "Appliquez l’escompte dans le délai puis les frais sur le net encaissé. Comparez au relevé bancaire et ajustez le groupe à part.", "Escompte|Frais|Net attendu|Écart banque|Jours retard|Vue groupe"),
        64 to t("Impôt exigible et différé", "Résultat avant impôt ±|Réintégrations|Déductions|Taux %|VNC|Base fiscale", "Ajustez le résultat. Calculez l’impôt exigible sur base positive et le passif différé sur l’écart temporaire positif.", "Base imposable|Impôt exigible|Écart temp.|Passif différé|Revue"),
        65 to t("Exécution budgétaire publique", "Crédit ouvert|Engagement|Service fait|Ordonnancement|Payé", "Vérifiez la décroissance de l’autorisation au paiement. Distinguez dépense liquidée et décaissement.", "Disponible|Engagé non fait|Liquidé non payé|Ordonné non payé|Exéc. caisse %"),
        66 to t("Ventilation fret et assurance", "Poids A|Poids B|Valeur A|Valeur B|Fret|Assurance", "Répartissez le fret au poids et l’assurance à la valeur. Vérifiez que l’écart de répartition vaut zéro.", "Fret A|Assur. A|Coût A|Coût B|Écart d’alloc."),
        67 to t("Fiche de stock et inventaire", "Stock initial|Coût unit. init.|Entrées|Coût unit. entrée|Sorties|Comptage réel|VRN unitaire", "Calculez le CMUP avant sortie. Comparez le comptage au théorique puis testez la dépréciation sur le réel.", "CMUP|Stock théorique|Écart qté ±|Écart valeur|Dépréciation|Valeur après test"),
        68 to t("Facturation et créance client", "Unités|Prix|Remise %|TVA %|Paiement|Réf. doublon (1/0)", "Calculez le HT après remise puis la TVA. Bloquez l’approbation en cas de doublon même si les calculs sont justes.", "Base HT|TVA|Total TTC|Solde client|Statut"),
        69 to t("Pertes de crédit attendues (ECL)", "Exposition (EAD)|PD %|LGD %|Dépréciation exist.|Rendement annuel %", "Multipliez EAD × PD × LGD sur une période statique. Soustrayez la dépréciation existante pour doter ou reprendre.", "ECL|Ajust. ±|Créance nette|Revenu brut"),
        70 to t("Comparaison d’offres d’import", "Offre A|Fret A|Assur. A|Offre B tout inclus|Frais communs|Unités", "Harmonisez devise et Incoterm. Ajoutez fret et assurance à A seul, puis comparez le coût unitaire.", "Unité A|Unité B|Total A−B|Moins-disant"),
        71 to t("Clôture et règlement en devises", "Facture devise|Cours init.|Cours clôture|Cours règlement", "Multipliez la devise par chaque cours local. Perte positive, gain négatif. Séparez le stock historique.", "Achat init.|Dette clôture|Perte clôture ±|Écart ultérieur ±|Décaissé local|Perte totale ±"),
        72 to t("Flux incrémentaux de projet", "Machine|Installation|BFR initial|Économie annuelle|Amortissement|Impôt %|Valeur résid. nette", "Cumulez l’investissement initial. Déduisez l’impôt sur le bénéfice positif. Ajoutez revente et BFR la dernière année.", "Flux initial|Résult. d’expl.|Flux annuel|Flux final"),
        73 to t("VAN, TRI et délai de récupération", "Invest. initial|Flux an 1|Flux an 2|Actualisation %", "Actualisez les deux flux positifs et déduisez la mise initiale. Résolvez le TRI quadratique.", "VAN|TRI %|Récup. (ans)|Verdict"),
        74 to t("Crédit-bail et offre CIF", "Loyer annuel|Années|Taux %|Prix biens|Fret|Assurance", "Calculez la VA des loyers à terme échu et séparez intérêt / capital an 1. Additionnez prix + fret + assurance pour CIF.", "Dette location|Intérêt an 1|Capital remboursé|Solde après an 1|Offre CIF"),
        75 to t("Prix de cession interne & BSC", "Coût produit|Prix transfert|Vente externe|Coût aval|Finance %|Client %|Process %|Apprent. %", "Calculez les marges des deux divisions ; le transfert s’annule en consolidé. Pondération 40/30/20/10 %.", "Unité prod.|Unité vente|Total groupe|Score BSC %"),
        76 to t("Estimation du manque à gagner", "Cmd perdues|Cmd récupérées|Prix unitaire|Coût évitable|Coût mitigation", "Soustrayez les commandes récupérées puis multipliez par la marge unitaire positive et ajoutez la mitigation prouvée.", "Unités nettes|Marge unit.|Manque à gagner|Estimation init."),
        77 to t("Séparation des exercices (cut-off)", "Valeur contrat|Acompte|Coût stock|Prix vente est.|Coûts de vente|Contrôle transféré (1/0)", "Obligation unique, livraison tout ou rien. Sans transfert, gardez l’acompte au passif et testez la VRN.", "Revenu|Passif contrat|Créance client|Stock final|Charge de l’ex."),
        78 to t("Bilan et centres de responsabilité", "Actifs|Passifs|Maint. partagée|Quote-part agence %|Ventes agence|Coût direct", "Déduisez les capitaux propres (Actif − Passif), allouez la maintenance selon les heures et comparez le résultat.", "Capitaux propres|Part agence|Autres centres|Marge directe|Résult. agence"),
        79 to t("Juste valeur (approche revenu)", "Flux an 1|Flux an 2 (sortie incl.)|Taux marché %", "Actualisez les flux d’un participant de marché et additionnez les deux VA. Ne prime jamais sur un cours actif Niveau 1.", "VA an 1|VA an 2|Estimation"),
        80 to t("Passage du résultat à la trésorerie", "Résultat ±|Amortissement|Var. stock ±|Var. clients ±|Var. fourn. ±|Investiss. ±|Financ. ±|Trésorerie init.", "Ajoutez amortissement et var. fournisseurs ; retranchez var. stock et clients. Sommez investissement et financement.", "Hausse BFR|Flux d’expl.|Var. trésorerie|Solde final"),
        81 to t("Sensibilité du seuil de rentabilité", "Prix|Coût var. unit.|Coût fixe|Capacité|Demande", "Calculez la marge unitaire et arrondissez le seuil à l’entier supérieur. Plafonnez les ventes à min(demande, capacité).", "Marge unit.|Seuil (u)|Ventes (u)|Résultat|Statut"),
        82 to t("Normalisation du benchmarking", "Coût total|Coût hors périmètre|Nb commandes|Réf. / cmd", "Excluez les services absents chez le pair. Divisez le coût ajusté par les commandes et mesurez l’écart.", "Coût/cmd|Écart unit.|Écart %|Écart total"),
        83 to t("Obligation, action & service dette", "Nominal|Coupon %|Années|Rendement %|Achat action|Sortie action|Dividende|Tréso. dette|Principal échu", "Sommez la VA des coupons et du nominal. Calculez le rendement total de l’action et la couverture de la dette.", "Prix oblig.|Rend. action %|Service dette|Couverture x"),
        84 to t("Signal prix et volume", "Support préc.|Résistance préc.|Clôture|Volume|Volume moy.|MM préc.", "Classez la clôture. Ici, une cassure est confirmée seulement si clôture > MM et volume relatif ≥ 1,2.", "Position|Vol. relatif|Clôture−MM|Condition"),
        85 to t("Structuration des tranches de perte", "Portefeuille|1re perte|Mezzanine|Perte supposée|Prob. scénario %|Frais couv.", "Allouez la perte séquentiellement. Estimez le coût de protection mezzanine (perte attendue non actualisée + frais).", "1re perte|Mezzanine|Sénior|Contrôle|Prix éduc."),
        86 to t("Coût cloud et financement participatif", "Utilisateurs|Abo mensuel|Migration init.|Objectif|Contributions|Commission %", "Calculez le coût cloud de l’an 1. En tout-ou-rien, les fonds sont encaissés seulement si l’objectif est atteint.", "Abo annuel|Coût an 1|Objectif %|Net collecté"),
        87 to t("VL de fonds vs prix ETF", "Actifs|Passifs|Parts|Prix ETF|Parts achetées|Frais fixes", "Divisez l’actif net par les parts pour la VL. Comparez le prix ETF et appliquez les frais fixes.", "VL (NAV)|Prime/Décote %|Coût fonds|Coût ETF"),
        88 to t("Dossier prudentiel et charia parallèle", "Capital|Actifs pond.|Seuil int. %|Contrat signé (1/0)|Avis comité (1/0)|Preuve régul. (1/0)", "Testez un ratio simplifié face au seuil interne et vérifiez séparément la documentation et l’approbation.", "Ratio %|Prudentiel|Charia|Action"),
        89 to t("Choc sur position sur marge", "Valeur init.|Dette|Baisse %|Maintien %", "Maintenez la dette fixe et baissez l’actif. Calculez capitaux propres, ROE, ratio réel et appel de marge.", "Levier init.|Fonds propres|ROE %|Ratio maintien %|Appel de marge"),
        90 to t("Résultat d’un CFD", "Ouverture|Clôture|Contrats|Multiplicateur|Frais|Marge|Long (1/0)", "Multipliez l’écart de prix par les unités équivalentes ; inversez le signe pour une position courte.", "Notionnel|Brut|Net|Rend. marge %"),
        91 to t("Fenêtre moyenne mobile 3 jours", "Jour 1|Jour 2|Jour 3|Jour 4", "Démarrez sur la moyenne des jours 1–3. Retirez J1 pour la SMA ; moyenne 50/50 de J4 et base pour l’EMA.", "Départ|SMA|EMA|Prix−SMA"),
        92 to t("RSI lissage de Wilder", "Clôture 1|Clôture 2|Clôture 3|Clôture 4|Clôture 5|Clôture 6|Clôture 7", "5 variations initiales puis 6e mise à jour. Moyenne gains/pertes ÷ 5, puis (4 × préc. + écart) ÷ 5.", "Gain init.|Perte init.|RSI init.|RSI actualisé"),
        93 to t("Filtre de trois sociétés", "Cap. min|Marge min %|Cap A|Marge A %|Cap B|Marge B %|Cap C|Marge C %|C complète (1/0)", "Exigez capitalisation et marge. Signalez les données manquantes de C avant toute sélection.", "A|B|C"),
        94 to t("Règlement d’une vente partielle", "Titres détenus|Vendus|Prix vente|Coût unit.|Commission|Tréso. préc.|Règl. confirmé (1/0)", "Calculez le produit net. Sortez les titres à l’exécution et passez en trésorerie à la confirmation.", "Titres rest.|Plus-value|Créance en cours|Tréso. dispo"),
        95 to t("Capitalisation et activité boursière", "Actions|Clôture|Qté 1|Prix 1|Qté 2|Prix 2|Cap. reste marché|Nb autres soc.", "Multipliez clôture × actions. Sommez les transactions, ajoutez le reste du marché et divisez par le total.", "Cap. bours.|Volume|Capitaux éch.|Cours pond.|Cap. totale|Cap. moy."),
        96 to t("Flux de tréso. dispo (FCF) & ROIC", "Flux d’expl. ±|CapEx|EBIT ±|Impôt %|Cap. début|Cap. fin|CMPC %", "Soustrayez CapEx du flux d’exploitation. Divisez le NOPAT par le capital moyen (impôt sur EBIT positif seul).", "FCF|NOPAT|Cap. moyen|ROIC %|Écart pts"),
        97 to t("Rentabilité d’un segment", "CA|Remises|Coût ventes|Fret direct|Frais alloués|Résultat GL ±", "Isolez la marge directe des coûts alloués et rapprochez du solde du grand livre.", "CA net|Contribution|Résult. après répart.|Écart GL"),
        98 to t("Moyenne simple ou pondérée ?", "Prix A|Poids A|Prix B|Poids B", "Comparez la moyenne simple des prix et la moyenne pondérée par les unités. Observez la convergence.", "Simple|Pondérée|Valeur totale"),
        99 to t("Capitalisation, actualisation & rentes", "Capital|Taux nom. %|Pér./an|Années|Paiement fin pér.", "Divisez le taux nominal par les périodes/an. Séparez la capitalisation du capital et la VA des annuités.", "Valeur future|TEA %|VA rente|VA capital"),
        100 to t("Cours coté, modèle et valeur compt.", "Val. compt.|Cours coté|Estim. modèle|Marché actif (1/0)|Actif ident. (1/0)|Trans. ordonnée (1/0)", "Vérifiez la qualité du cours actif avant d’utiliser un modèle. N’adoptez pas le modèle automatiquement.", "Cours−Compt.|Modèle−Cours|Action"),
        101 to t("Change comptant vs à terme", "Montant devise|Spot jour|Cours terme|Spot échéance", "Comparez le coût figé à terme à l’achat au comptant à l’échéance. Le spot du jour sert de repère.", "Spot jour|Coût figé|Spot futur|Gain / Coût d’opp."),
        102 to t("Trois vues ERP pour une facture", "Qté cmd|Qté reçue|Qté fact.|Prix cmd|Prix fact.|Validé (1/0)", "Contrôle 3 voies strict : tâche de rôle (Fiori), écart (Dynamics) et écriture brouillon (Odoo).", "Tâche Fiori|Rapproch. Dynamics|Statut Odoo|Montant fact.|Écriture"),
        103 to t("Optimisation sous ressource limitée", "Heures dispo|Plafond A|Plafond B|Heures A|Heures B|Marge A|Marge B", "Énumérez les couples entiers respectant heures et plafonds pour maximiser la contribution totale.", "Unités A|Unités B|Meilleure marge|Heures rest.|Solutions"),
        104 to t("Choc sur actif virtuel (fictif)", "Indice réf.|Indice après choc|Quantité fictive|Baisse liquidité %", "Exercice de sensibilisation uniquement — aucun achat/vente. Mesurez baisse, rebond et liquidité.", "Var. %|Rebond requis %|Val. théorique|Liq. rest. %")
    )

    val lab103PerspectivesFr: List<LabPerspectivePreset> = listOf(
        LabPerspectivePreset(
            label = "Comptabilité",
            note = "Répartissez 8 heures entre revues courtes et approfondies. La marge représente les points de risque couverts ; les revues obligatoires priment.",
            values = listOf(8.0, 3.0, 5.0, 2.0, 4.0, 30.0, 45.0)
        ),
        LabPerspectivePreset(
            label = "Ingénierie fin.",
            note = "Budget de 15 M pour deux projets reproductibles. Les heures représentent des millions investis ; la marge équivaut à la VAN.",
            values = listOf(15.0, 2.0, 3.0, 6.0, 5.0, 9.0, 7.0)
        ),
        LabPerspectivePreset(
            label = "Portefeuille",
            note = "Répartissez 12 unités budgétaires sur deux poches. Le plafond limite la concentration. La marge est un score ajusté du risque.",
            values = listOf(12.0, 2.0, 4.0, 4.0, 3.0, 5.0, 3.0)
        ),
        LabPerspectivePreset(
            label = "Logiciels",
            note = "Utilisez 24 minutes de calcul entre lots d’audit et rapports. La marge indique les points de service ; vérifiez le temps restant.",
            values = listOf(24.0, 5.0, 8.0, 5.0, 3.0, 18.0, 10.0)
        )
    )

    private val outputTextFr: Map<String, String> = mapOf(
        // Lab 42
        "نقص مخزون" to "Stock insuffisant",
        "مراجعة الائتمان" to "Revue crédit",
        "تحرير دون قيد بيع" to "Débloquée (sans écriture)",
        // Lab 44
        "معلّق لنقص المصدر" to "En attente (source)",
        "نشاط مستبعد" to "Activité exclue",
        "عبر شرط النسبة" to "Ratio conforme",
        "تجاوز الحد" to "Seuil dépassé",
        // Lab 64
        "افحص شروط أصل مؤجل" to "Vérifier critères IDA",
        "افحص الاستثناءات قبل الإثبات" to "Vérifier exceptions",
        // Lab 68
        "لم يُرحّل" to "Non comptabilisé",
        "مكرر موقوف" to "Doublon bloqué",
        "مدين عميل ودائن إيراد وضريبة" to "Dt Client / Ct Ventes & TVA",
        // Lab 70
        "تعادل" to "Égalité",
        "أ" to "A",
        "ب" to "B",
        // Lab 73
        "يتجاوز سنتين" to "> 2 ans",
        "قيمة مضافة" to "Valeur ajoutée",
        "قيمة سالبة" to "VAN négative",
        // Lab 81
        "هامش غير موجب" to "Marge ≤ 0",
        "يغطي التكاليف" to "Couvre les coûts",
        "عجز" to "Déficit",
        // Lab 83
        "لا استحقاق" to "Aucune échéance",
        // Lab 84
        "فوق المقاومة" to "Au-dessus résist.",
        "دون الدعم" to "Sous le support",
        "داخل النطاق" to "Dans la zone",
        "تحقق وصفي" to "Confirmée",
        "غير مكتمل" to "Incomplète",
        // Lab 88
        "اجتاز الفحص الأولي" to "Contrôle OK",
        "استكمال رقابي" to "Suivi régul.",
        "مستندات حاضرة" to "Docs complets",
        "نقص مستندي" to "Docs manquants",
        "عرض على المختص" to "Soumettre comité",
        "تعليق للمراجعة" to "Suspendu / revue",
        // Lab 89
        "انعدام القيمة" to "Valeur nulle",
        // Lab 92
        "ثبات بلا تغير" to "Plat (indéf.)",
        // Lab 93
        "رسملة دون الحد" to "Cap. faible",
        "هامش دون الحد" to "Marge faible",
        "مرشح" to "Éligible",
        "بيانات ناقصة" to "Données incompl.",
        // Lab 100
        "الأولوية للسعر المطابق" to "Priorité cours actif",
        "حلّل الأدلة قبل القياس" to "Analyser preuves",
        // Lab 102
        "تحقيق فرق" to "Analyser l’écart",
        "مهمة مكتملة" to "Tâche terminée",
        "بانتظار اعتماد" to "Attente valid.",
        "فرق استلام" to "Écart réception",
        "فرق طلب" to "Écart commande",
        "فرق سعر" to "Écart prix",
        "متطابقة" to "Conforme",
        "جاهزة للترحيل" to "Prête à comptab.",
        "مسودة محجوزة" to "Brouillon bloqué",
        "مدين وسيط ودائن مورد" to "Dt Réception (GR/IR) / Ct Fourn.",
        "لا قيد" to "Aucune écriture",
        // Lab 104
        "غير ممكن من الصفر" to "Indéfini depuis 0"
    )

    fun translateOutput(text: String): String = outputTextFr[text] ?: text

    fun localizeLab(lab: LabDefinition): LabDefinition {
        val tr = byId[lab.id] ?: return lab
        return lab.copy(
            title = tr.title,
            fields = tr.fields,
            description = tr.description,
            headers = tr.headers
        )
    }
}
