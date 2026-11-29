package modelos;

public class Fornecedor {
	private long id;
	private String razao_social;
	private String cnpj;
	private String telefone;
	private String email;
	
	

	public Fornecedor(long id, String razao_social, String cnpj, String telefone, String email) {
		super();
		this.id = id;
		this.razao_social = razao_social;
		this.cnpj = cnpj;
		this.telefone = telefone;
		this.email = email;
	}

	public Fornecedor(String razao_social, String cnpj, String telefone, String email) {
		super();
		this.razao_social = razao_social;
		this.cnpj = cnpj;
		this.telefone = telefone;
		this.email = email;
	}

	public String getRazao_social() {
		return razao_social;
	}

	public void setRazao_social(String razao_social) {
		this.razao_social = razao_social;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Fornecedor [id=" + id + ", razao_social=" + razao_social + ", telefone=" + telefone + ", email=" + email
				+ "]";
	}

	public Fornecedor() {
		super();
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}

	
}
