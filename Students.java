import java.util.Scanner;
class Address{
    String plotNo;
    String streetName;
    String state;
    public Address(String plotNo, String streetName, String state){
        this.plotNo=plotNo;
        this.streetName=streetName;
        this.state=state;
    }

}
class Students{
    int rollNo;
    Address add;
    String collegeName;
    int marks;
    public Students(int rollNo, Address add, String collegeName, int marks){
        this.rollNo=rollNo;
        this.add=add;
        this.collegeName=collegeName;
        this.marks=marks;
    }
     public static void sortByMarks(Students[] student){
        int n=student.length;
            for(int i=0;i<n-1;i++){
                for(int j=0;j<n-i-1;j++){
                    if(student[j].marks>student[j+1].marks){
                        Students temp=student[j];
                        student[j]=student[j+1];
                        student[j+1]=temp;
                    }
                }
            }
        }
        public void display(){
            System.out.println("Roll no:"+rollNo);
            System.out.println("Plot:"+add.plotNo);
            System.out.println("street name:"+add.streetName);
            System.out.println("state:"+add.state);
            System.out.println("college name:"+collegeName);
            System.out.println("Marks:"+marks);
        }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=10;
        Students[] student=new Students[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter the details:");
            System.out.print("Enter student roll number:");
            int roll=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter plot number:");
            String plot=sc.nextLine();
            System.out.print("Enter street name:");
            String street=sc.nextLine();
            System.out.print("Enter state:");
            String statename=sc.nextLine();
            System.out.print("Enter college name:");
            String college=sc.nextLine();
            System.out.print("Enter marks:");
            int m=sc.nextInt();
            Address add=new Address(plot,street,statename);
            student[i]=new Students(roll,add,college,m);
        }
      
        sortByMarks(student);
        System.out.println("Students details after sorting:");
        for(Students s:student){
            s.display();
        }
    }
}