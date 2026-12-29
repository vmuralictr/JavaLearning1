void main() {
    System.out.println("Hello, World!");
    Calculator calculator = new Calculator();
    int result = calculator.add(1, 2);
    System.out.println(result);
    double calculated = calculator.add(1, 2);
    System.out.println(calculated);
    boolean isjavaFun = true;
    char grade = 'A';
    String myName = "Murali";
    long population = 10000000000L;
    float temperature = 273.15f;
    byte age = 25;
    short height = 1025;
    int marks[] = {23, 56, 98};
    try {
        System.out.println(marks[5]);
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("Something went wrong");
    } finally {
        System.out.println("Finished");
    }
//    for (int mark : marks) {
//        System.out.println(mark);
//    }
    String arrayValues = Arrays.toString(marks);
    System.out.println(arrayValues);
    Student s = new Student("Ram",20);
    System.out.println(s.name);

    Dog dog = new Dog();
    dog.bark();

    Animal a1 = new Animal();
    Animal a2 = new Dog();

    a1.eat();
    a2.eat();

    s.setAge(25);
    s.setAge(-5);
    System.out.println(s.getAge());

    Shape shape = new Square(4);
    System.out.println(shape.area());

    ArrayList<String> names = new ArrayList<>();
    names.add("Murali");
    names.add("Ram");
    names.add("Dog");
    System.out.println(names);
    System.out.println(names.size());
    System.out.println(names.get(0));

    HashMap<String,Integer> scores = new HashMap<>();
    scores.put("Murali",25);
    scores.put("Ram",-5);
    scores.put("Dog",-5);
    System.out.println(scores);
    System.out.println(scores.get("Murali"));
    System.out.println(scores.get("Ram"));
    System.out.println(scores.get("Dog"));

    System.out.println(myName.length());
    System.out.println(myName.toUpperCase());
    System.out.println(myName.charAt(0));
    System.out.println(myName.charAt(2));
    System.out.println(myName.contains("ral"));

    Student s1 = new Student("Murali",20);
    System.out.println(Student.count);

    final int MAX_MARKS = 100;
    System.out.println(MAX_MARKS);
}