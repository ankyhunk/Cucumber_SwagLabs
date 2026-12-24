package ankuragupta.swaglabs.data;

import java.util.List;

public class PurchaseOrder {
	private String email;
	private String password;
	private List<String> productName;

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }

	public List<String> getProductName() { return productName; }
	public void setProductName(List<String> productName) { this.productName = productName; }

	@Override
	public String toString() { return email + " -> " + productName; }
}