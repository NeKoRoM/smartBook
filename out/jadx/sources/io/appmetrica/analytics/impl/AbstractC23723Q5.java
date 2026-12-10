package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q5 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC23723Q5 extends BaseRequestConfig.ComponentLoader {

    /* JADX INFO: renamed from: a */
    public final SafePackageManager f163753a;

    public AbstractC23723Q5(@NonNull Context context, @NonNull String str) {
        this(context, str, new SafePackageManager());
    }

    public AbstractC23723Q5(@NonNull Context context, @NonNull String str, @NonNull SafePackageManager safePackageManager) {
        super(context, str);
        this.f163753a = safePackageManager;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C23746R5 load(@NonNull C23699P5 c23699p5) {
        C23746R5 c23746r5 = (C23746R5) super.load(c23699p5);
        String packageName = getContext().getPackageName();
        ApplicationInfo applicationInfo = this.f163753a.getApplicationInfo(getContext(), getPackageName(), 0);
        if (applicationInfo != null) {
            int i3 = applicationInfo.flags;
            c23746r5.f163773a = (i3 & 2) != 0 ? "1" : "0";
            c23746r5.f163774b = (i3 & 1) == 0 ? "0" : "1";
        } else if (TextUtils.equals(packageName, getPackageName())) {
            c23746r5.f163773a = (getContext().getApplicationInfo().flags & 2) != 0 ? "1" : "0";
            c23746r5.f163774b = (getContext().getApplicationInfo().flags & 1) == 0 ? "0" : "1";
        } else {
            c23746r5.f163773a = "0";
            c23746r5.f163774b = "0";
        }
        C24139gl c24139gl = c23699p5.f163699a;
        c23746r5.f163775c = c24139gl;
        c23746r5.setRetryPolicyConfig(c24139gl.f164916t);
        return c23746r5;
    }
}
