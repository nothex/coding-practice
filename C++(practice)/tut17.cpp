#include<iostream>
using namespace std;

int fact(int i){
    if(i<=0) return 1;
    return i*fact(i-1);
}
int fib(int i){
    if(i<2) return 1;
    return fib(i-1)+fib(i-2);
}
int main(){
    int a;
    cout<<"Enter a number"<<endl;
    cin>>a;
    //cout<<"The factorial of "<<a<<" is "<<fact(a)<<endl;
    cout<<"The term in fibonacci sequence at position "<<a<<" is "<<fib(a)<<endl;
    return 0;
}