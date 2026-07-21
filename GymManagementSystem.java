import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;



public class GymManagementSystem {

    static ArrayList<Member> members = new ArrayList<>();

    static ArrayList<Expense> expenses = new ArrayList<>();

    static ArrayList<Attendance> attendanceList = new ArrayList<>();

    static int nextMemberId = 1001;

    public static void main(String[] args) {

          loadMembers();
          loadAttendance();
          loadExpenses();

        Scanner sc = new Scanner(System.in);

        if (login(sc) == false) {
           sc.close();
           return;
}
        while (true) {


            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1.Add Member");
            System.out.println("2.View Members");
            System.out.println("3.Total Members");
            System.out.println("4.Search Member Id");
            System.out.println("5.Delete Member Id");
            System.out.println("6.Update Member Id");
            System.out.println("7.Exit");
            System.out.println("8.Renew Membership");
            System.out.println("9.Mark Attendance");
            System.out.println("10.View Attendance");
            System.out.println("11.View Member Attendance");
            System.out.println("12.Payment Report");
            System.out.println("13.Dashboard");
            System.out.println("14.Add Expense");
            System.out.println("15.View Expenses");
            System.out.println("16.Total Expenses");
            System.out.println("17.Delete Expense");
            System.out.println("18.Update Expense");
            System.out.println("19.Expense Report");
            System.out.println("20.Search Members by Plan");
            System.out.println("21.Search Members by Payment Status");
            System.out.println("22.Member Statistics");
            System.out.println("23.Member Age Statistics");
            System.out.println("24.Age Group Statistics");
            System.out.println("25.Highest Paying Member");
            System.out.println("26.Lowest Paying Member");
            System.out.println("27.Fee Statistics");
            System.out.println("28.Expired Memberships");
            System.out.println("29.Active Memberships");
            System.out.println("30.Membership Status Summary");
            System.out.println("31.Membership Expiry Alert");
            System.out.println("32.Search Members by Phone");

             
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                Member member = new Member();

                member.memberId = nextMemberId;

                System.out.print("Enter Name: ");
                member.memberName = sc.next();

                boolean phoneExists;

       do {

    phoneExists = false;

    System.out.print("Enter Phone Number: ");
    member.phoneNumber = sc.next();

      while (!PhoneValidator.isValid(member.phoneNumber)) {

        System.out.println("Invalid Phone Number!");

        System.out.print("Enter 10 Digit Phone Number: ");
        member.phoneNumber = sc.next();
    }

    for (Member m : members) {

        if (m.phoneNumber.equals(member.phoneNumber)) {

            phoneExists = true;

            System.out.println("Phone Number Already Registered!");

            break;
        }
    }

} while (phoneExists);


                System.out.print("Enter Age: ");
                member.age = sc.nextInt();

                System.out.print("Enter Monthly Fee: ");
                member.monthlyFee = sc.nextDouble();

                System.out.print("Enter Plan (Basic/Premium/VIP): ");
                member.plan = sc.next();

                while (!MemberValidator.isValidPlan(member.plan)) {

                System.out.println("Invalid Plan!");

                System.out.print("Enter Plan (Basic/Premium/VIP): ");
                member.plan = sc.next();
}

                System.out.print("Enter Payment Status (Paid/Pending): ");
                member.paymentStatus = sc.next();

                while (!MemberValidator.isValidPaymentStatus(member.paymentStatus)) {

                System.out.println("Invalid Payment Status!");

                System.out.print("Enter Payment Status (Paid/Pending): ");
                 member.paymentStatus = sc.next();
}

                System.out.print("Enter Join Date (YYYY-MM-DD): ");
                member.joinDate = sc.next();

                LocalDate joinDate = LocalDate.parse(member.joinDate);

                LocalDate expiryDate = joinDate.plusMonths(1);

                member.expiryDate = expiryDate.toString();

                members.add(member);
                nextMemberId++;
                saveMembers();

                System.out.println("Member Added Successfully!");

            }

            else if (choice == 2) {

                if (members.size() == 0) {
                    System.out.println("No Members Found");
                } else {

                    for (Member m : members) {

                        System.out.println("----------------");
                        System.out.println("ID: " + m.memberId);
                        System.out.println("Name: " + m.memberName);
                        System.out.println("Age: " + m.age);
                        System.out.println("Fee: " + m.monthlyFee);
                        System.out.println("Plan: " + m.plan);
                        System.out.println("Payment Status: " + m.paymentStatus);
                        System.out.println("Join Date: " + m.joinDate);
                        System.out.println("Expiry Date: " + m.expiryDate);
                       
                    }
                }
            }

            else if (choice == 3) {

                System.out.println("Total Members: " + members.size());

            }

            else if (choice == 4) {

               System.out.print("Enter Member ID: ");
               int searchId = sc.nextInt();

                boolean found = false;

                for (Member m : members) {

                    if (m.memberId == searchId) {
                
                        System.out.println("ID: " + m.memberId);
                        System.out.println("Name: " + m.memberName);
                        System.out.println("Age: " + m.age);
                        System.out.println("Fee: " + m.monthlyFee);

                        found = true;
                        break;
                    }
                }
                if (!found){
                     System.out.println("member Not Found: ");
             } 
}
                     
               else if(choice == 5) {
           System.out.print("Enter Member Id To Delete: ");
           int deleteId = sc.nextInt();

            boolean found = false;

          for(int i = 0; i < members.size(); i++) {

        if(members.get(i).memberId == deleteId) {

            members.remove(i);
            found = true;
            saveMembers();

            System.out.println("Member Deleted Successfully!");

            break;
        }
    }

    if (!found) {
        System.out.println("No member found with this ID.");
    }

}
      
          else if(choice == 6) {

    System.out.print("Enter Member Id: ");
    int updateId = sc.nextInt();

    boolean found = false;

    for (Member m : members) {

        if (m.memberId == updateId) {

            System.out.print("Enter New Age: ");
             int newAge = sc.nextInt();

           System.out.print("Enter New Monthly Fee: ");
            double newFee = sc.nextDouble();

            m.age = newAge;
            m.monthlyFee = newFee;
            found = true;
            saveMembers();

            System.out.println("Member Updated Successfully!");
            break;

        }

    }
    if (found == false) {
    System.out.println("Member Not Found");
}      

}

         else if (choice == 8) {

    System.out.print("Enter Member ID: ");
    int renewId = sc.nextInt();

    boolean found = false;

    for (Member m : members) {

        if (m.memberId == renewId) {

            LocalDate expiryDate =
        LocalDate.parse(m.expiryDate);

        LocalDate today = LocalDate.now();

        if (expiryDate.isBefore(today)) {

         expiryDate = today;
}

        expiryDate = expiryDate.plusMonths(1);

        m.expiryDate = expiryDate.toString();

            saveMembers();

            System.out.println("Membership Renewed Successfully!");
            System.out.println("New Expiry Date: " + m.expiryDate);

            found = true;
            break;
        }
    }

    if (found == false) {
        System.out.println("Member Not Found");
    }

}

         else if (choice == 9) {

    System.out.print("Enter Member ID: ");
    int attendanceId = sc.nextInt();

    boolean found = false;

    for (Member m : members) {

        if (m.memberId == attendanceId) {

            Attendance attendance = new Attendance();

            attendance.memberId = attendanceId;
            attendance.date = LocalDate.now().toString();
            attendance.status = "Present";

            attendanceList.add(attendance);
            saveAttendance();

            System.out.println("Attendance Marked Successfully!");

            found = true;
            break;
        }
    }

    if (found == false) {

        System.out.println("Member Not Found");

    }

}  
         
          
             
             else if (choice == 10) {

    if (attendanceList.size() == 0) {

        System.out.println("No Attendance Found");

    } else {

        for (Attendance a : attendanceList) {

            System.out.println("----------------");
            System.out.println("Member ID: " + a.memberId);
            System.out.println("Date: " + a.date);
            System.out.println("Status: " + a.status);

        }
    }

}


        else if (choice == 11) {

    System.out.print("Enter Member ID: ");
    int searchId = sc.nextInt();

    boolean found = false;

    for (Attendance a : attendanceList) {

        if (a.memberId == searchId) {

            System.out.println("----------------");
            System.out.println("Member ID: " + a.memberId);
            System.out.println("Date: " + a.date);
            System.out.println("Status: " + a.status);

            found = true;
        }
    }

    if (found == false) {

        System.out.println("No Attendance Found");

    }

}

      else if (choice == 12) {

    int paidCount = 0;
    int pendingCount = 0;
    double totalRevenue = 0;

    for (Member m : members) {

        if (m.paymentStatus.equalsIgnoreCase("Paid")) {

            paidCount++;

            totalRevenue = totalRevenue + m.monthlyFee;

        } else {

            pendingCount++;

        }
    }

    System.out.println("\n===== PAYMENT REPORT =====");

    System.out.println("Total Members: " + members.size());

    System.out.println("Paid Members: " + paidCount);

    System.out.println("Pending Members: " + pendingCount);

    System.out.println("Total Revenue: " + totalRevenue);

 
}
      else if (choice == 13) {

        showDashboard();

}


else if (choice == 14) {

    Expense expense = new Expense();

    expense.expenseId = expenses.size() + 1;

    System.out.print("Enter Expense Name: ");
    expense.expenseName = sc.next();

    System.out.print("Enter Expense Amount: ");
    expense.amount = sc.nextDouble();

    expenses.add(expense);
    saveExpenses();

    System.out.println("Expense Added Successfully!");

}

    else if (choice == 15) {

    if (expenses.size() == 0) {

        System.out.println("No Expenses Found");

    } else {

        for (Expense e : expenses) {

            System.out.println("----------------");

            System.out.println("ID: " + e.expenseId);

            System.out.println("Name: " + e.expenseName);

            System.out.println("Amount: " + e.amount);
        }
    }

}

  else if (choice == 16) {

    double totalExpenses = 0;

    for (Expense e : expenses) {

        totalExpenses =
                totalExpenses + e.amount;
    }

    System.out.println(
            "Total Expenses: " + totalExpenses
    );

}

else if (choice == 17) {

    System.out.print("Enter Expense ID: ");
    int expenseId = sc.nextInt();

    boolean found = false;

    for (int i = 0; i < expenses.size(); i++) {

        if (expenses.get(i).expenseId == expenseId) {

            expenses.remove(i);

            saveExpenses();

            System.out.println("Expense Deleted Successfully!");

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Expense Not Found");
    }
}

else if (choice == 18) {

    System.out.print("Enter Expense ID: ");

    int expenseId = sc.nextInt();

    boolean found = false;

    for (Expense e : expenses) {

        if (e.expenseId == expenseId) {

            System.out.print("Enter New Expense Name: ");
            e.expenseName = sc.next();

            System.out.print("Enter New Amount: ");
            e.amount = sc.nextDouble();

            saveExpenses();

            System.out.println(
                    "Expense Updated Successfully!"
            );

            found = true;

            break;
        }
    }

    if (!found) {

        System.out.println("Expense Not Found");

    }

}

else if (choice == 19) {

    if (expenses.size() == 0) {

        System.out.println("No Expenses Found");

    } else {

        double totalExpenses = 0;

        Expense highestExpense = expenses.get(0);

        for (Expense e : expenses) {

            totalExpenses =
                    totalExpenses + e.amount;

            if (e.amount > highestExpense.amount) {

                highestExpense = e;
            }
        }

        System.out.println("\n===== EXPENSE REPORT =====");

        System.out.println(
                "Total Expenses: " + totalExpenses
        );

        System.out.println(
                "Highest Expense: "
                        + highestExpense.expenseName
        );

        System.out.println(
                "Highest Amount: "
                        + highestExpense.amount
        );
    }

}

else if (choice == 20) {

    System.out.print("Enter Plan: ");

    String searchPlan = sc.next();

    boolean found = false;

    for (Member m : members) {

        if (m.plan.equalsIgnoreCase(searchPlan)) {

            System.out.println("----------------");

            System.out.println("ID: " + m.memberId);

            System.out.println("Name: " + m.memberName);

            System.out.println("Age: " + m.age);

            System.out.println("Fee: " + m.monthlyFee);

            System.out.println("Plan: " + m.plan);

            found = true;
        }
    }

    if (found == false) {

        System.out.println("No Members Found");
    }

}

else if (choice == 21) {

    System.out.print("Enter Payment Status: ");

    String searchStatus = sc.next();

    boolean found = false;

    for (Member m : members) {

        if (m.paymentStatus.equalsIgnoreCase(searchStatus)) {

            System.out.println("----------------");

            System.out.println("ID: " + m.memberId);

            System.out.println("Name: " + m.memberName);

            System.out.println("Age: " + m.age);

            System.out.println("Fee: " + m.monthlyFee);

            System.out.println("Plan: " + m.plan);

            System.out.println("Payment Status: "
                    + m.paymentStatus);

            found = true;
        }
    }

    if (found == false) {

        System.out.println("No Members Found");
    }

}

else if (choice == 22) {

    int premiumCount = 0;
    int vipCount = 0;
    int basicCount = 0;

    int paidCount = 0;
    int pendingCount = 0;

    for (Member m : members) {

        if (m.plan.equalsIgnoreCase("Premium")) {

            premiumCount++;

        } else if (m.plan.equalsIgnoreCase("VIP")) {

            vipCount++;

        } else if (m.plan.equalsIgnoreCase("Basic")) {

            basicCount++;
        }


        if (m.paymentStatus.equalsIgnoreCase("Paid")) {

            paidCount++;

        } else if (m.paymentStatus.equalsIgnoreCase("Pending")) {

            pendingCount++;
        }
    }


    System.out.println("\n===== MEMBER STATISTICS =====");

    System.out.println("Premium Members: "
            + premiumCount);

    System.out.println("VIP Members: "
            + vipCount);

    System.out.println("Basic Members: "
            + basicCount);

    System.out.println("Paid Members: "
            + paidCount);

    System.out.println("Pending Members: "
            + pendingCount);
}

else if (choice == 23) {

    if (members.size() == 0) {

        System.out.println("No Members Found");

    } else {

        int youngestAge = members.get(0).age;

        int oldestAge = members.get(0).age;

        int totalAge = 0;

        for (Member m : members) {

            if (m.age < youngestAge) {

                youngestAge = m.age;
            }

            if (m.age > oldestAge) {

                oldestAge = m.age;
            }

            totalAge =
                    totalAge + m.age;
        }

        double averageAge =
                (double) totalAge / members.size();

        System.out.println("\n===== AGE STATISTICS =====");

        System.out.println(
                "Youngest Age: " + youngestAge
        );

        System.out.println(
                "Oldest Age: " + oldestAge
        );

        System.out.println(
                "Average Age: " + averageAge
        );
    }

}

else if (choice == 24) {

    int youngCount = 0;
    int adultCount = 0;
    int seniorCount = 0;

    for (Member m : members) {

        if (m.age >= 18 && m.age <= 25) {

            youngCount++;

        } else if (m.age >= 26 && m.age <= 35) {

            adultCount++;

        } else {

            seniorCount++;
        }
    }

    System.out.println("\n===== AGE GROUP STATISTICS =====");

    System.out.println(
            "Young Members (18-25): "
                    + youngCount
    );

    System.out.println(
            "Adult Members (26-35): "
                    + adultCount
    );

    System.out.println(
            "Senior Members (36+): "
                    + seniorCount
    );
}

else if (choice == 25) {

    if (members.size() == 0) {

        System.out.println("No Members Found");

    } else {

        Member highestPayingMember = members.get(0);

        for (Member m : members) {

            if (m.monthlyFee
                    > highestPayingMember.monthlyFee) {

                highestPayingMember = m;
            }
        }

        System.out.println(
                "\n===== HIGHEST PAYING MEMBER ====="
        );

        System.out.println(
                "Member ID: "
                        + highestPayingMember.memberId
        );

        System.out.println(
                "Name: "
                        + highestPayingMember.memberName
        );

        System.out.println(
                "Monthly Fee: "
                        + highestPayingMember.monthlyFee
        );
    }

}

else if (choice == 26) {

    if (members.size() == 0) {

        System.out.println("No Members Found");

    } else {

        Member lowestPayingMember = members.get(0);

        for (Member m : members) {

            if (m.monthlyFee
                    < lowestPayingMember.monthlyFee) {

                lowestPayingMember = m;
            }
        }

        System.out.println(
                "\n===== LOWEST PAYING MEMBER ====="
        );

        System.out.println(
                "Member ID: "
                        + lowestPayingMember.memberId
        );

        System.out.println(
                "Name: "
                        + lowestPayingMember.memberName
        );

        System.out.println(
                "Monthly Fee: "
                        + lowestPayingMember.monthlyFee
        );
    }

}

else if (choice == 27) {

    if (members.size() == 0) {

        System.out.println("No Members Found");

    } else {

        double totalFees = 0;

        for (Member m : members) {

            totalFees =
                    totalFees + m.monthlyFee;
        }

        double averageFee =
                totalFees / members.size();

        System.out.println(
                "\n===== FEE STATISTICS ====="
        );

        System.out.println(
                "Total Fees: " + totalFees
        );

        System.out.println(
                "Average Monthly Fee: "
                        + averageFee
        );
    }

}

else if (choice == 28) {

    LocalDate today = LocalDate.now();

    boolean found = false;

    System.out.println("\n===== EXPIRED MEMBERS =====");

    for (Member m : members) {

        LocalDate expiryDate =
                LocalDate.parse(m.expiryDate);

        if (expiryDate.isBefore(today)) {

            System.out.println("----------------");

            System.out.println("ID: "
                    + m.memberId);

            System.out.println("Name: "
                    + m.memberName);

            System.out.println("Expiry Date: "
                    + m.expiryDate);

            found = true;
        }
    }

    if (found == false) {

        System.out.println("No Expired Members");
    }

}

else if (choice == 29) {

    LocalDate today = LocalDate.now();

    boolean found = false;

    System.out.println("\n===== ACTIVE MEMBERS =====");

    for (Member m : members) {

        LocalDate expiryDate =
                LocalDate.parse(m.expiryDate);

        if (expiryDate.isAfter(today)) {

            System.out.println("----------------");

            System.out.println("ID: "
                    + m.memberId);

            System.out.println("Name: "
                    + m.memberName);

            System.out.println("Expiry Date: "
                    + m.expiryDate);

            found = true;
        }
    }

    if (found == false) {

        System.out.println("No Active Members");
    }

}

else if (choice == 30) {

    LocalDate today = LocalDate.now();

    int activeCount = 0;
    int expiredCount = 0;

    for (Member m : members) {

        LocalDate expiryDate =
                LocalDate.parse(m.expiryDate);

        if (expiryDate.isAfter(today)) {

            activeCount++;

        } else {

            expiredCount++;
        }
    }

    System.out.println("\n===== MEMBERSHIP STATUS =====");

    System.out.println(
            "Active Members: " + activeCount
    );

    System.out.println(
            "Expired Members: " + expiredCount
    );

}

else if (choice == 31) {

    LocalDate today = LocalDate.now();

    LocalDate alertDate =
            today.plusDays(30);

    boolean found = false;

    System.out.println("\n===== EXPIRY ALERT =====");

    for (Member m : members) {

        LocalDate expiryDate =
                LocalDate.parse(m.expiryDate);

        if (expiryDate.isAfter(today)
                && !expiryDate.isAfter(alertDate)) {

            long daysRemaining =
                    ChronoUnit.DAYS.between(
                            today,
                            expiryDate
                    );

            System.out.println("----------------");

            System.out.println("ID: "
                    + m.memberId);

            System.out.println("Name: "
                    + m.memberName);

            System.out.println("Expiry Date: "
                    + m.expiryDate);

            System.out.println("Days Remaining: "
                    + daysRemaining);

            found = true;
        }
    }

    if (found == false) {

        System.out.println(
                "No Memberships Expiring Soon"
        );
    }

}

else if (choice == 32) {

    System.out.print("Enter Phone Number: ");

    String searchPhone = sc.next();

    while (!PhoneValidator.isValid(searchPhone)) {

    System.out.println("Invalid Phone Number!");

    System.out.print("Enter 10 Digit Phone Number: ");

    searchPhone = sc.next();
}

    boolean found = false;

    System.out.println("\n===== MEMBER DETAILS =====");

    for (Member m : members) {

        if (m.phoneNumber.equals(searchPhone)) {

            System.out.println("----------------");

            System.out.println("ID: "
                    + m.memberId);

            System.out.println("Name: "
                    + m.memberName);

            System.out.println("Phone: "
                    + m.phoneNumber);

            System.out.println("Age: "
                    + m.age);

            System.out.println("Monthly Fee: "
                    + m.monthlyFee);

            System.out.println("Plan: "
                    + m.plan);

            System.out.println("Payment Status: "
                    + m.paymentStatus);

            System.out.println("Join Date: "
                    + m.joinDate);

            System.out.println("Expiry Date: "
                    + m.expiryDate);

            found = true;

            break;
        }
    }

    if (found == false) {

        System.out.println("Member Not Found");
    }

}


                else if (choice == 7) {

                System.out.println("Good Bye!");
                break;

            }

            else {

                System.out.println("Invalid Choice");

            }
        }

        sc.close();
    }

