package interview;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Transcation{
	private int cid;
	private long tAmount;
	private LocalDate tDate;
	
	
	public Transcation(int cid, long tAmount, LocalDate date) {
		super();
		this.cid = cid;
		this.tAmount = tAmount;
		this.tDate = date;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public long gettAmount() {
		return tAmount;
	}
	public void settAmount(long tAmount) {
		this.tAmount = tAmount;
	}
	public LocalDate gettDate() {
		return tDate;
	}
	public void settDate(LocalDate tDate) {
		this.tDate = tDate;
	}
	@Override
	public String toString() {
		return "Transcation [cid=" + cid + ", tAmount=" + tAmount + ", tDate=" + tDate + "]";
	}
	
	
	
}

public class Test7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//merge two list of integer and remove duplicate using java 8 stream
		//find top 5 customers having maximum txn amount each day for last 5 days.
		List<Transcation> list=new ArrayList<>();
		Transcation tr1=new Transcation(1,1000,LocalDate.of(2025, 11, 01));
		Transcation tr2=new Transcation(1,2000,LocalDate.of(2025, 11, 02));
		Transcation tr3=new Transcation(3,1000,LocalDate.of(2025, 11, 03));
		Transcation tr4=new Transcation(3,3000,LocalDate.of(2025, 11, 01));
		Transcation tr5=new Transcation(3,5000,LocalDate.of(2025, 11, 02));
		Transcation tr6=new Transcation(4,7000,LocalDate.of(2025, 11, 03));
		Transcation tr7=new Transcation(4,8000,LocalDate.of(2025, 11, 03));
		Transcation tr8=new Transcation(4,9000,LocalDate.of(2025, 11, 02));
		list=List.of(tr1,tr2,tr3,tr4,tr5,tr6,tr7,tr8);
		
		list.stream().collect(Collectors.groupingBy(Transcation::gettDate))
		.forEach((date,txns)->{
			System.out.println(date +" "+ txns );
			
			//sum of amount for a date
			long amount=txns.stream().mapToLong(Transcation::gettAmount).sum();
			System.out.println(date + "  " + amount);
			
			//max transcation for a date
			Transcation tr= txns.stream().max(Comparator.comparingLong(Transcation::gettAmount)).orElse(null);
			System.out.println("Max Transaction: "+  tr);
			
			// max two transcation for a date
			
			txns.stream().sorted(Comparator.comparingLong(Transcation::gettAmount).reversed())
			.limit(2).forEach(x->System.out.println(x));
		});
		
		//System.out.println(list);
		

	}

}
