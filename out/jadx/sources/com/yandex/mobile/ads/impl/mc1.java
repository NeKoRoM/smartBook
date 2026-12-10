package com.yandex.mobile.ads.impl;

import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class mc1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22054b f155442a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC22053a f155443b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC22899zm f155444c;

    /* JADX INFO: renamed from: d */
    private int f155445d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private Object f155446e;

    /* JADX INFO: renamed from: f */
    private Looper f155447f;

    /* JADX INFO: renamed from: g */
    private boolean f155448g;

    /* JADX INFO: renamed from: h */
    private boolean f155449h;

    /* JADX INFO: renamed from: i */
    private boolean f155450i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mc1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22053a {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mc1$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22054b {
        /* JADX INFO: renamed from: a */
        void mo135930a(int i3, @Nullable Object obj) throws t20;
    }

    public mc1(InterfaceC22053a interfaceC22053a, InterfaceC22054b interfaceC22054b, cy1 cy1Var, int i3, InterfaceC22899zm interfaceC22899zm, Looper looper) {
        this.f155443b = interfaceC22053a;
        this.f155442a = interfaceC22054b;
        this.f155447f = looper;
        this.f155444c = interfaceC22899zm;
    }

    /* JADX INFO: renamed from: a */
    public final Looper m138832a() {
        return this.f155447f;
    }

    /* JADX INFO: renamed from: a */
    public final mc1 m138833a(int i3) {
        if (this.f155448g) {
            throw new IllegalStateException();
        }
        this.f155445d = i3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final mc1 m138834a(@Nullable Object obj) {
        if (this.f155448g) {
            throw new IllegalStateException();
        }
        this.f155446e = obj;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138835a(long j3) throws InterruptedException, TimeoutException {
        boolean z2;
        if (!this.f155448g) {
            throw new IllegalStateException();
        }
        if (this.f155447f.getThread() == Thread.currentThread()) {
            throw new IllegalStateException();
        }
        long jMo142258b = this.f155444c.mo142258b() + j3;
        while (true) {
            z2 = this.f155450i;
            if (z2 || j3 <= 0) {
                break;
            }
            this.f155444c.getClass();
            wait(j3);
            j3 = jMo142258b - this.f155444c.mo142258b();
        }
        if (!z2) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m138836a(boolean z2) {
        this.f155449h = z2 | this.f155449h;
        this.f155450i = true;
        notifyAll();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object m138837b() {
        return this.f155446e;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC22054b m138838c() {
        return this.f155442a;
    }

    /* JADX INFO: renamed from: d */
    public final int m138839d() {
        return this.f155445d;
    }

    /* JADX INFO: renamed from: e */
    public final mc1 m138840e() {
        if (this.f155448g) {
            throw new IllegalStateException();
        }
        this.f155448g = true;
        ((a30) this.f155443b).m133769c(this);
        return this;
    }
}
