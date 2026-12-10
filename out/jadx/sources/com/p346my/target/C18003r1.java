package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.MyTargetConfig;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.MyTargetVersion;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C18003r1 {

    /* JADX INFO: renamed from: n */
    public static final C18003r1 f129004n = new C18003r1();

    /* JADX INFO: renamed from: a */
    public final C18131z f129005a = new C18131z();

    /* JADX INFO: renamed from: b */
    public final C17872k1 f129006b = new C17872k1();

    /* JADX INFO: renamed from: c */
    public final C17953o1 f129007c = new C17953o1();

    /* JADX INFO: renamed from: d */
    public final C18085w1 f129008d = new C18085w1();

    /* JADX INFO: renamed from: e */
    public final C17929n7 f129009e = new C17929n7();

    /* JADX INFO: renamed from: f */
    public final C17788f2 f129010f = new C17788f2();

    /* JADX INFO: renamed from: g */
    public final C17905m0 f129011g = new C17905m0();

    /* JADX INFO: renamed from: h */
    public final C17854j0 f129012h = new C17854j0();

    /* JADX INFO: renamed from: i */
    public final C17837i0 f129013i = new C17837i0();

    /* JADX INFO: renamed from: j */
    public final C17780eb f129014j = new C17780eb();

    /* JADX INFO: renamed from: k */
    public final C17809g6 f129015k = new C17809g6();

    /* JADX INFO: renamed from: l */
    public volatile String f129016l = null;

    /* JADX INFO: renamed from: m */
    public volatile String f129017m = null;

    /* JADX INFO: renamed from: b */
    public static C18003r1 m117713b() {
        return f129004n;
    }

    /* JADX INFO: renamed from: a */
    public final long m117714a(C18024s5 c18024s5, int i3, long j3) {
        if (c18024s5 == null) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c18024s5.m117902b(i3, jCurrentTimeMillis - j3);
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    public C17855j1 m117715a() {
        return this.f129006b.m117099a();
    }

    /* JADX INFO: renamed from: a */
    public String m117716a(Context context) {
        return this.f129006b.m117100a(context);
    }

    /* JADX INFO: renamed from: a */
    public String m117717a(MyTargetConfig myTargetConfig, MyTargetPrivacy myTargetPrivacy, Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("FingerprintDataProvider: You must not call getBidderToken method from main thread");
            return "";
        }
        if (this.f129016l == null) {
            synchronized (this) {
                try {
                    if (this.f129016l == null) {
                        HashMap map = new HashMap();
                        map.put("sdk_ver_int", MyTargetVersion.VERSION_INT);
                        map.putAll(this.f129006b.m117101a(myTargetConfig, context));
                        this.f129016l = AbstractC17923n1.m117364a(map);
                        map.putAll(this.f129008d.m118131a(myTargetConfig, context));
                        map.putAll(this.f129010f.m116751a(myTargetConfig, context));
                        this.f129017m = AbstractC17923n1.m117364a(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = myTargetPrivacy.isConsent() ? this.f129017m : this.f129016l;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: a */
    public Map m117718a(MyTargetConfig myTargetConfig, MyTargetPrivacy myTargetPrivacy, C18024s5 c18024s5, Context context) {
        Map map;
        Map mapM117414a;
        Map mapM116751a;
        Map mapM117021a;
        HashMap map2;
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("FingerprintDataProvider: You must not call collectData method from main thread");
            return Collections.emptyMap();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map mapM118378a = this.f129005a.m118378a(myTargetConfig, context);
        m117714a(c18024s5, 23, jCurrentTimeMillis);
        Map mapM117101a = this.f129006b.m117101a(myTargetConfig, context);
        long jM117714a = m117714a(c18024s5, 10, jCurrentTimeMillis);
        Map mapM116743a = this.f129014j.m116743a(myTargetConfig, context);
        m117714a(c18024s5, 21, jM117714a);
        Map mapM116954a = this.f129013i.m116954a(myTargetConfig, context);
        long jM117714a2 = m117714a(c18024s5, 16, jM117714a);
        Map mapM116850a = this.f129015k.m116850a(myTargetConfig, context);
        m117714a(c18024s5, 22, jM117714a2);
        Map map3 = new HashMap();
        if (myTargetPrivacy.isConsent()) {
            this.f129007c.m117498b(myTargetConfig, context);
            long jM117714a3 = m117714a(c18024s5, 15, jM117714a2);
            Map mapM118131a = this.f129008d.m118131a(myTargetConfig, context);
            long jM117714a4 = m117714a(c18024s5, 11, jM117714a3);
            mapM117414a = this.f129009e.m117414a(myTargetConfig, context);
            long jM117714a5 = m117714a(c18024s5, 14, jM117714a4);
            mapM116751a = this.f129010f.m116751a(myTargetConfig, context);
            long jM117714a6 = m117714a(c18024s5, 13, jM117714a5);
            mapM117021a = this.f129012h.m117021a(myTargetConfig, context);
            long jM117714a7 = m117714a(c18024s5, 17, jM117714a6);
            Map mapM117287a = this.f129011g.m117287a(myTargetConfig, context);
            m117714a(c18024s5, 18, jM117714a7);
            map3 = mapM117287a;
            map = mapM118131a;
        } else {
            map = map3;
            mapM117414a = map;
            mapM116751a = mapM117414a;
            mapM117021a = mapM116751a;
        }
        synchronized (this) {
            try {
                map2 = new HashMap();
                map2.putAll(mapM118378a);
                map2.putAll(mapM117101a);
                map2.putAll(mapM116743a);
                map2.putAll(mapM116954a);
                map2.putAll(mapM116850a);
                if (myTargetPrivacy.isConsent()) {
                    C17953o1.d dVarM117495a = this.f129007c.m117495a();
                    if (c18024s5 != null) {
                        c18024s5.m117902b(15, dVarM117495a.m117504a());
                    }
                    map2.putAll(dVarM117495a.m117505b());
                    map2.putAll(map);
                    map2.putAll(mapM117414a);
                    map2.putAll(mapM116751a);
                    map2.putAll(mapM117021a);
                    map2.putAll(map3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public void m117719a(MyTargetConfig myTargetConfig, Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("FingerprintDataProvider: You must not call collectData method from main thread");
            return;
        }
        this.f129005a.m118378a(myTargetConfig, context);
        this.f129006b.m117101a(myTargetConfig, context);
        this.f129008d.m118131a(myTargetConfig, context);
        this.f129010f.m116751a(myTargetConfig, context);
    }
}
