package vn.hoainam.service.impl;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import vn.hoainam.dao.IUserDao;
import vn.hoainam.dao.impl.UserDaoImp;
import vn.hoainam.entity.User;
import vn.hoainam.service.IUserService;

public class UserServiceImp implements IUserService {

    private IUserDao userDao = new UserDaoImp();

    @Override
    public void insert(User u) {
        // 1. Hash password bằng BCrypt
        String hashedPassword = BCrypt.hashpw(u.getPassword(), BCrypt.gensalt(12));
        u.setPassword(hashedPassword);

        // 2. Persist user vào DB
        userDao.insert(u);

        // 3. Sau khi persist, u.getUserId() sẽ được tự động gán
        System.out.println("User đã được lưu, userId = " + u.getUserId());
    }

    @Override
    public void update(User u) {
        // Nếu password thay đổi, hash lại
        if (u.getPassword() != null && !u.getPassword().isEmpty()) {
            u.setPassword(BCrypt.hashpw(u.getPassword(), BCrypt.gensalt()));
        }
        userDao.update(u);
    }

    @Override
    public void delete(int id) throws Exception {
        userDao.delete(id);
    }

    @Override
    public User findById(int id) {
        return userDao.findById(id);
    }

    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public User findByResetToken(String token) {
        return userDao.findByResetToken(token);
    }

    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    public User login(String username, String password) {
        User user = findByUsername(username);
        if (user != null) {
            // So sánh password đã hash
            if (BCrypt.checkpw(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

	@Override
	public User findByUsername(String username) {
		return userDao.findByUsername(username);
	}
}
