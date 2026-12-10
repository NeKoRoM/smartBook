package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24516v5 {
    /* JADX INFO: renamed from: a */
    public final EnumC23898Xd m145910a(@NonNull Context context) {
        SafePackageManager safePackageManager = AbstractC23922Yd.f164209a;
        return (EnumC23898Xd) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC23898Xd.UNDEFINED, new C23874Wd());
    }
}
