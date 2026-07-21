public class Member {

    int memberId;
    String memberName;
    String phoneNumber;
    int age;
    double monthlyFee;
    String plan;
    String paymentStatus;
    String joinDate;
    String expiryDate;

    // Default Constructor
    public Member() {

    }

    // Parameterized Constructor
    public Member(int memberId, String memberName, int age,
                  double monthlyFee, String plan,
                  String paymentStatus, String joinDate,
                  String expiryDate) {

        this.memberId = memberId;
        this.memberName = memberName;
        this.age = age;
        this.monthlyFee = monthlyFee;
        this.plan = plan;
        this.paymentStatus = paymentStatus;
        this.joinDate = joinDate;
        this.expiryDate = expiryDate;
    }
}