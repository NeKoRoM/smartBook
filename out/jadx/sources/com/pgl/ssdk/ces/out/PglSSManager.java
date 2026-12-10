package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.AbstractC18315c;
import com.pgl.ssdk.C18307S;
import com.pgl.ssdk.C18339u;
import com.pgl.ssdk.C18340v;
import com.pgl.ssdk.ces.C18316a;
import com.pgl.ssdk.ces.C18317b;
import com.pgl.ssdk.ces.C18318c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class PglSSManager {
    public static final int INIT_STATUS_FAIL_CONTEXT_NULL = 4;
    public static final int INIT_STATUS_FAIL_SO_LOADFAIL = 3;
    public static final int INIT_STATUS_FAIL_SO_MISSING = 2;
    public static final int INIT_STATUS_OK = 0;
    public static final int INIT_STATUS_UNINITIALIZE = 1;

    /* JADX INFO: renamed from: c */
    private static volatile PglSSManager f130508c;

    /* JADX INFO: renamed from: a */
    private final C18318c f130509a;

    /* JADX INFO: renamed from: b */
    private volatile int f130510b = 0;

    private PglSSManager(Context context, PglSSConfig pglSSConfig) {
        this.f130509a = C18318c.m119255a(context, pglSSConfig.getAppId(), pglSSConfig.getOVRegionType(), pglSSConfig.getCollectMode(), pglSSConfig.getAdSdkVersionCode());
    }

    public static int getInitStatus() {
        return C18318c.m119259f();
    }

    public static PglSSManager getInstance() {
        return f130508c;
    }

    public static String getLoadError() {
        if (C18318c.m119261h() != null) {
            return C18318c.m119261h().f130464b;
        }
        return null;
    }

    @DungeonFlag
    public static PglSSManager init(Context context, PglSSConfig pglSSConfig, String str, String str2, String str3, String str4) {
        if (context == null && pglSSConfig == null) {
            return null;
        }
        if (f130508c == null) {
            synchronized (PglSSManager.class) {
                try {
                    if (f130508c == null) {
                        f130508c = new PglSSManager(context, pglSSConfig);
                        if (C18318c.m119259f() == 0) {
                            f130508c.f130509a.m119265a(str, str3, str2, str4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f130508c;
    }

    public void checkEventVirtual(MotionEvent motionEvent) {
        if (C18318c.m119259f() == 0) {
            C18339u.m119324a(motionEvent, this.f130509a.f130486a);
        }
    }

    public long getECForBidding() {
        if (C18318c.m119259f() != 0) {
            return 0L;
        }
        try {
            return ((Long) C18316a.meta(154, this.f130509a.f130486a, null)).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public Map<String, String> getFeatureHash(String str, byte[] bArr) {
        if (C18318c.m119259f() != 0) {
            return null;
        }
        C18318c c18318c = this.f130509a;
        c18318c.getClass();
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) C18316a.meta(224, c18318c.f130486a, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public String getSofChara() {
        if (C18318c.m119259f() != 0) {
            return null;
        }
        this.f130509a.getClass();
        return C18340v.m119337c();
    }

    public String getToken() {
        if (C18318c.m119259f() != 0) {
            return null;
        }
        this.f130509a.getClass();
        return C18307S.m119244b();
    }

    public void reportNow(String str) {
        if (C18318c.m119259f() == 0) {
            if (this.f130510b % 5 == 0) {
                this.f130509a.m119264a(str);
            }
            this.f130510b++;
            this.f130509a.m119269c();
        }
    }

    public void setCnReportUrl(String str, boolean z2) {
        if (C18318c.m119259f() == 0) {
            C18318c c18318c = this.f130509a;
            c18318c.getClass();
            if (str != null && !str.equals(C18317b.f130479a) && z2) {
                c18318c.m119264a("updateUrl");
            }
            C18317b.f130479a = str;
        }
    }

    public void setCnTokenUrl(String str, boolean z2) {
        if (C18318c.m119259f() == 0) {
            this.f130509a.getClass();
            if (str != null && !str.equals(C18317b.f130480b) && z2) {
                C18307S.m119245c();
            }
            C18317b.f130480b = str;
        }
    }

    public void setCustomInfo(Map<String, Object> map) {
        if (C18318c.m119259f() == 0) {
            this.f130509a.m119266a(map);
            AbstractC18315c.m119253a(new Runnable() { // from class: com.pgl.ssdk.ces.out.PglSSManager.1
                @Override // java.lang.Runnable
                public void run() {
                    PglSSManager.this.f130509a.m119267b();
                }
            });
        }
    }

    public void setDeviceId(String str) {
        if (C18318c.m119259f() == 0) {
            this.f130509a.m119268b(str);
        }
    }

    public void setGaid(String str) {
        if (C18318c.m119259f() == 0) {
            this.f130509a.m119270c(str);
        }
    }

    public void setOaid(String str) {
        if (C18318c.m119259f() == 0) {
            this.f130509a.m119271d(str);
        }
    }
}