    public static void saveMembers() {

    try {

        FileWriter writer = new FileWriter("members.txt");

        for (Member m : members) {

            writer.write(
                m.memberId + "," +
                m.memberName + "," +
                m.phoneNumber + "," +
                m.age + "," +
                m.monthlyFee + "," +
                m.plan + "," +
                m.paymentStatus + "," +
                m.joinDate + "," +
                m.expiryDate + "\n"
            );
        }

        writer.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }

}   // <-- This closes saveMembers()


public static void saveAttendance() {

    try {

        FileWriter writer = new FileWriter("attendance.txt");

        for (Attendance a : attendanceList) {

            writer.write(
                a.memberId + "," +
                a.date + "," +
                a.status + "\n"
            );
        }

        writer.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }

}

public static void loadAttendance() {

    try {

        FileReader fileReader =
                new FileReader("attendance.txt");

        BufferedReader reader =
                new BufferedReader(fileReader);

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            Attendance attendance = new Attendance();

            attendance.memberId =
                    Integer.parseInt(data[0]);

            attendance.date = data[1];

            attendance.status = data[2];

            attendanceList.add(attendance);
        }

        reader.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }

}

public static void loadMembers() {

    try {

        FileReader fileReader = new FileReader("members.txt");
        BufferedReader reader = new BufferedReader(fileReader);

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            Member member = new Member();

           member.memberId = Integer.parseInt(data[0]);
           member.memberName = data[1];
           member.phoneNumber = data[2];
           member.age = Integer.parseInt(data[3]);
           member.monthlyFee = Double.parseDouble(data[4]);
           member.plan = data[5];
           member.paymentStatus = data[6];
           member.joinDate = data[7];
           member.expiryDate = data[8];

           members.add(member);
            

            if (member.memberId >= nextMemberId) {
              nextMemberId = member.memberId + 1;
}

        }

        reader.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }
}

        public static void loadExpenses() {

    try {

        FileReader fileReader =
                new FileReader("expenses.txt");

        BufferedReader reader =
                new BufferedReader(fileReader);

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            Expense expense = new Expense();

            expense.expenseId =
                    Integer.parseInt(data[0]);

            expense.expenseName = data[1];

            expense.amount =
                    Double.parseDouble(data[2]);

            expenses.add(expense);
        }

        reader.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }
}
    public static boolean login(Scanner sc) {

        int attempts = 3;

        while (attempts > 0) {

    System.out.print("Enter Username: ");
    String username = sc.next();

    System.out.print("Enter Password: ");
    String password = sc.next();

    if (username.equals("admin") && password.equals("1234")) {
        System.out.println("Login Successful!");
        return true;
    } else {
         attempts--;
        System.out.println("Invalid Username or Password!");
        System.out.println("Attempts Left: " + attempts);
    }

        }
        return false;

}

