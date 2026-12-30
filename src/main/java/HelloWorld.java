import helpers.MathHelper;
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

    System.out.println(MathHelper.square(5));

    Integer boxed =50;
    int unboxed = boxed;
    System.out.println(unboxed);

    int number = Integer.parseInt("100");
    System.out.println(number+1);
    System.out.println(Integer.MAX_VALUE);

    Box<String> nameBox = new Box<>("Murali");
    Box<Integer> ageBox = new Box<>(25);

    System.out.println(nameBox.getValue());
    System.out.println(ageBox.getValue());

    Path path = Path.of("notes.txt");
    try {
        Files.writeString(path,"Hello from Java\n I am learning files \n");
        String content = Files.readString(path);

        List<String> lines = Files.readAllLines(path);
        System.out.println(lines.size());
    }catch (IOException e){
        System.out.println("Something went wrong"+e.getMessage());
    }

    Thread t1 = new Thread(new Task("Download"));
    Thread t2 = new Thread(new Task("Music"));

    t1.start();
    t2.start();

    try {
        t1.join();
        t2.join();
    }catch (InterruptedException e){
        System.out.println("Something went wrong"+e.getMessage());
    }
    System.out.println("All Done");

    names.forEach(n -> System.out.println("Hi " + n));

    List<String> bigNames = names.stream()
            .filter(n -> n.length() > 3)
            .map(n -> n.toUpperCase())
            .toList();
    System.out.println(bigNames);

    int total = Arrays.stream(marks).sum();
    System.out.println(total);
}