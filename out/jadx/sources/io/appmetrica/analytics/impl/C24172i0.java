package io.appmetrica.analytics.impl;

import android.content.Context;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24172i0 {

    /* JADX INFO: renamed from: a */
    public final C23835Um f164997a;

    /* JADX INFO: renamed from: b */
    public volatile Boolean f164998b;

    /* JADX INFO: renamed from: c */
    public InterfaceC24599ya f164999c;

    /* JADX INFO: renamed from: d */
    public InterfaceC24625za f165000d;

    public C24172i0() {
        this(new C23835Um());
    }

    public C24172i0(C23835Um c23835Um) {
        this.f164997a = c23835Um;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC24599ya m145269a(Context context, C24122g4 c24122g4) {
        try {
            if (this.f164999c == null) {
                if (m145270a(context)) {
                    this.f164999c = new C24225k0();
                } else {
                    this.f164999c = new C24145h0(context, c24122g4);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164999c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145270a(Context context) {
        Boolean boolValueOf = this.f164998b;
        if (boolValueOf == null) {
            synchronized (this) {
                try {
                    boolValueOf = this.f164998b;
                    if (boolValueOf == null) {
                        this.f164997a.getClass();
                        boolean zM144647a = C23835Um.m144647a(context);
                        boolValueOf = Boolean.valueOf(!zM144647a);
                        this.f164998b = boolValueOf;
                        if (!zM144647a) {
                            ImportantLogger.INSTANCE.info(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA, "User is locked. So use stubs. Events will not be sent.", new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return boolValueOf.booleanValue();
    }
}
