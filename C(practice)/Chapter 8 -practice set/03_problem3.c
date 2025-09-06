#include<stdio.h>
int stlen(char*);
int stlen(char str[]){
  int i=0;
    char c=str[i];
    while(c!='\0')
    {
        c=str[i];
        i++;
    }
    return i-1;
}
int main(){
    char str[]="444";
    
    printf("%d",stlen(str));
    
    return 0;
}