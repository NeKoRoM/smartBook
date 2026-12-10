package com.group_ib.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.json.C14170v8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.n0 */
/* JADX INFO: loaded from: classes14.dex */
public final class HandlerC12571n0 extends Handler {

    /* JADX INFO: renamed from: a */
    public MobileSdkService f94335a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f94336b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f94337c;

    /* JADX INFO: renamed from: d */
    public boolean f94338d;

    /* JADX INFO: renamed from: e */
    public JSONArray f94339e;

    public HandlerC12571n0() {
        super(Looper.getMainLooper());
        this.f94335a = null;
        this.f94336b = new LinkedHashMap();
        this.f94337c = new LinkedHashMap();
        this.f94338d = false;
        this.f94339e = null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JSONArray m89080a() {
        JSONArray jSONArray;
        try {
            if (this.f94337c.isEmpty()) {
                jSONArray = null;
            } else {
                jSONArray = new JSONArray();
                if (!this.f94336b.isEmpty()) {
                    Iterator it = this.f94336b.entrySet().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((Map.Entry) it.next()).getValue());
                    }
                }
                Iterator it2 = this.f94337c.entrySet().iterator();
                while (it2.hasNext()) {
                    jSONArray.put(((Map.Entry) it2.next()).getValue());
                }
                this.f94337c.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m89081b(MobileSdkService mobileSdkService) {
        this.f94335a = mobileSdkService;
        if (mobileSdkService != null) {
            m89086g();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m89082c(String str) {
        if (str == null) {
            return;
        }
        try {
            m89084e("login_hash", C12548i0.m89045b(C12548i0.m89051h(str.getBytes())), false);
            String str2 = C12610x.f94479a;
            m89084e("login_rsa", null, false);
        } catch (Exception e3) {
            C12572n1.m89095i("Attributes", "Failed to set login", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m89083d(String str, String str2) {
        m89084e(str, str2, false);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m89084e(String str, String str2, boolean z2) {
        String string;
        try {
            try {
                C12572n1.m89098l("Attributes", "setAttribute(" + str + ", " + str2 + ")");
                if (str != null && !str.isEmpty() && str2 != null) {
                    LinkedHashMap linkedHashMap = z2 ? this.f94337c : this.f94336b;
                    JSONObject jSONObject = (JSONObject) linkedHashMap.get(str);
                    if (jSONObject == null || (string = jSONObject.getString("value")) == null || !string.equals(str2)) {
                        linkedHashMap.put(str, new JSONObject().put(C14170v8.h.f104159W, str).put("value", str2).put("time", System.currentTimeMillis()));
                        if (!z2) {
                            this.f94338d = true;
                        }
                        if (this.f94335a != null && !hasMessages(0)) {
                            sendEmptyMessage(0);
                        }
                    }
                }
            } catch (Exception e3) {
                C12572n1.m89095i("Attributes", "Failed to add attribute", e3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized JSONArray m89085f() {
        JSONArray jSONArray;
        JSONArray jSONArray2 = this.f94339e;
        if (jSONArray2 == null || jSONArray2.length() == 0) {
            jSONArray = null;
        } else {
            jSONArray = this.f94339e;
            this.f94339e = new JSONArray();
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: g */
    public final void m89086g() {
        JSONArray jSONArray = null;
        if (this.f94338d) {
            synchronized (this) {
                try {
                    if (!this.f94336b.isEmpty()) {
                        jSONArray = new JSONArray();
                        Iterator it = this.f94336b.entrySet().iterator();
                        while (it.hasNext()) {
                            jSONArray.put(((Map.Entry) it.next()).getValue());
                        }
                    }
                    this.f94338d = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        JSONArray jSONArrayM89080a = m89080a();
        JSONArray jSONArrayM89085f = m89085f();
        if (jSONArray == null && jSONArrayM89085f == null) {
            return;
        }
        C12572n1.m89100n("Attributes", "Attributes have changed");
        this.f94335a.m88959B(jSONArray, jSONArrayM89080a, jSONArrayM89085f);
    }

    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        if (this.f94335a != null) {
            m89086g();
        }
    }
}
