
public class BakimveKozmetikUrun {
	
	private int id;
	private String BakimveKozmetikİsmi;
	private String KullanimAmaci;
	private String StokDurumu;
	
	public BakimveKozmetikUrun() {
		
	}


	public BakimveKozmetikUrun(int id, String BakimveKozmetikİsmi, String KullanimAmaci,String StokDurumu) {
		this.id = id;
		this.BakimveKozmetikİsmi = BakimveKozmetikİsmi;
		this.KullanimAmaci = KullanimAmaci;
		this.StokDurumu=StokDurumu;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBakimveKozmetikİsmi() {
		return BakimveKozmetikİsmi;
	}

	public void setBakimveKozmetikİsmi(String BakimveKozmetikİsmi) {
		this.BakimveKozmetikİsmi = BakimveKozmetikİsmi;
	}

	public String getKullanimAmaci() {
		return KullanimAmaci;
	}

	public void setKullanimAmaci(String KullanimAmaci) {
		this.KullanimAmaci = KullanimAmaci;
	}
	public String getStokDurumu() {
		return StokDurumu;
}
	public void setStokDurumu(String StokDurumu) {
		this.StokDurumu=StokDurumu;
	}

}
