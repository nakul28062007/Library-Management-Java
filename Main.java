import java.util.Scanner;
    class library{
        Scanner sc = new Scanner(System.in);
        String [] StoreBooks;
        String [] IssueBooks;
        int n;
        public void AddBooks(){
            String BookName;
            System.out.print("Enter the No of Books to add: ");
            n = sc.nextInt();
            StoreBooks = new String[n]; //Memory allocation
            for(int i = 0 ; i< n ; i++){
                System.out.printf("Enter Name of Book%d: ",i+1);
                BookName = sc.next();
                sc.nextLine();
                StoreBooks[i]=BookName;    
            }
        }
        public void ShowAvailableBooks(){
            int length = StoreBooks.length;
            if(length>0){
            for( int j = 0 ; j<length ; j++){
                if(StoreBooks[j].equals("null")){
                    System.out.printf("%d. Book Not Available",j+1);
                }
                else{
                System.out.printf("%d.%s",j+1,StoreBooks[j]);
                System.out.print("\n");}
            }}
            else{
                System.out.println("No Books available");
            }
        }
        public void ReturnBooks(){
            String ReturnBookName;
            int n;
            System.out.print("Enter the No of Bookos you want to return: ");
            n = sc.nextInt();
            int val = 0;
            for(int i = 1 ; i <= n ; i++){
                System.out.printf("Enter the Name of Book%d: ",i);
                ReturnBookName = sc.next();
                for(int j=0 ; j<StoreBooks.length ; j++){
                    if(StoreBooks[j].equals("Book Not Available")){
                        val=1;
                        StoreBooks[j]=ReturnBookName;
                        break;
                    }
                    else{
                        val=0;
                    }
                }
                if(val==0){
                    System.out.printf("%s Book Does Not Belong Here!\n",ReturnBookName);
                }
            }
            
        }
        public void IssueBooks(){
            String [] IssueBooks;
            int num;
            String LendBook;
            if(StoreBooks.length>0){
                System.out.print("Enter the No of Books you want to lend: ");
                num = sc.nextInt();
                IssueBooks = new String[num]; //Memory allocation
                for( int i = 0 ; i < num ; i++){
                    System.out.print("Enter Book That you want to lend: ");
                    LendBook=sc.next();
                    for(int k = 0 ; k<StoreBooks.length;k++){
                        if(StoreBooks[k].equals(LendBook)){
                            IssueBooks[i]=LendBook;
                            StoreBooks[k]="Book Not Available";
                        }
                    }
                }

                }
                

                
            }
        }

    public class Main{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            library obj = new library();
            String ans = "y";
            int choice;
            while(ans.equals("y")){
                System.out.println("\t\t\t\tLIBRARY");
                System.out.println("\t\t\t\t*******");
                System.out.println("1. Add Books");
                System.out.println("2. Show Available Books");
                System.out.println("3. Return Books");
                System.out.println("4. Issue Books");
                System.out.print("Enter your choice: ");
                choice=sc.nextInt();
                sc.nextLine();
                if(choice==1){
                    obj.AddBooks();
                }
                else if(choice==2){
                    obj.ShowAvailableBooks();
                }
                else if(choice==3){
                    obj.ReturnBooks();
                }
                else if(choice==4){
                    obj.IssueBooks();
                }
                else{
                    System.out.println("Enter a valid choice!");
                }
                System.out.print("Do you want to continue? y/n ? : ");
                ans = sc.nextLine();
                if(!ans.equals("y")){
                    break;
                }
            }

    }
}
    
