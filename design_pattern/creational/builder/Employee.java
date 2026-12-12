package creational.builder;

public class Employee {

    String name;
    String email;
    String phoneNumber;
    Integer age;
    String empId;
    String address;
    Integer experience;

    private Employee(Builder builder)
    {
        this.name = builder.name;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.age = builder.age;
        this.empId = builder.empId;
        this.address = builder.address;
        this.experience = builder.experience;
    }


    public static class Builder
    {
        private String name;
        private String email;
        private String phoneNumber;
        private Integer age;
        private String empId;
        private String address;
        private Integer experience;

        public Builder(String name, String email)
        {
            this.name = name;
            this.email = email;
        }

        public Builder phoneNumber(String phone)
        {
            this.phoneNumber = phone;
            return this;
        }

        public Builder age(Integer age)
        {
            this.age = age;
            return this;
        }

        public Builder empId(String empId)
        {
            this.empId = empId;
            return this;
        }

        public Builder address(String address)
        {
            this.address = address;
            return this;
        }

        public Builder experience(Integer exp)
        {
            this.experience = exp;
            return this;
        }

        public Employee build()
        {
            return new Employee(this);
        }



    }




}
