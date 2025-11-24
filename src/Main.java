import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Translator {
    private final Map<String, String> dictionary = new HashMap<>();

    public void addPair(String english, String ukrainian) {
        if (english == null || ukrainian == null) return;
        english = english.trim().toLowerCase();
        ukrainian = ukrainian.trim();
        if (!english.isEmpty() && !ukrainian.isEmpty()) {
            dictionary.put(english, ukrainian);
        }
    }

    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.isEmpty()) return "";

        String[] words = phrase.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            int start = 0;
            int end = word.length() - 1;

            while (start <= end && !Character.isLetter(word.charAt(start))) start++;
            while (end >= start && !Character.isLetter(word.charAt(end))) end--;

            String prefix = word.substring(0, start);
            String core = (start <= end) ? word.substring(start, end + 1) : "";
            String suffix = (start <= end) ? word.substring(end + 1) : word;

            String translatedCore;
            if (!core.isEmpty()) {
                String lower = core.toLowerCase();
                String translated = dictionary.get(lower);
                translatedCore = (translated != null) ? translated : core;
            } else {
                translatedCore = "";
            }

            result.append(prefix).append(translatedCore).append(suffix);

            if (i < words.length - 1) result.append(" ");
        }

        return result.toString();
    }

    public void fillDefaultWords() {
        addPair("apple", "яблуко");
        addPair("car", "автомобіль");
        addPair("house", "будинок");
        addPair("sun", "сонце");
        addPair("moon", "місяць");
        addPair("water", "вода");
        addPair("fire", "вогонь");
        addPair("friend", "друг");
        addPair("school", "школа");
        addPair("book", "книга");
        addPair("music", "музика");
        addPair("happy", "щасливий");
        addPair("fast", "швидкий");
        addPair("slow", "повільний");
        addPair("road", "дорога");
        addPair("family", "сім'я");
        addPair("flower", "квітка");
        addPair("tree", "дерево");
        addPair("city", "місто");
        addPair("weather", "погода");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Translator translator = new Translator();
        translator.fillDefaultWords();

        System.out.println("Перекладач англійська → українська");

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1) Перекласти фразу");
            System.out.println("2) Додати пару слів");
            System.out.println("0) Вихід");
            System.out.print("Ваш вибір: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введіть фразу англійською: ");
                    String phrase = sc.nextLine();
                    System.out.println("Переклад: " + translator.translatePhrase(phrase));
                    break;

                case "2":
                    System.out.print("Англійське слово: ");
                    String eng = sc.nextLine();
                    System.out.print("Український переклад: ");
                    String ukr = sc.nextLine();
                    translator.addPair(eng, ukr);
                    System.out.println("Додано.");
                    break;

                case "0":
                    System.out.println("Вихід.");
                    return;

                default:
                    System.out.println("Невірна опція.");
            }
        }
    }
}
