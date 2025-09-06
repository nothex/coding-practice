#include<stdio.h>

int main(){
    FILE *fptr;
    fptr=fopen("table.txt","w");
    int num=4;
    for (int i = 0; i < 10; i++)
    {
        fprintf(fptr,"%d X %d = %d",num,i+1,num*(i+1));
        fprintf(fptr,"%c",'\n');
    }
    
    return 0;
}