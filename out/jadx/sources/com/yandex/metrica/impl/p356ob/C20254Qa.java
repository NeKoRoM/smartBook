package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qa */
/* JADX INFO: loaded from: classes7.dex */
public class C20254Qa {

    /* JADX INFO: renamed from: x */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20254Qa f145935x;

    /* JADX INFO: renamed from: a */
    private final Map<String, C21098w8> f145936a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map<String, InterfaceC21179z8> f145937b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, InterfaceC21152y8> f145938c = new HashMap();

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C21044u8 f145939d;

    /* JADX INFO: renamed from: e */
    private final Context f145940e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C21098w8 f145941f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private C21098w8 f145942g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC21152y8 f145943h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private InterfaceC21152y8 f145944i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private InterfaceC21152y8 f145945j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private InterfaceC21152y8 f145946k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private InterfaceC21179z8 f145947l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private InterfaceC21179z8 f145948m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private InterfaceC21179z8 f145949n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private InterfaceC21179z8 f145950o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private InterfaceC21179z8 f145951p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private InterfaceC21179z8 f145952q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private C19877B8 f145953r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private C19852A8 f145954s;

    /* JADX INFO: renamed from: t */
    @Nullable
    private C19902C8 f145955t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private InterfaceC21179z8 f145956u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private C20152M8 f145957v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private final C20119L0 f145958w;

    public C20254Qa(Context context, @NonNull C21044u8 c21044u8, @NonNull C20119L0 c20119l0) {
        this.f145940e = context;
        this.f145939d = c21044u8;
        this.f145958w = c20119l0;
    }

