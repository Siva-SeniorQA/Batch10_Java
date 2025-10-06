package Day14;

public class Encapsule {

private String username;
private String accno;

    public void setAccno(String accno) {
        this.accno = accno;
    }
    void getAccno()
    {
        System.out.println(accno);
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public void getUsername()
    {
        System.out.println(username);
    }


    public static void main(String[] args) {

        Encapsule e=new Encapsule();
        e.setUsername("Siva");
        e.getUsername();
    }
}


