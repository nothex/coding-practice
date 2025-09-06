#include<stdio.h>
void strcp(char [],char []);
void strcp(char target[],char source[]){
 for (int i = 0; i < stlen(source); i++)
 {
    target[i]=source[i];
 }
 target[stlen(source)]='\0';
}
int stlen(char []);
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
    char source[]="harry";
    char target[30];
    strcp(target,source);
    printf("%s %s",source,target);
    return 0;
}