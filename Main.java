import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Collection;
import java.util.Scanner;

class Main {

    private static final DateTimeFormatter STRICT_DATE_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        Service s = new Service();
        Scanner scanner = new Scanner(System.in);
        int wybor = -1;

        while (wybor != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Dodaj nowego studenta");
            System.out.println("2 - Wypisz wszystkich studentów");
            System.out.println("3 - Wyszukaj studenta po numerze albumu");
            System.out.println("4 - Usuń studenta (po numerze albumu)");
            System.out.println("5 - Zaktualizuj dane studenta (po numerze albumu)");
            System.out.println("0 - Wyjście");
            wybor = readInt(scanner, "Wybierz opcję: ");

            try {
                switch (wybor) {
                    case 1:
                        String album = readUniqueAlbumNumber(scanner, s);
                        String name = readNonEmptyText(scanner, "Podaj imię: ");
                        String surname = readNonEmptyText(scanner, "Podaj nazwisko: ");
                        int age = readValidAge(scanner, "Podaj wiek (16-100): ");
                        String birthDate = readValidDate(scanner, "Podaj datę urodzenia (YYYY-MM-DD): ");

                        s.addStudent(new Student(album, name, surname, age, birthDate));
                        System.out.println("Student dodany.");
                        break;

                    case 2:
                        Collection<Student> students = s.getStudents();
                        if (students.isEmpty()) {
                            System.out.println("Baza danych jest pusta.");
                        } else {
                            System.out.println("\nLista studentów:");
                            for (Student current : students) {
                                System.out.println(current.ToString());
                            }
                        }
                        break;

                    case 3:
                        String searchAlbum = readNonEmptyText(scanner, "Podaj numer albumu do wyszukania: ");
                        Student found = s.findStudentByAlbumNumber(searchAlbum);
                        if (found != null) {
                            System.out.println("Znaleziono: " + found.ToString());
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 4:
                        String delAlbum = readNonEmptyText(scanner, "Podaj numer albumu do usunięcia: ");
                        if (s.deleteStudentByAlbumNumber(delAlbum)) {
                            System.out.println("Student został usunięty.");
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 5:
                        String updAlbum = readNonEmptyText(scanner, "Podaj numer albumu do aktualizacji: ");
                        Student existing = s.findStudentByAlbumNumber(updAlbum);
                        if (existing == null) {
                            System.out.println("Nie znaleziono studenta.");
                        } else {
                            String newName = readNonEmptyText(scanner, "Podaj nowe imię: ");
                            String newSurname = readNonEmptyText(scanner, "Podaj nowe nazwisko: ");
                            int newAge = readValidAge(scanner, "Podaj nowy wiek (16-100): ");
                            String newBirthDate = readValidDate(scanner, "Podaj nową datę urodzenia (YYYY-MM-DD): ");

                            s.updateStudentByAlbumNumber(updAlbum, newName, newSurname, newAge, newBirthDate);
                            System.out.println("Dane zaktualizowane.");
                        }
                        break;

                    case 0:
                        System.out.println("Koniec programu.");
                        break;

                    default:
                        System.out.println("Nieznana opcja.");
                }
            } catch (IOException e) {
                System.out.println("Błąd operacji na pliku: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Błąd walidacji: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Błąd: podaj poprawną liczbę całkowitą.");
            }
        }
    }

    private static String readNonEmptyText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Błąd: to pole nie może być puste.");
            } else if (input.contains(" ")) {
                System.out.println("Błąd: nie używaj spacji w tym polu.");
            } else {
                return input;
            }
        }
    }

    private static int readValidAge(Scanner scanner, String prompt) {
        while (true) {
            int age = readInt(scanner, prompt);
            if (age < 16 || age > 100) {
                System.out.println("Błąd: wiek musi być liczbą całkowitą z przedziału od 16 do 100.");
            } else {
                return age;
            }
        }
    }

    private static String readValidDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                LocalDate.parse(input, STRICT_DATE_FORMAT);
                return input;
            } catch (DateTimeParseException e) {
                System.out.println("Błąd: podaj poprawną datę w formacie YYYY-MM-DD (np. 2002-05-14).");
            }
        }
    }

    private static String readUniqueAlbumNumber(Scanner scanner, Service s) throws IOException {
        while (true) {
            String album = readNonEmptyText(scanner, "Podaj numer albumu: ");
            if (s.findStudentByAlbumNumber(album) != null) {
                System.out.println("Błąd: student o takim numerze albumu już istnieje.");
            } else {
                return album;
            }
        }
    }
}
