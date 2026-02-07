package be.thomasmore.oo2.week1_OPL.collections.exercise2;

import java.util.ArrayList;
import java.util.List;

public class ListStudentenManagement {
    private List<String> studentenlijst = new ArrayList<>();

    public ListStudentenManagement() {
        studentenlijst.add("Jan Peeters");
        studentenlijst.add("Aisha Khan");
        studentenlijst.add("Klaas Janssens");
        studentenlijst.add("Piet Van den Bergh");
        studentenlijst.add("Wei Chen");
        studentenlijst.add("Piet Van den Bergh");
    }


    public static void main(String[] args) {
        ListStudentenManagement listStudentenManagement = new ListStudentenManagement();
        System.out.println(listStudentenManagement.formatStudentenLijst());

        System.out.println(listStudentenManagement.searchIndexForStudent("Jan Peeters")); //[0]
        System.out.println(listStudentenManagement.searchIndexForStudent("Klaas Janssens")); //[3]
        System.out.println(listStudentenManagement.searchIndexForStudent("Piet Van den Bergh")); //[3, 5]]
        System.out.println();

        listStudentenManagement.cleanDuplicates();
        System.out.println(listStudentenManagement.formatStudentenLijst());
        System.out.println(listStudentenManagement.searchIndexForStudent("Piet Van den Bergh")); //[3]]
    }

    public ArrayList<Integer> searchIndexForStudent(String name) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < studentenlijst.size(); i++) {
            if (studentenlijst.get(i).equals(name)) {
                result.add(i);
            }
        }
        return result;
    }

    public String formatStudentenLijst() {
        String result = "";
        for (int i = 0; i < studentenlijst.size(); i++) {
            String student = studentenlijst.get(i);
            String[] nameParts = student.split(" ", 2);
            result += (i + 1) + ": " + nameParts[1].toUpperCase() + " " + nameParts[0] + "\n";
        }
        return result;
    }

    private void cleanDuplicates() {
        ArrayList<String> temp = new ArrayList<>();
        for (int i = 0; i < studentenlijst.size(); i++) {
            if (!temp.contains(studentenlijst.get(i))) {
                temp.add(studentenlijst.get(i));
            }
        }
        studentenlijst = temp;
    }
}
