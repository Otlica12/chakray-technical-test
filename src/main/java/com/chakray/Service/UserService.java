package com.chakray.Service;

import com.chakray.Model.User;
import com.chakray.Repository.UserRepository;
import com.chakray.Util.AESUtil;
import com.chakray.Util.DateUtil;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repoUser;
    private final AESUtil aesUtil;

    public UserService(UserRepository repoUser, AESUtil aesUtil){
        this.repoUser = repoUser;
        this.aesUtil = aesUtil;
    }

    public List<User> getUsers(String sortedBy, String filter){

        if(filter != null && !sortedBy.isEmpty()){
            return applyFilter(filter);
        }
        if(sortedBy != null && !sortedBy.isEmpty()){
            return repoUser.findAll(Sort.by(sortedBy));
        }
        return  repoUser.findAll();
    }

    public User createUser(User user){
        user.setId(UUID.randomUUID().toString());
        user.setPassword(aesUtil.encryption(user.getPassword()));
        user.setCreatedAt(DateUtil.getMadagascarTime());
        return repoUser.save(user);
    }

    public User updateUser(String id, User updateUser){

        User existingUser = repoUser.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if(updateUser.getEmail() != null){
            existingUser.setEmail(updateUser.getEmail());
        }
        if(updateUser.getName() != null){
            existingUser.setName(updateUser.getName());
        }
        if(updateUser.getPhone() != null){
            existingUser.setPhone(updateUser.getPhone());
        }
        if(updateUser.getTaxId() != null){
            existingUser.setTaxId(updateUser.getTaxId());
        }
        if(updateUser.getPassword() != null){
            existingUser.setPassword(aesUtil.encryption(updateUser.getPassword()));
        }

        return repoUser.save(existingUser);

    }

    public void deteleUser(String id){
        if(!repoUser.existsById(id)){
            throw new RuntimeException("USer not found");
        }
        repoUser.deleteById(id);
    }

    public String login(String taxId, String password){
        User user = repoUser.findByTaxId(taxId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));

        String decryptedPassword = aesUtil.decrypt(user.getPassword());

        if(!decryptedPassword.equals(password)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
        return "Login successful";
    }

    private List<User> applyFilter(String filter){
        String[] parts = filter.split("\\+");

        if(parts.length != 3){
            throw new RuntimeException("Invalid filter format");
        }

        String field = parts[0];
        String operator = parts[1];
        String value = parts[2];

        List<User> users = repoUser.findAll();

        return users.stream().filter(user -> matchFilter(user, field, operator,value)).toList();
    }

    private boolean matchFilter(User user, String field, String operator, String value){
        String fieldValue = getFieldValue(user, field);

        if(fieldValue == null){
            return false;
        }

        return switch (operator){
            case "co" -> fieldValue.contains(value);
            case "sw" -> fieldValue.startsWith(value);
            case "ew" -> fieldValue.endsWith(value);
            case "eq" -> fieldValue.equals(value);
            default -> false;
        };
    }
    private String getFieldValue(User user, String field){
        return switch (field){
            case "email" -> user.getEmail();
            case "name" -> user.getName();
            case "phone" -> user.getPhone();
            case "taxId" -> user.getTaxId();
            case "createdAt" -> user.getCreatedAt();
            case "id" -> user.getId();
            default -> null;
         };
    }

}
