package dao;

import java.util.List;

public interface IEntityDAO <T> {
	
	public void save(T t);

	public void remove(T t);
	
	public T findById(Long id);
	
	public List<T> findAll();
	
	public void update(T t);
}