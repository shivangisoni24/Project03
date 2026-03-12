package in.co.rays.project_3.dto;

import java.util.Date;

public class SupplierDTO extends BaseDTO {

	private String supplierName;
	private String mobileNumber;
	private String city;
	private Date shippingDate;

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Date getShippingDate() {
		return shippingDate;
	}

	public void setShippingDate(Date shippingDate) {
		this.shippingDate = shippingDate;
	}

	@Override
	public String getKey() {
		return id != null ? id.toString() : "";
	}

	@Override
	public String getValue() {
		return supplierName;
	}
}
