#include<stdio.h>
#include<stdlib.h>

void my_fun()
{
	printf("Simple hello world program\n");
	system("lspci");
	exit(1);
}


int main()
{
	
	my_fun();
	return 0;
}
