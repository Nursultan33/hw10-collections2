import java.util.*;

public class PhoneBook {

    private HashMap<String, List<String>> phoneBook = new HashMap<>();

    public HashMap<String, List<String>> getPhoneBook() {
        return phoneBook;
    }

    public PhoneBook() {
    }


    public void add(String fullName, String number) {
        number = number.replace(" ", "");
        number = number.replace("+", "");
        if (number.charAt(0) == '8') {
            number = number.replace("8", "7");
        }
        if (number.charAt(0) != '7' && number.length() != 11 || number.charAt(0) != '8' && number.length() != 11) {
            number = "7" + number;
        }
        phoneBook.computeIfAbsent(fullName, k -> new ArrayList<>()).add(number);
    }


    public void find(String name) {
        for (Map.Entry<String, List<String>> KeyNumEntry: phoneBook.entrySet()) {
            if (name.equals(KeyNumEntry.getKey())) {
                System.out.println(KeyNumEntry.getValue());
            }
        }
    }

    public boolean containsPhoneNumber(String number) {
        number = number.replace(" ", "");
        number = number.replace("+", "");
        if (number.charAt(0) == '8') {
            number = number.replace("8", "7");
        }
        if (number.charAt(0) != '7' && number.length() != 11 || number.charAt(0) != '8' && number.length() != 11) {
            number = "7" + number;
        }
        for (Object value : phoneBook.values()) {
            if (value == null) continue;
            if (value instanceof List) {
                if (((List<?>) value).contains(number)) return true;
            } else {
                if (number.equals(value)) return true;
            }
        }
        return false;
    }


}
