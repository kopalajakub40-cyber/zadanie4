public class Student {

    private String Name;
    private String Nazwisko;
    private int Age;
    private int IndexNumber; 

    public Student(String name,String nazwisko, int age, int indexNumber) {
        Name = name;
        Nazwisko = nazwisko;
        Age = age;
        IndexNumber = indexNumber;
    }

    public String GetName() {return Name;}
    public String GetNazwisko() {return Nazwisko;}
    public int GetAge() {return Age;}
    public int GetIndexNumber() {return IndexNumber;} 

    public String ToString() {
        return Name + " " + Nazwisko + " " + Integer.toString(Age) + " " + Integer.toString(IndexNumber); 
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if(data.length != 4) {
            return new Student("Parse", "Error", -1, -1 );
        }
        return new Student(data[0],data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]));
    }
}