#include<stdio.h>
char* slice(char*,int,int);
char* slice(char str[],int m,int n){
    int i=0;
    char* ptr1=&str[m];
    str=ptr1;
    str[n]='\0';
    return str;
}
int main(){
    char str[]="Harry bhai";
    
    printf("%s",slice(str,1,5));
    
    return 0;
}