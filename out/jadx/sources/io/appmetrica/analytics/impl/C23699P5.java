package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.P5 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23699P5 extends BaseRequestConfig.DataSource {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C24139gl f163699a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final SdkEnvironmentProvider f163700b;

    public C23699P5(@NonNull C24139gl c24139gl, @NonNull SdkEnvironmentProvider sdkEnvironmentProvider, @NonNull PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(c24139gl.m145222e(), c24139gl.m145218a(), c24139gl.m145219b()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.f163699a = c24139gl;
        this.f163700b = sdkEnvironmentProvider;
    }
}
