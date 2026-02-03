public class student {
    private String id;
    private String name;
    private int age;
    private String gender;
    private double math, physics, chemistry;
    private double average;
    private String rank;

    public student(String id, String name, int age, String gender, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        calculateAverageAndRank();
    }

    public void calculateAverageAndRank() {
        this.average = (math + physics + chemistry) / 3;
        if (this.average >= 8.0 && math >= 6.5 && physics >= 6.5 && chemistry >= 6.5) {
            this.rank = "Giỏi";
        } else if (this.average >= 6.5 && math >= 5.0 && physics >= 5.0 && chemistry >= 5.0) {
            this.rank = "Khá";
        } else if (this.average >= 5.0 && math >= 3.5 && physics >= 3.5 && chemistry >= 3.5) {
            this.rank = "Trung bình";
        } else {
            this.rank = "Yếu";
        }
    }

    // --- CÁC HÀM GETTER ĐỂ FILE MAIN CÓ THỂ TRUY XUẤT ---

    public String getId() { return id; }

    public String getName() { return name; }

    public int getAge() { return age; } // <--- CỰC KỲ QUAN TRỌNG: Sửa lỗi 'age' ở file Main

    public String getGender() { return gender; }

    public double getAverage() { return average; }

    public String getRank() { return rank; }

    // Setter (nếu cần cập nhật tên sau này)
    public void setName(String name) { this.name = name; }
}