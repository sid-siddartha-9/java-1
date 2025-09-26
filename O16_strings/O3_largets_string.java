public class O3_largets_string {
    public static void main(String[] args) {
        String fruits[] = {"apple","banana","mango"};
        String largest = fruits[0];
        for (int i = 0; i < fruits.length; i++) {
            if(largest.compareTo(fruits[i])< 0){
                largest = fruits[i];
            }
        }
        System.out.print("the largest string is : "+largest);
    }
    
}
