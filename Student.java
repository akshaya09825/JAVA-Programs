class Student {
    int id;
    String name;
    String department;
    double cgpa;

    Student(int id, String name, String department, double cgpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Department   : " + department);
        System.out.println("CGPA         : " + cgpa);
        System.out.println("----------------------------");
    }
}
