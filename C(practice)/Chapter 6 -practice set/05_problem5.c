#include<stdio.h>

int* sum(int a,int b);
float* average(int,int);

float* average(int a,int b){
    float avg=(a+b)*0.5;
    float* ptr=&avg;
    printf("The average is %f\n",avg);
    return ptr;
}
int* sum(int a,int b){
    int s=a+b;
    int* ptr=&s;
    printf("The sum is %d\n",s);
    return ptr;
}

int main(){
    int x=4;
    int y=6;
    int* ptr1;
    float* ptr2;
   ptr1=sum(x,y);
   ptr2=average(x,y);

   printf("The address of sum is %u and of average is %u",ptr1,ptr2);
   return 0;
}