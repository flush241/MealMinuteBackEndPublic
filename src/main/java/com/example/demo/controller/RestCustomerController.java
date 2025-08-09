package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.CustomerBean;
import com.example.demo.service.CustomerService;

@RestController
@CrossOrigin
public class RestCustomerController {
	
	@Autowired
    private CustomerService cusService;

	@PostMapping("/checkEmail")
    public String checkEmail(@RequestBody String json) throws JSONException {
        // 建立回應的JSON物件
        JSONObject reponseJson = new JSONObject();
        JSONObject obj = new JSONObject(json);
        
        // 取得信箱
        String cusEmail = obj.isNull("cusEmail")?null:obj.getString("cusEmail");

        // 檢查信箱是否為空
        if (cusEmail == null || cusEmail.length()==0) {
            reponseJson.put("message", "請輸入信箱");
            reponseJson.put("success", false);
            return reponseJson.toString();
        }

        // 檢查信箱是否存在
        CustomerBean result = cusService.checkEmail(cusEmail);
        
        if (result != null) {
            reponseJson.put("message", "信箱存在");
            reponseJson.put("success", true);
            return reponseJson.toString();
        } else {
            reponseJson.put("message", "信箱不存在");
            reponseJson.put("success", false);
            return reponseJson.toString();
        }
        
    }
	
	// 更新密碼
    @PutMapping("/updatePassword")
    public String updatePassword(@RequestBody String json) throws JSONException {
        // 解析輸入的JSON資料
        JSONObject requestJson = new JSONObject(json);
        String email = requestJson.optString("email", null);
        String newPassword = requestJson.optString("newPassword", null);
        
        // 建立回應的JSON物件
        JSONObject responseJson = new JSONObject();

        // 檢查信箱與新密碼是否為空
        if (email == null || email.isEmpty() || newPassword == null || newPassword.isEmpty()) {
            responseJson.put("message", "請輸入信箱與新密碼");
            responseJson.put("success", false);
            return responseJson.toString();
        }

        // 呼叫Service更新密碼
        boolean isUpdated = cusService.updatePassword(email, newPassword);
        if (isUpdated) {
            responseJson.put("message", "密碼更新成功");
            responseJson.put("success", true);
            return responseJson.toString();
            
        } else {
            responseJson.put("message", "密碼更新失敗，信箱不存在");
            responseJson.put("success", false);
            return responseJson.toString();
        }
        
    }
    
    @GetMapping("/getCustomerByEmail")
    public ResponseEntity<?> getCustomerByEmail(@RequestParam String email) {
        // 根據 email 查詢用戶資料
        CustomerBean customer = cusService.findByEmail(email);
        if (customer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("用戶不存在");
        }
        return ResponseEntity.ok(customer);
    }
}
