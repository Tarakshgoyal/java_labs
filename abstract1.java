abstract class demo{
    abstract void show();
    void display(){
        System.out.println("normal");
    }
}
class test extends demo{
    void show(){
        System.out.println("abstract");
    }
}
class abstract1{
    public static void main(String[] args){
        test obj=new test();
        obj.show();
        obj.display();
    }
}