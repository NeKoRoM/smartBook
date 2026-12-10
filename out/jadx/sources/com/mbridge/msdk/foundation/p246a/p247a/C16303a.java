package com.mbridge.msdk.foundation.p246a.p247a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.FastKV;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.a.a.a */
/* JADX INFO: loaded from: classes12.dex */
public class C16303a {

    /* JADX INFO: renamed from: a */
    public static final String f122657a = "a";

    /* JADX INFO: renamed from: c */
    private static C16303a f122658c;

    /* JADX INFO: renamed from: b */
    FastKV f122659b;

    private C16303a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C16303a m111877a() {
        try {
            if (f122658c == null) {
                f122658c = new C16303a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f122658c;
    }

    /* JADX INFO: renamed from: b */
    private void m111878b() {
        if (this.f122659b == null) {
            try {
                this.f122659b = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                this.f122659b = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m111879a(String str, int i3) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return i3;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    return fastKV.getInt(str, i3);
                } catch (Exception unused) {
                    return i3;
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(f122657a, "getInt error: " + e3.getMessage());
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public final String m111880a(String str) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return null;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    return fastKV.getString(str, "");
                } catch (Exception unused) {
                    return "";
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(f122657a, "get error: " + e3.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m111881a(String str, long j3) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                C16489af.m112967b(f122657a, "context is null in put");
                return;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    fastKV.putLong(str, j3);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(f122657a, "putLong error: " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111882a(String str, String str2) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    fastKV.putString(str, str2);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(f122657a, "put error: " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Long m111883b(String str) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                C16489af.m112967b(f122657a, "context is null in get");
                return 0L;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    return Long.valueOf(fastKV.getLong(str, 0L));
                } catch (Exception unused) {
                    return 0L;
                }
            }
            return 0L;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(f122657a, "getLong error: " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m111884b(String str, int i3) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return;
            }
            m111878b();
            FastKV fastKV = this.f122659b;
            if (fastKV != null) {
                try {
                    fastKV.putInt(str, i3);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m111885c(String str) {
        if (C16315c.m112030m().m111984c() == null) {
            return;
        }
        m111878b();
        FastKV fastKV = this.f122659b;
        if (fastKV != null) {
            try {
                fastKV.remove(str);
            } catch (Exception unused) {
            }
        }
    }
}
