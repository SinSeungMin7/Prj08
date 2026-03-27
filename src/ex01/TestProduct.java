package ex01;

import java.util.Scanner;

/* csv format- commprivate String seperator variable // 한줄이 콤마로 되어있는
1,P01,10,1250.0
2,P02,15,2000.0
3,P03,30,1500.0
5,P04,25,2000.0
4,P05,28,1900.0
*/
  // P01:새우깡, P02:빅파이, P03:짱구, P04:초코파이, P05:수박맛초코파이

interface Ipo {
	void input();
	void process();
	void output();
}

// Datprivate String 담당 클래스 1,P01,10,1250.0
// DTO : Datprivate String Transfer Object - 순수 data
// VO : Value Object          - 가공 data
class ProdVo{
	// 입력:번호,제품코드,수량,단가
	// num, pcode, amount, price
	// Field
	private int      num;
	private String pcode;
	private int   amount;
	private double price;
	
	// 출력:번호,제품명,수량,단가,금액(수량*단가)
	// num, pname, amount, price, kum
	private String pname;
	private double   kum;
	
	//생성자 Constructor  입력 받을것만
	public ProdVo(int num, String pcode, int amount, double price) {
		super();
		this.num = num;
		this.pcode = pcode;
		this.amount = amount;
		this.price = price;
	}
	
	// getter / setter 작업. 단축키 : alt + shift + s 이용  		
	public int getNum() {
		return num;
	}
	
	public String getPcode() {
		return pcode;
	}
	
	public int getAmount() {
		return amount;
	}
	
	public double getPrice() {
		return price;
	}
	
	public String getPname() {
		return pname;
	}
	
	public double getKum() {
		return kum;
	}
	
	public void setNum(int num) {
		this.num = num;
	}
	
	public void setPcode(String pcode) {
		this.pcode = pcode;
	}
	
	public void setAmount(int amount) {
		this.amount = amount;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setPname(String pname) {
		this.pname = pname;
	}
	
	public void setKum(double kum) {
		this.kum = kum;
	}
	
	// toString
	@Override
	public String toString() {
		return "ProdVo [num=" + num + ", pcode=" + pcode + ", amount=" + amount + ", price=" + price + ", pname="
				+ pname + ", kum=" + kum + "]";
	}

		
}

// 업무를 처리하는 class
class Product implements Ipo {
	
	private ProdVo p;
	
	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력:번호,제품코드,수량,단가");
		String line  = in.nextLine();
		String[] li  = line.trim().split(","); // 배열을 , 기준으로 나눠 저장한다, trim(): 앞뒤공백제거
		int    num   = Integer.parseInt( li[0].trim() );
		           // Integer.parseInt : 문자열을 기본 정수형으로 변환시켜주는것 String -> int 로
		String pcode = li[1].trim(); // 문자열이기 때문에 정수로 바꿀필요없다
		int   amount = Integer.parseInt( li[2].trim() ); 
		                        // 정수기때문에 문자열로 변환
		double price = Double.parseDouble( li[3].trim() ); 
			 // 문자열을 double 로 double 이기에 Double.parseDouble로
		
		p = new ProdVo( num, pcode, amount, price );
		System.out.println(p);
		
	}
	
	@Override
	public void process() {
		// pcode -> pname 
		// P01:새우깡, P02:빅파이, P03:짱구, P04:초코파이, P05:수박맛초코파이
		String pcode = p.getPcode().toUpperCase(); // 오른쪽 get 왼쪽 set 웬만하면
		String pname = "";
		
		switch (pcode) {
		case "P01": pname = "세우깡";      break;
		case "P02": pname = "빅파이";      break;
		case "P03": pname = "짱구";       break;
		case "P04": pname = "초코파이";    break;
		case "P05": pname = "수박맛오예스"; break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + pcode);
				
		}
		p.setPname(pname);
		
		// kum = amount * price
		p.setKum(p.getAmount() * p.getPrice());

	}
	
	@Override
	public void output() {
		// 출력:번호,제품명,수량,단가,금액(수량*단가)
		// num, pname, amount, price, kum
		System.out.println(p);
		
		String title = "번호,  제품명,   수량,  단가,  금액(수량*단가)";
		String fmt   = " %d  %s  %d   %.2f   %.2f";
		System.out.println(title);
		System.out.printf(fmt,
				p.getNum(), p.getPname(), p.getAmount(), p.getPrice(), p.getKum());
	}
	
}


public class TestProduct {

	public static void main(String[] args) {
		Product p = new Product();
		p.input();
		p.process();
		p.output();
	}

}
