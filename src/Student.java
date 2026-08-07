public class Student {
    // 필드
    public String name;
    public long studentId;
    public String major;
    public static int count = 0;
    //생성자
    public Student(){
        count = count+1;
    }
    public Student(String name){
        this.name = name;
        count = count+1;
    }
    public Student(String name, long studentId){
        this.name = name;
        this.studentId = studentId;
        count = count+1;

    }
    public Student(String name, long studentId, String major){
        this.name = name;
        this.studentId = studentId;
        this.major = major;
        count = count+1;
    }
    //메서드
    public String introduce (){
        return ("안녕하세요," + this.name + "입니다");

    }

}
