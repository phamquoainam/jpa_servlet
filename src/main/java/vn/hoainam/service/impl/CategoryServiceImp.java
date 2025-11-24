package vn.hoainam.service.impl;

import java.util.List;

import vn.hoainam.dao.ICategoryDao;
import vn.hoainam.dao.impl.CategoryDaoImp;
import vn.hoainam.entity.Category;
import vn.hoainam.service.ICategoryService;

public class CategoryServiceImp implements ICategoryService{
	ICategoryDao cateDao = new CategoryDaoImp();

	@Override
	public int count() {
		return cateDao.count();
	}

	@Override
	public List<Category> findAll(int page, int pagesize) {
		return cateDao.findAll(page, pagesize);
	}

	@Override
	public List<Category> findByCategoryname(String catname) {
		return cateDao.findByCategoryname(catname);
	}

	@Override
	public List<Category> findAll() {
		return cateDao.findAll();
	}

	@Override
	public Category findById(int cateid) {
		return cateDao.findById(cateid);
	}

	@Override
	public void delete(int cateid) throws Exception {
		cateDao.delete(cateid);
	}

	@Override
	public void update(Category category) {
		cateDao.update(category);
		
	}

	@Override
	public void insert(Category category) {
		cateDao.insert(category);
		
	}
	
}
