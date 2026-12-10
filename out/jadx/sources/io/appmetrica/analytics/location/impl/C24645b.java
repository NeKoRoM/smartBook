package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper;
import io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C24645b implements LastKnownLocationExtractor {

    /* JADX INFO: renamed from: a */
    public final Context f166098a;

    /* JADX INFO: renamed from: b */
    public final PermissionResolutionStrategy f166099b;

    /* JADX INFO: renamed from: c */
    public final LocationListener f166100c;

    /* JADX INFO: renamed from: d */
    public final IHandlerExecutor f166101d;

    /* JADX INFO: renamed from: e */
    public final C24647d f166102e = new C24647d();

    public C24645b(@NotNull Context context, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener, @NotNull IHandlerExecutor iHandlerExecutor) {
        this.f166098a = context;
        this.f166099b = permissionResolutionStrategy;
        this.f166100c = locationListener;
        this.f166101d = iHandlerExecutor;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    public final void updateLastKnownLocation() {
        IGplLibraryWrapper gplLibraryWrapper;
        if (this.f166099b.hasNecessaryPermissions(this.f166098a)) {
            try {
                C24647d c24647d = this.f166102e;
                Context context = this.f166098a;
                LocationListener locationListener = this.f166100c;
                IHandlerExecutor iHandlerExecutor = this.f166101d;
                c24647d.getClass();
                if (ReflectionUtils.detectClassExists("com.google.android.gms.location.LocationRequest")) {
                    try {
                        gplLibraryWrapper = new GplLibraryWrapper(context, locationListener, iHandlerExecutor.getLooper(), iHandlerExecutor, TimeUnit.SECONDS.toMillis(1L));
                    } catch (Throwable unused) {
                        gplLibraryWrapper = new C24644a();
                    }
                } else {
                    gplLibraryWrapper = new C24644a();
                }
                gplLibraryWrapper.updateLastKnownLocation();
            } catch (Throwable unused2) {
            }
        }
    }
}
