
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
    public void ChangeName(String Name) {
        this.Name = this.Name;
    }
}

public static void main(String arg[]){
    StudentUser s1 = new StudentUser("hamid", "B pharma", "py", 17);
    s1.showdetails();
    s1.ChangeBranch("py");
    s1.showdetails();
}