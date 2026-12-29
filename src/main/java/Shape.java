interface Shape {
   double area();
}
class Square implements Shape {
    double side;

    Square(double side){
        this.side = side;
    }

    @Override
    public double area(){
        return side*side;
    }
}
