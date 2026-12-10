package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.os.RemoteException;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Rg */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractCallableC23757Rg implements Callable {

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C23734Qg f163795d = new C23734Qg();

    /* JADX INFO: renamed from: a */
    public final C24118g0 f163796a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24004bk f163797b;

    /* JADX INFO: renamed from: c */
    public boolean f163798c;

    public AbstractCallableC23757Rg(C24118g0 c24118g0, InterfaceC24004bk interfaceC24004bk) {
        this.f163796a = c24118g0;
        this.f163797b = interfaceC24004bk;
    }

    /* JADX INFO: renamed from: a */
    public void mo144527a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.f163798c) {
                return;
            }
            this.f163798c = true;
            int i3 = 0;
            do {
                C24118g0 c24118g0 = this.f163796a;
                synchronized (c24118g0) {
                    iAppMetricaService = c24118g0.f164824d;
                }
                if (iAppMetricaService != null) {
                    try {
                        mo144291a(iAppMetricaService);
                        InterfaceC24004bk interfaceC24004bk = this.f163797b;
                        if (interfaceC24004bk != null && !((C23347Ah) interfaceC24004bk).m143954a()) {
                            return;
                        }
                        this.f163796a.m145157c();
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i3++;
                if (!mo144531c() || C23695P1.f163690e.get()) {
                    return;
                }
            } while (i3 < 3);
        } catch (Throwable th) {
            mo144528a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo144291a(IAppMetricaService iAppMetricaService);

    /* JADX INFO: renamed from: a */
    public void mo144528a(@Nullable Throwable th) {
    }

    /* JADX INFO: renamed from: a */
    public final void m144529a(boolean z2) {
        this.f163798c = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C24118g0 m144530b() {
        return this.f163796a;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo144531c() {
        C24118g0 c24118g0 = this.f163796a;
        synchronized (c24118g0) {
            try {
                if (c24118g0.f164824d == null) {
                    c24118g0.f164825e = new CountDownLatch(1);
                    Intent intentM144034a = AbstractC23399Cj.m144034a(c24118g0.f164821a);
                    try {
                        c24118g0.f164827g.m144178b(c24118g0.f164821a);
                        c24118g0.f164821a.bindService(intentM144034a, c24118g0.f164829i, 1);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f163796a.m145154a(Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        mo144527a();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m144532d() {
        return this.f163798c;
    }
}
