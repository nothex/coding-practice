#include<stdio.h>
//Function Prototype
int sum(int,int);
int change(int);

//Function definition
int change(int a){
    a=77;
    return 0;
}

int main(){
    int a=1;
    int b=22;
    
    change(b);//The value of b remains 22
    
    printf("b is %d\n",b);
    return 0;
}