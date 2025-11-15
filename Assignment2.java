import java.util.*;

	public class Assignment2 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        	int option;
        	char choice;

        do {
            System.out.println("\n---Main Menu (Assignment-2)---");
            System.out.println("1) Question-1");
            System.out.println("2) Question-2");
            System.out.println("3) Question-3");
            System.out.println("4) Question-4");
            System.out.println("5) Question-5");
            System.out.print("Press option (1-5) to execute the program and Press 0 to Exit: ");
            	option = sc.nextInt();
		sc.nextLine();
          
	    switch (option) {
                case 1:
                    do {
			System.out.println("\n 	Question-1");
                        System.out.print("\nEnter a SSN(DDD-DD-DDDD): ");
                        	String ssn = sc.nextLine();
                        if (ssn.matches("\\d{3}-\\d{2}-\\d{4}")) {
            			System.out.println(ssn + " is a valid social security number."); }
        		else {
            			System.out.println(ssn + " is an invalid social security number."); }
    
                      	System.out.print("\n Press y to execute this question again and b to return to main menu: ");
                        	choice = sc.nextLine().toLowerCase().charAt(0);
                    } while (choice == 'y');
                    break;

                case 2:
                    do {
			System.out.println("\n	 Question-2");
                        System.out.print("\nEnter two characters(e.g: M1) : ");
                        String student = sc.nextLine().toUpperCase();
                        if (student.length() == 2) {
                            char m = student.charAt(0), y = student.charAt(1);
                            String major = " ", year = " ";

                            if (m == 'M') {
				major = "Mathematics"; }
                            else if (m == 'C') { 
				major = "Computer Science"; }
                            else if (m == 'I') { 
				major = "Information Technology"; }

                            if (y == '1') {
				year = "Freshman"; }
                            else if (y == '2') { 
				year = "Sophomore"; }
                            else if (y == '3') {
				year = "Junior"; }
                            else if (y == '4') {
				year = "Senior"; }

                            if (major.equals("") || year.equals("")) {
				System.out.println("Invalid input"); }
                            else { 
				System.out.println(major + " " + year); }
			    }
                        else {
			    System.out.println("Invalid input"); }

                        System.out.print("\n Press y to execute this question again and b to return to main menu: ");
                        choice = sc.nextLine().toLowerCase().charAt(0);
                    } while (choice == 'y');
                    break;

                case 3:
                    do {
			System.out.println("\n 	 Question-3");
                        String plateNumber = " ";
                        for (int i = 0; i < 3; i++) { 
				plateNumber += (char) ('A' + (int)(Math.random() * 26)); }
                        for (int i = 0; i < 4; i++) { 
				plateNumber += (int)(Math.random() * 10); }
                        System.out.println("The plate number is " + plateNumber);

                        System.out.print("\n Press y to execute this question again and b to return to main menu: ");
                        choice = sc.nextLine().toLowerCase().charAt(0);
                    } while (choice == 'y');
                    break;

                case 4:
                    do {
			System.out.println("\n	 Question-4");
                        System.out.print("Enter a decimal number: ");
        			int num = sc.nextInt();
				sc.nextLine();
        			String binary = " ";
        		if (num == 0) { 
				System.out.println("Binary: 0"); }
        		else {
            			while (num > 0) {
                			binary = (num % 2) + binary;
                			num /= 2; }
            				
            		System.out.println("Binary: " + binary); }
        
                        System.out.print("\n Press y to execute this question again and b to return to main menu: ");
                        choice = sc.nextLine().toLowerCase().charAt(0);
                    } while (choice == 'y');
                    break;

                case 5:
                    do {
			System.out.println("\n	 Question-5");
                        System.out.println("Quiz: Global Warming (Answer 1-4)");

				int score = 0, answer;

        		System.out.println("Q1: What gas is primarily responsible for trapping heat in Earth's atmosphere?");
        		System.out.println("1. Oxygen\n2. Carbon Dioxide\n3. Hydrogen\n4. Helium");
        		System.out.print("Your answer: ");
        			answer = sc.nextInt();
        		if (answer == 2) { 
				score++; }

        		System.out.println("\nQ2: Which organization won the 2007 Nobel Peace Prize with Al Gore for work on climate change?");
        		System.out.println("1. Intergovernmental Panel on Climate Change (IPCC)\n2. World Health Organization\n3. United Nations Security Council\n4. World Bank");
        		System.out.print("Your answer: ");
        			answer = sc.nextInt();
        		if (answer == 1) {
				score++; }

        		System.out.println("\nQ3: Some global warming skeptics argue that climate changes are mainly caused by:");
        		System.out.println("1. Human industry\n2. Ocean pollution\n3. Natural solar and volcanic cycles\n4. Forest cutting");
        		System.out.print("Your answer: ");
        			answer = sc.nextInt();
        		if (answer == 3) { 
				score++; }

        		System.out.println("\nQ4: According to most climate scientists, what has been the main driver of warming since the 20th century?");
        		System.out.println("1. Changes in Earth's orbit\n2. Increased greenhouse gas emissions\n3. Solar radiation\n4. Ocean currents");
        		System.out.print("Your answer: ");
        			answer = sc.nextInt();
        		if (answer == 2) {
				score++; }

        		System.out.println("\nQ5: What do many skeptics suggest about climate models?");
        		System.out.println("1. They perfectly predict future conditions\n2. They exaggerate future warming\n3. They underestimate warming\n4. They are unrelated to CO2");
        		System.out.print("Your answer: ");
        			answer = sc.nextInt();
				sc.nextLine();
        		if (answer == 2) { 
				score++; }

        		System.out.println("\nYou got " + score + " out of 5.");

        		if (score == 5) {
            			System.out.println("Excellent"); }
        		else if (score == 4) {
            			System.out.println("Very good"); }
        		else {
            			System.out.println("Time to brush up on your knowledge of global warming.");
            			System.out.println("Here are some sites to read:");
            			System.out.println("https://climate.nasa.gov");
            			System.out.println("https://www.ipcc.ch");
            			System.out.println("https://climatechangedispatch.com"); }

			System.out.print("\n Press y to execute this question again and b to return to main menu: ");
                        choice = sc.nextLine().toLowerCase().charAt(0);
                    } while (choice == 'y');
                    break;

                case 0:
                    System.out.println("You exited the program!");
                    break;

                default:
                    System.out.println("Invalid option. Choose between 0-5.");
            }
        } while (option != 0);

        sc.close();
    }
}
