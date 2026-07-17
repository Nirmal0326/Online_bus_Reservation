package buspkg;

public class noticemodel {

	private int id;
	private String notices;

	public noticemodel(int id, String notices) {
		super();
		this.id = id;
		this.notices = notices;
	}

	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNotices() {
		return notices;
	}

	public void setNotices(String notices) {
		this.notices = notices;
	}
	
	
}
