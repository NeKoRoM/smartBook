package com.group_ib.sdk;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.k */
/* JADX INFO: loaded from: classes13.dex */
public final class C12557k {

    /* JADX INFO: renamed from: a */
    public final int f94296a;

    /* JADX INFO: renamed from: b */
    public final long f94297b;

    /* JADX INFO: renamed from: c */
    public final String f94298c;

    /* JADX INFO: renamed from: d */
    public final String f94299d;

    public C12557k(int i3, String str, String str2) {
        this.f94296a = i3;
        this.f94297b = System.currentTimeMillis();
        this.f94298c = str;
        this.f94299d = str2;
    }

    public C12557k(String str, String str2, Exception exc) {
        this.f94296a = 1;
        this.f94297b = System.currentTimeMillis();
        this.f94298c = str;
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        if (exc != null) {
            exc.printStackTrace(printWriter);
        }
        this.f94299d = str2 + '\n' + stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m89058a() {
        Exception e3;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, C12507a.m88979a(this.f94296a));
                jSONObject.put("time", this.f94297b);
                jSONObject.put("module", this.f94298c);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, this.f94299d);
            } catch (Exception e4) {
                e3 = e4;
                e3.printStackTrace();
            }
        } catch (Exception e5) {
            e3 = e5;
            jSONObject = null;
        }
        return jSONObject;
    }
}
