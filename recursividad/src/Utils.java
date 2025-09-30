import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Utils {
    public  List<Student> students;
    public List<Student> reverseList;

    public Utils(){
        this.students = new ArrayList<>();
    }

    public List<Student> reverse (List<Student>list) {
        if (list == null) return Collections.emptyList();
        List<Student> copy = new ArrayList<>(list);
        return reverseInPlace(copy);
    }

    private List<Student>reverseInPlace(List <Student> list){
        if (list.size()<=1) return list;
        Student first = list.remove(0);
        reverseInPlace(list);
        list.add(first);
        return list;
    }
}
