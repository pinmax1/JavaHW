import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Predicate;


public class Student<T> {
    public Student(String studentName) {
        this.studentName = studentName;
    }

    public Student(String studentName, ArrayList<T> grades) {
        this.studentName = studentName;
        this.grades = new ArrayList<T>(grades);
    }

    public Student(String studentName, ArrayList<T> grades, Predicate<T> predicate) throws IncorrectGradeException {
        this.studentName = studentName;
        this.grades = new ArrayList<T>(grades);
        this.predicate = predicate;
        for(T grade : grades) {
            if (!predicate.test(grade)) {
                throw new IncorrectGradeException("Grade " + grade + " is not a valid grade");
            }
        }
    }

    private Student(Student<T> other) {
        studentName = other.studentName;
        grades = new ArrayList<>(other.grades);
        predicate = other.predicate;
    }

    public void setName(String name) {
        saveState();
        studentName = name;
    }

    public String getName() {
        return studentName;
    }

    public void addGrade(T grade) throws IncorrectGradeException {
        if(!predicate.test(grade)) {
            throw new IncorrectGradeException("Grade " + grade + " is not a valid grade");
        }
        saveState();
        grades.add(grade);
    }

    public void deleteGrade(int index) {
        saveState();
        grades.remove(index);
    }

    public void deleteLastGradeByVal(T grade) {
        for(int i = grades.size() - 1; i >= 0; i--) {
            if(grades.get(i).equals(grade)) {
                saveState();
                grades.remove(i);
                break;
            }
        }

    }

    public ArrayList<T> getGrades() {
        return new ArrayList<T>(grades);
    }

    @Override
    public String toString(){

        return studentName + ": " + grades;
    }
    public boolean equals(Student<T> other) {
        return studentName.equals(other.studentName) && grades.equals(other.grades);
    }

    public void undo() {
        if(!history.isEmpty()) {
            copy(history.getLast());
            history.removeLast();
        }
    }

    private void copy(Student<T> other) {
        studentName = other.studentName;
        grades = other.grades;
        predicate = other.predicate;
    }

    private void saveState() {
        history.add(new Student<T>(this));
    }

    private String studentName;
    private ArrayList<T> grades = new ArrayList<T>();
    private Predicate<T> predicate = x-> true;
    private ArrayList<Student<T>> history = new ArrayList<>();



}

