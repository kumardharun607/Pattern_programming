import java.util.*;
class dummy 
{
	/*static Scanner sc=new Scanner(System.in);
	----------Recursion Parallel tables--------------
	static int l=1;
	public static void main(String[] args) 
	{
		System.out.println("Enter a number:");
				int s=sc.nextInt();

				System.out.println("Enter a number:");

		int e=sc.nextInt();
		tables(s,e,s);
		
	}
	public static void tables(int s,int e,int temp)
	{
		if (l<=10)
		{
		
		while(s<=e)
		{
			System.out.print(s+"*"+l+"="+s*l+"\t");
			s++;
			
		}
		l++;
		System.out.println();
		tables(temp,e,temp);
		}
	}
	-------------------------------------------------------------
	*/
	
	/*----------Recursion Parallel tables--------------
	
	public static void main(String[]args)
	{
		
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		int n1=0,n2=1,n3=0;
		fibo(n,n1,n2,n3);
	}
	public static void fibo(int n,int n1,int n2,int n3)
	{
		if (n>0)
		{
			n1=n2;
			n2=n3;
			n3=n1+n2;
			System.out.print(n3+"\t");
			n--;
			fibo(n,n1,n2,n3);
		}
	}
	
	-------------------------------------------------------------
	*/
	
	/*----------Recursion Factorial--------------
	static int fact=1;
	public static void main(String[]args)
	{
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		System.out.println(fact(n));
		
	}
	public static int fact(int n)
	{
		if (n>=2)
		{
			fact=fact*n;
			n--;
			fact(n);
			
		}
		return (fact);
		
	}
	
	-------------------------------------------------------------
	
	
	public static void main(String[]args)
	{
		String s[]={"flower","flow","flight"};
		Arrays.sort(s);
		String s1=s[0];
				String s2=s[s.length-1];
				String ans="";
		for (int i=0;i<s1.length() ;i++ )
		{
			char a=s1.charAt(i);
			char b=s2.charAt(i);
			if (a!=b)
			{
				System.out.println(ans);
				return;
			}
			else
			{
				ans+=a;
			}

		}

	

		
		
	}
	
	private String name;
	private int age;
	
	private dummy(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	public String getname()
	{
		return name;
	}
	
	public void setname(String name)
	{
		this.name=name;
		System.out.println("Name changed successfully");
	}
	public int getage()
	{
		return age;
	}
	public void setage(int age)
	{
		this.age=age;
		System.out.println("Age changed successfully");
	}
	
	
	public void details()
	{
		System.out.println("Name:"+name);
	    System.out.println("age:"+age);
	}
	public static dummy objgen(String name,int age)
	{
		return new dummy(name,age);
	}*/
	public static void main(String []args)
	{
		/*dummy d1=dummy.objgen("Dhaneesh",18);
		d1.details();
		d1.setname("Dharun");
		d1.setage(20);
		System.out.println("Name:"+d1.getname());
		System.out.println("Age:"+d1.getage());*/
		
		/*-------------Merging the two sorted array-------------
		int a[]={1,5,8,10};
		int b[]={2,3,4,6,7,9};
		int res[]=new int[a.length+b.length];
		int l=0,r=0,x=0;
		while ( r<b.length && l<a.length)
		{
			if (a[l]<b[r])
			{
				res[x]=a[l];
				l++;
				x++;
			}
			else
				res[x++]=b[r++];
			
		}
		while(l<a.length){
			res[x++]=a[l++];
		}
		while(r<b.length){
			res[x++]=b[r++];
		}
		System.out.println(Arrays.toString(res));
		--------------------------------------------------------------*/
		int a[]={6,3,7,9,8,8,8,3,4,0};
		int n=3;
		System.out.println("Array:"+Arrays.toString(a));
		for (int i=1;i<=n ;i++ )
		{
			int last=a[a.length-1];
			for (int j=a.length-1;j>0 ;j-- )
			{
				a[j]=a[j-1];
			}
			a[0]=last;
		}
		System.out.println("Array:"+Arrays.toString(a));
	}
		
	



		
		
}
