package com.socket.controlador;
import java.util.HashSet;
import java.util.Set;

import com.socket.entidad.Equipo;
import com.socket.entidad.Mensaje;
public class ControladorEquipo {
	
private Set<Equipo> data;
	
	public ControladorEquipo() {
		data=new HashSet<>();
	}
	
	public void adicionar(Mensaje m) {
		Equipo e=new Equipo();
		e.setIp(m.getIpOrigen());
		e.setNombre(m.getNombre());
		e.setPosicion(data.size());
		e.setActivo(false);
		data.add(e);
	}

	public void eliminar(Equipo nom) {
		data.remove(nom);
	}
	public Equipo buscar(String ip) {
	    return data.stream()
	               .filter(e -> e.getIp().equals(ip))
	               .findFirst()
	               .orElse(null);
	}

	public Set<Equipo> getData() {
		return data;
	}

	public void setData(Set<Equipo> data) {
		this.data = data;
	}
	
}

