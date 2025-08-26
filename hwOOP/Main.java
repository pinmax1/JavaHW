import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private void printStartMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1. Создать нового студента");
        if(student != null) {
            System.out.println("2. Добавить оценку");
            System.out.println("3. Удалить оценку");
            System.out.println("4. Вывести информацию о студенте");
        }
    }

    private void createStudent(Scanner scanner) {
        System.out.println("Введите имя студента:");
        String name = scanner.nextLine();
        student = new Student<>(name);
    }

    private void addGrade(Scanner scanner) {
        if(student == null) {
            System.out.println("Некорректный ввод");
            return;
        }
        System.out.println("Введите оценку:");
        try{
            Integer grade = scanner.nextInt();
            student.addGrade(grade);
        } catch(InputMismatchException e) {
            System.out.println("Некорректный ввод");
        } finally {
            scanner.nextLine();
        }
    }

    private void deleteGrade(Scanner scanner) {
        if(student == null) {
            System.out.println("Некорректный ввод");
            return;
        }
        System.out.println("Введите оценку:");
        try{
            Integer grade = scanner.nextInt();
            student.deleteLastGradeByVal(grade);
        } catch(InputMismatchException e) {
            System.out.println("Некорректный ввод");
        } finally {
            scanner.nextLine();
        }
    }

    private void getStudentInfo() {
        if(student == null) {
            System.out.println("Некорректный ввод");
            return;
        }
        System.out.println(student);
    }


    private Student<Integer> student = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main main = new Main();
        try{
            while(true) {
                main.printStartMenu();
                String line = scanner.nextLine();

                switch(line) {
                    case "1":
                        main.createStudent(scanner);
                        break;
                    case "2":
                        main.addGrade(scanner);
                        break;
                    case "3":
                        main.deleteGrade(scanner);
                        break;
                    case "4":
                        main.getStudentInfo();
                        break;
                    default:
                        System.out.println("Некорректный ввод");
                }
            }
        } catch(Exception e) {

        } finally {
            scanner.close();
        }
    }
}
