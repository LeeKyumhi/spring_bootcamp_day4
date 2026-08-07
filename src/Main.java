//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text

        Student lee = new Student("이겸희",123, "business");
        Student kee = new Student("저성현",123, "business");
        Student pee = new Student("상진영",123, "business");
        System.out.println(lee);
        System.out.println(lee.introduce());
    }
}