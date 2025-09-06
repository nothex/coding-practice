#include<stdio.h>
#include<stdlib.h>
int main(){
    float n=5.0;
    float* ptr;
    ptr=(float*)malloc(n * sizeof(float));

    ptr[0]=3.3452;
    ptr[1]=16.3452;
    ptr[2]=6.3452;
    ptr[3]=56.3452;
    ptr[4]=66.3452;

    printf("%.2f\n",ptr[0]);
    printf("%.2f\n",ptr[1]);
    printf("%.2f\n",ptr[2]);
    printf("%.2f\n",ptr[3]);
    printf("%.2f\n",ptr[4]);
    return 0;
}