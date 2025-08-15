public class Sort{
  public static void main sort(int[] arr)

  int low =0, mid = 0, high=arr.length-1;
  while (mid<=high){
  Switch(arr[mid]){

    case 0:
      int temp0 = arr[low];
    arr[low] = arr[mid];
    arr[mid]= temp0;
    low++;
    mid++;
    break;
    
    case 1:
      mid++;
    break;

    case 2:
      int temp = arr[mid];
      arr[mid] = arr[high];
      arr[high]= temp2;
      high--;
      break;
    
    
  }
}
}

public static void main(String args[])
  {

  int arr = {0,1,2,1,0,2,1,0};
  System.out.println("Before Sorting:");
  for(int num :arr)
  {
    Syste.out.println(num+ " ");
  }
  sort(arr);
  System.out.println("Array After Sorting:");
  for(int num :arr){
    Syste.out.println(num+ " ");
  }

  
}



