public class practice {
    public static void main(String[] args) {
        int  a[]={1,2,3,4,5,6};
        int b[]=swapfirsthalfwithsecond(a);
        for(int i=0;i<b.length;i++){
            System.out.print(b[i]+" ");
        }

    }
    static int [] swapfirsthalfwithsecond(int a[]){
        int mid =(a.length)/2;
        for(int i=0;i<mid;i++){
            int temp=a[i];
            a[i]=a[i+mid];
            a[i+mid]=temp;

        }
        return a;

    }
}
