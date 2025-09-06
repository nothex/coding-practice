#include<iostream>
using namespace std;

inline int product(int a,int b){
    //Not recommended to use below lines with inline functions
    static int c=0; //this executes only once
    c+=1;
    return a*b+c;
}
float moneyRecieved(int currentMoney,float factor=1.04){
  return currentMoney*factor;
}
// int strlen(const char*p){

// }
int main(){
    int a,b;
    //cout<<"Enter the value of a and b"<<endl;
    //cin>>a>>b;
    int money=100000;
    //cout<<"The product of a and b is "<<product(a,b)<<endl;
    cout<<"If you have "<<money<<" Rs in you bank account ,you will recieve "<<moneyRecieved(money)<<" Rs after 1 year"<<endl;
    cout<<"For VIP:If you have "<<money<<" Rs in you bank account ,you will recieve "<<moneyRecieved(money,1.1)<<" Rs after 1 year"<<endl;
    return 0;
}