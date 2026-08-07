//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text

        Student lee = new Student("이겸희",123, "business");
        Student kee = new Student("저성현",123, "business");
        Student pee = new Student("상진영",123, "business");
        System.out.println(lee);
        System.out.println(lee.introduce());
        Circle a = new Circle("lee", 5, 5.5);
        System.out.println(a.max(5,6));
        System.out.println(a.getAverage(5,6, 7));
        System.out.println(a.isDivisible(9, 5));
        calculater calculater = new calculater();
        System.out.println(calculater.sum(123,123,123,132,134,2354));
    }
}