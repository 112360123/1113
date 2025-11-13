
public class P47 {
    public static void main(String[] args)
    {
        Car car1;
        car1 = new Car();
        
        car1.show();

        int number = 1234;
        double gasoline = 20.5;
        String str = "1號車";

        // 使用基本型別變數作為引數
        car1.setCar(number, gasoline);
        
        // 使用類別型別變數 (str) 作為引數
        car1.setName(str);

        car1.show();
    }
}
class Car
{
    private int num;
    private double gas;
    private String name; // 新增的類別型態變數

    public Car()
    {
        num = 0;
        gas = 0.0;
        name = "沒有名稱";
        System.out.println("生產了車子");
    }

    public void setCar(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("將車號設為" + num + "，汽油量設為" + gas);
    }

    // 使用類別型態變數 (String nm) 作為參數
    public void setName(String nm) 
    {
        name = nm;
        System.out.println("將車名設為" + name);
    }

    public void show()
    {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
        System.out.println("車名是" + name);
    }
}