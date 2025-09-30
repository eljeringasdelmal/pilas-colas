import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Utils utils = new Utils();
        utils.students.add(new Student(1, "Ana", "ana@mail.com"));
        utils.students.add(new Student(2, "Luis", "luis@mail.com"));
        utils.students.add(new Student(3, "Marta", "marta@mail.com"));

        System.out.println("Lista original");
        System.out.println(utils.students);

        utils.reverseList = utils.reverse(utils.students);
        System.out.println("Lista inverida");
        System.out.println(utils.reverseList);


        // -cola
        Queue<Student> queue = new LinkedList<>();
        queue.offer(utils.students.get(0));
        queue.offer(utils.students.get(1));
        queue.offer(utils.students.get(2));


        //una pila
        Stack<Student> stack = new Stack<>();
        while (!queue.isEmpty()) {
            Student atendido = queue.poll();
            System.out.println("\nTurno en ventanilla: " + atendido.getName());
            Student siguiente = queue.peek();
            if(siguiente != null ){
                System.out.println("Siguiente en cola: " + siguiente.getName());
            }
            else {
                System.out.println("No hay siguiente en cola");
            }
            stack.push(atendido);
        }


    }
}