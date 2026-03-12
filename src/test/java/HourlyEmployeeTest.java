import EmployeeObjects.HourlyEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HourlyEmployeeTest {

    HourlyEmployee emp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager", 32.85);

    @Test
    void testIncreaseHours(){

        emp.increaseHours(16);
        assertEquals(16, emp.getHoursWorked());

        // shouldn't add
        emp.increaseHours(-4);
        assertEquals(16, emp.getHoursWorked());

    }

    @Test
    void testAnnualRaise(){

        emp.annualRaise();
        assertEquals(34.49, emp.getWage(), 0.01);

    }

    @Test
    void testCalculateWeeklyPay(){

        // case 1 - 35 hours | no overtime
        emp.increaseHours(35);
        assertEquals(1149.75, emp.calculateWeeklyPay(), 0.01);

        // case 2 - 45 hours | overtime
        // resets employee
        emp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager", 32.85);

        emp.increaseHours(45);
        assertEquals(1560.38, emp.calculateWeeklyPay(), 0.01);

    }

}
