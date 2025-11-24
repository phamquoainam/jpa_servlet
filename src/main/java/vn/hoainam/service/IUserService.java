package vn.hoainam.service;

import java.util.List;

import vn.hoainam.entity.User;

public interface IUserService {
	void insert(User u);

	void update(User u);

	void delete(int id) throws Exception;

	User findById(int id);

	User findByEmail(String email);

	User findByResetToken(String token);

	List<User> findAll();

	User login(String username, String password);

	User findByUsername(String username);
}
