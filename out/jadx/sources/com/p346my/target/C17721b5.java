package com.p346my.target;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C12918ad;
import com.json.C14170v8;
import com.p346my.target.common.MyTargetVersion;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.b5 */
/* JADX INFO: loaded from: classes9.dex */
public class C17721b5 {

    /* JADX INFO: renamed from: h */
    public static boolean f127877h = true;

    /* JADX INFO: renamed from: i */
    public static String f127878i = "https://ad.mail.ru/sdk/log/";

    /* JADX INFO: renamed from: a */
    public final String f127879a;

    /* JADX INFO: renamed from: b */
    public final String f127880b;

    /* JADX INFO: renamed from: c */
    public String f127881c;

    /* JADX INFO: renamed from: d */
    public int f127882d;

    /* JADX INFO: renamed from: e */
    public String f127883e;

    /* JADX INFO: renamed from: f */
    public String f127884f;

    /* JADX INFO: renamed from: g */
    public String f127885g;

    public C17721b5(String str, String str2) {
        this.f127879a = str;
        this.f127880b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C17721b5 m116490a(String str) {
        return new C17721b5(str, "error");
    }

    /* JADX INFO: renamed from: a */
    public C17721b5 m116491a(int i3) {
        this.f127882d = i3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m116492a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ServiceProvider.NAMED_SDK, "myTarget");
            jSONObject.put("sdkver", MyTargetVersion.VERSION);
            jSONObject.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject.put("osver", Build.VERSION.RELEASE);
            jSONObject.put("type", this.f127880b);
            jSONObject.put("name", this.f127879a);
            String str = this.f127881c;
            if (str != null) {
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            }
            int i3 = this.f127882d;
            if (i3 > 0) {
                jSONObject.put("slot", i3);
            }
            String str2 = this.f127883e;
            if (str2 != null) {
                jSONObject.put("url", str2);
            }
            String str3 = this.f127884f;
            if (str3 != null) {
                jSONObject.put("bannerId", str3);
            }
            String str4 = this.f127885g;
            if (str4 != null) {
                jSONObject.put("data", str4);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116493a(Context context) {
        String strM116492a = m116492a();
        AbstractC17864ja.m117087a("send message to log:\n " + strM116492a);
        if (f127877h) {
            C17696a2.m116404a().m116485a(f127878i, Base64.encodeToString(strM116492a.getBytes(StandardCharsets.UTF_8), 0), context);
        }
    }

    /* JADX INFO: renamed from: b */
    public C17721b5 m116494b(String str) {
        this.f127883e = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m116495b(final Context context) {
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.jb
            @Override // java.lang.Runnable
            public final void run() {
                this.f128337b.m116493a(context);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public C17721b5 m116496c(String str) {
        this.f127884f = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C17721b5 m116497d(String str) {
        this.f127885g = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C17721b5 m116498e(String str) {
        this.f127881c = str;
        return this;
    }
}
