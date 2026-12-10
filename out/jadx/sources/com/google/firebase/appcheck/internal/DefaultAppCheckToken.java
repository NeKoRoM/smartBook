package com.google.firebase.appcheck.internal;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.internal.util.TokenParser;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultAppCheckToken extends AppCheckToken {

    /* JADX INFO: renamed from: d */
    private static final String f88858d = "com.google.firebase.appcheck.internal.DefaultAppCheckToken";

    /* JADX INFO: renamed from: a */
    private final String f88859a;

    /* JADX INFO: renamed from: b */
    private final long f88860b;

    /* JADX INFO: renamed from: c */
    private final long f88861c;

    DefaultAppCheckToken(String str, long j3, long j4) {
        Preconditions.checkNotEmpty(str);
        this.f88859a = str;
        this.f88861c = j3;
        this.f88860b = j4;
    }

    /* JADX INFO: renamed from: c */
    public static DefaultAppCheckToken m82381c(String str) {
        Preconditions.checkNotNull(str);
        Map mapM82433b = TokenParser.m82433b(str);
        long jM82383f = m82383f(mapM82433b, "iat");
        return new DefaultAppCheckToken(str, (m82383f(mapM82433b, "exp") - jM82383f) * 1000, jM82383f * 1000);
    }

    /* JADX INFO: renamed from: d */
    static DefaultAppCheckToken m82382d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new DefaultAppCheckToken(jSONObject.getString("token"), jSONObject.getLong("expiresIn"), jSONObject.getLong("receivedAt"));
        } catch (JSONException e3) {
            Log.e(f88858d, "Could not deserialize token: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private static long m82383f(Map map, String str) {
        Preconditions.checkNotNull(map);
        Preconditions.checkNotEmpty(str);
        Integer num = (Integer) map.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }

    @Override // com.google.firebase.appcheck.AppCheckToken
    /* JADX INFO: renamed from: a */
    public long mo82374a() {
        return this.f88860b + this.f88861c;
    }

    @Override // com.google.firebase.appcheck.AppCheckToken
    /* JADX INFO: renamed from: b */
    public String mo82375b() {
        return this.f88859a;
    }

    /* JADX INFO: renamed from: e */
    long m82384e() {
        return this.f88861c;
    }

    /* JADX INFO: renamed from: g */
    long m82385g() {
        return this.f88860b;
    }

    /* JADX INFO: renamed from: h */
    String m82386h() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", this.f88859a);
            jSONObject.put("receivedAt", this.f88860b);
            jSONObject.put("expiresIn", this.f88861c);
            return jSONObject.toString();
        } catch (JSONException e3) {
            Log.e(f88858d, "Could not serialize token: " + e3.getMessage());
            return null;
        }
    }
}
