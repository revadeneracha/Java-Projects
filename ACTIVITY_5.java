package ENCAPSULATION;


public class ACTIVITY_5 {
	
	public static void main(String[]args)
{
		displaytop();
		Circle Radius=new Circle();
		Radius.setRadius(10);//Set the value of the radius
		System.out.println("\n\n\t\t\t\t\t\t\t\t\t\tThe radius is: "+ Radius.getRadius()+"\n\n\t\t\t\t\t\t\t\t\t\tThe calculatedArea is: "+Radius.calculateArea()+"\n\n\t\t\t\t\t\t\t\t\t\tThe calculatedPerimeter is: "+Radius.calculatePerimeter()+"\n");
		displaybottom();
	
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
	//METHOD THAT RETURN CALCULATED AREA
	public double calculateArea()
{
	return Math.PI*(Radius*Radius);
}
	//METHOD THAT RETURN CALCULATED PERIMETER
	public double calculatePerimeter()
{
		return 2*Math.PI*Radius;
}
	
	
	
	
}
  //FOR DISPLAY
  public static void displaytop()

	{
	  System.out.println("\n\t\t\t\t\t\t\t\t\t\tCPE05: OBJECT ORIENTED PROGRAMMING ");
		System.out.println("\n\t\t\t\t\t\t\t\t\t\t   Activity 5: Encapsulation\n");
	for (int rows=0; rows<=20;rows++)
			System.out.print("==================");	
	}
  
  public static void displaybottom()

	{
	for (int rows=0; rows<=20;rows++)
			System.out.print("==================");	
	}
	
	
	
}
	


