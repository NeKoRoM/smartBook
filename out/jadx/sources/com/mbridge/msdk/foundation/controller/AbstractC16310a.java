package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16510h;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16310a {

    /* JADX INFO: renamed from: a */
    public static final String f122710a = C16315c.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public static HashMap<String, String> f122711b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    protected String f122712c;

    /* JADX INFO: renamed from: d */
    protected Context f122713d;

    /* JADX INFO: renamed from: e */
    protected String f122714e;

    /* JADX INFO: renamed from: g */
    private WeakReference<Activity> f122716g;

    /* JADX INFO: renamed from: h */
    private String f122717h;

    /* JADX INFO: renamed from: i */
    private int f122718i;

    /* JADX INFO: renamed from: l */
    private String f122721l;

    /* JADX INFO: renamed from: m */
    private String f122722m;

    /* JADX INFO: renamed from: n */
    private int f122723n;

    /* JADX INFO: renamed from: p */
    private WeakReference<Context> f122725p;

    /* JADX INFO: renamed from: q */
    private JSONObject f122726q;

    /* JADX INFO: renamed from: s */
    private String f122728s;

    /* JADX INFO: renamed from: f */
    private final C16510h f122715f = new C16510h();

    /* JADX INFO: renamed from: j */
    private JSONObject f122719j = new JSONObject();

    /* JADX INFO: renamed from: k */
    private boolean f122720k = false;

    /* JADX INFO: renamed from: o */
    private ConcurrentHashMap<String, String> f122724o = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: r */
    private int f122727r = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public final BitmapDrawable m111970a(String str, int i3) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        String str2;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f122724o) == null || !concurrentHashMap.containsKey(str) || !C16491ah.m112977a().m112988a("w_m_r_l", true)) {
            return null;
        }
        String str3 = this.f122724o.get(str);
        BitmapDrawable bitmapDrawableM113087n = C16494ak.m113087n(str3);
        int i4 = TextUtils.isEmpty(str3) ? 2 : 1;
        if (TextUtils.isEmpty(str3)) {
            str2 = "get watermark failed";
        } else {
            str2 = bitmapDrawableM113087n != null ? "" : "str to bitmap failed";
        }
        C16466i.m112829a(str, i3, i4, str2, bitmapDrawableM113087n == null ? 2 : 1, str3);
        return bitmapDrawableM113087n;
    }

    /* JADX INFO: renamed from: a */
    public final WeakReference<Activity> m111971a() {
        return this.f122716g;
    }

    /* JADX INFO: renamed from: a */
    public final void m111972a(int i3) {
        this.f122718i = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111973a(Context context) {
        if (context instanceof Activity) {
            this.f122725p = new WeakReference<>(context);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo111974a(a aVar);

    /* JADX INFO: renamed from: a */
    public final void m111975a(final a aVar, final Handler handler) {
        if (this.f122720k) {
            return;
        }
        try {
            if (AbstractC16312b.m112004a() && C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object objM113093a = C16497an.m113093a(this.f122713d, MBridgeConstans.SP_GA_ID, "");
                Object objM113093a2 = C16497an.m113093a(this.f122713d, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (objM113093a instanceof String) {
                    String str = (String) objM113093a;
                    if (TextUtils.isEmpty(str)) {
                        C16508f.m113135c();
                    } else {
                        C16508f.m113132a(str);
                    }
                    if (objM113093a2 instanceof Integer) {
                        C16508f.m113129a(((Integer) objM113093a2).intValue());
                    }
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(f122710a, e3.getMessage());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.f122726q = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e4) {
            C16489af.m112967b(f122710a, e4.getMessage());
        }
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C16485ab.m112921p(AbstractC16310a.this.f122713d);
                    AbstractC16310a.this.mo111974a(aVar);
                    AbstractC16310a abstractC16310a = AbstractC16310a.this;
                    C16181h.m111483a(abstractC16310a.f122713d, abstractC16310a.f122712c);
                } catch (Exception e5) {
                    C16489af.m112967b(AbstractC16310a.f122710a, e5.getMessage());
                }
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    try {
                        C16485ab.m112895c(AbstractC16310a.this.f122713d.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                    } catch (PackageManager.NameNotFoundException unused) {
                        C16485ab.m112895c(0);
                    } catch (Throwable th) {
                        C16489af.m112967b(AbstractC16310a.f122710a, th.getMessage());
                    }
                }
                try {
                    C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                    if (c16180gM111490b == null) {
                        C16181h.m111482a();
                        c16180gM111490b = C16182i.m111503a();
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = c16180gM111490b;
                    messageObtain.what = 9;
                    handler.sendMessage(messageObtain);
                } catch (Exception e6) {
                    C16489af.m112967b(AbstractC16310a.f122710a, e6.getMessage());
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    public final void m111976a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f122722m = str;
            Context context = this.f122713d;
            if (context != null) {
                C16497an.m113094b(context, "sp_wx_appKey", str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111977a(String str, JSONObject jSONObject) {
        if (C16491ah.m112977a().m112988a("w_m_r_l", true)) {
            try {
                if (this.f122719j == null) {
                    this.f122719j = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.f122719j.put(next, jSONObject.get(next));
                    }
                }
                if (this.f122719j.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.f122724o == null) {
                        this.f122724o = new ConcurrentHashMap<>();
                    }
                    this.f122724o.put(str, this.f122719j.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111978a(WeakReference<Activity> weakReference) {
        this.f122716g = weakReference;
    }

    /* JADX INFO: renamed from: a */
    public final void m111979a(JSONObject jSONObject) {
        this.f122726q = jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public final String m111980b() {
        if (!TextUtils.isEmpty(this.f122721l)) {
            return this.f122721l;
        }
        Context context = this.f122713d;
        if (context != null) {
            return (String) C16497an.m113093a(context, "sp_appKey", "");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m111981b(int i3) {
        this.f122723n = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111982b(Context context) {
        this.f122713d = context;
    }

    /* JADX INFO: renamed from: b */
    public final void m111983b(String str) {
        try {
            if (this.f122724o != null && !TextUtils.isEmpty(str) && this.f122724o.containsKey(str)) {
                this.f122724o.remove(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final Context m111984c() {
        return this.f122713d;
    }

    /* JADX INFO: renamed from: c */
    public final void m111985c(int i3) {
        this.f122727r = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m111986c(String str) {
        Context context;
        try {
            this.f122717h = str;
            if (TextUtils.isEmpty(str) || (context = this.f122713d) == null) {
                return;
            }
            C16497an.m113094b(context, "applicationIds", str);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final C16510h m111987d() {
        return this.f122715f;
    }

    /* JADX INFO: renamed from: d */
    public final void m111988d(String str) {
        Context context;
        try {
            this.f122712c = str;
            if (TextUtils.isEmpty(str) || (context = this.f122713d) == null) {
                return;
            }
            C16497an.m113094b(context, "sp_appId", str);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public final Context m111989e() {
        WeakReference<Context> weakReference = this.f122725p;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: e */
    public final void m111990e(String str) {
        Context context;
        try {
            this.f122721l = str;
            if (TextUtils.isEmpty(str) || (context = this.f122713d) == null) {
                return;
            }
            C16497an.m113094b(context, "sp_appKey", str);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m111991f() {
        return this.f122718i;
    }

    /* JADX INFO: renamed from: f */
    public final void m111992f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f122714e = str;
    }

    /* JADX INFO: renamed from: g */
    public final String m111993g() {
        try {
            if (!TextUtils.isEmpty(this.f122714e)) {
                return this.f122714e;
            }
            Context context = this.f122713d;
            if (context == null) {
                return null;
            }
            String packageName = context.getPackageName();
            this.f122714e = packageName;
            return packageName;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m111994h() {
        if (!TextUtils.isEmpty(this.f122722m)) {
            return this.f122722m;
        }
        Context context = this.f122713d;
        if (context != null) {
            return (String) C16497an.m113093a(context, "sp_wx_appKey", "");
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m111995i() {
        return this.f122726q;
    }

    /* JADX INFO: renamed from: j */
    public final int m111996j() {
        return this.f122727r;
    }

    /* JADX INFO: renamed from: k */
    public final String m111997k() {
        try {
            if (!TextUtils.isEmpty(this.f122712c)) {
                return this.f122712c;
            }
            Context context = this.f122713d;
            if (context != null) {
                return (String) C16497an.m113093a(context, "sp_appId", "");
            }
            return "";
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m111998l() {
        if (!TextUtils.isEmpty(this.f122728s)) {
            return this.f122728s;
        }
        try {
            String md5 = SameMD5.getMD5(C16315c.m112030m().m111997k() + C16315c.m112030m().m111980b());
            this.f122728s = md5;
            return md5;
        } catch (Exception unused) {
            return "";
        }
    }
}
