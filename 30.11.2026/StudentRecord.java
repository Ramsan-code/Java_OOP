import java.util.Scanner;

class StudentRecord {
    int id;
    String name;
    int mark[];
    
    StudentRecord(int id, String name){
        this.id = id;
        this.name = name;
    }
    
    void setMark(int[] mark){  
        this.mark = mark;
    }
    
    int calTotal(){
        int total = 0;
        for (int i = 0; i < this.mark.length; i++){
            total += this.mark[i];
        } 
        return total; 
    }
    
    double calcAvg(int total) {
        double avg = 0.0;
        avg = (double)total / this.mark.length; 
        return avg;          
    }
    
    char getResult(double avg) {
        char grade = '\u0000';
        if (avg >= 75) {
            grade = 'A';
        } else if (avg >= 65) {
            grade = 'B';
        } else if (avg >= 55) {
            grade = 'C'; 
        } else if (avg >= 45) {
            grade = 'S';
        } else {
            grade = 'F';
        }
        return grade; 
    }
    
    String[] subject(){
        String setResult [] = new String [mark.length];
        for(int i = 0 ; i < this.mark.length; i++){
            if(mark[i] >= 45){
                setResult[i] = "pass";
            } else {
                setResult[i] = "fail";
            }
        }
        return setResult;
    }
    
    void display() {
        System.out.println("\n------ Student Report ------");
        System.out.println("ID:" + this.id);
        System.out.println("Name: " + this.name);    
            
        int tot = this.calTotal(); 
        System.out.println("Total : " + tot);
        
        double av = this.calcAvg(tot); 
        System.out.println("Average :" + av);
        
        char gra = this.getResult(av); 
        System.out.println("Grade " + gra);
        
        String[] res = this.subject();
        
        for (int i = 0 ; i < this.mark.length ; i++){
            System.out.println("Subject " + (i+1));
            System.out.println(" \tMarks: " + this.mark[i]);
            System.out.println(" \tStatus: " + res[i]);
        }
    }
}  