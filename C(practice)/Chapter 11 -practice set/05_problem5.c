#include<stdio.h>
#include<stdlib.h>
int main(){
    int n=10;
    int*ptr;
    ptr=(int*) calloc(n , sizeof(int));
    printf("7 Table till 10 \n");
    for (int i = 0; i < n; i++)
    {
        ptr[i]=7*(i+1);
    }
    for (int i = 0; i < n; i++)
    {
        printf("7 X %d = %d\n",(i+1),ptr[i]);
    }

    n=15;
    ptr=(int*) realloc(ptr,10 * sizeof(int));
    printf("7 Table till 15 \n");
    for (int i = 0; i < n; i++)
    {
        ptr[i]=7*(i+1);
    }
    for (int i = 0; i < n; i++)
    {
        printf("7 X %d = %d\n",(i+1),ptr[i]);
    }
    return 0;
}