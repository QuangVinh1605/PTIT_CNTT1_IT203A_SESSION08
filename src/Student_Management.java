

public class Student_Management {
    private student[] list;
    private int count;

    public Student_Management(int capacity) {
        list = new student[capacity];
        count = 0;
    }

    // [FR1] Thêm sinh viên
    public boolean addStudent(student s) {
        if (count < list.length) {
            list[count++] = s;
            return true;
        }
        return false;
    }

    // [FR5] Xóa sinh viên (Kỹ thuật dồn mảng)
    public boolean deleteStudent(String id) {
        int index = findIndexById(id);
        if (index != -1) {
            for (int i = index; i < count - 1; i++) {
                list[i] = list[i + 1];
            }
            list[--count] = null;
            return true;
        }
        return false;
    }

    // [FR7] Sắp xếp Bubble Sort theo điểm TB giảm dần
    public void sortByAverageDesc() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (list[j].getAverage() < list[j + 1].getAverage()) {
                    student temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
    }

    private int findIndexById(String id) {
        for (int i = 0; i < count; i++) {
            if (list[i].getId().equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    public student[] getList() { return list; }
    public int getCount() { return count; }
}
