import java.util.*;

public class Sortings{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
                sc.nextLine();
            }  
        System.out.println("enter your choice:\n1.Selection\n2.Bubble\n3.Insertion\n4.Merge\n5.Recursive Bubble\n6.Recursive Insertion\n7.Quick");
        int ch = sc.nextInt();
        switch(ch)
        {
            case 1: selection(arr);
                    System.out.println("Selection sort  "+Arrays.toString(arr));
                    break;
            case 2: bubble(arr);
                    System.out.println("Bubble sort  "+Arrays.toString(arr));
                    break;
            case 3: insertion(arr);
                    System.out.println("Insertion sort  "+Arrays.toString(arr));
                    break;
            case 4: mergeSort(arr,0,arr.length-1);
                    System.out.println("merge sort  "+Arrays.toString(arr));
                    break;
            case 5: RecurBubble(arr, arr.length-1);
                    System.out.println("Bubble sort  "+Arrays.toString(arr));
                    break;
            case 6: RecurInsert(arr,0);
                    System.out.println("Insertion sort  "+Arrays.toString(arr));
                    break;
            case 7: Quick(arr,0,arr.length-1);
                    System.out.println("Quick sort  "+Arrays.toString(arr));
                    break;
            default: System.out.println("Loading!!!!");
        }
        sc.close();
    }
    public static void selection(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            int min = i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[min]>arr[j])
                {
                    min = j;
                }
            }
            if(i!=min)
            {
                int t = arr[i];
                arr[i] = arr[min];
                arr[min] = t;
            }
        }
    }
    public static void bubble(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=0;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int t = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = t;
                }
            }
        }
    }
    public static void insertion(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int j=i;
            while(j>0 && arr[j-1]>arr[j])
            {
                int t= arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=t;
                j--;
            }
        }
    }
    public static void mergeSort(int[] arr,int low,int high)
    {
        if(low >= high)
        {
            return;
        }
        int mid = (low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        combine(arr,low,mid,high);
    }
    public static void combine(int[] arr,int low,int mid,int high)
    {
        int i = low;
        int j = mid+1;
        int[] temp = new int[arr.length];
        int k=0;
        while(i<=mid && j<=high)
        {
            if(arr[i]<=arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid)
        {
            temp[k]=arr[i];
            k++;
            i++;
        }
        while(j<=high)
        {
            temp[k]=arr[j];
            k++;
            j++;
        }
        for(int l=low;l<=high;l++)
        {
            arr[l]=temp[l-low];
        }
    }
    public static void RecurBubble(int[] arr,int i)
    {
        if(i==0)
        {
            return;
        }
        for(int j=0;j<i;j++)
        {
            if(arr[j]>arr[j+1])
            {
                int t = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = t;
            }
        }
        RecurBubble(arr,i-1);
    }
    public static void RecurInsert(int[] arr,int i)
    {
        if(i==arr.length)
        {
            return;
        }
        int j=i;
        while(j>0 && arr[j-1]>arr[j])
        {
            int t=arr[j-1];
            arr[j-1]=arr[j];
            arr[j]=t;
            j--;
        }
        RecurInsert(arr,i+1);
    } 
     public static void Quick(int[] arr,int low,int high)
    {
        if(low<high)
        {
        int p = QuickSort(arr,low,high);
        Quick(arr,low,p-1);
        Quick(arr,p+1,high);
        }
    }
    public static int QuickSort(int[] arr,int low,int high)
    {
        int pivot = low;
        int i=low;
        int j=high;
        while(i<j)
        {
            while(arr[i] <= arr[pivot] &&i<high)
            {
                i++;
            }
            while(arr[j] > arr[pivot] && j>low)
            {
                j--;
            }
            if(i<j)
            {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }
        if(i>=j)
        {
            int t = arr[j];
            arr[j] = arr[pivot];
            arr[pivot] = t;
        }
        return j;
    }
}
