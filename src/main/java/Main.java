import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

class WrongStudentName extends Exception { }
class WrongAge extends Exception { }
class WrongDateOfBirth extends Exception { }

class Main {
    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            try {
                int ex = menu();
                switch (ex) {
                    case 1: exercise1(); break;
                    case 2: exercise2(); break;
                    case 3: exercise3(); break;
                    case 4: exercise4(); break;
                    default: return;
                }
            } catch (IOException e) {
                System.out.println("Błąd pliku: " + e.getMessage());
            }
        }
    }

    public static int menu() {
        System.out.println("Wciśnij:");
        System.out.println("1 - aby dodać studenta");
        System.out.println("2 - aby wypisać wszystkich studentów");
        System.out.println("3 - aby wyszukać studenta po numerze albumu");
        System.out.println("4 - aby zaktualizować dane studenta po numerze albumu");
        System.out.println("0 - aby wyjść z programu");
        while (!scan.hasNextInt()) {
            System.out.println("Podaj poprawny numer opcji: ");
            scan.next();
        }
        int choice = scan.nextInt();
        scan.nextLine();
        return choice;
    }

    public static String readNonEmptyField(String prompt, boolean forbidSpaces) throws WrongStudentName {
        System.out.println(prompt);
        String value = scan.nextLine().trim();
        if (value.isEmpty() || (forbidSpaces && value.contains(" "))) {
            throw new WrongStudentName();
        }
        return value;
    }

    public static String readName() {
        while (true) {
            try {
                return readNonEmptyField("Podaj imię: ", true);
            } catch (WrongStudentName e) {
                System.out.println("Błędne imię! Nie może być puste ani zawierać spacji.");
            }
        }
    }

    public static String readLastName() {
        while (true) {
            try {
                return readNonEmptyField("Podaj nazwisko: ", true);
            } catch (WrongStudentName e) {
                System.out.println("Błędne nazwisko! Nie może być puste ani zawierać spacji.");
            }
        }
    }

    public static int readAge() {
        while (true) {
            try {
                System.out.println("Podaj wiek (16-100): ");
                String raw = scan.nextLine().trim();
                int age = Integer.parseInt(raw);
                if (age < 16 || age > 100) {
                    throw new WrongAge();
                }
                return age;
            } catch (NumberFormatException | WrongAge e) {
                System.out.println("Błędny wiek! Podaj liczbę całkowitą z przedziału 16-100.");
            }
        }
    }

    public static String readDateOfBirth() {
        while (true) {
            try {
                System.out.println("Podaj datę urodzenia (YYYY-MM-DD): ");
                String date = scan.nextLine().trim();
                if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                    throw new WrongDateOfBirth();
                }
                LocalDate.parse(date);
                return date;
            } catch (DateTimeParseException | WrongDateOfBirth e) {
                System.out.println("Błędna data urodzenia! Użyj poprawnego formatu YYYY-MM-DD.");
            }
        }
    }

    public static String readUniqueAlbumNumber(Service service) throws IOException {
        while (true) {
            System.out.println("Podaj unikalny numer albumu: ");
            String album = scan.nextLine().trim();
            if (album.isEmpty() || album.contains(" ")) {
                System.out.println("Numer albumu nie może być pusty ani zawierać spacji.");
                continue;
            }
            if (service.albumNumberExists(album)) {
                System.out.println("Student o numerze albumu " + album + " już istnieje. Podaj inny numer.");
                continue;
            }
            return album;
        }
    }

    public static void exercise1() throws IOException {
        Service service = new Service();
        String name = readName();
        String lastName = readLastName();
        int age = readAge();
        String date = readDateOfBirth();
        String albumNumber = readUniqueAlbumNumber(service);

        service.addStudent(new Student(name, lastName, age, date, albumNumber));
        System.out.println("Dodano studenta.");
    }

    public static void exercise2() throws IOException {
        var students = (new Service()).getStudents();
        for (Student current : students) {
            System.out.println(current.ToString());
        }
    }

    public static void exercise3() throws IOException {
        System.out.println("Podaj numer albumu: ");
        String albumNumber = scan.nextLine().trim();
        Student wanted = (new Service()).findStudentByAlbumNumber(albumNumber);
        if (wanted == null) {
            System.out.println("Nie znaleziono...");
        } else {
            System.out.println("Znaleziono: ");
            System.out.println(wanted.ToString());
        }
    }

    public static void exercise4() throws IOException {
        Service service = new Service();
        System.out.println("Podaj numer albumu studenta do aktualizacji: ");
        String albumNumber = scan.nextLine().trim();
        Student existing = service.findStudentByAlbumNumber(albumNumber);
        if (existing == null) {
            System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
            return;
        }

        String name = readName();
        String lastName = readLastName();
        int age = readAge();
        String date = readDateOfBirth();

        service.updateStudent(albumNumber, new Student(name, lastName, age, date, albumNumber));
        System.out.println("Zaktualizowano dane studenta.");
    }
}