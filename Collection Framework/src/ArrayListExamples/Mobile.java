package ArrayListExamples;

public class Mobile {
       private String brand;
       private String color;
       private Double price;
       
	public Mobile(String brand, String color, Double price) {
		super();
		this.brand = brand;
		this.color = color;
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
       
       
}
