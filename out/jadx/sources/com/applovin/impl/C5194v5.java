package com.applovin.impl;

import android.content.Context;

/* JADX INFO: renamed from: com.applovin.impl.v5 */
/* JADX INFO: loaded from: classes11.dex */
public final class C5194v5 implements InterfaceC4425h5.a {

    /* JADX INFO: renamed from: a */
    private final Context f59802a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5287xo f59803b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4425h5.a f59804c;

    public C5194v5(Context context, InterfaceC5287xo interfaceC5287xo, InterfaceC4425h5.a aVar) {
        this.f59802a = context.getApplicationContext();
        this.f59803b = interfaceC5287xo;
        this.f59804c = aVar;
    }

    public C5194v5(Context context, String str) {
        this(context, str, (InterfaceC5287xo) null);
    }

    public C5194v5(Context context, String str, InterfaceC5287xo interfaceC5287xo) {
        this(context, interfaceC5287xo, new C4239c6.b().m46790a(str));
    }

    @Override // com.applovin.impl.InterfaceC4425h5.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5157u5 mo46791a() {
        C5157u5 c5157u5 = new C5157u5(this.f59802a, this.f59804c.mo46791a());
        InterfaceC5287xo interfaceC5287xo = this.f59803b;
        if (interfaceC5287xo != null) {
            c5157u5.mo45733a(interfaceC5287xo);
        }
        return c5157u5;
    }
}
