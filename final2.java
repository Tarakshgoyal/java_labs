class parent{
    final void display(){
        System.out.println("parent");
    }
}
class child extends parent{
    void display(){
        System.out.println("override");
    }
}
class final2{
    public static void main(String[] args){
        child obj=new child();
        obj.display();
    }
}