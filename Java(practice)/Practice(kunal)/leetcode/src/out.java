public  class out {
     int x = 10;

   class in {
       int y = 5;
   out o1=new out();
       void msg() {
           System.out.println(y+o1.x);
       }
   }


    public static void main(String[] args) {
        out o1 = new out();
        out.in i1=o1.new in();
        i1.msg();

    }
}
