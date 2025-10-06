package Day14;

class parent
{
    void sum()
    {

    }
}

public class child extends parent {

void print()
{

}
    public static void main(String[] args) {

        parent p=new parent();
        p.sum();

        child c=new child();
        c.print();
        c.sum();

        parent p1= new parent();
        p1=new child();

        parent p2=new child();//upcasting

        parent p3=new parent();

        child c3=(child)p3;//downcasting

    }
}
