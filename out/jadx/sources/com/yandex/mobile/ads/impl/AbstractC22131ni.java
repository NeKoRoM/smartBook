package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ni */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22131ni implements ds0 {

    /* JADX INFO: renamed from: a */
    private final ArrayList<ds0.InterfaceC21499c> f155917a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b */
    private final HashSet<ds0.InterfaceC21499c> f155918b = new HashSet<>(1);

    /* JADX INFO: renamed from: c */
    private final es0.C21567a f155919c = new es0.C21567a();

    /* JADX INFO: renamed from: d */
    private final InterfaceC17577f.a f155920d = new InterfaceC17577f.a();

    /* JADX INFO: renamed from: e */
    @Nullable
    private Looper f155921e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private cy1 f155922f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private lc1 f155923g;

    /* JADX INFO: renamed from: a */
    protected final InterfaceC17577f.a m139129a(int i3, @Nullable ds0.C21498b c21498b) {
        return this.f155920d.m116189a(i3, c21498b);
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC17577f.a m139130a(@Nullable ds0.C21498b c21498b) {
        return this.f155920d.m116189a(0, c21498b);
    }

    /* JADX INFO: renamed from: a */
    protected void mo139131a() {
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135545a(Handler handler, InterfaceC17577f interfaceC17577f) {
        this.f155920d.m116192a(handler, interfaceC17577f);
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135546a(Handler handler, es0 es0Var) {
        this.f155919c.m135972a(handler, es0Var);
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135547a(InterfaceC17577f interfaceC17577f) {
        this.f155920d.m116197e(interfaceC17577f);
    }

    /* JADX INFO: renamed from: a */
    protected final void m139132a(cy1 cy1Var) {
        this.f155922f = cy1Var;
        Iterator<ds0.InterfaceC21499c> it = this.f155917a.iterator();
        while (it.hasNext()) {
            it.next().mo135554a(this, cy1Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135548a(ds0.InterfaceC21499c interfaceC21499c) {
        this.f155917a.remove(interfaceC21499c);
        if (!this.f155917a.isEmpty()) {
            mo135552b(interfaceC21499c);
            return;
        }
        this.f155921e = null;
        this.f155922f = null;
        this.f155923g = null;
        this.f155918b.clear();
        mo139139e();
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135549a(ds0.InterfaceC21499c interfaceC21499c, @Nullable uz1 uz1Var, lc1 lc1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f155921e;
        if (looper != null && looper != looperMyLooper) {
            throw new IllegalArgumentException();
        }
        this.f155923g = lc1Var;
        cy1 cy1Var = this.f155922f;
        this.f155917a.add(interfaceC21499c);
        if (this.f155921e == null) {
            this.f155921e = looperMyLooper;
            this.f155918b.add(interfaceC21499c);
            mo139133a(uz1Var);
        } else if (cy1Var != null) {
            mo135553c(interfaceC21499c);
            interfaceC21499c.mo135554a(this, cy1Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135550a(es0 es0Var) {
        this.f155919c.m135973a(es0Var);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo139133a(@Nullable uz1 uz1Var);

    /* JADX INFO: renamed from: b */
    protected final es0.C21567a m139134b(int i3, @Nullable ds0.C21498b c21498b) {
        return this.f155919c.m135970a(i3, c21498b);
    }

    /* JADX INFO: renamed from: b */
    protected final es0.C21567a m139135b(@Nullable ds0.C21498b c21498b) {
        return this.f155919c.m135970a(0, c21498b);
    }

    /* JADX INFO: renamed from: b */
    protected void mo139136b() {
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: b */
    public final void mo135552b(ds0.InterfaceC21499c interfaceC21499c) {
        boolean zIsEmpty = this.f155918b.isEmpty();
        this.f155918b.remove(interfaceC21499c);
        if (zIsEmpty || !this.f155918b.isEmpty()) {
            return;
        }
        mo139131a();
    }

    /* JADX INFO: renamed from: c */
    protected final lc1 m139137c() {
        lc1 lc1Var = this.f155923g;
        if (lc1Var != null) {
            return lc1Var;
        }
        throw new IllegalStateException();
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: c */
    public final void mo135553c(ds0.InterfaceC21499c interfaceC21499c) {
        this.f155921e.getClass();
        boolean zIsEmpty = this.f155918b.isEmpty();
        this.f155918b.add(interfaceC21499c);
        if (zIsEmpty) {
            mo139136b();
        }
    }

    /* JADX INFO: renamed from: d */
    protected final boolean m139138d() {
        return !this.f155918b.isEmpty();
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo139139e();
}
