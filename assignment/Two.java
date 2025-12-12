package assignment;

public class Two {

	public static void main(String[] args) {
int arr[]= {-10,3,18,5,-2};
// -10,-2,3,5,18

for(int m=0;m<arr.length-1;m++)
{
for(int i=0; i<=arr.length-1;i++)
{
	//arr[3]>arr[4]s
	//18>-2
	if(i<=arr.length-2)
	{
	if(arr[i]>arr[i+1]) { //arr[4]>arr[5]
		int temp=0;
		temp=arr[i];
		arr[i]=arr[i+1];
		arr[i+1]=temp;
	}
	//-10,2,5,-2,18
	System.out.println(arr[i]);
}}
}
	}
	}

