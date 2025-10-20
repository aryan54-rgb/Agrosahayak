
import java.util.*;

public class AdvisoryEngine {

    public static String getAdvice(String soil, String season, String lastCrop) {
        Map<String, String> advice = new HashMap<>();

        if (soil.equalsIgnoreCase("Loamy") && season.equalsIgnoreCase("Kharif")) {
            advice.put("crop", "Soybean or Groundnut");
            advice.put("fertilizer", "50kg Urea + Organic Compost per acre");
            advice.put("pest", "Neem Oil Spray (3%)");
        } else if (soil.equalsIgnoreCase("Sandy") && season.equalsIgnoreCase("Rabi")) {
            advice.put("crop", "Wheat or Mustard");
            advice.put("fertilizer", "DAP 60kg + Urea 40kg");
            advice.put("pest", "Eco-friendly pesticide for aphids");
        } else {
            advice.put("crop", "Pulses or Vegetables");
            advice.put("fertilizer", "Use organic manure and vermicompost");
            advice.put("pest", "Neem spray weekly");
        }

        // Crop rotation logic (Polymorphism example)
        if (lastCrop.equalsIgnoreCase(advice.get("crop"))) {
            advice.put("note", "Avoid repeating the same crop this season.");
        } else {
            advice.put("note", "Good crop rotation choice!");
        }

        return formatAdvice(advice);
    }

    // Abstraction Example
    private static String formatAdvice(Map<String, String> map) {
        return "🌾 Recommended Crop: " + map.get("crop") +
                "\n💧 Fertilizer Advice: " + map.get("fertilizer") +
                "\n🐛 Pest Control: " + map.get("pest") +
                "\n📘 Note: " + map.get("note") +
                "\n✅ Use organic methods wherever possible.";
    }
}
