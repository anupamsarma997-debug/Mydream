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
