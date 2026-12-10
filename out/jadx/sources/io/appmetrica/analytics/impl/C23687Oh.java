package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Oh */
/* JADX INFO: loaded from: classes13.dex */
public final class C23687Oh implements InterfaceC24348oj {

    /* JADX INFO: renamed from: a */
    public final C24118g0 f163678a;

    /* JADX INFO: renamed from: b */
    public final C24270lj f163679b;

    /* JADX INFO: renamed from: c */
    public final ICommonExecutor f163680c;

    public C23687Oh(@NonNull C24118g0 c24118g0, @NonNull C24270lj c24270lj) {
        this(c24118g0, c24270lj, C24385q4.m145682i().m145689e().m145161b());
    }

    public C23687Oh(C24118g0 c24118g0, C24270lj c24270lj, ICommonExecutor iCommonExecutor) {
        this.f163680c = iCommonExecutor;
        this.f163679b = c24270lj;
        this.f163678a = c24118g0;
    }

    /* JADX INFO: renamed from: a */
    public final void m144445a(C23710Pg c23710Pg) {
        Callable c24134gg;
        ICommonExecutor iCommonExecutor = this.f163680c;
        if (c23710Pg.f163718b) {
            C24270lj c24270lj = this.f163679b;
            c24134gg = new C24124g6(c24270lj.f165280a, c24270lj.f165281b, c24270lj.f165282c, c23710Pg);
        } else {
            C24270lj c24270lj2 = this.f163679b;
            c24134gg = new C24134gg(c24270lj2.f165281b, c24270lj2.f165282c, c23710Pg);
        }
        iCommonExecutor.submit(c24134gg);
    }

    /* JADX INFO: renamed from: a */
    public final void m144446a(@NonNull C23755Re c23755Re) {
        ICommonExecutor iCommonExecutor = this.f163680c;
        C24270lj c24270lj = this.f163679b;
        iCommonExecutor.submit(new C23611Ld(c24270lj.f165281b, c24270lj.f165282c, c23755Re));
    }

    /* JADX INFO: renamed from: b */
    public final void m144447b(@NonNull C23710Pg c23710Pg) {
        C24270lj c24270lj = this.f163679b;
        C24124g6 c24124g6 = new C24124g6(c24270lj.f165280a, c24270lj.f165281b, c24270lj.f165282c, c23710Pg);
        if (this.f163678a.m145155a()) {
            try {
                this.f163680c.submit(c24124g6).get(4L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        if (c24124g6.f163798c) {
            return;
        }
        try {
            c24124g6.mo144527a();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144448b(@NonNull C23755Re c23755Re) {
        ICommonExecutor iCommonExecutor = this.f163680c;
        C24270lj c24270lj = this.f163679b;
        iCommonExecutor.submit(new C23830Uh(c24270lj.f165281b, c24270lj.f165282c, c23755Re));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24348oj
    public final void reportData(int i3, @NonNull Bundle bundle) {
        ICommonExecutor iCommonExecutor = this.f163680c;
        C24270lj c24270lj = this.f163679b;
        iCommonExecutor.submit(new C23572Jm(c24270lj.f165281b, c24270lj.f165282c, i3, bundle));
    }
}
