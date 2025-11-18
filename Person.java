import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.xml.crypto.Data;
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Person {
    private int id;
    private String name;
    private String lastName;
    private Data birthdate;
    private String email;
    private String phone;
}
