package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.broadcast.NetWorkChangeReceiver;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16183j;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C16524v {

    /* JADX INFO: renamed from: a */
    IntentFilter f123646a;

    /* JADX INFO: renamed from: b */
    private JSONObject f123647b;

    /* JADX INFO: renamed from: c */
    private C16183j f123648c;

    /* JADX INFO: renamed from: d */
    private long f123649d;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f123650e;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.v$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        static final C16524v f123651a = new C16524v();
    }

    private C16524v() {
        this.f123647b = new JSONObject();
        this.f123650e = new NetWorkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.f123646a = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
    }

    /* JADX INFO: renamed from: a */
    public static C16524v m113174a() {
        return a.f123651a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113175a(String str) {
        if (this.f123647b == null) {
            this.f123647b = new JSONObject();
        }
        try {
            if (!this.f123647b.optString("KEY_INFO", "").equals(str)) {
                this.f123647b.put("KEY_INFO", str);
                C16505c.m113125b(C16315c.m112030m().m111984c(), "KEY_INFO", str);
            }
        } catch (Exception e3) {
            C16489af.m112967b("NetAddressManager", e3.getMessage());
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f123647b.put("KEY_TIME", jCurrentTimeMillis);
            C16505c.m113125b(C16315c.m112030m().m111984c(), "KEY_TIME", Long.valueOf(jCurrentTimeMillis));
        } catch (Exception e4) {
            C16489af.m112967b("NetAddressManager", e4.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m113176b() {
        try {
            if (this.f123647b == null) {
                this.f123647b = new JSONObject();
            }
            if (this.f123647b.length() < 2) {
                try {
                    this.f123647b.put("KEY_INFO", (String) C16505c.m113124a(C16315c.m112030m().m111984c(), "KEY_INFO", ""));
                } catch (Exception e3) {
                    C16489af.m112967b("NetAddressManager", e3.getMessage());
                }
                try {
                    this.f123647b.put("KEY_TIME", ((Long) C16505c.m113124a(C16315c.m112030m().m111984c(), "KEY_TIME", 0L)).longValue());
                } catch (Exception e4) {
                    C16489af.m112967b("NetAddressManager", e4.getMessage());
                }
            }
            String strOptString = this.f123647b.optString("KEY_INFO");
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
            return System.currentTimeMillis() - this.f123647b.optLong("KEY_TIME") > (c16180gM111485a != null ? c16180gM111485a.m111335c() : 3600L) * 1000 ? "" : strOptString;
        } catch (Exception e5) {
            C16489af.m112967b("NetAddressManager", e5.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m113177c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f123649d > 3000) {
            if (this.f123648c == null) {
                this.f123648c = new C16183j();
            }
            this.f123648c.m111513a(C16315c.m112030m().m111984c(), C16315c.m112030m().m111997k(), C16315c.m112030m().m111980b());
            this.f123649d = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m113178d() {
        Context contextM111984c;
        try {
            if (C16181h.m111482a().m111485a(C16315c.m112030m().m111997k()).m111287a() != 1 || (contextM111984c = C16315c.m112030m().m111984c()) == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            this.f123646a = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            contextM111984c.registerReceiver(this.f123650e, this.f123646a);
        } catch (Exception e3) {
            C16489af.m112967b("NetAddressManager", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m113179e() {
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c != null) {
            try {
                contextM111984c.unregisterReceiver(this.f123650e);
            } catch (Exception e3) {
                C16489af.m112967b("NetAddressManager", e3.getMessage());
            }
        }
    }
}
