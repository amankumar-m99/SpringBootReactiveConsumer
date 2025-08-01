package indeedcoder.springbootreactiveconsumer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {

	private String id; //primary key would be auto-provided by mongo
	private Integer pId;
	private String name;

}
