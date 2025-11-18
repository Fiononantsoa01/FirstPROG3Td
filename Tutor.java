import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.xml.crypto.Data;
@Getter
@Setter
@SuperBuilder
public class Tutor extends Person {
    private String description;

}
