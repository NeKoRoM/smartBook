package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.applovin.impl.c2 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4235c2 implements InterfaceC4174ae {

    /* JADX INFO: renamed from: a */
    private final ArrayList f53514a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    private final HashSet f53515b = new HashSet(1);

    /* JADX INFO: renamed from: c */
    private final InterfaceC4211be.a f53516c = new InterfaceC4211be.a();

    /* JADX INFO: renamed from: d */
    private final InterfaceC5343z6.a f53517d = new InterfaceC5343z6.a();

    /* JADX INFO: renamed from: e */
    private Looper f53518e;

    /* JADX INFO: renamed from: f */
    private AbstractC4370fo f53519f;

    /* JADX INFO: renamed from: a */
    protected final InterfaceC4211be.a m46751a(int i3, InterfaceC4174ae.a aVar, long j3) {
        return this.f53516c.m46554a(i3, aVar, j3);
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC5343z6.a m46752a(int i3, InterfaceC4174ae.a aVar) {
        return this.f53517d.m54393a(i3, aVar);
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC5343z6.a m46753a(InterfaceC4174ae.a aVar) {
        return this.f53517d.m54393a(0, aVar);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46044a(Handler handler, InterfaceC4211be interfaceC4211be) {
        AbstractC4198b1.m46363a(handler);
        AbstractC4198b1.m46363a(interfaceC4211be);
        this.f53516c.m46556a(handler, interfaceC4211be);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46045a(Handler handler, InterfaceC5343z6 interfaceC5343z6) {
        AbstractC4198b1.m46363a(handler);
        AbstractC4198b1.m46363a(interfaceC5343z6);
        this.f53517d.m54396a(handler, interfaceC5343z6);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46046a(InterfaceC4174ae.b bVar) {
        boolean zIsEmpty = this.f53515b.isEmpty();
        this.f53515b.remove(bVar);
        if (zIsEmpty || !this.f53515b.isEmpty()) {
            return;
        }
        mo46379e();
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46047a(InterfaceC4174ae.b bVar, InterfaceC5287xo interfaceC5287xo) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f53518e;
        AbstractC4198b1.m46366a(looper == null || looper == looperMyLooper);
        AbstractC4370fo abstractC4370fo = this.f53519f;
        this.f53514a.add(bVar);
        if (this.f53518e == null) {
            this.f53518e = looperMyLooper;
            this.f53515b.add(bVar);
            mo46376a(interfaceC5287xo);
        } else if (abstractC4370fo != null) {
            mo46052b(bVar);
            bVar.mo46057a(this, abstractC4370fo);
        }
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46048a(InterfaceC4211be interfaceC4211be) {
        this.f53516c.m46557a(interfaceC4211be);
    }

    /* JADX INFO: renamed from: a */
    protected final void m46754a(AbstractC4370fo abstractC4370fo) {
        this.f53519f = abstractC4370fo;
        Iterator it = this.f53514a.iterator();
        while (it.hasNext()) {
            ((InterfaceC4174ae.b) it.next()).mo46057a(this, abstractC4370fo);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo46376a(InterfaceC5287xo interfaceC5287xo);

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: a */
    public final void mo46050a(InterfaceC5343z6 interfaceC5343z6) {
        this.f53517d.m54401e(interfaceC5343z6);
    }

    /* JADX INFO: renamed from: b */
    protected final InterfaceC4211be.a m46755b(InterfaceC4174ae.a aVar) {
        return this.f53516c.m46554a(0, aVar, 0L);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: b */
    public final void mo46052b(InterfaceC4174ae.b bVar) {
        AbstractC4198b1.m46363a(this.f53518e);
        boolean zIsEmpty = this.f53515b.isEmpty();
        this.f53515b.add(bVar);
        if (zIsEmpty) {
            mo46380f();
        }
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: c */
    public final void mo46053c(InterfaceC4174ae.b bVar) {
        this.f53514a.remove(bVar);
        if (!this.f53514a.isEmpty()) {
            mo46046a(bVar);
            return;
        }
        this.f53518e = null;
        this.f53519f = null;
        this.f53515b.clear();
        mo46381h();
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean mo46054c() {
        return AbstractC4807os.m50618a(this);
    }

    @Override // com.applovin.impl.InterfaceC4174ae
    /* JADX INFO: renamed from: d */
    public /* synthetic */ AbstractC4370fo mo46055d() {
        return AbstractC4807os.m50619b(this);
    }

    /* JADX INFO: renamed from: e */
    protected void mo46379e() {
    }

    /* JADX INFO: renamed from: f */
    protected void mo46380f() {
    }

    /* JADX INFO: renamed from: g */
    protected final boolean m46756g() {
        return !this.f53515b.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    protected abstract void mo46381h();
}
