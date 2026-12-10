package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ah */
/* JADX INFO: loaded from: classes3.dex */
public final class C16491ah {

    /* JADX INFO: renamed from: a */
    public volatile JSONObject f123523a;

    /* JADX INFO: renamed from: b */
    private final Object f123524b;

    /* JADX INFO: renamed from: c */
    private final Object f123525c;

    /* JADX INFO: renamed from: d */
    private final Object f123526d;

    /* JADX INFO: renamed from: e */
    private final Object f123527e;

    /* JADX INFO: renamed from: f */
    private String f123528f;

    /* JADX INFO: renamed from: g */
    private volatile ConcurrentHashMap<String, Boolean> f123529g;

    /* JADX INFO: renamed from: h */
    private volatile ConcurrentHashMap<String, Integer> f123530h;

    /* JADX INFO: renamed from: i */
    private volatile C16180g f123531i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ah$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        private static final C16491ah f123532a = new C16491ah();
    }

    private C16491ah() {
        this.f123524b = new Object();
        this.f123525c = new Object();
        this.f123526d = new Object();
        this.f123527e = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static C16491ah m112977a() {
        return a.f123532a;
    }

    /* JADX INFO: renamed from: a */
    private static Integer m112978a(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e A[Catch: all -> 0x0014, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:20:0x003a, B:22:0x003e, B:23:0x0046, B:13:0x0016, B:15:0x001e, B:16:0x002a, B:19:0x0038), top: B:33:0x0003, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    private boolean m112979a(boolean z2) {
        synchronized (this.f123527e) {
            if (this.f123531i == null || this.f123531i.m111271K() == 1 || !z2) {
                try {
                    if (TextUtils.isEmpty(this.f123528f)) {
                        this.f123528f = C16303a.m111877a().m111880a(MBridgeConstans.SDK_APP_ID);
                    }
                    this.f123531i = C16181h.m111482a().m111485a(this.f123528f);
                } catch (Exception unused) {
                    this.f123531i = null;
                }
                if (this.f123531i != null) {
                    this.f123523a = this.f123531i.m111316am();
                }
            } else if (this.f123531i != null) {
                this.f123523a = this.f123531i.m111316am();
            }
            throw th;
        }
        return this.f123531i == null || this.f123523a == null;
    }

    /* JADX INFO: renamed from: b */
    private int m112980b(String str, int i3) {
        if (m112979a(true)) {
            return i3;
        }
        try {
            return this.f123523a.optInt(str, i3);
        } catch (Exception unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m112981b(String str, String str2, int i3) {
        if (m112979a(true)) {
            return i3;
        }
        try {
            String strOptString = this.f123523a.optString(str, "");
            if (TextUtils.isEmpty(strOptString)) {
                return i3;
            }
            String strM113184a = C16528z.m113184a(strOptString);
            return TextUtils.isEmpty(strM113184a) ? i3 : new JSONObject(strM113184a).optInt(str2, i3);
        } catch (Exception unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Boolean m112982b(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, Integer> m112983b() {
        synchronized (this.f123524b) {
            try {
                if (this.f123530h == null) {
                    this.f123530h = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f123530h;
    }

    /* JADX INFO: renamed from: b */
    private boolean m112984b(String str, boolean z2, boolean z3) {
        if (m112979a(z3)) {
            return z2;
        }
        try {
            return this.f123523a.optInt(str, z2 ? 1 : 0) != 0;
        } catch (Exception unused) {
            return z2;
        }
    }

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, Boolean> m112985c() {
        synchronized (this.f123526d) {
            try {
                if (this.f123529g == null) {
                    this.f123529g = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f123529g;
    }

    /* JADX INFO: renamed from: a */
    public final int m112986a(String str, int i3) {
        Integer numValueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return i3;
            }
            ConcurrentHashMap<String, Integer> concurrentHashMapM112983b = m112983b();
            Integer numM112978a = m112978a(str, concurrentHashMapM112983b);
            if (numM112978a != null) {
                return numM112978a.intValue();
            }
            try {
                numValueOf = Integer.valueOf(m112980b(str, i3));
            } catch (Exception unused) {
                numValueOf = Integer.valueOf(i3);
            }
            concurrentHashMapM112983b.put(str, numValueOf);
            return numValueOf.intValue();
        } catch (Exception unused2) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m112987a(String str, String str2, int i3) {
        Integer numValueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> concurrentHashMapM112983b = m112983b();
                Integer numM112978a = m112978a(str3, concurrentHashMapM112983b);
                if (numM112978a != null) {
                    return numM112978a.intValue();
                }
                try {
                    numValueOf = Integer.valueOf(m112981b(str, str2, i3));
                } catch (Exception unused) {
                    numValueOf = Integer.valueOf(i3);
                }
                concurrentHashMapM112983b.put(str3, numValueOf);
                return numValueOf.intValue();
            }
            return m112986a(str2, i3);
        } catch (Exception unused2) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112988a(String str, boolean z2) {
        try {
            return m112989a(str, z2, true);
        } catch (Exception unused) {
            return z2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112989a(String str, boolean z2, boolean z3) {
        Boolean boolValueOf;
        Boolean boolM112982b;
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            ConcurrentHashMap<String, Boolean> concurrentHashMapM112985c = m112985c();
            if (z3 && (boolM112982b = m112982b(str, concurrentHashMapM112985c)) != null) {
                return boolM112982b.booleanValue();
            }
            try {
                boolValueOf = Boolean.valueOf(m112984b(str, z2, z3));
            } catch (Exception unused) {
                boolValueOf = Boolean.valueOf(z2);
            }
            concurrentHashMapM112985c.put(str, boolValueOf);
            return boolValueOf.booleanValue();
        } catch (Exception unused2) {
            return z2;
        }
    }
}
