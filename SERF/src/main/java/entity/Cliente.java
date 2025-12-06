package entity;

public class Cliente {
	private Integer id;
	private String nombre;
    private String pais;
    private String correo;
	private Integer tipocliente;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public Integer getTipocliente() {
		return tipocliente;
	}
	public void setTipocliente(Integer tipocliente) {
		this.tipocliente = tipocliente;
	}
  

}
