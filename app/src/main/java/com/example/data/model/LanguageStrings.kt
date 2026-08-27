package com.example.data.model

object LanguageStrings {

    // --- Header & App Title ---
    fun getAppTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "AR उपकरण एवं यंत्र मॉनिटर"
        AppLanguage.ASSAMESE -> "AR সঁজুলি আৰু যন্ত্ৰ নিৰীক্ষক"
        AppLanguage.BENGALI -> "AR সরঞ্জাম ও যন্ত্রপাতি মনিটর"
        AppLanguage.SPANISH -> "MONITOR AR DE EQUIPOS"
        AppLanguage.GERMAN -> "AR GERÄTE-ÜBERWACHUNG"
        AppLanguage.FRENCH -> "MONITEUR D'APPAREILS AR"
        AppLanguage.JAPANESE -> "AR機器・家電モニター"
        AppLanguage.ENGLISH -> "AR APPLIANCE MONITOR"
    }

    fun getAppSubtitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "एसी • गीजर • वाई-फाई • टीवी • इलेक्ट्रिक केतली"
        AppLanguage.ASSAMESE -> "এচি • গিজাৰ • ৱাই-ফাই • টিভি • ইলেক্ট্ৰিক কেটলি"
        AppLanguage.BENGALI -> "এসি • গিজার • ওয়াই-ফাই • টিভি • ইলেকট্রিক কেটলি"
        AppLanguage.SPANISH -> "AC • Calentador • Wi-Fi • TV • Hervidor"
        AppLanguage.GERMAN -> "Klima • Boiler • Wi-Fi • TV • Wasserkocher"
        AppLanguage.FRENCH -> "Clim • Chauffe-eau • Wi-Fi • TV • Bouilloire"
        AppLanguage.JAPANESE -> "エアコン • 給湯器 • Wi-Fi • テレビ • 電気ケトル"
        AppLanguage.ENGLISH -> "AC • Geyser • Wi-Fi • TV • Electronic Kettle"
    }

    fun getSessionTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "उपकरण एवं इलेक्ट्रॉनिक्स सत्र"
        AppLanguage.ASSAMESE -> "সঁজুলি আৰু ইলেক্ট্ৰনিক্স অধিৱেশন"
        AppLanguage.BENGALI -> "সরঞ্জাম ও ইলেকট্রনিক্স সেশন"
        AppLanguage.SPANISH -> "SESIÓN DE ELECTRODOMÉSTICOS Y ELECTRÓNICA"
        AppLanguage.GERMAN -> "GERÄTE- & ELEKTRONIK-SITZUNG"
        AppLanguage.FRENCH -> "SESSION APPAREILS ET ÉLECTRONIQUE"
        AppLanguage.JAPANESE -> "家電・電子機器セッション"
        AppLanguage.ENGLISH -> "APPLIANCES & ELECTRONICS SESSION"
    }

    fun getAddDevice(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "+ उपकरण जोड़ें"
        AppLanguage.ASSAMESE -> "+ সঁজুলি যোগ কৰক"
        AppLanguage.BENGALI -> "+ ডিভাইস যোগ করুন"
        AppLanguage.SPANISH -> "+ AÑADIR DISPOSITIVO"
        AppLanguage.GERMAN -> "+ GERÄT HINZUFÜGEN"
        AppLanguage.FRENCH -> "+ AJOUTER APPAREIL"
        AppLanguage.JAPANESE -> "+ デバイスを追加"
        AppLanguage.ENGLISH -> "+ ADD DEVICE"
    }

    fun getDiagnoseButton(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "AI से जांच करें"
        AppLanguage.ASSAMESE -> "AI ৰ সৈতে পৰীক্ষা কৰক"
        AppLanguage.BENGALI -> "AI দিয়ে পরীক্ষা করুন"
        AppLanguage.SPANISH -> "DIAGNOSTICAR CON IA"
        AppLanguage.GERMAN -> "MIT KI DIAGNOSTIZIEREN"
        AppLanguage.FRENCH -> "DIAGNOSTIQUER AVEC L'IA"
        AppLanguage.JAPANESE -> "AIで診断する"
        AppLanguage.ENGLISH -> "DIAGNOSE WITH AI"
    }

    fun getUploadPhoto(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "फोटो अपलोड करें"
        AppLanguage.ASSAMESE -> "ফটো আপলোড কৰক"
        AppLanguage.BENGALI -> "ছবি আপলোড করুন"
        AppLanguage.SPANISH -> "Subir Foto"
        AppLanguage.GERMAN -> "Foto Hochladen"
        AppLanguage.FRENCH -> "Téléverser Photo"
        AppLanguage.JAPANESE -> "写真をアップロード"
        AppLanguage.ENGLISH -> "Upload Photo"
    }

    fun getPresetsChip(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "उपकरण प्रीसेट"
        AppLanguage.ASSAMESE -> "সঁজুলি প্ৰিসেট"
        AppLanguage.BENGALI -> "ডিভাইস প্রিসেট"
        AppLanguage.SPANISH -> "Preajustes"
        AppLanguage.GERMAN -> "Vorlagen"
        AppLanguage.FRENCH -> "Préréglages"
        AppLanguage.JAPANESE -> "プリセット"
        AppLanguage.ENGLISH -> "Appliance Presets"
    }

    fun getLiveCameraChip(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "लाइव कैमरा"
        AppLanguage.ASSAMESE -> "লাইভ কেমেৰা"
        AppLanguage.BENGALI -> "লাইভ ক্যামেরা"
        AppLanguage.SPANISH -> "Cámara en Vivo"
        AppLanguage.GERMAN -> "Live-Kamera"
        AppLanguage.FRENCH -> "Caméra en Direct"
        AppLanguage.JAPANESE -> "ライブカメラ"
        AppLanguage.ENGLISH -> "Live Camera"
    }

    fun getFilterAll(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सभी"
        AppLanguage.ASSAMESE -> "সকলো"
        AppLanguage.BENGALI -> "সব"
        AppLanguage.SPANISH -> "Todos"
        AppLanguage.GERMAN -> "Alle"
        AppLanguage.FRENCH -> "Tous"
        AppLanguage.JAPANESE -> "すべて"
        AppLanguage.ENGLISH -> "All"
    }

    fun getFilterAppliances(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "घरेलू उपकरण (AC, गीजर, केतली)"
        AppLanguage.ASSAMESE -> "ঘৰুৱা সঁজুলি (এচি, গিজাৰ, কেটলি)"
        AppLanguage.BENGALI -> "গৃহ সরঞ্জাম (এসি, গিজার, কেটলি)"
        AppLanguage.SPANISH -> "Electrodomésticos (AC, Calentador, Hervidor)"
        AppLanguage.GERMAN -> "Haushaltsgeräte (Klima, Boiler, Kocher)"
        AppLanguage.FRENCH -> "Électroménager (Clim, Chauffe-eau, Bouilloire)"
        AppLanguage.JAPANESE -> "家電製品 (エアコン・給湯器・ケトル)"
        AppLanguage.ENGLISH -> "Appliances (AC, Geyser, Kettle)"
    }

    fun getFilterElectronics(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "इलेक्ट्रॉनिक्स (Wi-Fi, TV)"
        AppLanguage.ASSAMESE -> "ইলেক্ট্ৰনিক্স (ৱাই-ফাই, টিভি)"
        AppLanguage.BENGALI -> "ইলেকট্রনিক্স (Wi-Fi, TV)"
        AppLanguage.SPANISH -> "Electrónica (Wi-Fi, TV)"
        AppLanguage.GERMAN -> "Elektronik (Wi-Fi, TV)"
        AppLanguage.FRENCH -> "Électronique (Wi-Fi, TV)"
        AppLanguage.JAPANESE -> "電子機器 (Wi-Fi・TV)"
        AppLanguage.ENGLISH -> "Electronics (Wi-Fi, TV)"
    }

    fun getFilterOther(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "अन्य"
        AppLanguage.ASSAMESE -> "অন্যান্য"
        AppLanguage.BENGALI -> "অন্যান্য"
        AppLanguage.SPANISH -> "Otros"
        AppLanguage.GERMAN -> "Andere"
        AppLanguage.FRENCH -> "Autres"
        AppLanguage.JAPANESE -> "その他"
        AppLanguage.ENGLISH -> "Other"
    }

    fun getAddInspect(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "जोड़ें और जांचें"
        AppLanguage.ASSAMESE -> "যোগ কৰি পৰীক্ষা কৰক"
        AppLanguage.BENGALI -> "যোগ করে পরীক্ষা করুন"
        AppLanguage.SPANISH -> "AÑADIR E INSPECCIONAR"
        AppLanguage.GERMAN -> "HINZUFÜGEN & PRÜFEN"
        AppLanguage.FRENCH -> "AJOUTER ET INSPECTER"
        AppLanguage.JAPANESE -> "追加して検査"
        AppLanguage.ENGLISH -> "ADD & INSPECT"
    }

    fun getActiveBadge(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सक्रिय"
        AppLanguage.ASSAMESE -> "সক্ৰিয়"
        AppLanguage.BENGALI -> "সক্রিয়"
        AppLanguage.SPANISH -> "ACTIVO"
        AppLanguage.GERMAN -> "AKTIV"
        AppLanguage.FRENCH -> "ACTIF"
        AppLanguage.JAPANESE -> "アクティブ"
        AppLanguage.ENGLISH -> "ACTIVE"
    }

    fun getRequiredTools(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "आवश्यक उपकरण व औजार"
        AppLanguage.ASSAMESE -> "প্ৰয়োজনীয় সঁজুলি আৰু যন্ত্ৰ"
        AppLanguage.BENGALI -> "প্রয়োজনীয় সরঞ্জাম ও যন্ত্রপাতি"
        AppLanguage.SPANISH -> "HERRAMIENTAS REQUERIDAS"
        AppLanguage.GERMAN -> "ERFORDERLICHE WERKZEUGE"
        AppLanguage.FRENCH -> "OUTILS REQUIS"
        AppLanguage.JAPANESE -> "必要な工具・機器"
        AppLanguage.ENGLISH -> "REQUIRED TOOLS"
    }

    fun getStepByStepFix(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "चरण-दर-चरण मरम्मत मार्गदर्शिका"
        AppLanguage.ASSAMESE -> "পৰ্যায়ক্ৰমে মেৰামতি নিৰ্দেশনা"
        AppLanguage.BENGALI -> "ধাপে ধাপে মেরামতের নির্দেশিকা"
        AppLanguage.SPANISH -> "GUÍA DE REPARACIÓN PASO A PASO"
        AppLanguage.GERMAN -> "SCHRITT-FÜR-SCHRITT-REPARATUR"
        AppLanguage.FRENCH -> "GUIDE DE RÉPARATION ÉTAPE PAR ÉTAPE"
        AppLanguage.JAPANESE -> "段階的修理・点検ガイド"
        AppLanguage.ENGLISH -> "STEP-BY-STEP REPAIR GUIDE"
    }

    fun getCriticalWarning(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "गंभीर सुरक्षा चेतावनी"
        AppLanguage.ASSAMESE -> "গুৰুত্বপূৰ্ণ সুৰক্ষা সতৰ্কবাণী"
        AppLanguage.BENGALI -> "গুরুত্বপূর্ণ নিরাপত্তা সতর্কতা"
        AppLanguage.SPANISH -> "ADVERTENCIA CRÍTICA DE SEGURIDAD"
        AppLanguage.GERMAN -> "WICHTIGE SICHERHEITSWARNUNG"
        AppLanguage.FRENCH -> "AVERTISSEMENT DE SÉCURITÉ CRITIQUE"
        AppLanguage.JAPANESE -> "重要な安全上の警告"
        AppLanguage.ENGLISH -> "CRITICAL SAFETY WARNING"
    }

    fun getLanguageSelectorTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "भाषा चुनें"
        AppLanguage.ASSAMESE -> "ভাষা বাছক"
        AppLanguage.BENGALI -> "ভাষা নির্বাচন করুন"
        AppLanguage.SPANISH -> "Seleccionar Idioma"
        AppLanguage.GERMAN -> "Sprache Auswählen"
        AppLanguage.FRENCH -> "Sélectionner la Langue"
        AppLanguage.JAPANESE -> "言語を選択"
        AppLanguage.ENGLISH -> "Select Language"
    }

    fun getAnalyzingMessage(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "उपकरण और सुरक्षा खतरों का विश्लेषण किया जा रहा है..."
        AppLanguage.ASSAMESE -> "সঁজুলি আৰু সুৰক্ষা সংকট বিশ্লেষণ কৰা হৈছে..."
        AppLanguage.BENGALI -> "সরঞ্জাম ও সুরক্ষা ঝুঁকি বিশ্লেষণ করা হচ্ছে..."
        AppLanguage.SPANISH -> "Analizando equipo y estado de riesgos..."
        AppLanguage.GERMAN -> "Gerät und Sicherheitsrisiken werden analysiert..."
        AppLanguage.FRENCH -> "Analyse de l'appareil et des risques en cours..."
        AppLanguage.JAPANESE -> "機器の状態と安全上のリスクを分析中..."
        AppLanguage.ENGLISH -> "Analyzing physical appliance & hazard status..."
    }

    // --- Speech TTS Labels ---
    fun getSpeechSafetyLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सुरक्षा स्थिति"
        AppLanguage.ASSAMESE -> "সুৰক্ষা স্থিতি"
        AppLanguage.BENGALI -> "নিরাপত্তা স্থিতি"
        AppLanguage.SPANISH -> "Estado de seguridad"
        AppLanguage.GERMAN -> "Sicherheitsstatus"
        AppLanguage.FRENCH -> "État de sécurité"
        AppLanguage.JAPANESE -> "安全ステータス"
        AppLanguage.ENGLISH -> "Safety status"
    }

    fun getSpeechComponentLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "पहचाना गया घटक"
        AppLanguage.ASSAMESE -> "চিনাক্ত কৰা অংশ"
        AppLanguage.BENGALI -> "চিহ্নিত অংশ"
        AppLanguage.SPANISH -> "Componente identificado"
        AppLanguage.GERMAN -> "Erkannte Komponente"
        AppLanguage.FRENCH -> "Composant identifié"
        AppLanguage.JAPANESE -> "識別されたコンポーネント"
        AppLanguage.ENGLISH -> "Component identified"
    }

    fun getSpeechIssueLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "पाई गई समस्या"
        AppLanguage.ASSAMESE -> "ধৰা পৰা সমস্যা"
        AppLanguage.BENGALI -> "শনাক্ত সমস্যা"
        AppLanguage.SPANISH -> "Problema detectado"
        AppLanguage.GERMAN -> "Erkanntes Problem"
        AppLanguage.FRENCH -> "Problème détecté"
        AppLanguage.JAPANESE -> "検出された問題"
        AppLanguage.ENGLISH -> "Issue detected"
    }

    fun getSpeechWarningLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "महत्वपूर्ण चेतावनी"
        AppLanguage.ASSAMESE -> "গুৰুত্বপূৰ্ণ সতৰ্কবাণী"
        AppLanguage.BENGALI -> "গুরুত্বপূর্ণ সতর্কতা"
        AppLanguage.SPANISH -> "Advertencia crítica"
        AppLanguage.GERMAN -> "Wichtige Warnung"
        AppLanguage.FRENCH -> "Avertissement critique"
        AppLanguage.JAPANESE -> "警告"
        AppLanguage.ENGLISH -> "Warning"
    }

    fun getSpeechStepsLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "चरण-दर-चरण समाधान"
        AppLanguage.ASSAMESE -> "পৰ্যায়ক্ৰমে সমাধান পদক্ষেপ"
        AppLanguage.BENGALI -> "ধাপে ধাপে সমাধানের পদক্ষেপ"
        AppLanguage.SPANISH -> "Pasos para solucionar"
        AppLanguage.GERMAN -> "Schritt-für-Schritt-Anleitung"
        AppLanguage.FRENCH -> "Étapes de résolution"
        AppLanguage.JAPANESE -> "解決手順"
        AppLanguage.ENGLISH -> "Step-by-step fix"
    }

    // --- History Screen ---
    fun getHistoryTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "निरीक्षण इतिहास लॉग"
        AppLanguage.ASSAMESE -> "পৰিদৰ্শন ইতিহাস লগ"
        AppLanguage.BENGALI -> "পরিদর্শন ইতিহাস লগ"
        AppLanguage.SPANISH -> "HISTORIAL DE INSPECCIONES"
        AppLanguage.GERMAN -> "INSPEKTIONS-VERLAUF"
        AppLanguage.FRENCH -> "HISTORIQUE D'INSPECTION"
        AppLanguage.JAPANESE -> "点検・修理ログ履歴"
        AppLanguage.ENGLISH -> "INSPECTION HISTORY LOGS"
    }

    fun getNoHistoryFound(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "अभी तक कोई सहेजा गया निरीक्षण नहीं है।"
        AppLanguage.ASSAMESE -> "এতিয়ালৈকে কোনো সংৰক্ষিত প্ৰতিবেদন নাই।"
        AppLanguage.BENGALI -> "এখনও পর্যন্ত কোনো সংরক্ষিত পরিদর্শন প্রতিবেদন নেই।"
        AppLanguage.SPANISH -> "No hay informes de inspección guardados aún."
        AppLanguage.GERMAN -> "Noch keine gespeicherten Inspektionsberichte."
        AppLanguage.FRENCH -> "Aucun rapport d'inspection enregistré pour le moment."
        AppLanguage.JAPANESE -> "保存された点検レポートはまだありません。"
        AppLanguage.ENGLISH -> "No saved inspection reports yet."
    }

    fun getToolsPrefix(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "औजार: "
        AppLanguage.ASSAMESE -> "সঁজুলিসমূহ: "
        AppLanguage.BENGALI -> "সরঞ্জাম: "
        AppLanguage.SPANISH -> "Herramientas: "
        AppLanguage.GERMAN -> "Werkzeuge: "
        AppLanguage.FRENCH -> "Outils: "
        AppLanguage.JAPANESE -> "工具: "
        AppLanguage.ENGLISH -> "Tools: "
    }

    // --- System Prompt Editor ---
    fun getSystemPromptTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सिस्टम निर्देश"
        AppLanguage.ASSAMESE -> "চিষ্টেম নিৰ্দেশনা"
        AppLanguage.BENGALI -> "সিস্টেম নির্দেশিকা"
        AppLanguage.SPANISH -> "INSTRUCCIONES DEL SISTEMA"
        AppLanguage.GERMAN -> "SYSTEM-ANWEISUNGEN"
        AppLanguage.FRENCH -> "INSTRUCTIONS SYSTÈME"
        AppLanguage.JAPANESE -> "システムプロンプト設定"
        AppLanguage.ENGLISH -> "SYSTEM INSTRUCTIONS"
    }

    fun getSystemPromptExplainer(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "यह सिस्टम निर्देश Gemini 3.5 Flash को उपकरण निगरानी, सुरक्षा जांच और संरचित JSON आउटपुट के लिए कॉन्फ़िगर करता है।"
        AppLanguage.ASSAMESE -> "এই চিষ্টেম নিৰ্দেশনাই Gemini 3.5 Flash ক সঁজুলি পৰীক্ষণ, সুৰক্ষা নিৰীক্ষণ আৰু গঠনমূলক JSON প্ৰস্তুত কৰিবলৈ সাজু কৰে।"
        AppLanguage.BENGALI -> "এই সিস্টেম নির্দেশিকা Gemini 3.5 Flash-কে যন্ত্রপাতি নিরীক্ষণ, নিরাপত্তা পরীক্ষা এবং সুসংগঠিত JSON আউটপুটের জন্য কনফিগার করে।"
        AppLanguage.SPANISH -> "Esta instrucción del sistema configura Gemini 3.5 Flash para monitorización de tareas, detección de peligros y salida JSON estructurada."
        AppLanguage.GERMAN -> "Diese Systemanweisung konfiguriert Gemini 3.5 Flash für Geräteüberwachung, Gefahrenerkennung und strukturierte JSON-Ausgabe."
        AppLanguage.FRENCH -> "Cette instruction système configure Gemini 3.5 Flash pour la surveillance des équipements, la détection des risques et la sortie JSON structurée."
        AppLanguage.JAPANESE -> "このシステム指示はGemini 3.5 Flashを設定し、機器点検、危険検知、構造化JSON出力を実行します。"
        AppLanguage.ENGLISH -> "This System Instruction configures Gemini 3.5 Flash for physical task monitoring, hazard detection, and structured JSON output."
    }

    fun getSystemPromptHeader(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सिस्टम प्रॉम्प्ट कॉन्फ़िगरेशन"
        AppLanguage.ASSAMESE -> "চিষ্টেম প্ৰম্প্ট কনফিগাৰেচন"
        AppLanguage.BENGALI -> "সিস্টেম প্রম্পট কনফিগারেশন"
        AppLanguage.SPANISH -> "CONFIGURACIÓN DEL PROMPT DEL SISTEMA"
        AppLanguage.GERMAN -> "SYSTEM-PROMPT-KONFIGURATION"
        AppLanguage.FRENCH -> "CONFIGURATION DU PROMPT SYSTÈME"
        AppLanguage.JAPANESE -> "システムプロンプト設定"
        AppLanguage.ENGLISH -> "SYSTEM PROMPT CONFIGURATION"
    }

    fun getSavePromptButton(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सिस्टम निर्देश सहेजें"
        AppLanguage.ASSAMESE -> "চিষ্টেম নিৰ্দেশনা সংৰক্ষণ কৰক"
        AppLanguage.BENGALI -> "সিস্টেম নির্দেশ সংরক্ষণ করুন"
        AppLanguage.SPANISH -> "GUARDAR INSTRUCCIONES"
        AppLanguage.GERMAN -> "ANWEISUNGEN SPEICHERN"
        AppLanguage.FRENCH -> "ENREGISTRER LES INSTRUCTIONS"
        AppLanguage.JAPANESE -> "システム指示を保存"
        AppLanguage.ENGLISH -> "SAVE SYSTEM INSTRUCTIONS"
    }

    fun getResetButton(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "रीसेट करें"
        AppLanguage.ASSAMESE -> "ৰিচেট কৰক"
        AppLanguage.BENGALI -> "রিসেট করুন"
        AppLanguage.SPANISH -> "Restablecer"
        AppLanguage.GERMAN -> "Zurücksetzen"
        AppLanguage.FRENCH -> "Réinitialiser"
        AppLanguage.JAPANESE -> "リセット"
        AppLanguage.ENGLISH -> "Reset"
    }

    // --- Add Appliance Dialog ---
    fun getAddApplianceDialogTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "नया उपकरण / यंत्र जोड़ें"
        AppLanguage.ASSAMESE -> "নতুন সঁজুলি / ডিভাইচ যোগ কৰক"
        AppLanguage.BENGALI -> "নতুন সরঞ্জাম / ডিভাইস যোগ করুন"
        AppLanguage.SPANISH -> "AÑADIR ELECTRODOMÉSTICO / DISPOSITIVO"
        AppLanguage.GERMAN -> "GERÄT / APPARAT HINZUFÜGEN"
        AppLanguage.FRENCH -> "AJOUTER UN APPAREIL"
        AppLanguage.JAPANESE -> "機器・デバイスを追加"
        AppLanguage.ENGLISH -> "ADD APPLIANCE / DEVICE"
    }

    fun getQuickSelectTitle(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "त्वरित चयन या कस्टम उपकरण नाम दर्ज करें:"
        AppLanguage.ASSAMESE -> "দ্ৰুত বাছক বা নিজা সঁজুলিৰ নাম লিখক:"
        AppLanguage.BENGALI -> "দ্রুত নির্বাচন করুন বা কাস্টম নাম লিখুন:"
        AppLanguage.SPANISH -> "Selección rápida o ingrese equipo personalizado:"
        AppLanguage.GERMAN -> "Schnellauswahl oder eigenes Gerät eingeben:"
        AppLanguage.FRENCH -> "Sélection rapide ou entrez un appareil:"
        AppLanguage.JAPANESE -> "クイック選択またはカスタム機器名を入力:"
        AppLanguage.ENGLISH -> "Quick Select or Enter Custom Appliance:"
    }

    fun getApplianceNameLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "उपकरण / यंत्र का नाम"
        AppLanguage.ASSAMESE -> "সঁজুলি / ডিভাইচৰ নাম"
        AppLanguage.BENGALI -> "সরঞ্জাম / ডিভাইসের নাম"
        AppLanguage.SPANISH -> "Nombre del dispositivo"
        AppLanguage.GERMAN -> "Gerätename"
        AppLanguage.FRENCH -> "Nom de l'appareil"
        AppLanguage.JAPANESE -> "機器・デバイス名"
        AppLanguage.ENGLISH -> "Appliance / Device Name"
    }

    fun getModelLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "मॉडल / विवरण"
        AppLanguage.ASSAMESE -> "মডেল / বিৱৰণ"
        AppLanguage.BENGALI -> "মডেল / বিবরণ"
        AppLanguage.SPANISH -> "Modelo / Descripción"
        AppLanguage.GERMAN -> "Modell / Beschreibung"
        AppLanguage.FRENCH -> "Modèle / Description"
        AppLanguage.JAPANESE -> "型番・説明"
        AppLanguage.ENGLISH -> "Model / Description"
    }

    fun getObservedIssueLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "देखी गई खराबी / लक्षण"
        AppLanguage.ASSAMESE -> "পৰিলক্ষিত সমস্যা / লক্ষণ"
        AppLanguage.BENGALI -> "পরিলক্ষিত সমস্যা / লক্ষণ"
        AppLanguage.SPANISH -> "Problema o síntoma observado"
        AppLanguage.GERMAN -> "Beobachtetes Problem / Symptom"
        AppLanguage.FRENCH -> "Problème / Symptôme observé"
        AppLanguage.JAPANESE -> "確認された不具合・症状"
        AppLanguage.ENGLISH -> "Observed Problem / Symptom"
    }

    fun getHazardToggleLabel(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सुरक्षा खतरा मौजूद है"
        AppLanguage.ASSAMESE -> "সুৰক্ষা সংকট বিদ্যমান"
        AppLanguage.BENGALI -> "নিরাপত্তা ঝুঁকি বিদ্যমান"
        AppLanguage.SPANISH -> "Riesgo de seguridad presente"
        AppLanguage.GERMAN -> "Sicherheitsrisiko vorhanden"
        AppLanguage.FRENCH -> "Risque de sécurité présent"
        AppLanguage.JAPANESE -> "安全上の危険あり"
        AppLanguage.ENGLISH -> "Safety Hazard Present"
    }

    fun getCancelButton(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "रद्द करें"
        AppLanguage.ASSAMESE -> "বাতিল কৰক"
        AppLanguage.BENGALI -> "বাতিল করুন"
        AppLanguage.SPANISH -> "Cancelar"
        AppLanguage.GERMAN -> "Abbrechen"
        AppLanguage.FRENCH -> "Annuler"
        AppLanguage.JAPANESE -> "キャンセル"
        AppLanguage.ENGLISH -> "Cancel"
    }

    fun getCompletedStepsText(language: AppLanguage, completed: Int, total: Int): String = when (language) {
        AppLanguage.HINDI -> "$completed/$total पूर्ण"
        AppLanguage.ASSAMESE -> "$completed/$total সম্পন্ন"
        AppLanguage.BENGALI -> "$completed/$total সম্পন্ন"
        AppLanguage.SPANISH -> "$completed/$total COMPLETADO"
        AppLanguage.GERMAN -> "$completed/$total ABGESCHLOSSEN"
        AppLanguage.FRENCH -> "$completed/$total TERMINÉ"
        AppLanguage.JAPANESE -> "$completed/$total 完了"
        AppLanguage.ENGLISH -> "$completed/$total COMPLETED"
    }

    fun getTargetBadgeLabel(language: AppLanguage, name: String): String = when (language) {
        AppLanguage.HINDI -> "लक्ष्य: ${name.uppercase()}"
        AppLanguage.ASSAMESE -> "লক্ষ্য: ${name.uppercase()}"
        AppLanguage.BENGALI -> "টার্গেট: ${name.uppercase()}"
        AppLanguage.SPANISH -> "OBJETIVO: ${name.uppercase()}"
        AppLanguage.GERMAN -> "ZIEL: ${name.uppercase()}"
        AppLanguage.FRENCH -> "CIBLE: ${name.uppercase()}"
        AppLanguage.JAPANESE -> "対象: ${name.uppercase()}"
        AppLanguage.ENGLISH -> "TARGET: ${name.uppercase()}"
    }

    // --- Toast and Feedback Messages ---
    fun getSavedToHistoryMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "निरीक्षण रिपोर्ट इतिहास में सहेज ली गई!"
        AppLanguage.ASSAMESE -> "পৰিদৰ্শন প্ৰতিবেদন ইতিহাসত সংৰক্ষণ কৰা হ'ল!"
        AppLanguage.BENGALI -> "পরিদর্শন প্রতিবেদন ইতিহাসে সংরক্ষিত হয়েছে!"
        AppLanguage.SPANISH -> "¡Informe de inspección guardado en el historial!"
        AppLanguage.GERMAN -> "Inspektionsbericht im Verlauf gespeichert!"
        AppLanguage.FRENCH -> "Rapport d'inspection enregistré dans l'historique!"
        AppLanguage.JAPANESE -> "点検レポートを履歴に保存しました！"
        AppLanguage.ENGLISH -> "Inspection report saved to History!"
    }

    fun getDeletedFromHistoryMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "इतिहास से लॉग हटा दिया गया।"
        AppLanguage.ASSAMESE -> "ইতিহাসৰ পৰা লগ মচি দিয়া হ'ল।"
        AppLanguage.BENGALI -> "ইতিহাস থেকে লগ মুছে ফেলা হয়েছে।"
        AppLanguage.SPANISH -> "Registro eliminado del historial."
        AppLanguage.GERMAN -> "Protokoll aus dem Verlauf gelöscht."
        AppLanguage.FRENCH -> "Entrée supprimée de l'historique."
        AppLanguage.JAPANESE -> "履歴からログを削除しました。"
        AppLanguage.ENGLISH -> "Log deleted from history."
    }

    fun getNoImageMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "विश्लेषण के लिए कोई छवि उपलब्ध नहीं है।"
        AppLanguage.ASSAMESE -> "বিশ্লেষণৰ বাবে কোনো ছবি উপলব্ধ নাই।"
        AppLanguage.BENGALI -> "বিশ্লেষণের জন্য কোনো ছবি উপলব্ধ নেই।"
        AppLanguage.SPANISH -> "No hay imagen disponible para analizar."
        AppLanguage.GERMAN -> "Kein Bild zur Analyse verfügbar."
        AppLanguage.FRENCH -> "Aucune image disponible pour l'analyse."
        AppLanguage.JAPANESE -> "分析用の画像がありません。"
        AppLanguage.ENGLISH -> "No image available to analyze."
    }

    fun getAnalysisCompleteMsg(language: AppLanguage, status: String): String = when (language) {
        AppLanguage.HINDI -> "विश्लेषण पूर्ण: $status"
        AppLanguage.ASSAMESE -> "বিশ্লেষণ সম্পূৰ্ণ: $status"
        AppLanguage.BENGALI -> "বিশ্লেষণ সম্পন্ন: $status"
        AppLanguage.SPANISH -> "Análisis completado: $status"
        AppLanguage.GERMAN -> "Analyse abgeschlossen: $status"
        AppLanguage.FRENCH -> "Analyse terminée: $status"
        AppLanguage.JAPANESE -> "分析完了: $status"
        AppLanguage.ENGLISH -> "Analysis complete: $status"
    }

    fun getSystemPromptUpdatedMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सिस्टम निर्देश सफलतापूर्वक अपडेट किए गए!"
        AppLanguage.ASSAMESE -> "চিষ্টেম নিৰ্দেশনা সফলতাৰে আপডেট কৰা হ'ল!"
        AppLanguage.BENGALI -> "সিস্টেম নির্দেশিকা সফলভাবে আপডেট করা হয়েছে!"
        AppLanguage.SPANISH -> "¡Instrucciones del sistema actualizadas!"
        AppLanguage.GERMAN -> "Systemanweisungen erfolgreich aktualisiert!"
        AppLanguage.FRENCH -> "Instructions système mises à jour avec succès!"
        AppLanguage.JAPANESE -> "システム指示を正常に更新しました！"
        AppLanguage.ENGLISH -> "System Instructions updated successfully!"
    }

    fun getSystemPromptResetMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "सिस्टम निर्देश डिफ़ॉल्ट पर रीसेट किए गए।"
        AppLanguage.ASSAMESE -> "চিষ্টেম নিৰ্দেশনা পূৰ্বৰ অৱস্থালৈ ৰিচেট কৰা হ'ল।"
        AppLanguage.BENGALI -> "সিস্টেম নির্দেশিকা ডিফল্ট অবস্থায় রিসেট করা হয়েছে।"
        AppLanguage.SPANISH -> "Instrucciones del sistema restablecidas por defecto."
        AppLanguage.GERMAN -> "Systemanweisungen auf Standard zurückgesetzt."
        AppLanguage.FRENCH -> "Instructions système réinitialisées par défaut."
        AppLanguage.JAPANESE -> "システム指示をデフォルトに戻しました。"
        AppLanguage.ENGLISH -> "System Instructions reset to default."
    }

    fun getAddedApplianceMsg(language: AppLanguage, title: String): String = when (language) {
        AppLanguage.HINDI -> "निरीक्षण लक्ष्यों में $title जोड़ा गया!"
        AppLanguage.ASSAMESE -> "পৰিদৰ্শন লক্ষ্যত $title যোগ কৰা হ'ল!"
        AppLanguage.BENGALI -> "পরিদর্শন লক্ষ্যে $title যোগ করা হয়েছে!"
        AppLanguage.SPANISH -> "¡$title añadido a los objetivos de inspección!"
        AppLanguage.GERMAN -> "$title zu den Inspektionszielen hinzugefügt!"
        AppLanguage.FRENCH -> "$title ajouté aux cibles d'inspection!"
        AppLanguage.JAPANESE -> "点検対象に $title を追加しました！"
        AppLanguage.ENGLISH -> "Added $title to inspection targets!"
    }

    fun getLanguageSetMsg(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> "भाषा सेट की गई: ${language.nativeName} (${language.displayName})"
        AppLanguage.ASSAMESE -> "ভাষা নিৰ্ধাৰণ কৰা হ'ল: ${language.nativeName} (${language.displayName})"
        AppLanguage.BENGALI -> "ভাষা সেট করা হয়েছে: ${language.nativeName} (${language.displayName})"
        AppLanguage.SPANISH -> "Idioma configurado: ${language.nativeName} (${language.displayName})"
        AppLanguage.GERMAN -> "Sprache eingestellt: ${language.nativeName} (${language.displayName})"
        AppLanguage.FRENCH -> "Langue définie: ${language.nativeName} (${language.displayName})"
        AppLanguage.JAPANESE -> "言語を設定しました: ${language.nativeName} (${language.displayName})"
        AppLanguage.ENGLISH -> "Language set to: ${language.nativeName} (${language.displayName})"
    }

    // --- Preset Sample Localization Helper ---
    fun getLocalizedReportForPreset(presetId: String, language: AppLanguage, fallbackReport: DiagnosticReport): DiagnosticReport {
        return when (language) {
            AppLanguage.HINDI -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "खतरा पहचाना गया - रुकें",
                    identifiedComponent = "स्प्लिट एसी इवेपोरेटर कॉइल और ब्लोअर फैन",
                    issueDetected = "भारी धूल जमा होने के कारण एयरफ्लो अवरुद्ध है, जिससे रेफ्रिजरेंट जम रहा है और पानी टपक रहा है।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("पेचकस (स्क्रूड्राइवर)", "फिन कंघी / सॉफ्ट ब्रश", "हल्का साबुन स्प्रे", "सूखा माइक्रोफाइबर कपड़ा"),
                    stepByStepFix = listOf(
                        "चरण 1: फ्रंट पैनल खोलने से पहले मुख्य एसी सर्किट ब्रेकर (MCB) बंद करें।",
                        "चरण 2: फ्रंट ग्रिल खोलें और एयर फिल्टर को धीरे से बाहर निकालें।",
                        "चरण 3: फिल्टर को गुनगुने पानी और हल्के साबुन से धोएं, फिर पूरी तरह सुखाएं।",
                        "चरण 4: एल्युमिनियम फिन की जांच करें और फिन कंघी से मुड़े हिस्सों को सीधा करें।",
                        "चरण 5: साफ सूखे फिल्टर लगाएं, ग्रिल बंद करें और पावर चालू करें।"
                    ),
                    criticalWarning = "उच्च वोल्टेज और तेज धार का खतरा: कॉइल के फिन बेहद नुकीले होते हैं। कट-प्रतिरोधी दस्ताने पहनें और बिजली काटी हुई रखें।"
                )
                "geyser_water_heater" -> DiagnosticReport(
                    safetyStatus = "खतरा पहचाना गया - रुकें",
                    identifiedComponent = "गीजर 2000W हीटिंग एलिमेंट और थर्मोस्टेट",
                    issueDetected = "कठोर पानी के कैल्शियम स्केल जमा होने से हीटिंग एलिमेंट ट्रिप हो रहा है और अर्थ लीकेज का खतरा है।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("मल्टीमीटर", "एडजस्टेबल स्पैनर (32mm)", "डीस्केलिंग पाउडर / सिट्रिक एसिड", "टेफ्लॉन टेप"),
                    stepByStepFix = listOf(
                        "चरण 1: 230V गीजर प्लग निकालें और पानी का इनलेट वाल्व बंद करें।",
                        "चरण 2: ड्रेन कॉक खोलकर स्टोरेज टैंक का पानी पूरी तरह खाली करें।",
                        "चरण 3: बेस कवर खोलकर मल्टीमीटर से हीटिंग एलिमेंट का प्रतिरोध जांचें (~27 ओम)।",
                        "चरण 4: हीटिंग एलिमेंट निकालकर 45 मिनट के लिए डीस्केलिंग घोल में भिगोएं।",
                        "चरण 5: गैस्केट पर टेफ्लॉन टेप लगाकर फिट करें, पावर चालू करने से पहले टैंक में पानी भरें।"
                    ),
                    criticalWarning = "बिजली का झटका और उबलते पानी का खतरा: गीजर को कभी भी खाली (बिना पानी) चालू न करें। अर्थिंग वायर की जांच करें।"
                )
                "wifi_router" -> DiagnosticReport(
                    safetyStatus = "आगे बढ़ना सुरक्षित है",
                    identifiedComponent = "डुअल-बैंड वाई-फाई 6 राउटर और एंटीना",
                    issueDetected = "ढीले एंटीना कनेक्टर और धूल भरे वेंटिलेशन छिद्रों के कारण वायरलेस सिग्नल बार-बार कट रहा है।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("कंप्रेस्ड एयर डस्टर", "छोटा प्लास / रिंच", "12V 1.5A डीसी एडाप्टर", "ईथरनेट केबल टेस्टर"),
                    stepByStepFix = listOf(
                        "चरण 1: 12V डीसी पावर प्लग निकालकर राउटर बंद करें।",
                        "चरण 2: बाहरी एंटीना ब्रास कनेक्टर (RP-SMA) को दक्षिणावर्त दिशा में कसें।",
                        "चरण 3: कंप्रेस्ड एयर से वेंटिलेशन छिद्रों की जमी धूल साफ करें।",
                        "चरण 4: मल्टीमीटर से 12V एडाप्टर का वोल्टेज लोड के तहत जांचें।",
                        "चरण 5: पावर दोबारा जोड़ें, 90 सेकंड प्रतीक्षा करें और 2.4GHz/5GHz एलईडी देखें।"
                    ),
                    criticalWarning = "तापमान सावधानी: ओवरहीटिंग से बचने के लिए राउटर को खुली जगह पर रखें।"
                )
                "smart_tv" -> DiagnosticReport(
                    safetyStatus = "खतरा पहचाना गया - रुकें",
                    identifiedComponent = "स्मार्ट टीवी पावर सप्लाई यूनिट (PSU) और HDMI बोर्ड",
                    issueDetected = "स्क्रीन का झिलमिलाना या स्टैंडबाय में रहना, पावर बोर्ड पर 450V कैपेसिटर के फूलने के कारण है।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("सोल्डरिंग आयरन व सोल्डर पंप", "कैपेसिटर डिस्चार्ज टूल", "फिलिप्स #2 पेचकस", "एंटी-स्टैटिक स्ट्रैप"),
                    stepByStepFix = listOf(
                        "चरण 1: टीवी को 240V पावर से अलग करें और नरम गद्दे पर उल्टा रखें।",
                        "चरण 2: स्क्रू खोलकर पिछला प्लास्टिक कवर सावधानी से हटाएं।",
                        "चरण 3: बोर्ड को छूने से पहले 450V कैपेसिटर को डिस्चार्ज टूल से पूरी तरह डिस्चार्ज करें।",
                        "चरण 4: खराब कैपेसिटर को डी-सोल्डर करें और सही रेटिंग का नया कैपेसिटर लगाएं।",
                        "चरण 5: पिछला कवर बंद करें, HDMI केबल जोड़ें और डिस्प्ले चालू करके जांचें।"
                    ),
                    criticalWarning = "घातक उच्च वोल्टेज: पावर बोर्ड कैपेसिटर अनप्लग करने के बाद भी 300V-400V करंट रोक कर रखते हैं! बिना डिस्चार्ज किए कभी न छुएं।"
                )
                "electronic_kettle" -> DiagnosticReport(
                    safetyStatus = "खतरा पहचाना गया - रुकें",
                    identifiedComponent = "इलेक्ट्रिक केतली 1500W बेस कपलर और ऑटो-कटऑफ थर्मोस्टेट",
                    issueDetected = "केतली उबलने पर अपने आप बंद नहीं होती या बेस संपर्कों पर कार्बन जमने से गर्म नहीं होती।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("सैंडपेपर (400 ग्रिट)", "कांटेक्ट क्लीनर स्प्रे", "स्टार स्क्रूड्राइवर", "सिट्रिक एसिड"),
                    stepByStepFix = listOf(
                        "चरण 1: बेस कॉर्ड को दीवार के प्लग से पूरी तरह अलग करें।",
                        "चरण 2: बेस कनेक्टर के पीतल के पिनों पर कार्बन या जंग की जांच करें।",
                        "चरण 3: सैंडपेपर और क्लीनर से पिनों को धीरे से रगड़कर साफ करें।",
                        "चरण 4: हैंडल के अंदर भाप स्विच के मैकेनिकल मूवमेंट की जांच करें।",
                        "चरण 5: सिरके और पानी से केतली को डीस्केल करें और ऑटो-कटऑफ टेस्ट करें।"
                    ),
                    criticalWarning = "जलने और आग का खतरा: खराब स्टीम स्विच खाली उबालने का कारण बन सकता है। बिना पानी के कभी न चलाएं।"
                )
                else -> fallbackReport
            }

            AppLanguage.ASSAMESE -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "সংকট চিনাক্ত কৰা হৈছে - ৰওক",
                    identifiedComponent = "স্প্লিট এচি ইভেপৰেটৰ কয়েল আৰু ব্ল'ৱাৰ ফেন",
                    issueDetected = "ধূলি জমা হোৱাৰ বাবে বতাহ চলাচল বাধাগ্রস্ত হৈছে, যাৰ ফলত শীতলীকৰণ গেছ জমিছে আৰু পানী ওলাইছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("স্ক্রু-ড্রাইভাৰ", "ফিন কম্ব / কোমল ব্ৰাছ", "মৃদু চাবোন স্প্রে", "শুকান কাপোৰ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: এচিৰ সন্মুখৰ পেনেল খোলাৰ আগতে মূল চাৰ্কিট ব্ৰেকাৰ (MCB) বন্ধ কৰক।",
                        "পদক্ষেপ ২: সন্মুখৰ গ্ৰীল খুলি এয়াৰ ফিল্টাৰসমূহ সাৱধানে বাহিৰ কৰক।",
                        "পদক্ষেপ ৩: কুহুমীয়া পানী আৰু চাবোনেৰে ফিল্টাৰ ধুই সম্পূৰ্ণ শুকাবলৈ দিয়ক।",
                        "পদক্ষেপ ৪: এলুমিনিয়াম ফিন পৰীক্ষা কৰি ফিন কম্বৰে পোন কৰক।",
                        "পদক্ষেপ ৫: পৰিষ্কাৰ শুকান ফিল্টাৰ লগোৱাৰ পাছতহে বিদ্যুৎ সংযোগ কৰক।"
                    ),
                    criticalWarning = "উচ্চ ভল্টেজ আৰু চোকা ফিনৰ সতৰ্কবাণী: কয়েলৰ ফিন অত্যন্ত চোকা। সুৰক্ষা গ্লভচ পিন্ধক আৰু বিদ্যুৎ বন্ধ ৰাখক।"
                )
                "geyser_water_heater" -> DiagnosticReport(
                    safetyStatus = "সংকট চিনাক্ত কৰা হৈছে - ৰওক",
                    identifiedComponent = "গিজাৰ ২০০০W হিটিং এলেমেণ্ট আৰু থাৰ্মোষ্টেট",
                    issueDetected = "পানীৰ চূণ জমা হোৱাৰ ফলত হিটিং এলেমেণ্ট ট্ৰিপ হৈছে আৰু আৰ্থ লিকেজৰ আশংকা আছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("মাল্টিমিটাৰ", "এডজাষ্টেবল ৰেঞ্চ (৩২মিমি)", "ডি-স্কেলিং এচিড পাউদাৰ", "টেফলন টেপ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: ২৩০V প্লাগ আঁতৰাওক আৰু পানীৰ ইনলেট ভালভ বন্ধ কৰক।",
                        "পদক্ষেপ ২: তলৰ ড্ৰেইন কক খুলি টেংকৰ পানী সম্পূৰ্ণ খালী কৰক।",
                        "পদক্ষেপ ৩: কভাৰ খুলি মাল্টিমিটাৰেৰে হিটিং এলেমেণ্টৰ ৰেজিষ্টেন্স জোখক (~২৭ ওম)।",
                        "পদক্ষেপ ৪: এলেমেণ্ট উলিয়াই ৪৫ মিনিট ডি-স্কেলিং দ্ৰৱত ডুবাই ৰাখক।",
                        "পদক্ষেপ ৫: গেস্কেটত টেফলন টেপ লগাই পুনৰ বহুৱাওক আৰু বিদ্যুৎ অন কৰাৰ আগতে পানী ভৰাওক।"
                    ),
                    criticalWarning = "বিদ্যুৎস্পৃষ্ট আৰু উতলা পানীৰ সতৰ্কবাণী: গিজাৰ কেতিয়াও পানী নোহোৱাকৈ অন নকৰিব। আৰ্থিং সংযোগ পৰীক্ষা কৰক।"
                )
                "wifi_router" -> DiagnosticReport(
                    safetyStatus = "আগবাঢ়িবলৈ সুৰক্ষিত",
                    identifiedComponent = "ডুৱেল-বেণ্ড ৱাই-ফাই ৬ ৰাউটাৰ আৰু এন্টেনা",
                    issueDetected = "ঢিলা এন্টেনা সংযোজক আৰু ধূলিময় ভেণ্টিলেচনৰ বাবে ৱাই-ফাই চিগনেল ব্যাহত হৈছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("সংকুচিত বায়ু স্প্রে", "সৰু প্লায়াৰ্ছ", "১২V ডিচি এডাপ্টাৰ", "ইথাৰনেট কেবল টেষ্টাৰ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: ১২V ডিচি পাৱাৰ পিন আঁতৰাই ৰাউটাৰ বন্ধ কৰক।",
                        "পদক্ষেপ ২: বাহ্যিক এন্টেনাৰ সংযোগ ভালদৰে ঘড়ীৰ কাঁটাৰ দিশত টান কৰক।",
                        "পদক্ষেপ ৩: বায়ু স্প্রেৰে ওপৰ আৰু তলৰ ধূলিবোৰ পৰিষ্কাৰ কৰক।",
                        "পদক্ষেপ ৪: মাল্টিমিটাৰেৰে ১২V এডাপ্টাৰৰ ভল্টেজ পৰীক্ষা কৰক।",
                        "পদক্ষেপ ৫: পাৱাৰ সংযোগ কৰক আৰু ৯০ ছেকেণ্ড পাছত ২.৪GHz/৫GHz লাইট চাওক।"
                    ),
                    criticalWarning = "উত্তাপৰ সাৱধানতা: গৰমৰ পৰা ৰক্ষা কৰিবলৈ ৰাউটাৰ মুক্ত ঠাইত ৰাখক।"
                )
                "smart_tv" -> DiagnosticReport(
                    safetyStatus = "সংকট চিনাক্ত কৰা হৈছে - ৰওক",
                    identifiedComponent = "স্মাৰ্ট টিভি পাৱাৰ চাপ্লাই ইউনিট (PSU) আৰু HDMI বোৰ্ড",
                    issueDetected = "স্ক্ৰীণ জ্বলা-নুমোৱা কৰা সমস্যাটো পাৱাৰ বোৰ্ডৰ ৪৫০V কেপাচিটৰ ফুলি যোৱাৰ বাবে হৈছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("চল্ডাৰিং আইৰণ আৰু পাম্প", "কেপাচিটৰ ডিচাৰ্জ টুল", "ফিলিপ্স স্ক্রু-ড্রাইভাৰ", "এণ্টি-ষ্টেটিক ষ্ট্ৰেপ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: টিভিৰ ২৪০V প্লাগ আঁতৰাওক আৰু এখন কোমল কাপোৰত ওলোটাকৈ থওক।",
                        "পদক্ষেপ ২: স্ক্রু খুলি পিছফালৰ প্লাষ্টিক কভাৰখন সাৱধানে আঁতৰাওক।",
                        "পদক্ষেপ ৩: বোৰ্ড স্পৰ্শ কৰাৰ আগতে ৪৫০V কেপাচিটৰ সম্পূৰ্ণ ডিচাৰ্জ কৰক।",
                        "পদক্ষেপ ৪: নষ্ট কেপাচিটৰটো খুলি নতুন সমতুল্য কেপাচিটৰ চল্ডাৰিং কৰক।",
                        "পদক্ষেপ ৫: কভাৰ বন্ধ কৰি HDMI কেবল লগাই ছবি পৰীক্ষা কৰক।"
                    ),
                    criticalWarning = "মাৰাত্মক উচ্চ ভল্টেজ: পাৱাৰ বোৰ্ড কেপাচিটৰে প্লাগ খোলাৰ পাছতো ৩০০V-৪০০V ধৰি ৰাখে! ডিচাৰ্জ নকৰাকৈ নুছুব।"
                )
                "electronic_kettle" -> DiagnosticReport(
                    safetyStatus = "সংকট চিনাক্ত কৰা হৈছে - ৰওক",
                    identifiedComponent = "ইলেক্ট্ৰিক কেটলি ১৫০০W বেচ কাপলাৰ আৰু থাৰ্মোষ্টেট",
                    issueDetected = "পানী উতলিলেও কেটলি স্বয়ংক্ৰিয়ভাৱে বন্ধ নহয় বা তলৰ পিনত কাৰ্বন জমা হোৱাত গৰম নহয়।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("চেণ্ডপেপাৰ (৪০০ গ্রিট)", "কণ্টেক্ট ক্লিনাৰ স্প্রে", "ষ্টাৰ স্ক্রু-ড্রাইভাৰ", "চাইট্রিক এচিড"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: বেচৰ পাৱাৰ কৰ্ড দেৱালৰ প্লাগৰ পৰা সম্পূৰ্ণ আঁতৰাওক।",
                        "পদক্ষেপ ২: বেচৰ ভিতৰত থকা পিতলৰ সংযোগ পিনত কাৰ্বন বা মামৰে ধৰা পৰীক্ষা কৰক।",
                        "পদক্ষেপ ৩: ক্লিনাৰ আৰু চেণ্ডপেপাৰেৰে পিনসমূহ ঘঁহি পৰিষ্কাৰ কৰক।",
                        "পদক্ষেপ ৪: হেণ্ডেলৰ ভিতৰত থকা বাষ্প চুইচৰ কাম-কাজ পৰীক্ষা কৰক।",
                        "পদক্ষেপ ৫: ভিনেগাৰ-পানীৰে কেটলিৰ ভিতৰভাগ পৰিষ্কাৰ কৰি অটো-কাট পৰীক্ষা কৰক।"
                    ),
                    criticalWarning = "জ্বলি যোৱা আৰু অগ্নিকাণ্ডৰ আশংকা: বাষ্প চুইচ নষ্ট হ'লে পানী নোহোৱাকৈ জ্বলি যাব পাৰে। পানী নোহোৱাকৈ কেতিয়াও নচলাব।"
                )
                else -> fallbackReport
            }

            AppLanguage.BENGALI -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "বিপদ শনাক্ত হয়েছে - থামুন",
                    identifiedComponent = "স্প্লিট এসি ইভাপোরেটর কয়েল ও ব্লোয়ার ফ্যান",
                    issueDetected = "ধুলো জমার কারণে বাতাস চলাচল বাধাপ্রাপ্ত হয়েছে, যার ফলে গ্যাস বরফ হচ্ছে এবং ইনডোর থেকে জল পড়ছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("স্ক্রু-ড্রাইভার", "ফিন চিরুনি / নরম ব্রাশ", "হালকা সাবান স্প্রে", "শুকনো কাপড়"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: এসির সামনের প্যানেল খোলার আগে প্রধান সার্কিট ব্রেকার (MCB) বন্ধ করুন।",
                        "পদক্ষেপ ২: সামনের গ্রিল খুলে এয়ার ফিল্টারগুলো সাবধানে বের করুন।",
                        "পদক্ষেপ ৩: হালকা গরম জল ও সাবান দিয়ে ফিল্টার ধুয়ে শুকিয়ে নিন।",
                        "পদক্ষেপ ৪: অ্যালুমিনিয়াম ফিন পরীক্ষা করে ফিন চিরুনি দিয়ে সোজা করুন।",
                        "পদক্ষেপ ৫: শুকনো ফিল্টার লাগিয়ে গ্রিল বন্ধ করে পাওয়ার চালু করুন।"
                    ),
                    criticalWarning = "উচ্চ ভোল্টেজ ও ধারালো ফিনের সতর্কতা: কয়েলের ফিন খুব ধারালো। গ্লাভস পরুন এবং বিদ্যুৎ সংযোগ বিচ্ছিন্ন রাখুন।"
                )
                "geyser_water_heater" -> DiagnosticReport(
                    safetyStatus = "বিপদ শনাক্ত হয়েছে - থামুন",
                    identifiedComponent = "গিজার ২০০০W হিটিং এলিমেন্ট ও থার্মোস্ট্যাট",
                    issueDetected = "জলে ক্যালসিয়াম স্কেল জমার কারণে হিটিং এলিমেন্ট ট্রিপ করছে এবং বিদ্যুৎ লিকেজের ঝুঁকি রয়েছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("মাল্টিমিটার", "অ্যাডজাস্টেবল রেঞ্চ (৩২মিমি)", "ডিস্কেলিং পাউডার", "টেফলন টেপ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: ২৩০V প্লাগ খুলুন এবং জলের ইনলেট ভালভ বন্ধ করুন।",
                        "পদক্ষেপ ২: ড্রেন কক খুলে ট্যাঙ্কের জল সম্পূর্ণ খালি করুন।",
                        "পদক্ষেপ ৩: কভার খুলে মাল্টিমিটার দিয়ে হিটিং এলিমেন্টের রোধ পরীক্ষা করুন (~২৭ ওহম)।",
                        "পদক্ষেপ ৪: এলিমেন্ট খুলে ৪৫ মিনিট ডিস্কেলিং দ্রবণে ভিজিয়ে রাখুন।",
                        "পদক্ষেপ ৫: টেফলন টেপ দিয়ে গ্যাসকেট ফিট করুন এবং পাওয়ার দেওয়ার আগে জল ভরুন।"
                    ),
                    criticalWarning = "বিদ্যুৎস্পৃষ্ট ও ফুটন্ত জলের বিপদ: জল ছাড়া গিজার কখনও চালাবেন না। আর্থিং সংযোগ নিশ্চিত করুন।"
                )
                "wifi_router" -> DiagnosticReport(
                    safetyStatus = "এগিয়ে যাওয়া নিরাপদ",
                    identifiedComponent = "ডুয়াল-ব্যান্ড ওয়াই-ফাই ৬ রাউটার ও অ্যান্টেনা",
                    issueDetected = "আলগা অ্যান্টেনা কানেক্টর ও ধুলোয় ভেন্টিলেশন বন্ধ থাকার কারণে ওয়াই-ফাই সংকেত ব্যাহত হচ্ছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("সংকুচিত বায়ু স্প্রে", "ছোট প্লায়ার্স", "১২V ডিসি অ্যাডাপ্টার", "ল্যান কেবিল টেস্টার"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: ১২V ডিসি পাওয়ার প্লাগ খুলে রাউটার বন্ধ করুন।",
                        "পদক্ষেপ ২: অ্যান্টেনার সংযোগ ক্লকওয়াইজ শক্ত করে লাগান।",
                        "পদক্ষেপ ৩: এয়ার স্প্রে দিয়ে ভেন্টিলেশনের ধুলো পরিষ্কার করুন।",
                        "পদক্ষেপ ৪: মাল্টিমিটার দিয়ে ১২V অ্যাডাপ্টারের ভোল্টেজ চেক করুন।",
                        "পদক্ষেপ ৫: পাওয়ার অন করে ৯০ সেকেন্ড পর ২.৪GHz/৫GHz লাইট দেখুন।"
                    ),
                    criticalWarning = "অতিরিক্ত গরমের সতর্কতা: অতিরিক্ত গরম হওয়া এড়াতে রাউটার খোলা জায়গায় রাখুন।"
                )
                "smart_tv" -> DiagnosticReport(
                    safetyStatus = "বিপদ শনাক্ত হয়েছে - থামুন",
                    identifiedComponent = "স্মার্ট টিভি পাওয়ার সাপ্লাই ইউনিট (PSU) ও HDMI বোর্ড",
                    issueDetected = "স্ক্রিন ফ্লিকার বা স্ট্যান্ডবাই সমস্যা পাওয়ার বোর্ডের ৪৫০V ক্যাপাসিটর ফুলে যাওয়ার কারণে হয়েছে।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("সোল্ডারিং আয়রন ও পাম্প", "ক্যাপাসিটর ডিসচার্জ টুল", "ফিলিপ্স স্ক্রু-ড্রাইভার", "অ্যান্টি-স্ট্যাটিক স্ট্র্যাপ"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: টিভির ২৪০V পাওয়ার প্লাগ খুলুন এবং নরম কাপড়ে উল্টো করে রাখুন।",
                        "পদক্ষেপ ২: স্ক্রু খুলে পেছনের কভার সাবধানে সরান।",
                        "পদক্ষেপ ৩: বোর্ডে হাত দেওয়ার আগে ৪৫০V ক্যাপাসিটর সম্পূর্ণ ডিসচার্জ করুন।",
                        "পদক্ষেপ ৪: নষ্ট ক্যাপাসিটর বদলে নতুন ক্যাপাসিটর সোল্ডার করুন।",
                        "পদক্ষেপ ৫: কভার লাগিয়ে HDMI কেবিল সংযোগ করে ডিসপ্লে পরীক্ষা করুন।"
                    ),
                    criticalWarning = "মারাত্মক উচ্চ ভোল্টেজ: আনপ্লাগ করার পরও ক্যাপাসিটরে ৩০০V-৪০০V কারেন্ট থাকে! ডিসচার্জ ছাড়া স্পর্শ করবেন না।"
                )
                "electronic_kettle" -> DiagnosticReport(
                    safetyStatus = "বিপদ শনাক্ত হয়েছে - থামুন",
                    identifiedComponent = "ইলেকট্রিক কেটলি ১৫০০W বেস কাপলার ও থার্মোস্ট্যাট",
                    issueDetected = "জল ফুটলে কেটলি স্বয়ংক্রিয় বন্ধ হয় না বা নিচের পিনে কার্বন জমার কারণে গরম হয় না।",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("স্যান্ডপেপার (৪০০ গ্রিট)", "কন্টাক্ট ক্লিনার", "স্ক্রু-ড্রাইভার", "সাইট্রিক অ্যাসিড"),
                    stepByStepFix = listOf(
                        "পদক্ষেপ ১: বেসের পাওয়ার কর্ড দেওয়ালের সকেট থেকে সম্পূর্ণ বিচ্ছিন্ন করুন।",
                        "পদক্ষেপ ২: বেসের পিতলের পিনগুলোতে কার্বন বা মরিচা পরীক্ষা করুন।",
                        "পদক্ষেপ ৩: ক্লিনার ও স্যান্ডপেপার দিয়ে পিনগুলো পরিষ্কার করুন।",
                        "পদক্ষেপ ৪: হ্যান্ডেলের ভেতরের স্টিম সুইচের কার্যকারিতা পরীক্ষা করুন।",
                        "পদক্ষেপ ৫: ভিনেগার ও জল দিয়ে কেটলির স্কেল পরিষ্কার করে অটো-কাট পরীক্ষা করুন।"
                    ),
                    criticalWarning = "পুড়ে যাওয়া ও আগুনের ঝুঁকি: স্টিম সুইচ নষ্ট হলে জল ছাড়া পুড়ে যেতে পারে। জল ছাড়া কখনো চালাবেন না।"
                )
                else -> fallbackReport
            }

            AppLanguage.SPANISH -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "PELIGRO DETECTADO - DETENER",
                    identifiedComponent = "Bobina del evaporador y ventilador del aire acondicionado",
                    issueDetected = "Flujo de aire restringido por filtros obstruidos, provocando congelación de refrigerante y goteo.",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("Destornillador de estrella", "Peine de aletas / Cepillo", "Spray detergente suave", "Paño de microfibra"),
                    stepByStepFix = listOf(
                        "Paso 1: Apague el disyuntor principal de CA antes de abrir el panel frontal.",
                        "Paso 2: Desenganche la rejilla frontal y retire los filtros de malla suavemente.",
                        "Paso 3: Lave los filtros con agua tibia y jabón suave, luego séquelos por completo.",
                        "Paso 4: Inspeccione las aletas de aluminio y enderece con el peine de aletas.",
                        "Paso 5: Vuelva a colocar los filtros secos, cierre el pestillo y restablezca la corriente."
                    ),
                    criticalWarning = "Peligro de alto voltaje y aletas afiladas: Use guantes resistentes a cortes y corte la energía principal."
                )
                "geyser_water_heater" -> DiagnosticReport(
                    safetyStatus = "PELIGRO DETECTADO - DETENER",
                    identifiedComponent = "Resistencia de inmersión 2000W y termostato del calentador",
                    issueDetected = "Incrustaciones severas de cal en la resistencia que causan disparo térmico y riesgo de fuga a tierra.",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("Multímetro (Continuidad)", "Llave ajustable (32mm)", "Ácido desincrustante / Cítrico", "Cinta de teflón"),
                    stepByStepFix = listOf(
                        "Paso 1: Desconecte el enchufe de 230V y cierre la llave de paso de agua.",
                        "Paso 2: Abra la válvula de drenaje para vaciar completamente el tanque.",
                        "Paso 3: Retire la cubierta inferior y mida la resistencia con multímetro (~27 Ohmios).",
                        "Paso 4: Desmonte la resistencia y sumérjala en solución desincrustante por 45 minutos.",
                        "Paso 5: Selle la junta con teflón, llene de agua ANTES de encender la electricidad."
                    ),
                    criticalWarning = "PELIGRO DE ELECTROCUCIÓN Y AGUA HIRVIENDO: Nunca encienda el calentador vacío. Asegure la conexión a tierra."
                )
                "wifi_router" -> DiagnosticReport(
                    safetyStatus = "Seguro para proceder",
                    identifiedComponent = "Enrutador Wi-Fi 6 de doble banda y antena RP-SMA",
                    issueDetected = "Microcortes inalámbricos debido a conector de antena suelto y ranuras de ventilación con polvo.",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("Bote de aire comprimido", "Alicates pequeños", "Adaptador DC 12V 1.5A", "Probador de cable de red"),
                    stepByStepFix = listOf(
                        "Paso 1: Apague el router desenchufando el conector cilíndrico de 12V DC.",
                        "Paso 2: Ajuste firmemente los conectores dorados RP-SMA de la antena en sentido horario.",
                        "Paso 3: Use aire comprimido para expulsar el polvo acumulado en las rejillas.",
                        "Paso 4: Compruebe con multímetro la salida de 12V del adaptador bajo carga.",
                        "Paso 5: Reconecte la corriente, espere 90 segundos y verifique los LED de 2.4/5GHz."
                    ),
                    criticalWarning = "Precaución térmica: Mantenga el enrutador en un área ventilada para evitar sobrecalentamiento."
                )
                else -> fallbackReport
            }

            AppLanguage.GERMAN -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "GEFAHR ERKANNT - STOPP",
                    identifiedComponent = "Klimagerät Verdampferregister & Gebläserad",
                    issueDetected = "Eingeschränkter Luftstrom durch verstopfte Filter führt zu Vereisung und Wasserleckage.",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("Kreuzschlitz-Schraubendreher", "Lamellenkamm / Weiche Bürste", "Milder Reiniger", "Mikrofasertuch"),
                    stepByStepFix = listOf(
                        "Schritt 1: Hauptsicherung der Klimaanlage vor dem Öffnen ausschalten.",
                        "Schritt 2: Frontabdeckung öffnen und Luftfilter vorsichtig entnehmen.",
                        "Schritt 3: Filter mit lauwarmem Wasser und Seife reinigen, vollständig trocknen lassen.",
                        "Schritt 4: Aluminiumlamellen prüfen und mit Lamellenkamm ausrichten.",
                        "Schritt 5: Trockene Filter einsetzen, Abdeckung schließen und Strom einschalten."
                    ),
                    criticalWarning = "Hochspannung & Schnittgefahr: Lamellen sind extrem scharf. Schnittschutzhandschuhe tragen und Strom trennen."
                )
                else -> fallbackReport
            }

            AppLanguage.FRENCH -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "DANGER DÉTECTÉ - ARRÊT",
                    identifiedComponent = "Évaporateur et ventilateur de climatiseur split",
                    issueDetected = "Débit d'air obstrué par les filtres entraînant le givrage et une fuite d'eau.",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("Tournevis cruciforme", "Peigne à ailettes", "Nettoyant doux", "Chiffon microfibre"),
                    stepByStepFix = listOf(
                        "Étape 1: Couper le disjoncteur principal avant d'ouvrir le panneau.",
                        "Étape 2: Déclipser la grille et retirer délicatement les filtres à air.",
                        "Étape 3: Laver les filtres à l'eau tiède savonneuse et laisser sécher complètement.",
                        "Étape 4: Redresser les ailettes en aluminium à l'aide du peigne.",
                        "Étape 5: Réinstaller les filtres propres, refermer et rétablir le courant."
                    ),
                    criticalWarning = "Risque de haute tension et coupure: Porter des gants et s'assurer que le courant est coupé."
                )
                else -> fallbackReport
            }

            AppLanguage.JAPANESE -> when (presetId) {
                "ac_split_unit" -> DiagnosticReport(
                    safetyStatus = "危険を検知 - 作業を停止",
                    identifiedComponent = "エアコン熱交換器（エバポレーター）およびファン",
                    issueDetected = "フィルターの目詰まりによる風量低下が原因で、冷媒配管の凍結および水漏れが発生しています。",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("プラスドライバー", "フィンコーム・ソフトブラシ", "中性洗剤スプレー", "マイクロファイバークロス"),
                    stepByStepFix = listOf(
                        "ステップ 1: 前面パネルを開ける前にエアコンのブレーカーを切ります。",
                        "ステップ 2: 前面グリルを開け、エアフィルターを丁寧に取り外します。",
                        "ステップ 3: ぬるま湯と中性洗剤でフィルターを洗浄し、完全に陰干しします。",
                        "ステップ 4: フィンの曲がりをフィンコームで整えます。",
                        "ステップ 5: 乾燥したフィルターを取り付け、パネルを閉めて電源を入れます。"
                    ),
                    criticalWarning = "高電圧・刃先注意: フィンは非常に鋭利です。耐切創手袋を着用し、必ず主電源を切ってください。"
                )
                "geyser_water_heater" -> DiagnosticReport(
                    safetyStatus = "危険を検知 - 作業を停止",
                    identifiedComponent = "給湯器2000W電熱ヒーターおよびサーモスタット",
                    issueDetected = "カルシウムスケールの固着によりヒーターのサーマル遮断および漏電の危険が発生しています。",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("マルチメーター", "モンキーレンチ (32mm)", "クエン酸・スケール除去剤", "テフロンシールテープ"),
                    stepByStepFix = listOf(
                        "ステップ 1: 230V電源プラグを抜き、給水バルブを閉じます。",
                        "ステップ 2: 排水バルブを開けてタンク内の水を完全に抜きます。",
                        "ステップ 3: 下部カバーを開け、マルチメーターで抵抗値を測定します (~27Ω)。",
                        "ステップ 4: ヒーターを取り外し、クエン酸溶液に45分間浸け置き洗浄します。",
                        "ステップ 5: シールテープを巻いて取り付け、通電前に必ず満水にします。"
                    ),
                    criticalWarning = "感電および熱湯注意: 決して空焚き（水が入っていない状態での通電）をしないでください。アース接続を確認してください。"
                )
                "wifi_router" -> DiagnosticReport(
                    safetyStatus = "安全 - 続行可能",
                    identifiedComponent = "デュアルバンド Wi-Fi 6 ルーターおよび外部アンテナ",
                    issueDetected = "アンテナ端子の緩みおよび通気口のホコリ堆積により無線通信が途切れています。",
                    targetCoordinates = fallbackReport.targetCoordinates,
                    requiredTools = listOf("エアダスター", "小型ペンチ", "12V 1.5A ACアダプター", "LANケーブルテスター"),
                    stepByStepFix = listOf(
                        "ステップ 1: 12V電源プラグを抜いて電源を切ります。",
                        "ステップ 2: 外部アンテナの金メッキ端子（RP-SMA）を時計回りにしっかり締めます。",
                        "ステップ 3: エアダスターで通気口のホコリを吹き飛ばします。",
                        "ステップ 4: テスターでACアダプターの12V出力電圧を確認します。",
                        "ステップ 5: 電源を再接続し、90秒後に2.4GHz/5GHzのLED点灯を確認します。"
                    ),
                    criticalWarning = "放熱の注意: 熱暴走を防ぐため、密閉された場所を避けて風通しの良い場所に設置してください。"
                )
                else -> fallbackReport
            }

            AppLanguage.ENGLISH -> fallbackReport
        }
    }
}
