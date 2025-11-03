//Car2クラスから継承
class BodyCar2 extends Car2{
    private String body;

    BodyCar2(String auto, String name, double nenpi, String body){
    super(auto, name, nenpi); //親クラスからコンストラクタを呼び出す
    this.body = body; //新しく変数を追加
    }

    void display(){
        super.display();
        System.out.println("タイプ:"+ body);
    }
}