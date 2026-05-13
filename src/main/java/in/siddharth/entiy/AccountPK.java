package in.siddharth.entiy;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class AccountPK {

	private Integer accNum;
	private String accType;
}
