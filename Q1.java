package week2Project;
class Student1{
	String name;
	int marks;
	int roll;
	Student1(String name,int marks,int roll){
		this.name=name;
		this.marks=marks;
		this.roll=roll;
		
	}
	void display() {
		System.out.println("Name:"+name+" " +"Marks:"+ marks+" " +"RollNO.:"+roll);
	}
}
public class Q1 {

	public static void main(String[] args) {
		Student1 ob=new Student1("Raj",89,1);
		ob.display();

	}

}
