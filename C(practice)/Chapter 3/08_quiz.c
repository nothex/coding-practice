#include<stdio.h>

int main(){
    int marks;
    printf("Enter your marks to evaluate your grade\n");
    scanf("%d",&marks);
    char grade;
    if(marks<=100&&marks>=90) grade='A';
    else if(marks<=90&&marks>=80) grade='B';
    else if(marks<=80&&marks>=70) grade='C';
    else if(marks<=70&&marks>=60) grade='D';
    else if(marks<=60&&marks>=50) grade='E';
    else grade='F';
    printf("Your grade on marks %d is %c",marks,grade);
    
    return 0;
}