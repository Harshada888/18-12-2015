package divisible;

public class div {
int num=20;
void method() {
    if(num%3==0 && num%5!=0 )
	{
		System.out.println("FIZZ");
	}
	else if(num%5==0 && num%3!=0)
	{
		System.out.println("BUZZ");
	}
	else if(num%3==0 && num%5==0)
	{
		System.out.println("FIZZBUZZ");	
	}
	else
	{
		System.out.println("number is not divisible by 3,5,or both");	
	}
}
}