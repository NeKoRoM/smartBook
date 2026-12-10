package com.google.firebase.installations.local;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.FirebaseApp;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class IidStore {

    /* JADX INFO: renamed from: c */
    private static final String[] f91059c = {"*", "FCM", CodePackage.GCM, ""};

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f91060a;

    /* JADX INFO: renamed from: b */
    private final String f91061b;

    public IidStore(FirebaseApp firebaseApp) {
        this.f91060a = firebaseApp.m82279k().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f91061b = m85147b(firebaseApp);
    }

    /* JADX INFO: renamed from: a */
    private String m85146a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* JADX INFO: renamed from: b */
    private static String m85147b(FirebaseApp firebaseApp) {
        String strM82309e = firebaseApp.m82281n().m82309e();
        if (strM82309e != null) {
            return strM82309e;
        }
        String strM82307c = firebaseApp.m82281n().m82307c();
        if (!strM82307c.startsWith("1:") && !strM82307c.startsWith("2:")) {
            return strM82307c;
        }
        String[] strArrSplit = strM82307c.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    private static String m85148c(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & Ascii.f52489SI) + InterfaceC13347c3.d.b.f99519j) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m85149d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private PublicKey m85150e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e3) {
            Log.w("ContentValues", "Invalid key stored " + e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private String m85151g() {
        String string;
        synchronized (this.f91060a) {
            string = this.f91060a.getString("|S|id", null);
        }
        return string;
    }

    /* JADX INFO: renamed from: h */
    private String m85152h() {
        synchronized (this.f91060a) {
            try {
                String string = this.f91060a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM85150e = m85150e(string);
                if (publicKeyM85150e == null) {
                    return null;
                }
                return m85148c(publicKeyM85150e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public String m85153f() {
        synchronized (this.f91060a) {
            try {
                String strM85151g = m85151g();
                if (strM85151g != null) {
                    return strM85151g;
                }
                return m85152h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public String m85154i() {
        synchronized (this.f91060a) {
            try {
                for (String str : f91059c) {
                    String string = this.f91060a.getString(m85146a(this.f91061b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m85149d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
