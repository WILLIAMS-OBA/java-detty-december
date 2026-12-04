public class EvenIndex {

    public static void main(String[] args) {

        String name = "williams";

        for (int index = 0; index < name.length(); index++) {

            if (index % 2 == 0) {

                System.out.println(name.charAt(index));

            }

        }

    }
}
