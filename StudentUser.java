
static public class StudentUser {
    String Name;
    String CourseName;
    String Branchname;
    int RollNo;
//  constructor
    public StudentUser(String Name, String CourseName, String Branchname, int RollNo) {
        this.Name = Name;
        this.CourseName = CourseName;
        this.Branchname = Branchname;
        this.RollNo = RollNo;

    } 
    public void showdetails() {
        System.out.println(Name);
        System.out.println(CourseName);
        System.out.println(Branchname);
        System.out.println(RollNo);
    }

    public void ChangeBranch(String Branchname){
        this.Branchname = this.Branchname;
    }
}

public static void main(String arg[]){
    StudentUser s1 = new StudentUser("kingbhai", "B.Tech", "CS", 90);
    s1.showdetails();
    s1.ChangeBranch("IT");
    s1.showdetails();
}