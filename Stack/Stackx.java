package Stack;
public class Stackx {
        private char [] stackarray;
        private int maxsize;
        private int top;//dizinin indisini tutan kısım

        public Stackx(int maxsize) {
            this.maxsize = maxsize;
            stackarray=new char[maxsize];
            top=-1;

        }

        public void displaystack(){
            System.out.println("stack ;");
            while (!this.isempty()){
                System.out.println(this.peek());
                this.pop();

            }

        }


        public boolean isempty(){
            return this.top==-1;


        }

        /* public void push2(char value) {
            if (this.top == this.maxsize - 1) {
                System.out.println("Stack dolu! Yeni eleman eklenemiyor.");
                return;
            }

            this.stackarray[++this.top] = value;
            System.out.println(value + " stack'e eklendi.");
        } */


        public void push(char value){
            if (top==maxsize - 1){
                int tempSize=(int)(maxsize*1.5);
                char[] temp=new char[tempSize];
                System.out.println("Stack in yeni boyutu "+ tempSize);
                for (int i=0;i<maxsize;i++){
                    temp[i]=stackarray[i];
                }
                this.stackarray=temp;
                maxsize=tempSize;
            }
            stackarray[++top]=value;
        }








    public char pop() {

        if (isempty()){
            System.out.println("stack is empty");
            return  '\0';

        }
        else return stackarray[top--];///en üsteki indisi sil demek



    }
    public char peek() {
        if (isempty()){
            System.out.println("stacks is empty");
            return  '\0';

        }

        return this.stackarray[top];
    }

    public void clear() {

        stackarray=new char[maxsize];
        top=-1;


}



}
