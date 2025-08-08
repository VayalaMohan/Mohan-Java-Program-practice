package Strings;

import java.util.Objects;

public class Employee {
    public Employee(int i, String chandu) {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return EmpId == employee.EmpId && Objects.equals(EmpName, employee.EmpName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(EmpId, EmpName);
    }

    public int getEmpId() {
        return EmpId;
    }

    public void setEmpId(int empId) {
        EmpId = empId;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }

    public int EmpId;
    public String EmpName;
}
