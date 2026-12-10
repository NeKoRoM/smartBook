package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wc */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC21102wc {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final C20053I9 f149128a;

    /* JADX INFO: renamed from: b */
    @NonNull
    protected final C20779kd f149129b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final C20495a2 f149130c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20206Oc f149131d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21021tc f149132e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C21048uc f149133f;

    public AbstractC21102wc(@NonNull C20779kd c20779kd, @NonNull C20053I9 c20053i9, @NonNull C20495a2 c20495a2) {
        this.f149129b = c20779kd;
        this.f149128a = c20053i9;
        this.f149130c = c20495a2;
        InterfaceC20206Oc interfaceC20206OcMo130794a = mo130794a();
        this.f149131d = interfaceC20206OcMo130794a;
        this.f149132e = new C21021tc(interfaceC20206OcMo130794a, mo130797c());
        this.f149133f = new C21048uc(c20779kd.f147876a.f149374b);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC20206Oc mo130794a();

    @NonNull
    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC20672ge mo130795a(@NonNull C20645fe c20645fe);

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20833md<C19956Ec> m133324a(@NonNull C21130xd c21130xd, @Nullable C19956Ec c19956Ec) {
        C21183zc c21183zc = this.f149129b.f147876a;
        Context context = c21183zc.f149373a;
        Looper looperM132900b = c21183zc.f149374b.m132900b();
        C20779kd c20779kd = this.f149129b;
        return new C20833md<>(new C19882Bd(context, looperM132900b, c20779kd.f147877b, mo130795a(c20779kd.f147876a.f149375c), mo130796b(), new C20698hd(c21130xd)), this.f149132e, new C21075vc(this.f149131d, new C20191Nm()), this.f149133f, c19956Ec);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    protected abstract String mo130796b();

    @NonNull
    /* JADX INFO: renamed from: c */
    protected abstract String mo130797c();
}
