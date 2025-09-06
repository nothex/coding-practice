#include<stdio.h>
#include<string.h>

struct employee
{
    int code;//This declares a new user defined data type!
    float salary;
    char name[10];
};  //Semicolon is important
void show(struct employee e)
{
    printf("The code is %d\n",e.code);
    printf("The salary is %f\n",e.salary);
    printf("The name is %s\n",e.name);
}
int main(){
    struct employee e1;
    e1.code=56;
    e1.salary=504040.33434;
    struct employee *ptr;
    ptr=&e1;
    
    strcpy(e1.name,"Harry");
    show(e1);
    //printf("%d",(*ptr).code);
    //printf("%d\n",ptr->code); //Exactly same as (*ptr).code

    return 0;
}