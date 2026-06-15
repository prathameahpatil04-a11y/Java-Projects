public class SecondLargest
{
    public static void main(String args[])
    {
        int a[] = {10, 25, 40, 15, 30};

        int i = 0;
        int largest = a[0];
        int second = a[0];

        while(i < a.length)
        {
            if(a[i] > largest)
            {
                largest = a[i];
            }
            i++;
        }

        i = 0;

        while(i < a.length)
        {
            if(a[i] < largest && a[i] > second)
            {
                second = a[i];
            }
            i++;
        }

        System.out.println("Second Largest Element = " + second);
    }
}

