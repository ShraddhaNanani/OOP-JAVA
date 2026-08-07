public class new1 {
    public static void main(String[] args) {
        new1 obj=new new1();
        boolean a=obj.isprime(7); 
        if(a){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
    }
    boolean isprime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
