
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.xml.crypto.Data;
@Getter
@Setter
@SuperBuilder
public class Student extends Person {
    private String group;
    private Tutor tutor;
}

