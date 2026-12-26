public class StudentFile {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine(); 
        
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        
        StudentRecord s = new StudentRecord(id, name);
        
        System.out.print("Enter number of subjects: ");
        int count = input.nextInt();
        
        int[] userMarks = new int[count];
        for (int i = 0; i < count; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            userMarks[i] = input.nextInt();
        }
        
        s.setMark(userMarks);
        s.display();
        
        input.close();
    }
}