package JavaBasics.JavaFundamentals_Yousuf.day1_basics;

public class AreaCalculator {

	public static void main(String[] args) {
		//circle, square, rectangle
		//circle
		int radius;
		double pi=3.14, area;
		
		radius =5;
		area=pi*radius*radius;
		System.out.println("area of circle: "+area);
		
		//square
		int side=4;
		int SqArea=side*side;
		System.out.println("area of square: "+SqArea);
		
		//rectangle
		int width=4;
		int height=6;
		int RecArea= width*height;
		System.out.println("area of rectangle: "+RecArea);
		
		
		

	}

}
