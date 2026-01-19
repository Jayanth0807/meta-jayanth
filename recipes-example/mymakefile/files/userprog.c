#include<stdio.h>
#include<stdlib.h>

int main()
{
	int a[100],i;
	printf("Enter the array elements: ");
	for(i=0;i<10;i++)
	{
		scanf("%d\n",&a[i]);
	}
	printf("Reading the elements from the array\n");
	for(i=0;i<10;i++)
	{
		printf("%d\n",a[i]);
	}
	return 0;
}
