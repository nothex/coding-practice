#include<stdio.h>
int change_to_ten_times(int*);
int change_to_ten_times(int* ptr){
    *ptr=10*(*ptr);
    return *ptr;
}
int main(){
    int x=45;
    printf("The value of x is %d\n",x);
    change_to_ten_times(&x);
    printf("The value of x is %d\n",x);

    return 0;
}