#include<stdio.h>

int main(){
    int i=5;
    printf("The value of i is %d\n",i);

    i=i+5;//10
    printf("The value of i is %d\n",i);
    //++i;//11
    printf("The value of i is %d\n",i++);
    
    //i++ prints first and then increments(Pos increment Operator)
    //++i increments first and then prints(Pre increment Operator)
   
    i+=2;//Same as i=i+2;
    return 0;
}