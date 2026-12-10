package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.permission.AlwaysAllowPermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wc */
/* JADX INFO: loaded from: classes4.dex */
public final class C24549wc implements InterfaceC24325nm {

    /* JADX INFO: renamed from: a */
    public final Context f165906a;

    /* JADX INFO: renamed from: b */
    public final PermissionResolutionStrategy f165907b;

    /* JADX INFO: renamed from: c */
    public final CellularNetworkTypeExtractor f165908c;

    /* JADX INFO: renamed from: d */
    public final CachedDataProvider.CachedData f165909d;

    public C24549wc(@NotNull Context context) {
        this.f165906a = context;
        this.f165907b = AndroidUtils.isApiAchieved(29) ? new SinglePermissionStrategy(C24235ka.m145367h().m145376g(), "android.permission.READ_PHONE_STATE") : new AlwaysAllowPermissionStrategy();
        this.f165908c = new CellularNetworkTypeExtractor(context);
        long millis = TimeUnit.SECONDS.toMillis(20L);
        this.f165909d = new CachedDataProvider.CachedData(millis, millis * ((long) 2), "mobile-connection");
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24325nm
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized C24523vc mo145599a() {
        C24523vc c24523vc;
        try {
            c24523vc = (C24523vc) this.f165909d.getData();
            if (c24523vc == null || this.f165909d.shouldUpdateData()) {
                c24523vc = new C24523vc(this.f165907b.hasNecessaryPermissions(this.f165906a) ? this.f165908c.getNetworkType() : "unknown");
                this.f165909d.setData(c24523vc);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c24523vc;
    }
}
