package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.S */
/* JADX INFO: loaded from: classes4.dex */
public final class C23764S implements InterfaceC24573xa {

    /* JADX INFO: renamed from: a */
    public final String f163803a;

    /* JADX INFO: renamed from: b */
    public final Object f163804b;

    /* JADX INFO: renamed from: c */
    public C24139gl f163805c;

    /* JADX INFO: renamed from: d */
    public volatile FutureTask f163806d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23669O f163807e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23669O f163808f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC23669O f163809g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC23404D f163810h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC23404D f163811i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC23404D f163812j;

    /* JADX INFO: renamed from: k */
    public Context f163813k;

    /* JADX INFO: renamed from: l */
    public final ICommonExecutor f163814l;

    /* JADX INFO: renamed from: m */
    public volatile AdvertisingIdsHolder f163815m;

    public C23764S(InterfaceC23669O interfaceC23669O, InterfaceC23669O interfaceC23669O2, InterfaceC23669O interfaceC23669O3, ICommonExecutor iCommonExecutor, C23477G c23477g, C23477G c23477g2, C23477G c23477g3, String str) {
        this.f163804b = new Object();
        this.f163807e = interfaceC23669O;
        this.f163808f = interfaceC23669O2;
        this.f163809g = interfaceC23669O3;
        this.f163810h = c23477g;
        this.f163811i = c23477g2;
        this.f163812j = c23477g3;
        this.f163814l = iCommonExecutor;
        this.f163815m = new AdvertisingIdsHolder();
        this.f163803a = "[AdvertisingIdGetter" + str + C14170v8.i.f104248e;
    }

    public C23764S(@NonNull InterfaceC23669O interfaceC23669O, @NonNull InterfaceC23669O interfaceC23669O2, @NonNull InterfaceC23669O interfaceC23669O3, @NonNull ICommonExecutor iCommonExecutor, String str) {
        this(interfaceC23669O, interfaceC23669O2, interfaceC23669O3, iCommonExecutor, new C23477G(new C23733Qf(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)), new C23477G(new C23733Qf("huawei")), new C23477G(new C23733Qf("yandex")), str);
    }

    /* JADX INFO: renamed from: a */
    public static AdTrackingInfoResult m144538a(C23764S c23764s, Context context) {
        if (c23764s.f163807e.mo144310a(c23764s.f163805c)) {
            return c23764s.f163810h.mo144054a(context);
        }
        C24139gl c24139gl = c23764s.f163805c;
        if (c24139gl == null || !c24139gl.f164912p) {
            return new AdTrackingInfoResult(null, IdentifierStatus.NO_STARTUP, "startup has not been received yet");
        }
        return !c24139gl.f164910n.f166052c ? new AdTrackingInfoResult(null, IdentifierStatus.FEATURE_DISABLED, "startup forbade advertising identifiers collecting") : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    /* JADX INFO: renamed from: b */
    public static AdTrackingInfoResult m144539b(C23764S c23764s, Context context) {
        if (c23764s.f163808f.mo144310a(c23764s.f163805c)) {
            return c23764s.f163811i.mo144054a(context);
        }
        C24139gl c24139gl = c23764s.f163805c;
        if (c24139gl == null || !c24139gl.f164912p) {
            return new AdTrackingInfoResult(null, IdentifierStatus.NO_STARTUP, "startup has not been received yet");
        }
        return !c24139gl.f164910n.f166054e ? new AdTrackingInfoResult(null, IdentifierStatus.FEATURE_DISABLED, "startup forbade advertising identifiers collecting") : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final ICommonExecutor m144540a() {
        return this.f163814l;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24573xa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdvertisingIdsHolder mo144541a(@NonNull Context context) {
        return mo144542a(context, new C24446sd());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24573xa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdvertisingIdsHolder mo144542a(@NonNull Context context, @NonNull InterfaceC23878Wh interfaceC23878Wh) {
        FutureTask futureTask = new FutureTask(new CallableC23573K(this, context.getApplicationContext(), interfaceC23878Wh));
        this.f163814l.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f163815m;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24573xa
    /* JADX INFO: renamed from: a */
    public final void mo144543a(@NonNull Context context, @Nullable C24139gl c24139gl) {
        this.f163805c = c24139gl;
        mo144545b(context);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24573xa, io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NonNull C24139gl c24139gl) {
        this.f163805c = c24139gl;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final InterfaceC23669O m144544b() {
        return this.f163807e;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24573xa
    /* JADX INFO: renamed from: b */
    public final void mo144545b(@NonNull Context context) {
        this.f163813k = context.getApplicationContext();
        if (this.f163806d == null) {
            synchronized (this.f163804b) {
                try {
                    if (this.f163806d == null) {
                        this.f163806d = new FutureTask(new CallableC23549J(this));
                        this.f163814l.execute(this.f163806d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public final InterfaceC23669O m144546c() {
        return this.f163808f;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public final String m144547d() {
        return this.f163803a;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: e */
    public final InterfaceC23669O m144548e() {
        return this.f163809g;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter
    @NonNull
    public final AdvertisingIdsHolder getIdentifiers(@NonNull Context context) {
        mo144545b(context);
        try {
            this.f163806d.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f163815m;
    }
}
