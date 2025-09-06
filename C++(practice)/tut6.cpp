#include<iostream>
using namespace std;
int c=45;
int main(){
    //*********Build in Data types****************
    int a,b,c;
    cout<<"Enter the value of a:"<<endl;
    cin>>a;
    cout<<"Enter the value of b:"<<endl;
    cin>>b;
    c=a+b;
    cout<<"The sum is "<<c<<endl;
    cout<<"The global c is "<<::c<<endl;

    //**************Float,double and long double literals***************
    float d=34.4;
    long double e=34.4;
    cout <<"The size of 34.4 is "<<sizeof(34.4)<<endl;
    cout <<"The size of 34.4f is "<<sizeof(34.4f)<<endl;
    cout <<"The size of 34.4F is "<<sizeof(34.4F)<<endl;
    cout <<"The size of 34.4l is "<<sizeof(34.4l)<<endl;
    cout <<"The size of 34.4L is "<<sizeof(34.4L)<<endl;
    cout<<"The value of d is "<<d<<endl<<" The value of e is "<<e<<endl;


    //****************Refrence Variables******************
    float x=455;
    float &y=x;
    cout<<x<<endl;
    cout<<y<<endl;
    
    //**************Typecasting*******************
    int g=45;
    float h=45.46;
     cout<<"The value of g is "<<(float)g<<endl;
     cout<<"The value of g is "<<float(g)<<endl;

     cout<<"The value of a is "<<(int)h<<endl;
     cout<<"The value of a is "<<int(h)<<endl;

     int j=int(h);
     cout <<"The expression is "<<h+g<<endl;
     cout <<"The expression is "<<g+int(h)<<endl;
     cout <<"The expression is "<<g+(int)h<<endl;
     return 0;
}