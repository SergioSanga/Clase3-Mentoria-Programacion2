import java.util.Comparator;
import java.util.Objects;

public class Student implements Comparable<Student> {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public static Comparator<Student> byGrade() {
        //Comparador que ordena por el campo grade(Calificacion)
        return Comparator.comparingInt(Student::getGrade);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
    //CompareTo -Define el orden Natural: por nombre alfabeticamente

    @Override
    public int compareTo(Student other){
        return this.name.compareTo(other.name);
    }
    //toString - Formato : nombre,calificacion
    @Override
    public  String toString(){
        return  ("{"+name+ ","+ grade + "}");
    }
    //equals - Dos estudiantes son iguales, ya qu tienen el mimso nombre y calificaciones
    // Necesario para que Unique() funcione
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Student student = (Student) o;
        return grade == student.grade && Objects.equals(name, student.name);
    }

    //Hashcode - Necesario para que LinkedHashSet funcione en unique()
    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
}

