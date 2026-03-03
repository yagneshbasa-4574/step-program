// OOPS Banner App - Use Case 3 (UC3)
// Stores banner lines in a String array
// Prints using a loop for better modularity

public class uc4 {

    public static void main(String[] args) {

        // Storing complete OOPS banner in an array
        String[] banner = {

            " *****     *****     ******     ***** ",
            "*     *   *     *   *     *   *      ",
            "*     *   *     *   *     *   *      ",
            "*     *   *     *   ******     ***** ",
            "*     *   *     *   *              *",
            "*     *   *     *   *              *",
            " *****     *****    *         ***** "
        };

        // Loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}