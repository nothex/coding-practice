#include<stdio.h>

int main(){
    char st[30];
    gets(st);//The entered string is stored in st!
    puts(st);//difference with printf is ,it takes to next line after its execution
    printf("%s",st);
    return 0;
}