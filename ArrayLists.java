import java.util.*; 

public class ArrayLists{
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);
        System.out.println("how many arrays do you want to add?");
        int list = s.nextInt();

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for(int i = 0; i<list; i++){
            System.out.println("Enter the size of the array" + (i +1));
            int n = s.nextInt();
            ArrayList<Integer> temp = new ArrayList<>();
            System.out.println("Enter the elements of the array");
            for(int j = 0; j<n; j++){
                temp.add(s.nextInt());
            }
            arr.add(temp);

        }

        System.out.println("Enter the number of arrays you want to process");
        int q = s.nextInt();

        for(int k = 0; k<q; k++){
            System.out.println("Enter the array number and the element number");
            int x = s.nextInt();
            int y = s.nextInt();
            try{
                System.out.println(arr.get(x-1).get(y-1));
            }catch(Exception e){
                System.out.println("ERROR!");
            }

        }
    }
}