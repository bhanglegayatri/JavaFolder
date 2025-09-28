import java.util.Scanner;

public class TestStudentTeacher {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int rollno,id;
		TeacherService ts = new TeacherService();
		StudentService ss = new StudentService();
		
		while(true) {
			System.out.println("""
					1. Add Teacher
					2. Display Teacher
					3. Update Teacher
					4. Delete Teacher
					5. Add Student
					6. Display Student
					7. Update Student
					8. Delete Student
					9. Add Teacher with Student
					10. Search By Teacher ID
					11. Search By Student Roll No.
					Enter a Choice : 
					""");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				ts.add();
				break;
			case 2:
				for (Teacher x : ts.display()) {
					System.out.println(x);
				}
				break;
			case 3:
				break;
			case 4:
				break;	
			case 5:
				ss.add();
				break;
			case 6:
				for (Student x : ss.display()) {
					System.out.println(x);
				}
				break;
			case 9:
//				System.out.println("Enter Teacher ID : ");
//				id = sc.nextInt();
//				if(ts.search()) {
//					System.out.println("Enter a Student roll Number : ");
//					rollno = sc.nextInt();
//					if(ss.search(rollno)) {
//						
//					}
//				}
				break;
			default:
				System.out.println("INVALID CHOICE !!");
				break;
			}
			
		}
	}

}
