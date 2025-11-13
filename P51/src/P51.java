
public class P51 {
    public static void main(String[] args)
    {
        // 宣告一個包含 3 個元素的 Car 類別型態陣列變數
        Car[] car1 = new Car[3]; 

        // 迴圈建立三個新的 Car 物件，並指定給陣列的每個元素
        for(int i=0; i<car1.length; i++) 
        {
            car1[i] = new Car();
        }
        
        // 分別呼叫陣列元素的 setCar 方法
        car1[0].setCar(1234, 20.5);
        car1[1].setCar(2345, 30.5);
        car1[2].setCar(3456, 40.5);

        // 迴圈呼叫陣列元素的 show 方法
        for(int i=0; i<car1.length; i++) 
        {
            car1[i].show();
        }
    }
}
class Car
{
    int num;
    double gas;

    public Car()
    {
        num = 0;
        gas = 0.0;
        System.out.println("生產了車子");
    }

    public void setCar(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("將車號設為" + num + "，汽油量設為" + gas);
    }

    public void show()
    {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}