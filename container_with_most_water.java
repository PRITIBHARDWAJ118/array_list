import java.util.*;
public class container_with_most_water {
    public static void Optimum(ArrayList <Integer> height){
        int lp=0;
        int rp=height.size()-1;
        int ht,wt,area;
        int max= Integer.MIN_VALUE;
        while(lp<rp){
            ht=Math.min(height.get(lp),height.get(rp));
            wt=rp-lp;
            area= ht*wt;
            max= Math.max(area,max);
            if(height.get(lp)<height.get(rp)){
                lp++;
            }
            else {
                rp--;
            }
        }
        System.out.println("maximum using optmum is: "+max);
    }
    public static void main(String[] args) {
        ArrayList<Integer> height= new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        Integer max=Integer.MIN_VALUE;
        int ht,wt,area;
        for (int i=0;i<height.size();i++){
            for(int j=i+1;j<height.size();j++){
                ht=Math.min(height.get(i),height.get(j));
                wt=j-1;
                area= ht*wt;
                max=Math.max(area,max);
            }

        }
        System.out.println("Maximum water capacity is : "+max);
        Optimum(height);

    }
    
}