    /* JADX INFO: renamed from: a */
    public static C20254Qa m130989a(Context context) {
        if (f145935x == null) {
            synchronized (C20254Qa.class) {
                try {
                    if (f145935x == null) {
                        f145935x = new C20254Qa(context.getApplicationContext(), C20202O8.m130869a(), new C20119L0());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f145935x;
    }

    /* JADX INFO: renamed from: a */
    private String m130990a(@NonNull String str) {
        if (!C20345U2.m131417a(21)) {
            return str;
        }
        try {
            File noBackupFilesDir = this.f145940e.getNoBackupFilesDir();
            if (noBackupFilesDir == null) {
                return str;
            }
            this.f145958w.getClass();
            File file = new File(noBackupFilesDir, str);
            if (!file.exists() && m130991a(noBackupFilesDir, str)) {
                m130991a(noBackupFilesDir, str + "-journal");
                m130991a(noBackupFilesDir, str + "-shm");
                m130991a(noBackupFilesDir, str + "-wal");
            }
            return file.getAbsolutePath();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m130991a(@NonNull File file, @NonNull String str) {
        File databasePath = this.f145940e.getDatabasePath(str);
        if (databasePath == null || !databasePath.exists()) {
            return false;
        }
        this.f145958w.getClass();
        return databasePath.renameTo(new File(file, str));
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC21152y8 m130992k() {
        C21098w8 c21098w8;
        if (this.f145945j == null) {
            synchronized (this) {
                try {
                    if (this.f145942g == null) {
                        this.f145942g = m130995a("metrica_aip.db", this.f145939d.m133098a());
                    }
                    c21098w8 = this.f145942g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f145945j = new C20204Oa(new C20177N8(c21098w8), "binary_data");
        }
        return this.f145945j;
    }

    /* JADX INFO: renamed from: l */
    private InterfaceC21179z8 m130993l() {
        C20152M8 c20152m8;
        if (this.f145951p == null) {
            synchronized (this) {
                try {
                    if (this.f145957v == null) {
                        String strM130990a = m130990a("metrica_client_data.db");
                        Context context = this.f145940e;
                        this.f145957v = new C20152M8(context, strM130990a, new C20544bn(context, "metrica_client_data.db"), this.f145939d.m133099b());
                    }
                    c20152m8 = this.f145957v;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f145951p = new C20278Ra("preferences", c20152m8);
        }
        return this.f145951p;
    }

    /* JADX INFO: renamed from: m */
    private InterfaceC21152y8 m130994m() {
        if (this.f145943h == null) {
            this.f145943h = new C20204Oa(new C20177N8(m131013r()), "binary_data");
        }
        return this.f145943h;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    C21098w8 m130995a(@NonNull String str, C19952E8 c19952e8) {
        return new C21098w8(this.f145940e, m130990a(str), c19952e8);
    }

    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC21152y8 m130996a() {
        try {
            if (this.f145946k == null) {
                this.f145946k = new C20229Pa(this.f145940e, EnumC19927D8.AUTO_INAPP, m130992k());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145946k;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC21152y8 m130997a(@NonNull C20553c4 c20553c4) {
        InterfaceC21152y8 c20204Oa;
        String string = c20553c4.toString();
        c20204Oa = this.f145938c.get(string);
        if (c20204Oa == null) {
            c20204Oa = new C20204Oa(new C20177N8(m131000c(c20553c4)), "binary_data");
            this.f145938c.put(string, c20204Oa);
        }
        return c20204Oa;
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC21152y8 m130998b() {
        return m130992k();
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC21179z8 m130999b(C20553c4 c20553c4) {
        InterfaceC21179z8 c20278Ra;
        String string = c20553c4.toString();
        c20278Ra = this.f145937b.get(string);
        if (c20278Ra == null) {
            c20278Ra = new C20278Ra(m131000c(c20553c4), "preferences");
            this.f145937b.put(string, c20278Ra);
        }
        return c20278Ra;
    }

    /* JADX INFO: renamed from: c */
    public synchronized C21098w8 m131000c(C20553c4 c20553c4) {
        C21098w8 c21098w8M130995a;
        String str = "db_metrica_" + c20553c4;
        c21098w8M130995a = this.f145936a.get(str);
        if (c21098w8M130995a == null) {
            c21098w8M130995a = m130995a(str, this.f145939d.m133100c());
            this.f145936a.put(str, c21098w8M130995a);
        }
        return c21098w8M130995a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized InterfaceC21179z8 m131001c() {
        try {
            if (this.f145952q == null) {
                this.f145952q = new C20303Sa(this.f145940e, EnumC19927D8.CLIENT, m130993l());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145952q;
    }

    /* JADX INFO: renamed from: d */
    public synchronized InterfaceC21179z8 m131002d() {
        return m130993l();
    }

    /* JADX INFO: renamed from: e */
    public synchronized C19852A8 m131003e() {
        try {
            if (this.f145954s == null) {
                this.f145954s = new C19852A8(m131013r());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145954s;
    }

    /* JADX INFO: renamed from: f */
    public synchronized C19877B8 m131004f() {
        try {
            if (this.f145953r == null) {
                this.f145953r = new C19877B8(m131013r());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145953r;
    }

    /* JADX INFO: renamed from: g */
    public synchronized InterfaceC21179z8 m131005g() {
        try {
            if (this.f145956u == null) {
                String strM130990a = m130990a("metrica_multiprocess_data.db");
                Context context = this.f145940e;
                this.f145956u = new C20278Ra("preferences", new C20152M8(context, strM130990a, new C20544bn(context, "metrica_multiprocess_data.db"), this.f145939d.m133101d()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145956u;
    }

    /* JADX INFO: renamed from: h */
    public synchronized C19902C8 m131006h() {
        try {
            if (this.f145955t == null) {
                this.f145955t = new C19902C8(m131013r(), "permissions");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145955t;
    }

    /* JADX INFO: renamed from: i */
    public synchronized InterfaceC21179z8 m131007i() {
        try {
            if (this.f145948m == null) {
                Context context = this.f145940e;
                EnumC19927D8 enumC19927D8 = EnumC19927D8.SERVICE;
                if (this.f145947l == null) {
                    this.f145947l = new C20278Ra(m131013r(), "preferences");
                }
                this.f145948m = new C20303Sa(context, enumC19927D8, this.f145947l);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145948m;
    }

    /* JADX INFO: renamed from: j */
    public synchronized InterfaceC21179z8 m131008j() {
        try {
            if (this.f145947l == null) {
                this.f145947l = new C20278Ra(m131013r(), "preferences");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145947l;
    }

    /* JADX INFO: renamed from: n */
    public synchronized InterfaceC21152y8 m131009n() {
        try {
            if (this.f145944i == null) {
                this.f145944i = new C20229Pa(this.f145940e, EnumC19927D8.SERVICE, m130994m());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145944i;
    }

    /* JADX INFO: renamed from: o */
    public synchronized InterfaceC21152y8 m131010o() {
        return m130994m();
    }

    /* JADX INFO: renamed from: p */
    public synchronized InterfaceC21179z8 m131011p() {
        try {
            if (this.f145950o == null) {
                Context context = this.f145940e;
                EnumC19927D8 enumC19927D8 = EnumC19927D8.SERVICE;
                if (this.f145949n == null) {
                    this.f145949n = new C20278Ra(m131013r(), "startup");
                }
                this.f145950o = new C20303Sa(context, enumC19927D8, this.f145949n);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145950o;
    }

    /* JADX INFO: renamed from: q */
    public synchronized InterfaceC21179z8 m131012q() {
        try {
            if (this.f145949n == null) {
                this.f145949n = new C20278Ra(m131013r(), "startup");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145949n;
    }

    /* JADX INFO: renamed from: r */
    public synchronized C21098w8 m131013r() {
        try {
            if (this.f145941f == null) {
                this.f145941f = m130995a("metrica_data.db", this.f145939d.m133102e());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145941f;
    }
}
