package com.yandex.metrica.impl.p356ob;

import android.util.Log;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zo */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC21195zo {

    /* JADX INFO: renamed from: a */
    private volatile boolean f149423a;

    public AbstractC21195zo(boolean z2) {
        this.f149423a = false;
        this.f149423a = z2;
    }

    /* JADX INFO: renamed from: d */
    private String m133560d(String str, Object[] objArr) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(mo130049a());
            if (str == null) {
                str = "";
            }
            sb.append(String.format(Locale.US, str, objArr));
            return sb.toString();
        } catch (Throwable unused) {
            return mo130049a();
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract String mo130049a();

    /* JADX INFO: renamed from: a */
    void m133561a(int i3, String str) {
        if (mo133395f()) {
            String strMo130546b = mo130546b();
            StringBuilder sb = new StringBuilder();
            sb.append(mo130049a());
            if (str == null) {
                str = "";
            }
            sb.append(str);
            Log.println(i3, strMo130546b, sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133562a(String str) {
        m133561a(6, str);
    }

    /* JADX INFO: renamed from: a */
    public void m133563a(String str, Object... objArr) {
        if (mo133395f()) {
            Log.println(4, mo130546b(), m133560d(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133564a(Throwable th, String str) {
        if (this.f149423a) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(mo130049a());
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            sb.append(sb2.toString());
            sb.append("\n");
            sb.append(Log.getStackTraceString(th));
            Log.println(6, MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133565a(Throwable th, String str, Object... objArr) {
        Log.println(6, mo130546b(), m133560d(str, objArr) + "\n" + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: b */
    protected abstract String mo130546b();

    /* JADX INFO: renamed from: b */
    public void m133566b(String str) {
        m133561a(4, str);
    }

    /* JADX INFO: renamed from: b */
    public void m133567b(String str, Object... objArr) {
        Log.println(5, mo130546b(), m133560d(str, objArr));
    }

    /* JADX INFO: renamed from: c */
    public void m133568c(String str) {
        m133561a(5, str);
    }

    /* JADX INFO: renamed from: c */
    public void m133569c(String str, Object... objArr) {
        if (mo133395f()) {
            Log.println(5, mo130546b(), m133560d(str, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m133570c() {
        return this.f149423a;
    }

    /* JADX INFO: renamed from: d */
    public void m133571d() {
        this.f149423a = false;
    }

    /* JADX INFO: renamed from: e */
    public void m133572e() {
        this.f149423a = true;
    }

    /* JADX INFO: renamed from: f */
    protected boolean mo133395f() {
        return this.f149423a;
    }
}
