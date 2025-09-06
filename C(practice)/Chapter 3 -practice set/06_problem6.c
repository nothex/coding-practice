#include<stdio.h>

int main(){
    int a=4,b=2,c=116,d=32;
    if(a>b&&a>c&&a>d) printf("The greatest of all is %d",a);
    else if(b>a&&b>c&&b>d) printf("The greatest of all is %d",b);
    else if(c>b&&c>a&&c>d) printf("The greatest of all is %d",c);
    else if(d>b&&d>a&&d>c)printf("The greatest of all is %d",d);
    return 0;
}