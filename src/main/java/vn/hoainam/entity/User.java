package vn.hoainam.entity;

import java.io.Serializable;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
@NamedQuery(name = "User.findAll", query = "SELECT u FROM User u")
public class User implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "userId")
	private int userId;

	@Column(name = "username", columnDefinition = "NVARCHAR(255) NOT NULL")
	private String username;

	@Column(name = "password", columnDefinition = "NVARCHAR(255) NOT NULL")
	private String password;

	@Column(name = "email", columnDefinition = "NVARCHAR(255) NULL")
	private String email;

	@Column(name = "roleId")
	private int roleId; // 1-user, 2-manager, 3-admin

	@OneToMany(mappedBy = "user")
	private List<Category> categories;

	// --------------------------
	// Thêm token để reset password
	@Column(name = "resetToken", columnDefinition = "NVARCHAR(255) NULL")
	private String resetToken;
	// --------------------------

	public User() {}

	public int getUserId() { return userId; }
	public void setUserId(int userId) { this.userId = userId; }

	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }

	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public int getRoleId() { return roleId; }
	public void setRoleId(int roleId) { this.roleId = roleId; }

	public List<Category> getCategories() { return categories; }
	public void setCategories(List<Category> categories) { this.categories = categories; }

	public String getResetToken() { return resetToken; }
	public void setResetToken(String resetToken) { this.resetToken = resetToken; }

	public Category addCategory(Category category) {
		getCategories().add(category);
		category.setUser(this);
		return category;
	}

	public Category removeCategory(Category category) {
		getCategories().remove(category);
		category.setUser(null);
		return category;
	}
	
    @PrePersist
    @PreUpdate
    private void hashPassword() {
        // Chỉ hash nếu password chưa phải dạng BCrypt ($2a$...)
        if (this.password != null && !this.password.startsWith("$2a$") && !this.password.startsWith("$2b$")) {
            this.password = BCrypt.hashpw(this.password, BCrypt.gensalt());
        }
    }
}
