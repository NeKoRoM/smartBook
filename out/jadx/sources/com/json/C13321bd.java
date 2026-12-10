package com.json;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.bd */
/* JADX INFO: loaded from: classes6.dex */
public class C13321bd {

    /* JADX INFO: renamed from: a */
    private final InterfaceC13358ce f99384a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap<String, Object> f99385b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f99386c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f99387d;

    /* JADX INFO: renamed from: com.ironsource.bd$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f99388a;

        a(Context context) {
            this.f99388a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C13321bd.this.m93674e(this.f99388a);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            C13321bd.this.f99386c.set(false);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.bd$b */
    /* JADX INFO: loaded from: classes14.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        static volatile C13321bd f99390a = new C13321bd(null);

        private b() {
        }
    }

    private C13321bd() {
        this.f99386c = new AtomicBoolean(false);
        this.f99387d = new AtomicBoolean(false);
        this.f99384a = C13439el.m94407N().mo94422f();
        this.f99385b = new ConcurrentHashMap<>();
    }

    /* synthetic */ C13321bd(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    static C13321bd m93667a() {
        return b.f99390a;
    }

    /* JADX INFO: renamed from: a */
    private void m93669a(Context context) {
        if (this.f99386c.get()) {
            return;
        }
        try {
            this.f99386c.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            this.f99386c.set(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m93671a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.f99385b.put(str, obj);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m93672a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return this.f99385b.containsKey(str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m93673d(Context context) {
        if (context == null || this.f99387d.getAndSet(true)) {
            return;
        }
        m93671a("auid", this.f99384a.mo93953s(context));
        m93671a("model", this.f99384a.mo93925e());
        m93671a(C12918ad.f95481r, this.f99384a.mo93928g());
        m93671a(C12918ad.f95495y, this.f99384a.mo93939l());
        String strMo93944o = this.f99384a.mo93944o();
        if (strMo93944o != null) {
            m93671a(C12918ad.f95497z, strMo93944o.replaceAll("[^0-9/.]", ""));
            m93671a(C12918ad.f95389C, strMo93944o);
        }
        m93671a(C12918ad.f95437a, String.valueOf(this.f99384a.mo93936k()));
        String strMo93935j = this.f99384a.mo93935j(context);
        if (!TextUtils.isEmpty(strMo93935j)) {
            m93671a(C12918ad.f95496y0, strMo93935j);
        }
        String strM98624e = C14165v3.m98624e(context);
        if (!TextUtils.isEmpty(strM98624e)) {
            m93671a(C12918ad.f95475o, strM98624e);
        }
        String strMo93933i = this.f99384a.mo93933i(context);
        if (!TextUtils.isEmpty(strMo93933i)) {
            m93671a(C12918ad.f95470l0, strMo93933i);
        }
        m93671a("bid", context.getPackageName());
        m93671a(C12918ad.f95485t, String.valueOf(this.f99384a.mo93931h(context)));
        m93671a(C12918ad.f95421S, "2.0");
        m93671a(C12918ad.f95423T, Long.valueOf(C14165v3.m98625f(context)));
        m93671a(C12918ad.f95419R, Long.valueOf(C14165v3.m98622d(context)));
        m93671a(C12918ad.f95446d, C14165v3.m98618b(context));
        m93671a(C12918ad.f95395F, Integer.valueOf(C13977r8.m97696f(context)));
        m93671a(C12918ad.f95415P, C13977r8.m97697g(context));
        m93671a("stid", C14148un.m98541c(context));
        m93671a(C12918ad.f95385A, "android");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m93674e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String strMo93947p = this.f99384a.mo93947p(context);
            if (!TextUtils.isEmpty(strMo93947p)) {
                m93671a(C12918ad.f95392D0, strMo93947p);
            }
            String strMo93916a = this.f99384a.mo93916a(context);
            if (TextUtils.isEmpty(strMo93916a)) {
                return;
            }
            m93671a(C12918ad.f95479q, Boolean.valueOf(Boolean.parseBoolean(strMo93916a)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    private void m93675f(Context context) {
        if (context == null) {
            return;
        }
        m93669a(context);
        String strMo93906D = this.f99384a.mo93906D(context);
        if (!TextUtils.isEmpty(strMo93906D)) {
            m93671a(C12918ad.f95488u0, strMo93906D);
        } else if (m93672a(C12918ad.f95488u0)) {
            m93679b(C12918ad.f95488u0);
        }
        String strMo93919b = this.f99384a.mo93919b(context);
        if (!TextUtils.isEmpty(strMo93919b)) {
            m93671a(C12918ad.f95477p, strMo93919b.toUpperCase(Locale.getDefault()));
        }
        String strMo93918b = this.f99384a.mo93918b();
        if (!TextUtils.isEmpty(strMo93918b)) {
            m93671a("tz", strMo93918b);
        }
        String strM97836b = C14014s8.m97836b(context);
        if (!TextUtils.isEmpty(strM97836b) && !strM97836b.equals("none")) {
            m93671a(C12918ad.f95464j, strM97836b);
        }
        String strM97839d = C14014s8.m97839d(context);
        if (!TextUtils.isEmpty(strM97839d)) {
            m93671a(C12918ad.f95467k, strM97839d);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            m93671a("vpn", Boolean.valueOf(C14014s8.m97840e(context)));
        }
        String strMo93943n = this.f99384a.mo93943n(context);
        if (!TextUtils.isEmpty(strMo93943n)) {
            m93671a("icc", strMo93943n);
        }
        int iMo93959y = this.f99384a.mo93959y(context);
        if (iMo93959y >= 0) {
            m93671a(C12918ad.f95422S0, Integer.valueOf(iMo93959y));
        }
        m93671a(C12918ad.f95424T0, this.f99384a.mo93903A(context));
        m93671a(C12918ad.f95426U0, this.f99384a.mo93910H(context));
        m93671a(C12918ad.f95431X, Float.valueOf(this.f99384a.mo93940m(context)));
        m93671a(C12918ad.f95471m, String.valueOf(this.f99384a.mo93942n()));
        m93671a(C12918ad.f95401I, Integer.valueOf(this.f99384a.mo93922d()));
        m93671a(C12918ad.f95399H, Integer.valueOf(this.f99384a.mo93934j()));
        m93671a(C12918ad.f95398G0, String.valueOf(this.f99384a.mo93932i()));
        m93671a(C12918ad.f95416P0, String.valueOf(this.f99384a.mo93946p()));
        m93671a("mcc", Integer.valueOf(C13977r8.m97692b(context)));
        m93671a("mnc", Integer.valueOf(C13977r8.m97693c(context)));
        m93671a(C12918ad.f95405K, Boolean.valueOf(this.f99384a.mo93920c()));
        m93671a(C12918ad.f95455g, Boolean.valueOf(this.f99384a.mo93909G(context)));
        m93671a(C12918ad.f95458h, Integer.valueOf(this.f99384a.mo93938l(context)));
        m93671a(C12918ad.f95440b, Boolean.valueOf(this.f99384a.mo93921c(context)));
        m93671a(C12918ad.f95391D, Boolean.valueOf(this.f99384a.mo93923d(context)));
        m93671a("rt", Boolean.valueOf(this.f99384a.mo93927f()));
        m93671a(C12918ad.f95417Q, String.valueOf(this.f99384a.mo93930h()));
        m93671a(C12918ad.f95449e, Integer.valueOf(this.f99384a.mo93957w(context)));
        m93671a(C12918ad.f95400H0, Boolean.valueOf(this.f99384a.mo93949q(context)));
        m93671a(C12918ad.f95443c, this.f99384a.mo93926f(context));
        m93671a(C12918ad.f95425U, this.f99384a.mo93952s());
    }

    /* JADX INFO: renamed from: a */
    protected void m93676a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.f99385b.get(str);
            if (!(obj instanceof JSONObject)) {
                m93671a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            m93671a(str, (Object) jSONObject2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m93677a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    m93671a(str, map.get(str));
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    protected JSONObject m93678b(Context context) throws JSONException {
        m93675f(context);
        return new JSONObject(C13394dd.m94214a(this.f99385b));
    }

    /* JADX INFO: renamed from: b */
    protected void m93679b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.f99385b.remove(str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m93680b(String str, Object obj) {
        m93671a(str, obj);
    }

    /* JADX INFO: renamed from: c */
    protected void m93681c(Context context) {
        try {
            m93673d(context);
            m93675f(context);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }
}
