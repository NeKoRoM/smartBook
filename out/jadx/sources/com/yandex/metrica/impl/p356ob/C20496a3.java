package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a3 */
/* JADX INFO: loaded from: classes14.dex */
class C20496a3 implements InterfaceC20340Tm<Context, Intent, Void> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AbstractC20577d0 f146990a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ CountDownLatch f146991b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C20524b3 f146992c;

    C20496a3(C20524b3 c20524b3, AbstractC20577d0 abstractC20577d0, CountDownLatch countDownLatch) {
        this.f146992c = c20524b3;
        this.f146990a = abstractC20577d0;
        this.f146991b = countDownLatch;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20340Tm
    /* JADX INFO: renamed from: a */
    public Void mo130154a(Context context, Intent intent) {
        this.f146990a.m131902a(this.f146992c.m131847c());
        this.f146991b.countDown();
        this.f146992c.f147067k.m131916b(this);
        return null;
    }
}
