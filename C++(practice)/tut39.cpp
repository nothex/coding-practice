#include<iostream>
using namespace std;

class Base{
protected:
int a;
private:
int b;
};
/*
For a protected member:
                      Public derivation Private Derivation Protected Derivation
   1.Private            Not Inherited   Not Inherited      Not Inherited
   2.Protected          Protected        Private           Protected
   3.Public             Public           Private           Protected
*/
class Derived:public Base{

};
int main(){
    Base b;
    Derived d;
    //cout<<d.a; //will not work since a is protected in both base as well derived class 
    return 0;
}