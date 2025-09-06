#include<iostream>
#include<vector>
using namespace std;
template <class T>
void display(vector<T> &v){
    cout<<"Displaying this vector"<<endl;
    for (int i = 0; i < v.size(); i++)
    {
        cout<<v[i]<<" ";
        //cout<<v.at(i)<<" ";
    }
    cout<<endl;
}
int main(){
    //Ways to create a vector
    vector<int> vec1;//zero length integer vector
    vector<char> vec2(4);//4-element character vector
    vector<char> vec3(vec2);//4 element character vector from vec2
    vector<int> v4(6,3);//6 element vector of 3s
    int ele,size=5;
    // cout<<"Enter the size of your vector"<<endl;
    // cin>>size;
    // for (int i = 0; i < size; i++)
    // {
    //     cout<<"Enter an element to add to this vector: "<<endl;
    //     cin>>ele;
        
    //     vec1.push_back(ele);
    // }
    // vec1.pop_back();
     //vec2.push_back('5');
     display(v4);
//     vector<int>::iterator iter=vec1.begin();
//    // vec1.insert(iter+1,50,566);
//     display(vec1);

    return 0;
}