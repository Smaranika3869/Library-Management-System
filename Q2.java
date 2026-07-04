package week2Project;
class Vehicle{
	int price;
	String company;
	Vehicle(int price,String company){
		this.price=price;
		this.company=company;
	}
	void display() {
		System.out.println("Price:"+price+" "+"Company:"+company);
	}
}
class Car extends Vehicle{
	int model;
	Car(int price,String company,int model){
		super(price,company);
		this.model=model;
	}
	void display() {
		super.display();
		System.out.println("Model:"+model);
	}
}
class Bike extends Vehicle{
	String color;
	Bike(int price,String company,String color){
		super(price,company);
		this.color=color;
	}
	void display() {
		super.display();
		System.out.println("Color:"+color);
	}
}
public class Q2 {

	public static void main(String[] args) {
		Car ob1=new Car(20000,"Audi",12);
		ob1.display();
		Bike ob2=new Bike(6700,"Mauriti","pink");
		ob2.display();

	}

}
