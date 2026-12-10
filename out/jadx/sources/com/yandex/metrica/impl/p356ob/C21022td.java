package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.td */
/* JADX INFO: loaded from: classes4.dex */
public class C21022td {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final C20779kd f148777a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20495a2 f148778b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20941qd f148779c;

    public C21022td(@NonNull C20779kd c20779kd) {
        this(c20779kd, new C20495a2());
    }

    @VisibleForTesting
    C21022td(@NonNull C20779kd c20779kd, @NonNull C20495a2 c20495a2) {
        this.f148777a = c20779kd;
        this.f148778b = c20495a2;
        this.f148779c = m133039a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20941qd m133039a() {
        return new C20941qd();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20833md<C19956Ec> m133040a(@NonNull C21130xd c21130xd, @Nullable C19956Ec c19956Ec) {
        C21183zc c21183zc = this.f148777a.f147876a;
        Context context = c21183zc.f149373a;
        Looper looperM132900b = c21183zc.f149374b.m132900b();
        C20779kd c20779kd = this.f148777a;
        return new C20833md<>(new C19882Bd(context, looperM132900b, c20779kd.f147877b, this.f148778b.m131771c(c20779kd.f147876a.f149375c), "passive", new C20698hd(c21130xd)), this.f148779c, new C20995sd(), new C20968rd(), c19956Ec);
    }
}
