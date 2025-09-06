#include<stdio.h>
#include<string.h>
int main(){
    int contains=0;
    char c='d';
    char str[]="Harry";
    for (int i = 0; i < strlen(str); i++)
    {
      if(c==str[i]) {
        contains=1;
        break;
      }
    }
    if(contains) printf("Yes it contains\n");
    else printf("Does not contain\n");
    return 0;
}