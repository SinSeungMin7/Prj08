package ex02;

import java.util.Scanner;


//모든기능은 class에 구현한다.
/*
100,사나,20110101,300.0,10
200,모모,20120301,270.0,20      
300,정연,20091003,250.0,30      
400,나연,20110105,220.0,40      
500,미나,20180401,170.0,60      
600,쯔위,20150801,200.0,50      
*/
interface Ipo {
	void input();
	void process();
	void output();
}

class Prodvo {
//입력data : 사번,이름,입사일,월급,부서번호
	// Field
	private int     num;  // 사번
	private String name;  // 이름
	private int    dday;  // 입사일
	private double   mm;  // 월급
	private String bnum;  // 부서번호
	
//출력     : 사번,이름,입사일,월급,보너스,수령액,부서명
	private double bonus; // 보너스
	private double bbm;   // 수령액
	private String bm;    // 부서명
	
	// 생성자 constructor
	public Prodvo(int num, String name, int dday, double mm, String bnum) {
		super();
		this.num = num;
		this.name = name;
		this.dday = dday;
		this.mm = mm;
		this.bnum = bnum;
	}
	// getter
	public int getNum() {
		return num;
	}

	public String getName() {
		return name;
	}

	public int getDday() {
		return dday;
	}

	public double getMm() {
		return mm;
	}

	public String getBnum() {
		return bnum;
	}

	public double getBonus() {
		return bonus;
	}

	public double getBbm() {
		return bbm;
	}

	public String getBm() {
		return bm;
	}
	// Setter
	public void setNum(int num) {
		this.num = num;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDday(int dday) {
		this.dday = dday;
	}
	public void setMm(double mm) {
		this.mm = mm;
	}
	public void setBnum(String bnum) {
		this.bnum = bnum;
	}
	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
	public void setBbm(double bbm) {
		this.bbm = bbm;
	}
	public void setBm(String bm) {
		this.bm = bm;
	}
	// ToString
	@Override
	public String toString() {
		return "Prodvo [num=" + num + ", name=" + name + ", dday=" + dday + ", money=" + mm + ", bnum=" + bnum
				+ ", bonus=" + bonus + ", bbm=" + bbm + ", bm=" + bm + "]";
	}
	
}

class Product implements Ipo {
	
	private Prodvo p;
	
	@Override
	public void input() {
//입력data
//사번,이름,입사일,월급,부서번호
		Scanner in = new Scanner(System.in);
		
		System.out.println("사번,이름,입사일,월급,부서번호");
		String line = in.nextLine();
		String[] li = line.trim().split(",");
		
		int num     = Integer.parseInt( li[0].trim() );
		String name = li[1].trim();
		int dday    = Integer.parseInt( li[2].trim() );
		Double mm   = Double.parseDouble( li[3].trim() );
		String bm   = li[4].trim();
		
		p = new Prodvo( num, name, dday, mm, bm);
	//	System.out.println( p );
	}
	
	@Override
	public void process() {
		// 부서명   =  10:인사,20:자재,30:총무,40:연구개발,50:생산,60:서비스
		// bnum -> bm
		String bnum = p.getBnum();
		String bm = "";
		
		switch ( bnum ) {
		case "10": bm = "인사";    break;
		case "20": bm = "자재";    break;
		case "30": bm = "총무";    break;
		case "40": bm = "연구개발"; break;
		case "50": bm = "생산";    break;
		case "60": bm = "서비스";   break;
			default:
			throw new IllegalArgumentException("Unexpected value: " +  bnum );
		}
		p.setBm(bm);
//보너스   =  근무연수에 따라 월급의 0.5% 로 계산한다   
		// 2026 - 현재연차(dday)/10000 : 이유 -> int라 정수만 저장하기 때문에 10000 으로 나누면 연도만 남기 때문
		int wyear = 2026 - (p.getDday()/10000);
		p.setBonus(wyear * p.getMm()*0.005); 
//수령액   =  월급 + 보너스
		p.setBbm( p.getMm()+p.getBonus() );
	}
	
	@Override
	public void output() {
//금액은 소수이하 두자리로 반올림 = %.2f
//		System.out.println(p);
		
		String title = ("사번,  이름,  입사일,     월급,   보너스,  수령액,  부서명");
		String fmt   = ("%d   %s  %d  %.2f  %.2f  %.2f   %s ");
		System.out.println(title);
		System.out.printf(fmt, p.getNum(), p.getName(), p.getDday(), p.getMm(), p.getBonus(), p.getBbm(), p.getBm());
	}
	
}


public class TestImployee {

	public static void main(String[] args) {
		//입력 1줄 -> 결과 1줄
		Product p = new Product();
		p.input();
		p.process();
		p.output();

	}

}
