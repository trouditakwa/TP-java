package tpjava2;

public class Complex {
	private double re;
	private double im;
	
	Complex (double re, double im)
	{
	this.re = re;
	this.im = im;
	}
	
	String info()
	{
	return ("<re:"+re+",im:"+im+">");
	}
	
	Complex produit (Complex z1)
	{
	Complex z = new Complex (0, 0);
	z.re = re*z1.re-im*z1.im;
	z.im = re*z1.im + im*z1.re;
	return (z);
	}
	
	static Complex produit (Complex z1, Complex z2)
	{
	Complex z = new Complex (0, 0);
	z.re = z1.re*z2.re-z1.im*z2.im;
	z.im = z1.re*z2.im + z1.im*z2.re;
	return (z);
	}
}


