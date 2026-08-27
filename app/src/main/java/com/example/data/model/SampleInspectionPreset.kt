package com.example.data.model

data class SampleInspectionPreset(
    val id: String,
    val title: String,
    val category: String, // "Mechanical", "Automotive", "Electrical"
    val description: String,
    val base64Image: String? = null,
    val drawableResId: Int? = null,
    val mockReport: DiagnosticReport
) {
    companion object {
        val SAMPLES = listOf(
            SampleInspectionPreset(
                id = "ac_split_unit",
                title = "Split AC (Air Conditioner)",
                category = "Appliance",
                description = "Clogged dust filter & ice buildup on evaporator coils",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Split AC Evaporator Coil & Blower Fan",
                    issueDetected = "Restricted airflow due to heavy filter blockage causing refrigerant freezing and indoor water leakage.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 220f, xMin = 180f, yMax = 580f, xMax = 820f),
                    requiredTools = listOf("Crosshead Screwdriver", "Fin Comb / Soft Brush", "Mild Detergent Spray", "Dry Microfiber Cloth"),
                    stepByStepFix = listOf(
                        "Step 1: Switch OFF the main AC circuit breaker before opening front panel.",
                        "Step 2: Unclip front grille and remove mesh air filters gently.",
                        "Step 3: Wash filters with lukewarm water and mild soap, then air dry completely.",
                        "Step 4: Inspect aluminum evaporator fins for bending; straighten using fin comb.",
                        "Step 5: Re-insert clean dry filters, close front latch, and restore breaker power."
                    ),
                    criticalWarning = "High Voltage & Sharp Fins Hazard: Evaporator cooling fins are extremely sharp. Wear protective cut-resistant gloves and ensure main power is cut."
                )
            ),
            SampleInspectionPreset(
                id = "geyser_water_heater",
                title = "Geyser (Water Heater)",
                category = "Appliance",
                description = "Hard water scaling on heating element & tripped reset",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Geyser 2000W Immersion Element & Thermostat",
                    issueDetected = "Heavy calcium carbonate scale encrustation causing heating element thermal trip and earth leakage risk.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 260f, xMin = 280f, yMax = 720f, xMax = 720f),
                    requiredTools = listOf("Multimeter (Continuity Test)", "Adjustable Spanner (32mm)", "Descaling Acid / Citric Powder", "Teflon Tape"),
                    stepByStepFix = listOf(
                        "Step 1: Disconnect 230V geyser wall plug and turn OFF isolation valve for inlet water.",
                        "Step 2: Open bottom drain cock to completely empty water storage tank.",
                        "Step 3: Unscrew base cover plate and test heating element resistance with multimeter (~27 Ohms is normal).",
                        "Step 4: Remove heating element flange, soak in descaling solution for 45 minutes to dissolve scale.",
                        "Step 5: Replace anode rod if eroded, re-fit gasket with Teflon tape, refill water BEFORE turning power ON."
                    ),
                    criticalWarning = "ELECTROCUTION & BOILING WATER HAZARD: Never power the geyser empty (dry burn). Ensure ground earth wire is securely bonded to tank shell."
                )
            ),
            SampleInspectionPreset(
                id = "wifi_router",
                title = "Wi-Fi Router",
                category = "Electronic",
                description = "Overheated 12V power supply & loose external antenna connector",
                mockReport = DiagnosticReport(
                    safetyStatus = "Safe to proceed",
                    identifiedComponent = "Dual-Band Wi-Fi 6 Router & RP-SMA Antenna",
                    issueDetected = "Intermittent wireless dropouts caused by loose RP-SMA antenna coaxial connector and clogged ventilation slots.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 300f, xMin = 220f, yMax = 650f, xMax = 780f),
                    requiredTools = listOf("Compressed Air Duster", "Small Pliers / Wrench", "12V 1.5A DC Adapter", "Ethernet Cable Tester"),
                    stepByStepFix = listOf(
                        "Step 1: Power down router by unplugging 12V DC barrel connector.",
                        "Step 2: Finger-tighten external dipole antenna brass connectors (RP-SMA) firmly clockwise.",
                        "Step 3: Use compressed air can to blow accumulated dust out of top and bottom heat vents.",
                        "Step 4: Check 12V DC power brick voltage with multimeter to confirm stable output under load.",
                        "Step 5: Reconnect power, allow 90 seconds for boot sequence, and verify 2.4GHz/5GHz LED status."
                    ),
                    criticalWarning = "Thermal Precaution: Keep router elevated on flat hard surface away from heat sources and enclosed cabinets to avoid thermal throttling."
                )
            ),
            SampleInspectionPreset(
                id = "smart_tv",
                title = "Smart T.V. (LED / OLED)",
                category = "Electronic",
                description = "Loose HDMI 2.1 port connector & standby power board bulging capacitor",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Smart TV Power Supply Unit (PSU) & HDMI Mainboard",
                    issueDetected = "Screen flickering or no-power standby caused by bulging 450V electrolytic filter capacitor on SMPS board.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 200f, xMin = 200f, yMax = 680f, xMax = 800f),
                    requiredTools = listOf("Soldering Iron & Solder Sucker", "Capacitor Discharge Tool", "Phillips #2 Screwdriver", "Anti-Static Wrist Strap"),
                    stepByStepFix = listOf(
                        "Step 1: Unplug TV from 240V AC mains and place face-down on a soft, padded blanket.",
                        "Step 2: Remove perimeter screws and unclip rear plastic chassis carefully.",
                        "Step 3: Discharge main high-voltage capacitor (450V) safely with 5W 2k-Ohm resistor before touching board.",
                        "Step 4: Desolder damaged bulging capacitor and solder new 105°C low-ESR equivalent matching voltage rating.",
                        "Step 5: Secure rear cover, reconnect HDMI cable firmly, and test picture output."
                    ),
                    criticalWarning = "LETHAL HIGH VOLTAGE: Main power board capacitors hold 300V-400V DC charge even hours after unplugging! Never touch solder joints without discharging."
                )
            ),
            SampleInspectionPreset(
                id = "electronic_kettle",
                title = "Electronic Kettle (Electric Kettle)",
                category = "Appliance",
                description = "Bimetallic steam thermostat failure & base element contact oxidation",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Electric Kettle 1500W Base Coupler & Auto-Cutoff Thermostat",
                    issueDetected = "Kettle does not auto switch off when boiling or fails to heat due to carbonized brass contact pins in 360-degree base swivel.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 250f, xMin = 260f, yMax = 750f, xMax = 740f),
                    requiredTools = listOf("Fine Sandpaper (400 grit)", "Contact Cleaner Spray", "Torx / Star Screwdriver", "Citric Acid Descaler"),
                    stepByStepFix = listOf(
                        "Step 1: Unplug power base cord completely from wall receptacle.",
                        "Step 2: Inspect circular brass leaf contacts inside base connector for corrosion or pitting.",
                        "Step 3: Clean contacts gently with contact cleaner and 400-grit sandpaper to remove carbon deposits.",
                        "Step 4: Check kettle bottom bi-metallic steam switch inside handle for free mechanical snap.",
                        "Step 5: Descale stainless steel chamber with 1:1 vinegar-water boil, rinse thoroughly, and test auto-cutoff."
                    ),
                    criticalWarning = "Scald & Fire Hazard: Faulty steam switch can cause dry boiling and plastic melting. Never operate without water and keep cord base bone-dry."
                )
            ),
            SampleInspectionPreset(
                id = "motorcycle_plug",
                title = "Motorcycle Spark Plug",
                category = "Automotive",
                description = "Carbon fouled spark plug with gap erosion",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Motorcycle Spark Plug & Ignition Lead",
                    issueDetected = "Heavy carbon fouling and eroded electrode gap causing engine misfire and potential fuel vapor ignition.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 320f, xMin = 280f, yMax = 680f, xMax = 720f),
                    requiredTools = listOf("Spark Plug Socket (16mm)", "Feeler Gauge", "Wire Brush", "Safety Goggles"),
                    stepByStepFix = listOf("Step 1: Ensure ignition is completely switched OFF and engine is cool.", "Step 2: Disconnect the spark plug cap carefully by twisting.", "Step 3: Remove spark plug with 16mm socket and inspect electrode.", "Step 4: Clean carbon deposits using wire brush or replace with NGK CPR8EA-9.", "Step 5: Set electrode gap to 0.8mm using feeler gauge and re-torque to 16 Nm."),
                    criticalWarning = "Extreme Heat & High Voltage Hazard: Ensure engine temperature is below 40°C before touching ignition components to prevent severe burns or electrical shock."
                )
            ),
            SampleInspectionPreset(
                id = "circuit_breaker",
                title = "Main Circuit Breaker Panel",
                category = "Electrical",
                description = "Exposed 240V wire near tripped 30A breaker",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "30A Double-Pole Circuit Breaker",
                    issueDetected = "Loose hot conductor wire exposed with insulation scorch marks near bus bar connection.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 200f, xMin = 350f, yMax = 550f, xMax = 650f),
                    requiredTools = listOf("Non-Contact Voltage Tester", "Insulated Screwdriver (1000V rated)", "Wire Stripper", "Flashlight"),
                    stepByStepFix = listOf("Step 1: Turn OFF main electrical supply upstream before opening inner panel cover.", "Step 2: Verify zero electrical potential with Non-Contact Voltage Tester on all terminals.", "Step 3: Trim damaged wire insulation and strip 12mm of clean copper wire.", "Step 4: Insert wire fully into breaker clamp and tighten lug torque screw to 3.5 Nm.", "Step 5: Turn main power ON and test voltage under load."),
                    criticalWarning = "ARC FLASH & ELECTROCUTION HAZARD: High voltage present! Do not touch uninsulated wires without verified lockout/tagout and insulated footwear."
                )
            ),
            SampleInspectionPreset(
                id = "car_battery",
                title = "Automotive Battery & Terminal",
                category = "Automotive",
                description = "Heavy corrosion buildup on positive battery terminal",
                mockReport = DiagnosticReport(
                    safetyStatus = "Safe to proceed",
                    identifiedComponent = "Car Battery Positive Terminal Lead",
                    issueDetected = "White acid corrosion crust restricting electrical conductivity to starter solenoid.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 180f, xMin = 220f, yMax = 520f, xMax = 600f),
                    requiredTools = listOf("Terminal Cleaning Brush", "10mm Wrench", "Baking Soda Solution", "Dielectric Grease"),
                    stepByStepFix = listOf("Step 1: Disconnect NEGATIVE (-) terminal cable first to prevent shorting.", "Step 2: Disconnect POSITIVE (+) terminal cable using 10mm wrench.", "Step 3: Clean corroded posts with terminal brush and baking soda water solution.", "Step 4: Reinstall POSITIVE terminal first, then NEGATIVE terminal.", "Step 5: Apply thin coating of dielectric grease to prevent future oxidation."),
                    criticalWarning = "Corrosive Acid Hazard: Wear chemical-resistant gloves and safety eyewear when cleaning battery posts."
                )
            ),
            SampleInspectionPreset(
                id = "hvac_pump",
                title = "HVAC Compressor Pump",
                category = "Mechanical",
                description = "Refrigerant oil seepage around high-pressure seal",
                mockReport = DiagnosticReport(
                    safetyStatus = "HAZARD DETECTED - STOP",
                    identifiedComponent = "Rotary Compressor Shaft Seal",
                    issueDetected = "Active compressor oil mist leakage detected near pressure relief valve manifold.",
                    targetCoordinates = NormalizedBoundingBox(yMin = 380f, xMin = 300f, yMax = 750f, xMax = 700f),
                    requiredTools = listOf("Refrigerant Leak Detector", "Manifold Gauge Set", "Hex Key Set", "Oil Catch Container"),
                    stepByStepFix = listOf("Step 1: Isolate power disconnect switch adjacent to the outdoor condensing unit.", "Step 2: Connect manifold gauges to verify suction and discharge pressures.", "Step 3: Recover remaining refrigerant using certified recovery station.", "Step 4: Replace compressor shaft O-ring seal and torque bolts in criss-cross pattern.", "Step 5: Pull deep vacuum down to 500 microns and check for pressure rise."),
                    criticalWarning = "High Pressure & Chemical Frostbite Hazard: Pressurized R-410A refrigerant can cause instant frostbite and blindness upon contact."
                )
            )
        )
    }
}
