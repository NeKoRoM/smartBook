package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.json.C14170v8;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class Store {

    /* JADX INFO: renamed from: a */
    final SharedPreferences f91222a;

    /* JADX INFO: loaded from: classes8.dex */
    static class Token {

        /* JADX INFO: renamed from: d */
        private static final long f91223d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a */
        final String f91224a;

        /* JADX INFO: renamed from: b */
        final String f91225b;

        /* JADX INFO: renamed from: c */
        final long f91226c;

        private Token(String str, String str2, long j3) {
            this.f91224a = str;
            this.f91225b = str2;
            this.f91226c = j3;
        }

        /* JADX INFO: renamed from: a */
        static String m85481a(String str, String str2, long j3) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put(C14170v8.i.f104237W, str2);
                jSONObject.put("timestamp", j3);
                return jSONObject.toString();
            } catch (JSONException e3) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        static Token m85482c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new Token(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new Token(jSONObject.getString("token"), jSONObject.getString(C14170v8.i.f104237W), jSONObject.getLong("timestamp"));
            } catch (JSONException e3) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m85483b(String str) {
            return System.currentTimeMillis() > this.f91226c + f91223d || !str.equals(this.f91225b);
        }
    }

    public Store(Context context) {
        this.f91222a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        m85475a(context, "com.google.android.gms.appid-no-backup");
    }

    /* JADX INFO: renamed from: a */
    private void m85475a(Context context, String str) {
        File file = new File(ContextCompat.getNoBackupFilesDir(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || m85479e()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            m85477c();
        } catch (IOException e3) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String m85476b(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m85477c() {
        this.f91222a.edit().clear().commit();
    }

    /* JADX INFO: renamed from: d */
    public synchronized Token m85478d(String str, String str2) {
        return Token.m85482c(this.f91222a.getString(m85476b(str, str2), null));
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m85479e() {
        return this.f91222a.getAll().isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m85480f(String str, String str2, String str3, String str4) {
        String strM85481a = Token.m85481a(str3, str4, System.currentTimeMillis());
        if (strM85481a == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f91222a.edit();
        editorEdit.putString(m85476b(str, str2), strM85481a);
        editorEdit.commit();
    }
}
