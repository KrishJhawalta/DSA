package Level1;
public class Q1 {
    public static void main(String[] args) {

        // Finding largest element
    //    int [] arr = {1,2,3,4,5};
    //    int max = arr[0];

    //    for(int i=0; i<arr.length; i++){
    //        if(arr[i]>max){
    //            max = arr[i];
    //        }
    //    } System.out.println(max);


       // target element finding
       // int [] arr = {1,2,3,4,5};
       // int target = 4;
       // for(int i=0; i<arr.length-1; i++){
       //  if(i==target){
       //      System.out.println("Found at index: "+i);
       //  }
       // }

       // finding smallest element
    // int [] = {1,2,3,4,5};
    // int small = arr[0];

    // for(int i=0; i<=4; i++){
    //     if(arr[i]<small){
    //         small = arr[i];

    //     }
    // }System.out.println(small);


    // finding second largest number
    int [] arr ={4,22,6,25,9};
    int largest = arr[0];
    int secondlarg;

    // conditions 
//    for(int i=0; i<=arr.length-1; i++){
//        if(arr[i]>largest){
//            secondlarg = arr[i];
//            largest = secondlarg;
//        }else if(arr[i]<largest&&arr[i]>secondlarg){
//            secondlarg = arr[i];
//        }
//    }System.out.println("Largest num: "+largest);
//    System.out.println("Second Largest: "+secondlarg);



// finding second smallest number
    int [] arr1 = {5,15,32,22,8,27,40};
    int small = arr[0];
    int secsmall=0;


 // conditions

    for(int i=0; i<=6; i++){
      if(arr[i]<small){
        secsmall = largest;
        largest = arr[i];
}
      else if(arr[i]>small&&arr[i]<secsmall){
        secsmall = arr[i];
      }
    }






    }
}
