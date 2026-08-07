public class Circle {
    //필드
    public String name;
    public int age;
    public double radius;
    //셍상지
    public Circle(String name, int age , double radius){
        this.name = name;
        this.age = age;
        this.radius = radius;
    }

    //매서드

    public int max(int a, int b){
        if (a>b) {
            return a;
        }else{
            return b;
        }
    }
    public double getAverage(int kor, int eng, int math){
        return ((kor + eng+ math)/3) ;
    }
    public boolean isDivisible(int a, int b){
        return ((a % b) == 0);
    }
}
