package com.mika.simpleloginsystem.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.mika.simpleloginsystem.model.User;

public class LoginRepository {
    private SQLiteDatabase db;
    private Context curContext;
    public LoginRepository(Context context){
        this.curContext = context;

        this.db = curContext.openOrCreateDatabase("loginDb", Context.MODE_PRIVATE, null);
        this.db.execSQL("CREATE TABLE IF NOT EXISTS user(username TEXT, password TEXT)");

        seedData();
    }
    public String test(){
        return db.toString();
    }
    private void seedData(){
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM user", null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        if (count == 0){
            db.execSQL("INSERT INTO user(username, password) VALUES('admin', 'admin123')");
            db.execSQL("INSERT INTO user(username, password) VALUES('michael', 'shogun2005')");
        }
    }
    public User findUserByNameAndPassword(String username, String password){
        Cursor cursor = db.rawQuery("SELECT * FROM user WHERE username =? AND password =?", new String[]{username, password});
        User foundUser = null;
        if (cursor.moveToFirst()){
            String usr = cursor.getString(0);
            String ps = cursor.getString(1);

            foundUser = new User(usr,ps);
        }
        cursor.close();
        return foundUser;
    }
    public boolean insertNewAcc(User user){
        ContentValues value = new ContentValues();

        value.put("username", user.getUsername());
        value.put("password", user.getPassword());

        long verifyId = db.insert("User", null, value);
        if (verifyId == -1){
            return false;
        }
        return true;
    }
}
