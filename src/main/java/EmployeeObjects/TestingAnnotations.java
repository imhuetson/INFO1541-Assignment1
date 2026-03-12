package EmployeeObjects;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class TestingAnnotations {

    public static void main(String[] args) throws Exception {

        HourlyEmployee hourly = new HourlyEmployee("Tony","Stark",5749,"Service","Lead Service Manager",32.85);
        SalaryEmployee salary = new SalaryEmployee("Steve","Rodgers",3781,"Sales","Manager",64325);
        CommissionEmployee commission = new CommissionEmployee("Clint","Barton",6847,"Sales","Customer Representative",.0265);

        Object[] employees = {hourly, salary, commission};

        int count = 0;

        for(Object emp : employees) {

            Class<?> c = emp.getClass();

            if(c.isAnnotationPresent(EmployeeType.class)) {
                count++;
            }

            // check fields
            for(Field f : c.getDeclaredFields()) {

                if(f.isAnnotationPresent(PayRate.class)) {
                    f.setAccessible(true);
                    Object value = f.get(emp);

                    System.out.println("Employee pay rate: $" + value);
                }
            }

            // check methods
            for(Method m : c.getDeclaredMethods()) {

                if(m.isAnnotationPresent(WeeklyPayCalculator.class)) {

                    Object result = m.invoke(emp);
                    System.out.println("Weekly Pay: $" + result);
                }
            }
        }

        System.out.println("You have " + count + " employee types");

    }
}