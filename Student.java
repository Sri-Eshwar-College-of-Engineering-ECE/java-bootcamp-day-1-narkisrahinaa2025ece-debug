
public class Student {
	String Name = "Narkis Rahina";
	String RollNo="25EC115";
	public void display() {
		String College = "Sri eshwar college of engineering";
		System.out.println("Name: "+Name+"RollNo:"+RollNo+"college:"+College);
	}
	public static void main(String[] args) {
		Student student = new Student();
		student.display();
	}
}
