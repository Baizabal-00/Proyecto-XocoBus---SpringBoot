package com.kezaexpress.app.Interfaces;

import java.util.List;

public interface ServiceInterface<T, ID> {
	
	public T create(T entity);
	public List<T> read();
	public T update(ID id, T entity);
	public void delete(ID id);
	public T buscarPorId(ID id);

}
