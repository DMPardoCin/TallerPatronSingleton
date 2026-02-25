public class Boiler {

    private static Boiler boiler;
    private boolean emtpy;
    private boolean resistence;

    private Boiler(){
        this.emtpy=true;
        this.resistence=false;
    }

    public static Boiler getInstance(){
        if(boiler==null){
            boiler=new Boiler();
            return boiler;

        }else{
            return boiler;
        }
    }

    public void fill(){
        if((this.emtpy==true)&&(this.resistence==false)){
            System.out.println("filling the boiler....");
            this.emtpy=false;
            
        }else{
            System.out.println("The operation can not be performed");
        }
    }
    public void mix(){
        if((this.emtpy==false)&&(this.resistence==false)){
            System.out.println("the boiler is mixing....");
            this.resistence=true;
        }else{
            System.out.println("The operation can not be performed");
        }
    }

    public void empty(){
        if((this.emtpy==false)&&(this.resistence==true)){
            System.out.println("the boiler is empty");
            this.emtpy=true;
        }else{
            System.out.println("The operation can not be performed");
        }
    }
    public boolean isEmtpy() {
        return emtpy;
    }

    public void setEmtpy(boolean emtpy) {
        this.emtpy = emtpy;
    }

    public boolean isResistence() {
        return resistence;
    }

    public void setResistence(boolean resistence) {
        this.resistence = resistence;
    }
}
