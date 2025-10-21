import java.util.Random;

public class Utils {

    public static String detectMood(String entry) {
        entry = entry.toLowerCase();
        if (entry.contains("happy") || entry.contains("joy") || entry.contains("excited")) return "Happy 😄";
        if (entry.contains("sad") || entry.contains("upset") || entry.contains("angry")) return "Sad 😢";
        if (entry.contains("tired") || entry.contains("sleepy") || entry.contains("exhausted")) return "Tired 😴";
        return "Neutral 😐";
    }

    public static String getQuoteForMood(String mood) {
        switch(mood) {
            case "Happy 😄": return "Keep shining! 😊";
            case "Sad 😢": return "Every storm runs out of rain. 🌈";
            case "Tired 😴": return "Rest is not idleness. Recharge your energy! 😴";
            default: return "Take a deep breath. You've got this!";
        }
    }

    public static String getFunnyStory() {
        String[] stories = {
            "Once a cat tried to use a computer… it typed gibberish! 😹",
            "A dog wore sunglasses and said, 'I’m the CEO of fetch!' 🕶️🐶",
            "Why did the tomato turn red? Because it saw the salad dressing! 🍅😂"
        };
        Random r = new Random();
        return stories[r.nextInt(stories.length)];
    }
}


