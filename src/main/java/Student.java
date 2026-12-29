public class Student {
    String name;
    private int age;
    static int count = 0;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
        count++;
    }

    int getAge (){
        return age;
    }
    void setAge (int age){
        if(age >0){
            this.age = age;
        }
    }
}
