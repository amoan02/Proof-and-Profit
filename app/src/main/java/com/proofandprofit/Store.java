package com.proofandprofit;
import android.content.Context;
import org.json.*;
class Store {
 static JSONArray load(Context c,String key){try{return new JSONArray(c.getSharedPreferences("bakery",0).getString(key,"[]"));}catch(JSONException e){return new JSONArray();}}
 static void save(Context c,String key,JSONArray a){c.getSharedPreferences("bakery",0).edit().putString(key,a.toString()).apply();}
 static long total(JSONArray a){long n=0;for(int i=0;i<a.length();i++)n+=a.optJSONObject(i).optLong("cents");return n;}
 static String money(long n){return java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US).format(n/100.0);}
 static long cents(String s){return new java.math.BigDecimal(s.trim()).movePointRight(2).longValueExact();}
}
