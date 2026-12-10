package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.p387io.IExecutionPolicy;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.EnumSet;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24494u9 implements IExecutionPolicy {

    /* JADX INFO: renamed from: c */
    public static final EnumSet f165817c = EnumSet.of(EnumC23898Xd.OFFLINE);

    /* JADX INFO: renamed from: a */
    public final C24516v5 f165818a = new C24516v5();

    /* JADX INFO: renamed from: b */
    public final Context f165819b;

    public C24494u9(@NonNull Context context) {
        this.f165819b = context;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p387io.IExecutionPolicy
    public final boolean canBeExecuted() {
        C24516v5 c24516v5 = this.f165818a;
        Context context = this.f165819b;
        c24516v5.getClass();
        SafePackageManager safePackageManager = AbstractC23922Yd.f164209a;
        return !f165817c.contains((EnumC23898Xd) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC23898Xd.UNDEFINED, new C23874Wd()));
    }
}