public static void showDashboard() {

    int paidCount = 0;
    int pendingCount = 0;
    double totalRevenue = 0;
    double totalExpenses = 0;

    for (Member m : members) {

        if (m.paymentStatus.equalsIgnoreCase("Paid")) {

            paidCount++;

            totalRevenue =
                    totalRevenue + m.monthlyFee;

        } else {

            pendingCount++;
        }

    }

    for (Expense e : expenses) {

        totalExpenses =
                totalExpenses + e.amount;
    }

    double netProfit =
            totalRevenue - totalExpenses;

    System.out.println("\n===== GYM DASHBOARD =====");

    System.out.println("Total Members: "
            + members.size());

    System.out.println("Paid Members: "
            + paidCount);

    System.out.println("Pending Members: "
            + pendingCount);

    System.out.println("Total Revenue: "
            + totalRevenue);

    System.out.println("Total Expenses: "
            + totalExpenses);

    System.out.println("Net Profit: "
            + netProfit);

    System.out.println("Total Attendance: "
            + attendanceList.size());

}


public static void saveExpenses() {

    try {

        FileWriter writer =
                new FileWriter("expenses.txt");

        for (Expense e : expenses) {

            writer.write(
                e.expenseId + "," +
                e.expenseName + "," +
                e.amount + "\n"
            );
        }

        writer.close();

    } catch (IOException e) {

        System.out.println("Something went wrong!");

    }
}

}