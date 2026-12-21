public class Student {
    private String AlbumNumber;
    private String Name;
    private String Surname;
    private int Age;
    private String BirthDate;

    public Student(String albumNumber, String name, String surname, int age, String birthDate) {
        AlbumNumber = albumNumber;
        Name = name;
        Surname = surname;
        Age = age;
        BirthDate = birthDate;
    }

    public String GetAlbumNumber() { return AlbumNumber; }
    public String GetName() { return Name; }
    public String GetSurname() { return Surname; }
    public int GetAge() { return Age; }
    public String GetBirthDate() { return BirthDate; }

    public void SetName(String name) { this.Name = name; }
    public void SetSurname(String surname) { this.Surname = surname; }
    public void SetAge(int age) { this.Age = age; }
    public void SetBirthDate(String birthDate) { this.BirthDate = birthDate; }

    public String ToString() {
        return AlbumNumber + " " + Name + " " + Surname + " " + Integer.toString(Age) + " " + BirthDate;
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if (data.length != 5) {
            return new Student("ERR", "ParseError", "ParseError", -1, "0000-00-00");
        }
        return new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4]);
    }
}
