class Student {
    int id;
    String name;
    double maths;
     double english;

    Student(int id, String name, double  maths , double english) {
        this.id = id;
        this.name = name;
        this.maths =maths;
        this.english=english;
    }

    public String toCSV() {
        return (id + "," + name + "," + maths + ","+ english + ",");
    }
}
