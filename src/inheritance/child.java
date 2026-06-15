package inheritance;

class parent{

    public int add(int a , int b){
        return a+b;
    }
}

public class child extends parent
{
    public static void main(String[] args) {
        child c=new child();
        c.add(4,5);

    }
}
