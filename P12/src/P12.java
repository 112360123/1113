
public class P12 {
public static void main(String[] args)
{
	Car car1;
	car1 = new Car();
	car1.num = 1234;
	car1.gas = 20.5;
	
	car1.show();
	
}

}
class Car
{
	int num;
	double gas;
	
	void show()
	{
		System.out.println("car車號是" + this.num );
		System.out.println("car汽油輛是" + this.gas);
	}
	void showCar()
	{
		System.out.println("開始顯示車子資料");
		this.show();
	}
}