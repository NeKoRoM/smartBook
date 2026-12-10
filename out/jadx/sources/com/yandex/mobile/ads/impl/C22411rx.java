package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import com.monetization.ads.exo.metadata.C17607a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rx */
/* JADX INFO: loaded from: classes9.dex */
public final class C22411rx implements qi1 {

    /* JADX INFO: renamed from: a */
    private final Context f158105a;

    /* JADX INFO: renamed from: b */
    private final C22026lx f158106b = new C22026lx();

    /* JADX INFO: renamed from: c */
    private xq0 f158107c = xq0.f161035a;

    public C22411rx(Context context) {
        this.f158105a = context;
    }

    @Override // com.yandex.mobile.ads.impl.qi1
    /* JADX INFO: renamed from: a */
    public final ni1[] mo140080a(Handler handler, w72 w72Var, InterfaceC22830yf interfaceC22830yf, qx1 qx1Var, nv0 nv0Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new er0(this.f158105a, this.f158106b, this.f158107c, handler, w72Var));
        C22410rw c22410rwM140559a = new C22410rw.e().m140558a(C22557uf.m141403a(this.f158105a)).m140561c().m140560b().m140562d().m140559a();
        arrayList.add(new qq0(this.f158105a, this.f158106b, this.f158107c, handler, interfaceC22830yf, c22410rwM140559a));
        arrayList.add(new rx1(qx1Var, handler.getLooper()));
        arrayList.add(new C17607a(nv0Var, handler.getLooper()));
        arrayList.add(new C22451sl());
        return (ni1[]) arrayList.toArray(new ni1[0]);
    }
}
