#include<stdio.h>


int factorial(int);
   //Factorial(5)=1 X 2 X 3 X 4 X 5
   //Factorial(4)=1 X 2 X 3 X 4 
   //Factorial(3)=1 X 2 X 3 
   //Factorial(N)=1 X 2 X 3 X .... X n-1 X n
   //Factorial(n-1)=1 X 2 X 3 X .... n-1
   //Factorial(n)=Factorial(n-1) X n

int factorial(int n){
    //Factorial(n)=Factorial(n-1) X n
    if(n==1||n==0) return 1; //base condition
    return factorial(n-1)*n;
}
int main(){
    int a=6;
    printf("The factorial of %d is %d",a,factorial(a));
    return 0;
}