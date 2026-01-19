public class Date {
    
    public int year;
    public int day;
    public int month;
    
    public Date() {
       this.year = 2000;
       this.day = 1;
       this.month = 1;
    }
    
    public Date(int day, int month, int year) {
       this.day = day;
       this.month = month;
       this.year = year;
    }
}