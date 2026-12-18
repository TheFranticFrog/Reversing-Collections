import java.util.*;

public class Main {
    public static void main(String[] args){
        //class vars
        Stack<Integer> theStack = new Stack<>();
        Queue<Integer> theQueue = new LinkedList<>();
        Scanner scan = new Scanner(System.in);

        int count = 0; //get len of array

        //get array len from user
        while (count<=0){
            System.out.println("How many values would you like to enter? ");

            try{
                count = scan.nextInt();

                if (count<=0)
                    System.out.println("Number of values must be greater than zero");

            }catch (Exception e){
                System.out.println("You muse enter a valid integer.");
                scan.nextLine(); //consumes input even  though unused
            }
        }

        //declare array
        int[] theArray = new int[count];

        for (int i = 0; i < count; i++){
            int number;
            System.out.print("Enter a number: ");
            try {

                number = scan.nextInt();
                theArray[i] = number;
                theStack.push(number);
                theQueue.add(number);




            }catch (Exception e){
                System.out.println("You must enter a valid integer.");
                scan.nextLine();
            }



        }


        //disp original collections
        System.out.println("\nOriginal Collections: ");
        System.out.print("\nThe Array: ");
        printArray(theArray);
        System.out.print("\nThe Stack: ");
        printStack(theStack);
        System.out.print("\nThe Queue: ");
        printQueue(theQueue);

        //reverse collections and print them
        reverseArray(theArray);
        theStack = reverseStack(theStack);
        reverseQueue(theQueue);

        System.out.print("\nReversed Collections:");
        System.out.print("\nArray: ");
        printArray(theArray);

        System.out.print("\nStack: ");
        printStack(theStack);

        System.out.print("\nQueue: ");
        printQueue(theQueue);



    }

    //helper methods to print collections
    public static void printArray(int[] array){
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i]+" ");
        }
    }

    public static void printStack(Stack<Integer> stack){
        for(int i = 0; i < stack.size(); i++){
            System.out.print(stack.elementAt(i) +  " ");
        }
    }

    public static void printQueue(Queue<Integer> queue){
        for(int number: queue){
            System.out.print(number+" ");
        }
    }


    //helper to reverse collections
    public static void reverseArray(int[] array){
        int left = 0;
        int right = array.length-1;

        while (left < right){
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            //increment
            left++;
            right--;
        }
    }


    public static Stack<Integer> reverseStack (Stack<Integer> stack){
        Stack<Integer> reversed = new Stack<>();

        while (!stack.isEmpty()){
            reversed.push(stack.pop());
        }
        return reversed;
    }

    public static void reverseQueue(Queue<Integer> queue){
        Stack<Integer> temp = new Stack<>();

        //empty queue into stack
        while (!queue.isEmpty())
            temp.push(queue.remove());

        //empty stack into queue
        while (!temp.isEmpty())
            queue.add(temp.pop());
    }
}