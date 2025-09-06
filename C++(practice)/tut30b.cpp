#include<iostream>
#include <cmath>
using namespace std;

class Point{
    int x,y;
    public:
    Point(int a,int b){
        x=a;
        y=b;
    }
    void displayPoint(){
        cout<<"The point is ("<<x<<", "<<y<<")"<<endl;
    }
    friend double pointdistance(Point,Point);
};
double pointdistance(Point p,Point q){
    return sqrt((q.x-p.x)*(q.x-p.x)+(q.y-p.y)*(q.y-p.y));
}
//Create a function which  takes 2 points objects
int main(){
    Point p(1,0);
    p.displayPoint();
    Point q(70,0);
    q.displayPoint();
    cout<<"Result "<<pointdistance(p,q);
    return 0;
}