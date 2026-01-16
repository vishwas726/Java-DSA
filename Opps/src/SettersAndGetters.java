public class SettersAndGetters {
//Get To Return The Value
//set to set the value
    public static void main(String[] args) {

        Bank v=new Bank();
        v.setName("Vishwas");
        v.setPass(1234);
        System.out.println(v.getname());
        System.out.println(v.getpass());
    }
}
class Bank{


    public String name;
    private int pass;
    void setName(String name){

        this.name=name;
    }
    void setPass(int pass){
        this.pass=pass;
    }

    int getpass(){
        return pass;
    }
    String getname(){
        return name;
    }

}