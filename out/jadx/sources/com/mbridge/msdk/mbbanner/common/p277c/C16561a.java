package com.mbridge.msdk.mbbanner.common.p277c;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbanner.common.p275a.C16552a;
import com.mbridge.msdk.mbbanner.common.p275a.C16553b;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16559d;
import com.mbridge.msdk.mbbanner.common.p278d.C16571a;
import com.mbridge.msdk.mbbanner.common.util.C16574a;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.c.a */
/* JADX INFO: loaded from: classes6.dex */
public class C16561a {

    /* JADX INFO: renamed from: a */
    private static final String f123832a = "a";

    /* JADX INFO: renamed from: h */
    private static volatile C16561a f123833h;

    /* JADX INFO: renamed from: b */
    private Context f123834b = C16315c.m112030m().m111984c();

    /* JADX INFO: renamed from: c */
    private C16574a f123835c = new C16574a();

    /* JADX INFO: renamed from: d */
    private Map<String, C16553b> f123836d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private Map<String, Boolean> f123837e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    private Map<String, Handler> f123838f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g */
    private Map<String, Integer> f123839g = new ConcurrentHashMap();

    private C16561a() {
    }

    /* JADX INFO: renamed from: a */
    public static C16561a m113299a() {
        if (f123833h == null) {
            synchronized (C16561a.class) {
                try {
                    if (f123833h == null) {
                        f123833h = new C16561a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123833h;
    }

    /* JADX INFO: renamed from: a */
    public final void m113304a(int i3, String str, String str2, C16552a c16552a, InterfaceC16557b interfaceC16557b) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Integer num;
        int iIntValue = (!this.f123839g.containsKey(str2) || (num = this.f123839g.get(str2)) == null) ? 0 : num.intValue();
        if (i3 == 1) {
            if (this.f123838f.containsKey(str2) && (handler = this.f123838f.get(str2)) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f123839g.put(str2, Integer.valueOf(i3));
            return;
        }
        if (i3 == 2) {
            if (iIntValue == 1) {
                if (this.f123838f.containsKey(str2) && (handler2 = this.f123838f.get(str2)) != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                this.f123839g.put(str2, Integer.valueOf(i3));
                return;
            }
            return;
        }
        if (i3 == 3) {
            if (iIntValue == 2 || iIntValue == 4) {
                this.f123839g.put(str2, 1);
                m113308b(str, str2, c16552a, interfaceC16557b);
                return;
            }
            return;
        }
        if (i3 != 4) {
            return;
        }
        if (iIntValue == 0) {
            this.f123839g.put(str2, 0);
            return;
        }
        if (this.f123838f.containsKey(str2) && (handler3 = this.f123838f.get(str2)) != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        this.f123839g.put(str2, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public final void m113305a(String str) {
        if (this.f123838f.containsKey(str)) {
            Handler handler = this.f123838f.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f123838f.remove(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113306a(String str, String str2, final C16552a c16552a, InterfaceC16557b interfaceC16557b) {
        C16553b c16553b;
        Boolean bool;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        String strM113281e = c16552a.m113281e();
        C16456c c16456cM113400a = C16571a.m113400a(str2, strM113281e);
        c16456cM113400a.m112716i(!TextUtils.isEmpty(c16552a.m113278c()) ? "1" : "0");
        c16456cM113400a.m112706e(c16552a.m113278c());
        c16456cM113400a.m112693b(c16552a.m113282f() ? "1" : "2");
        c16456cM113400a.m112701d(c16552a.m113282f() ? 1 : 2);
        c16456cM113400a.m112705e(c16552a.m113276b());
        C16571a.m113402a("2000123", c16456cM113400a, null);
        if (this.f123834b == null) {
            C16309b c16309b = new C16309b(880025);
            c16309b.m111947a(mBridgeIds);
            c16309b.m111953b(strM113281e);
            this.f123835c.m113406a(interfaceC16557b, c16309b);
            return;
        }
        if (interfaceC16557b == null) {
            C16309b c16309b2 = new C16309b(880001);
            c16309b2.m111947a(mBridgeIds);
            c16309b2.m111953b(strM113281e);
            this.f123835c.m113406a(interfaceC16557b, c16309b2);
            return;
        }
        Map<String, Boolean> map = this.f123837e;
        if (map != null && map.containsKey(str2) && (bool = this.f123837e.get(str2)) != null && bool.booleanValue()) {
            C16309b c16309b3 = new C16309b(880016, "Current unit is loading!");
            c16309b3.m111947a(mBridgeIds);
            c16309b3.m111953b(strM113281e);
            this.f123835c.m113406a(interfaceC16557b, c16309b3);
            return;
        }
        this.f123837e.put(str2, Boolean.TRUE);
        if (this.f123836d.containsKey(str2)) {
            c16553b = this.f123836d.get(str2);
        } else {
            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), str2);
            if (c16184kM111494d == null) {
                c16184kM111494d = C16184k.m111519d(str2);
            }
            C16553b c16553b2 = new C16553b(str2, "", 0, c16184kM111494d.m111463w());
            this.f123836d.put(str2, c16553b2);
            c16553b = c16553b2;
        }
        c16553b.m113287b(strM113281e);
        new C16562b(this.f123834b, c16553b, interfaceC16557b, this.f123835c).m113323a(str, str2, c16552a, new InterfaceC16559d() { // from class: com.mbridge.msdk.mbbanner.common.c.a.1
            @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16559d
            /* JADX INFO: renamed from: a */
            public final void mo113298a(String str3) {
                synchronized (C16561a.m113299a()) {
                    c16552a.m113274a("");
                    C16561a.this.f123837e.put(str3, Boolean.FALSE);
                }
            }
        });
        C16571a.m113402a("2000125", c16456cM113400a, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m113307b() {
        Map<String, C16553b> map = this.f123836d;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.f123837e;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.f123838f;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.f123838f.clear();
        }
        Map<String, Integer> map4 = this.f123839g;
        if (map4 != null) {
            map4.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m113308b(final String str, final String str2, final C16552a c16552a, final InterfaceC16557b interfaceC16557b) {
        Handler handler;
        final MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        if (c16552a == null || c16552a.m113276b() <= 0) {
            C16489af.m112967b(f123832a, "doUnitRotation: Illegal banner request parameters! && unitId=" + str2);
            return;
        }
        if (this.f123838f.containsKey(str2)) {
            handler = this.f123838f.get(str2);
        } else {
            handler = new Handler();
            this.f123838f.put(str2, handler);
        }
        Handler handler2 = handler;
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.a.2
            @Override // java.lang.Runnable
            public final void run() {
                Boolean bool;
                if (C16561a.this.f123837e == null || !C16561a.this.f123837e.containsKey(str2) || (bool = (Boolean) C16561a.this.f123837e.get(str2)) == null || !bool.booleanValue()) {
                    if (C16561a.this.f123839g.containsKey(str2)) {
                        Integer num = (Integer) C16561a.this.f123839g.get(str2);
                        int iIntValue = num != null ? num.intValue() : 0;
                        if (iIntValue == 2 || iIntValue == 4) {
                            C16489af.m112967b(C16561a.f123832a, "doUnitRotation: autoRotationStatus=" + iIntValue + " && unitId=" + str2);
                            if (C16561a.this.f123835c != null) {
                                C16309b c16309b = new C16309b(880026);
                                c16309b.m111947a(mBridgeIds);
                                C16561a.this.f123835c.m113406a(interfaceC16557b, c16309b);
                                return;
                            }
                            return;
                        }
                    }
                    C16561a.this.m113306a(str, str2, c16552a, interfaceC16557b);
                }
            }
        };
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            handler2.postDelayed(runnable, c16552a.m113276b());
        }
    }
}
