public class Student {

    private String Name;
    private String LastName;
    private int Age;
    private String Date;
    private String AlbumNumber;

    public Student(String name, String lastName, int age, String date, String albumNumber) {
        Name = name;
        LastName = lastName;
        Age = age;
        Date = date;
        AlbumNumber = albumNumber;
    }

    public String GetName() { return Name; }
    public String GetLastName() { return LastName; }
    public int GetAge() { return Age; }
    public String GetDate() { return Date; }
    public String GetAlbumNumber() { return AlbumNumber; }

    public void SetName(String name) { Name = name; }
    public void SetLastName(String lastName) { LastName = lastName; }
    public void SetAge(int age) { Age = age; }
    public void SetDate(String date) { Date = date; }

    public String ToString() {
        return Name + " " + LastName + " " + Age + " " + Date + " " + AlbumNumber;
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if (data.length != 5) {
            return new Student("Parse", "Error", -1, "", "");
        }
        return new Student(data[0], data[1], Integer.parseInt(data[2]), data[3], data[4]);
    }
}