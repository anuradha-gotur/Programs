package Single_ton_class;

public class aadharCard
{
	public static aadharCard a=null;
 public   long  AadharCardNo;
 public   String name;
 public int age;
 public    String gender;
 public String address;
 
 private aadharCard(long aadharCardNo, String name, int age, String gender, String address) {
	this.AadharCardNo = aadharCardNo;
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.address = address;
	display();
}
 public static void AadharCardObject()
 {
	 if(a==null)
	 {
		 a=new aadharCard(56768798799898l,"anu",23,"female","hyd");
		 System.out.println("AdharCard is created with AadharCardNo:"+a.AadharCardNo);
	 }
	 else {
		 System.out.println("AdharCard object is alreday created");
	 }
 }
 public void display()
 {
	 System.out.println("AadharCardNo:"+AadharCardNo);
	 System.out.println("name:"+name);
	 System.out.println("age"+age);
	 System.out.println("gender:"+gender);
	 System.out.println("address:"+address);
	 
 }
}
