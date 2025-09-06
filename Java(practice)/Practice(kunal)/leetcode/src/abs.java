public abstract class abs{
    abstract void eat();
}
class dog extends abs{
    @Override
    public void eat() {
        System.out.println("Eatting");
    }


public static void main(String[] args) {
 abs d=new dog();
 d.eat();
 }
}


