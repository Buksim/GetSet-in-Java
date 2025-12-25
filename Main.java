class Student {
    private String Name;
    public String getName() {
        return Name;
    }
public void setName(String Name) {
        this.Name = Name;
    }
}

class Main {
    public static void main(String[] args) {
        Student Student= new Student();
        Student.setName("Ray Williams");
        System.out.println(Student.getName());
    }
}