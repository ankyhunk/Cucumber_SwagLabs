package ankuragupta.swaglabs.data;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public static List<PurchaseOrder> getPurchaseOrders() throws IOException {
		File file = new File(System.getProperty("user.dir")
				+ "/src/test/java/ankuragupta/swaglabs/data/PurchaseOrder.json");
		return new ObjectMapper().readValue(file, new TypeReference<List<PurchaseOrder>>() {});
	}
}