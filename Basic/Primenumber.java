public class Primenumber
{
	public static void main(String[] args) {
        
        for(int n=2;n<=1000;n++){
            boolean t=true;
            for(int i=2;i<=n-1;i++){
                if(n % i==0){
                    t=false;
                    break;
                }
            }
            if(t==true){
                System.out.println(n);
            }
        }
        
	}
}