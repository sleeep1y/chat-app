package uz.pdp.forLesson.for4_7;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class EmployeeForE implements Externalizable {

    private String fullName;

    private String age;

    private String phoneNumber;

    public EmployeeForE(){}

    public EmployeeForE(String fullName, String age, String phoneNumber) {
        this.fullName = fullName;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(fullName);
        out.writeObject(age);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        fullName = (String) in.readObject();
        age = (String) in.readObject();
    }

    @Override
    public String toString() {
        return "EmployeeForE{" +
                "fullName='" + fullName + '\'' +
                ", age='" + age + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
