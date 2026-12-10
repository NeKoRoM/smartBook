package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.billinginterface.internal.BillingType;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i3 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24175i3 implements InterfaceC24272ll {

    /* JADX INFO: renamed from: a */
    public BillingMonitor f165011a;

    /* JADX INFO: renamed from: b */
    public final Context f165012b;

    /* JADX INFO: renamed from: c */
    public final Executor f165013c;

    /* JADX INFO: renamed from: d */
    public final Executor f165014d;

    /* JADX INFO: renamed from: e */
    public final BillingType f165015e;

    /* JADX INFO: renamed from: f */
    public final BillingInfoStorage f165016f;

    /* JADX INFO: renamed from: g */
    public final BillingInfoSender f165017g;

    /* JADX INFO: renamed from: h */
    public final ApplicationStateProvider f165018h;

    /* JADX INFO: renamed from: i */
    public final C24121g3 f165019i;

    public C24175i3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull BillingType billingType, @NonNull BillingInfoStorage billingInfoStorage, @NonNull BillingInfoSender billingInfoSender) {
        this(context, executor, executor2, billingType, billingInfoStorage, billingInfoSender, C24235ka.m145367h().m145372c(), new C24121g3());
    }

    public C24175i3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull BillingType billingType, @NonNull BillingInfoStorage billingInfoStorage, @NonNull BillingInfoSender billingInfoSender, @NonNull ApplicationStateProvider applicationStateProvider, @NonNull C24121g3 c24121g3) {
        this.f165012b = context;
        this.f165013c = executor;
        this.f165014d = executor2;
        this.f165015e = billingType;
        this.f165016f = billingInfoStorage;
        this.f165017g = billingInfoSender;
        this.f165018h = applicationStateProvider;
        this.f165019i = c24121g3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final synchronized void mo143955a(@NonNull C24139gl c24139gl) {
        BillingMonitor billingMonitor;
        synchronized (this) {
            billingMonitor = this.f165011a;
        }
        if (billingMonitor != null) {
            billingMonitor.onBillingConfigChanged(c24139gl.f164920x);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145316a(@NonNull C24139gl c24139gl, @Nullable Boolean bool) {
        BillingMonitor c23772s7;
        if (((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue()) {
            synchronized (this) {
                try {
                    C24121g3 c24121g3 = this.f165019i;
                    Context context = this.f165012b;
                    Executor executor = this.f165013c;
                    Executor executor2 = this.f165014d;
                    BillingType billingType = this.f165015e;
                    BillingInfoStorage billingInfoStorage = this.f165016f;
                    BillingInfoSender billingInfoSender = this.f165017g;
                    c24121g3.getClass();
                    if (AbstractC24094f3.f164766a[billingType.ordinal()] == 1) {
                        c23772s7 = new BillingLibraryMonitor(context, executor, executor2, billingInfoStorage, billingInfoSender, null, null, 96, null);
                    } else {
                        c23772s7 = new C23772S7();
                    }
                    this.f165011a = c23772s7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c23772s7.onBillingConfigChanged(c24139gl.f164920x);
            if (this.f165018h.registerStickyObserver(new C24148h3(this)) == ApplicationState.VISIBLE) {
                try {
                    BillingMonitor billingMonitor = this.f165011a;
                    if (billingMonitor != null) {
                        billingMonitor.onSessionResumed();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
