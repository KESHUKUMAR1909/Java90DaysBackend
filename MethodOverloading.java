public class MethodOverloading {
    public static void main(String args[]){
        Calc cl = new Calc();
        System.out.println(cl.add(5 ,6 , 7));
        System.out.println(cl.add(5 ,6 , 7));
        System.out.println(cl.add(5f ,6f , 6f));
    }
}
class Calc{
    public int add(int a , int b ){
        return a+b;
    }
    public int add(int a , int b  , int c){
        return a+b+c;
    }
    public double add(double a , double b , double c){
        return a+b+c;
    }
}