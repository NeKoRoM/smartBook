package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tf */
/* JADX INFO: loaded from: classes2.dex */
public final class C24474tf {

    /* JADX INFO: renamed from: a */
    public final C23395Cf f165771a;

    /* JADX INFO: renamed from: b */
    public final C24547wa f165772b;

    /* JADX INFO: renamed from: c */
    public final C23661Nf f165773c;

    /* JADX INFO: renamed from: d */
    public final Lazy f165774d = LazyKt.m150666b(new C24396qf(this));

    /* JADX INFO: renamed from: e */
    public final Lazy f165775e = LazyKt.m150666b(new C24344of(this));

    /* JADX INFO: renamed from: f */
    public final Lazy f165776f = LazyKt.m150666b(new C24448sf(this));

    /* JADX INFO: renamed from: g */
    public final ArrayList f165777g = new ArrayList();

    public C24474tf(C23395Cf c23395Cf, C23637Mf c23637Mf, C24547wa c24547wa, C23661Nf c23661Nf) {
        this.f165771a = c23395Cf;
        this.f165772b = c24547wa;
        this.f165773c = c23661Nf;
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC24266lf m145835a(C24474tf c24474tf) {
        return (InterfaceC24266lf) c24474tf.f165774d.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static final void m145836a(C24474tf c24474tf, C23445Ef c23445Ef, InterfaceC24266lf interfaceC24266lf) {
        boolean zM151739e;
        c24474tf.f165777g.add(c23445Ef);
        C23661Nf c23661Nf = c24474tf.f165773c;
        if (c23445Ef == null) {
            c23661Nf.getClass();
        } else {
            SafePackageManager safePackageManager = c23661Nf.f163610b;
            Context context = c23661Nf.f163609a;
            String installerPackageName = safePackageManager.getInstallerPackageName(context, context.getPackageName());
            int iOrdinal = c23445Ef.f163176d.ordinal();
            if (iOrdinal == 1) {
                zM151739e = Intrinsics.m151739e(c23661Nf.f163614f, installerPackageName);
            } else if (iOrdinal == 2) {
                zM151739e = Intrinsics.m151739e(c23661Nf.f163615g, installerPackageName);
            }
            if (zM151739e) {
                c24474tf.m145837a(c23445Ef);
                return;
            }
        }
        interfaceC24266lf.mo145447a();
    }

    /* JADX INFO: renamed from: a */
    public final void m145837a(C23445Ef c23445Ef) {
        C23395Cf c23395Cf = this.f165771a;
        synchronized (c23395Cf) {
            c23395Cf.f163060b = c23445Ef;
            c23395Cf.f163061c = true;
            c23395Cf.f163062d.m145813a(c23445Ef);
            c23395Cf.f163062d.m145818d();
            c23395Cf.m144028a(c23395Cf.f163060b);
        }
    }
}
