#include<stdio.h>
#include<string.h>
int main(){
    int count=0;
    char c='z';
    char str[]="pizza";
    for (int i = 0; i < strlen(str); i++)
    {
      if(c==str[i]) count++;
    }
    printf("%d",count);
    return 0;
}