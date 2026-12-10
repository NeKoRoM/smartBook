package io.appmetrica.analytics;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.impl.AbstractC23471Fh;
import io.appmetrica.analytics.impl.C23610Lc;
import io.appmetrica.analytics.impl.C23658Nc;
import io.appmetrica.analytics.impl.C23682Oc;
import io.appmetrica.analytics.impl.C23706Pc;
import io.appmetrica.analytics.impl.C23730Qc;
import io.appmetrica.analytics.impl.C23753Rc;
import io.appmetrica.analytics.impl.C24303n0;

/* JADX INFO: loaded from: classes2.dex */
public final class ModulesFacade {
    public static final int EXTERNAL_ATTRIBUTION_ADJUST = 2;
    public static final int EXTERNAL_ATTRIBUTION_AIRBRIDGE = 5;
    public static final int EXTERNAL_ATTRIBUTION_APPSFLYER = 1;
    public static final int EXTERNAL_ATTRIBUTION_KOCHAVA = 3;
    public static final int EXTERNAL_ATTRIBUTION_SINGULAR = 6;
    public static final int EXTERNAL_ATTRIBUTION_TENJIN = 4;

    /* JADX INFO: renamed from: a */
    private static C23753Rc f162612a = new C23753Rc();

    @NonNull
    public static IModuleReporter getModuleReporter(@NonNull Context context, @NonNull String str) {
        C23753Rc c23753Rc = f162612a;
        C23610Lc c23610Lc = c23753Rc.f163789b;
        c23610Lc.f163541b.mo143960a(context);
        c23610Lc.f163543d.mo143960a(str);
        c23753Rc.f163790c.f164128a.m144243a(context.getApplicationContext().getApplicationContext());
        return AbstractC23471Fh.f163244a.m144200a(context.getApplicationContext(), str);
    }

    public static boolean isActivatedForApp() {
        boolean z2;
        C23753Rc c23753Rc = f162612a;
        c23753Rc.f163789b.getClass();
        c23753Rc.f163790c.getClass();
        c23753Rc.f163788a.getClass();
        synchronized (C24303n0.class) {
            z2 = C24303n0.f165364f;
        }
        return z2;
    }

    public static void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, Boolean.TRUE);
    }

    public static void reportAdRevenue(@NonNull AdRevenue adRevenue, @NonNull Boolean bool) {
        C23753Rc c23753Rc = f162612a;
        boolean zBooleanValue = bool.booleanValue();
        c23753Rc.f163789b.getClass();
        c23753Rc.f163790c.getClass();
        c23753Rc.f163791d.execute(new C23658Nc(c23753Rc, adRevenue, zBooleanValue));
    }

    public static void reportEvent(@NonNull ModuleEvent moduleEvent) {
        C23753Rc c23753Rc = f162612a;
        c23753Rc.f163789b.f163540a.mo143960a(null);
        c23753Rc.f163790c.getClass();
        c23753Rc.f163791d.execute(new C23682Oc(c23753Rc, moduleEvent));
    }

    public static void reportExternalAttribution(int i3, @NonNull String str) {
        C23753Rc c23753Rc = f162612a;
        c23753Rc.f163789b.getClass();
        c23753Rc.f163790c.getClass();
        c23753Rc.f163791d.execute(new C23706Pc(c23753Rc, i3, str));
    }

    public static void sendEventsBuffer() {
        C23753Rc c23753Rc = f162612a;
        c23753Rc.f163789b.getClass();
        c23753Rc.f163790c.getClass();
        AppMetrica.sendEventsBuffer();
    }

    @VisibleForTesting
    public static void setProxy(@NonNull C23753Rc c23753Rc) {
        f162612a = c23753Rc;
    }

    public static void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        C23753Rc c23753Rc = f162612a;
        c23753Rc.f163789b.f163542c.mo143960a(str);
        c23753Rc.f163790c.getClass();
        c23753Rc.f163791d.execute(new C23730Qc(c23753Rc, str, bArr));
    }
}
