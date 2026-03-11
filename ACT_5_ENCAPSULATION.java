package ENCAPSULATION_JAVA;


public class ACT_5_ENCAPSULATION {
	
	public static void main(String[]args)
	{
		Circle Radius=new Circle();
		Radius.setRadius(16);//Set the value of the radius
		System.out.println("The radius is: "+ Radius.getRadius()+"\nThe calculatedArea is: "+Radius.calculateArea()+"\nThe calculatedPerimeter is: "+Radius.calculatePerimeter());
	
	
	}
	
	
	
  public static class Circle

{
	private double Radius; 
	
	//GETTER
	public double getRadius()
	{
		
		return Radius;
		
	}
	//SETTER
	public void setRadius(double newRadius)
	{
		this.Radius=newRadius;
	}
	
	public double calculateArea()
	{
		
	return Math.PI*(Radius*Radius);
		
		
	}
	
	public double calculatePerimeter()
	{
		
		return 2*Math.PI*Radius;
		
	}
	
	
	
	
}
	
	
	
	
}
