package JavaOOPS;


    class Student {
        String name;
        int age;
        int marks;

        Student(String n, int a, int m) {
            name = n;
            age = a;
            marks = m;
        }

        public static void main(String[] args) {
            Student s = new Student("Ravi", 20, 85);

            System.out.println("Name: " + s.name);
            System.out.println("Age : " + s.age);
            System.out.println("Marks: " + s.marks);
        }
    }

