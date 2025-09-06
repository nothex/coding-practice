#include<stdio.h>

int main(){
    int i=1;
    int sum=0;
    //Using DO WHILE LOOP
    // do
    // {   sum+=i;
    //     i++;
    // }while(i<=10);

    //Using FOR LOOP
    for (int i = 1; i < 11; i++)
    {
      sum+=i;
    }
    
    printf("The sum of first 10 natural numbers is %d",sum);
    return 0;
}