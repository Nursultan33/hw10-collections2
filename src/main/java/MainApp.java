public class MainApp {

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Nursultan", "+7 777 999 0376");
        phoneBook.add("Den", "+7 685 849 0684");
        phoneBook.add("Nursultan", "+ 7 777 888 0377");
        phoneBook.add("Nursultan", "8 777 999 3628");
        phoneBook.add("Oleg", "722 048 6473");
        System.out.println(phoneBook.getPhoneBook());
        phoneBook.find("Nursultan");
        System.out.println(phoneBook.containsPhoneNumber("+ 7 777 999 0377"));

    }

}
