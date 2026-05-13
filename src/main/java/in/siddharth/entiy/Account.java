package in.siddharth.entiy;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Account {

	private String holderName;
	private String branch;
	
	@EmbeddedId
	private AccountPK AccountPK;
}
