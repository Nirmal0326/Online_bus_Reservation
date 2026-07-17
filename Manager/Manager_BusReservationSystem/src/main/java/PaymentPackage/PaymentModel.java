package PaymentPackage;

public class PaymentModel {

	private int pid;
	private String holder_name;
	private String card_num;
	private String exp_date;
	private String cvc;

	
	public PaymentModel(int pid, String holder_name, String card_num,String exp_date, String cvc) {
		
		this.pid = pid;
		this.holder_name = holder_name;
		this.card_num = card_num;
		this.exp_date = exp_date;
		this.cvc = cvc;
		
	}


	public int getPid() {
		return pid;
	}


	public void setPid(int pid) {
		this.pid = pid;
	}


	public String getHolder_name() {
		return holder_name;
	}


	public void setHolder_name(String holder_name) {
		this.holder_name = holder_name;
	}


	public String getCard_num() {
		return card_num;
	}


	public void setCard_num(String card_num) {
		this.card_num = card_num;
	}


	public String getExp_date() {
		return exp_date;
	}


	public void setExp_date(String exp_date) {
		this.exp_date = exp_date;
	}


	public String getCvc() {
		return cvc;
	}


	public void setCvc(String cvc) {
		this.cvc = cvc;
	}

}
