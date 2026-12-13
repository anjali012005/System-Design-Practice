class Employee {
    private final String emplId;
    private final String name;
    private String email;
    private String department;

    private Employee(Builder builder){
        this.emplId = builder.emplId;
        this.name = builder.name;   
        this.email = builder.email; 
        this.department = builder.department;   
    }

    public String getEmplId() {
        return emplId;
    }

    static class Builder {
        private String emplId;
        private String name;
        private String email;
        private String department;

        Builder(String emplId, String name){
            this.emplId = emplId;
            this.name = name;
        }   

        Builder email(String email){
            this.email = email;
            return this;
        }  
        
        Builder department(String department){
            this.department = department;
            return this;
        }

        Employee build(){
            return new Employee(this);
        }

    }
}


public class Main{
    public static void main(String[] args) {
        Employee employee = new Employee.Builder("E001", "Anjali")
                .email("anjali@example.com")
                .department("Engineering")
                .build();

        System.out.println("Employee ID: " + employee.getEmplId());
    }
}