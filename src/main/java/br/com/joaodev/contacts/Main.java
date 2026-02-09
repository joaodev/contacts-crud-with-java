package br.com.joaodev.contacts;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PhoneBook phoneBook = new PhoneBook(args.length > 0 ? args[0] : null);

        while (true) {
            System.out.println("[menu] Enter action (add, list, search, count, exit):");
            String action = scanner.nextLine().trim().toLowerCase();

            switch (action) {
                case "add":
                    System.out.println("Enter the type (person, organization):");
                    String type = scanner.nextLine().trim().toLowerCase();
                    if (type.equals("person")) {
                        System.out.println("Enter the name:");
                        String name = scanner.nextLine();
                        System.out.println("Enter the surname:");
                        String surname = scanner.nextLine();
                        System.out.println("Enter the birth date:");
                        String birth = scanner.nextLine();
                        System.out.println("Enter the gender (M, F):");
                        String gender = scanner.nextLine();
                        System.out.println("Enter the number:");
                        String number = scanner.nextLine();
                        Record record = new Person(name, surname, birth, gender, number);
                        phoneBook.add(record);
                        System.out.println("The record added.");
                    } else if (type.equals("organization")) {
                        System.out.println("Enter the organization name:");
                        String orgName = scanner.nextLine();
                        System.out.println("Enter the address:");
                        String address = scanner.nextLine();
                        System.out.println("Enter the number:");
                        String number = scanner.nextLine();
                        Record record = new Organization(orgName, address, number);
                        phoneBook.add(record);
                        System.out.println("The record added.");
                    }
                    break;
                case "list":
                    if (phoneBook.count() > 0) {
                        phoneBook.list();
                        System.out.println();
                        while (true) {
                            System.out.println("[list] Enter action ([number], back):");
                            String sub = scanner.nextLine().trim().toLowerCase();
                            if (sub.equals("back")) break;
                            if (sub.equals("exit")) return;
                            try {
                                int num = Integer.parseInt(sub) - 1;
                                Record r = phoneBook.get(num);
                                if (r != null) {
                                    showInfo(r);
                                    System.out.println();
                                    while (true) {
                                        System.out.println("[record] Enter action (edit, delete, menu):");
                                        String recAct = scanner.nextLine().trim().toLowerCase();
                                        if (recAct.equals("menu")) break;
                                        if (recAct.equals("delete")) {
                                            phoneBook.remove(num);
                                            break;
                                        }
                                        if (recAct.equals("exit")) return;
                                        if (recAct.equals("edit")) {
                                            List<String> fields = r.getEditableFields();
                                            System.out.println("Select a field (" + String.join(", ", fields) + "):");
                                            String field = scanner.nextLine().trim().toLowerCase();
                                            System.out.println("Enter " + field + ":");
                                            String value = scanner.nextLine();
                                            r.setField(field, value);
                                            r.updateLastEdit();
                                            phoneBook.save();
                                            System.out.println("Saved");
                                            showInfo(r);
                                            System.out.println();
                                        }
                                    }
                                }
                            } catch (NumberFormatException e) {}
                        }
                    }
                    break;
                case "search":
                    System.out.println("Enter search query:");
                    String query = scanner.nextLine();
                    List<Record> results = phoneBook.search(query);
                    System.out.println("Found " + results.size() + " results:");
                    for (int i = 0; i < results.size(); i++) {
                        System.out.println((i + 1) + ". " + results.get(i).getDisplayName());
                    }
                    while (true) {
                        System.out.println("[search] Enter action ([number], back, again):");
                        String sub = scanner.nextLine().trim().toLowerCase();
                        if (sub.equals("back")) break;
                        if (sub.equals("exit")) return;
                        if (sub.equals("again")) {
                            System.out.println("Enter search query:");
                            query = scanner.nextLine();
                            results = phoneBook.search(query);
                            System.out.println("Found " + results.size() + " results:");
                            for (int i = 0; i < results.size(); i++) {
                                System.out.println((i + 1) + ". " + results.get(i).getDisplayName());
                            }
                            continue;
                        }
                        try {
                            int num = Integer.parseInt(sub) - 1;
                            if (num >= 0 && num < results.size()) {
                                Record r = results.get(num);
                                showInfo(r);
                                while (true) {
                                    System.out.println("[record] Enter action (edit, delete, menu):");
                                    String recAct = scanner.nextLine().trim().toLowerCase();
                                    if (recAct.equals("menu")) break;
                                    if (recAct.equals("delete")) {
                                        phoneBook.remove(phoneBook.indexOf(r));
                                        break;
                                    }
                                    if (recAct.equals("exit")) return;
                                    if (recAct.equals("edit")) {
                                        List<String> fields = r.getEditableFields();
                                        System.out.println("Select a field (" + String.join(", ", fields) + "):");
                                        String field = scanner.nextLine().trim().toLowerCase();
                                        System.out.println("Enter " + field + ":");
                                        String value = scanner.nextLine();
                                        r.setField(field, value);
                                        r.updateLastEdit();
                                        phoneBook.save();
                                        System.out.println("Saved");
                                        showInfo(r);
                                    }
                                }
                            }
                        } catch (NumberFormatException e) {}
                    }
                    break;
                case "count":
                    System.out.println("The Phone Book has " + phoneBook.count() + " records.");
                    break;
                case "exit":
                    return;
                default:
                    break;
            }
            System.out.println();
        }
    }

    private static void showInfo(Record r) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        if (r.isPerson()) {
            System.out.println("Name: " + r.getField("name"));
            System.out.println("Surname: " + r.getField("surname"));
            System.out.println("Birth date: " + r.getField("birth"));
            System.out.println("Gender: " + r.getField("gender"));
            System.out.println("Number: " + r.getField("number"));
        } else {
            System.out.println("Organization name: " + r.getField("name"));
            System.out.println("Address: " + r.getField("address"));
            System.out.println("Number: " + r.getField("number"));
        }
        System.out.println("Time created: " + r.getCreationTime().format(formatter));
        System.out.println("Time last edit: " + r.getLastEditTime().format(formatter));
    }
}
