package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mh */
/* JADX INFO: loaded from: classes8.dex */
public final class C23639Mh extends C24194im {

    /* JADX INFO: renamed from: e */
    public final RunnableC23615Lh f163581e;

    /* JADX INFO: renamed from: f */
    public final ICommonExecutor f163582f;

    public C23639Mh(@NonNull C24123g5 c24123g5, @NonNull InterfaceC23618Lk interfaceC23618Lk, @NonNull ICommonExecutor iCommonExecutor) {
        super(c24123g5, interfaceC23618Lk);
        this.f163581e = new RunnableC23615Lh(this);
        this.f163582f = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.impl.C24194im
    /* JADX INFO: renamed from: a */
    public final void mo144389a() {
        this.f163582f.remove(this.f163581e);
    }

    @Override // io.appmetrica.analytics.impl.C24194im
    /* JADX INFO: renamed from: f */
    public final void mo144390f() {
        this.f165072d.mo144351a();
        C23446Eg c23446Eg = (C23446Eg) ((C24123g5) this.f165069a).f164848l.m145868a();
        if (c23446Eg.f163185l.mo143953a(c23446Eg.f163184k)) {
            String str = c23446Eg.f163187n;
            if (TextUtils.isEmpty(str) || "-1".equals(str)) {
                return;
            }
            try {
                NetworkTask networkTaskM145711a = C24394qd.m145711a((C24123g5) this.f165069a);
                C24235ka.f165164C.getClass();
                NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTaskM145711a);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m144391g() {
        synchronized (this.f165070b) {
            try {
                if (!this.f165071c) {
                    this.f163582f.remove(this.f163581e);
                    m144392h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m144392h() {
        if (((C23446Eg) ((C24123g5) this.f165069a).f164848l.m145868a()).f163181h > 0) {
            this.f163582f.executeDelayed(this.f163581e, TimeUnit.SECONDS.toMillis(((C23446Eg) ((C24123g5) this.f165069a).f164848l.m145868a()).f163181h));
        }
    }
}
