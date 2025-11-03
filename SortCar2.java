class SortCar2{
    public static void main(String[] args){
        //インスタンスの生成
        Car2 c1 = new Car2("SUBARU", "forester", 18.8);
        BodyCar2 c2 = new BodyCar2("SUZUKI", "SWIFT", 24.5, "コンパクト");
        
        //自動車c1、c2のメーカー、車種、燃費を表示
        c1.display();
        c2.display();
    }
}