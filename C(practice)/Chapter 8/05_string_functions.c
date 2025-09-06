#include<stdio.h>
#include <string.h>
int main(){
    char st[]="Harry";
    char s1[]="Harry";
    char s2[]=" bhai";

    //printf("%d",strlen(st));
    char target[30];
    strcpy(target,st);//target no contains Harry
    //printf("%s %s",st,target);

    strcat(s1,s2);//s1 now contains "helloharry" <no space in between>
    printf("%s\n",s1);

    int a=strcmp("far","ajoke");
    printf("%d\n",a);
    return 0;
}