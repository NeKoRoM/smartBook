package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24616z1 implements InterfaceC24330o1 {

    /* JADX INFO: renamed from: a */
    public final ICommonExecutor f166043a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24330o1 f166044b;

    /* JADX INFO: renamed from: c */
    public boolean f166045c;

    public C24616z1(IHandlerExecutor iHandlerExecutor, InterfaceC24330o1 interfaceC24330o1) {
        this.f166045c = false;
        this.f166043a = iHandlerExecutor;
        this.f166044b = interfaceC24330o1;
    }

    public C24616z1(@NonNull InterfaceC24330o1 interfaceC24330o1) {
        this(C24235ka.m145367h().m145389u().m145894b(), interfaceC24330o1);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: a */
    public final void mo143999a(Intent intent) {
        this.f166043a.execute(new C24460t1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: a */
    public final void mo144000a(Intent intent, int i3) {
        this.f166043a.execute(new C24408r1(this, intent, i3));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: a */
    public final void mo144001a(Intent intent, int i3, int i4) {
        this.f166043a.execute(new C24434s1(this, intent, i3, i4));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: a */
    public final void mo144003a(@NonNull InterfaceC24304n1 interfaceC24304n1) {
        this.f166044b.mo144003a(interfaceC24304n1);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: b */
    public final void mo144005b(Intent intent) {
        this.f166043a.execute(new C24512v1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: c */
    public final void mo144007c(Intent intent) {
        this.f166043a.execute(new C24486u1(this, intent));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        this.f166043a.execute(new C24356p1(this, configuration));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final synchronized void onCreate() {
        this.f166045c = true;
        this.f166043a.execute(new C24382q1(this));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final void onDestroy() {
        this.f166043a.removeAll();
        synchronized (this) {
            this.f166045c = false;
        }
        this.f166044b.onDestroy();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final void pauseUserSession(@NonNull Bundle bundle) {
        this.f166043a.execute(new C24590y1(this, bundle));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final void reportData(int i3, Bundle bundle) {
        this.f166043a.execute(new C24538w1(this, i3, bundle));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    public final void resumeUserSession(@NonNull Bundle bundle) {
        this.f166043a.execute(new C24564x1(this, bundle));
    }
}
