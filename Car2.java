class Car2{
    //メンバ変数
    private String auto; //メーカー名
    private String name;  //車種
    private double nenpi;  //燃費

    //オブジェクトの初期化
    Car2(String auto,String name, double nenpi){
        this.auto = auto;
        this.name = name;
        this.nenpi = nenpi;
    }
    //メーカー名、車種、燃費を表示
    void display(){
        System.out.println("メーカー名:" + auto);
        System.out.println("車種:" + name);
        System.out.println("燃費:" + nenpi + "km/L");
    }
}