package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rd */
/* JADX INFO: loaded from: classes14.dex */
public class C20281Rd implements InterfaceC20356Ud {

    /* JADX INFO: renamed from: c */
    private static final EnumSet<C20523b2.d> f146084c = EnumSet.of(C20523b2.d.OFFLINE);

    /* JADX INFO: renamed from: a */
    private InterfaceC21112wm f146085a = new C20977rm();

    /* JADX INFO: renamed from: b */
    private final Context f146086b;

    public C20281Rd(@NonNull Context context) {
        this.f146086b = context;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20356Ud
    /* JADX INFO: renamed from: a */
    public boolean mo131171a() {
        InterfaceC21112wm interfaceC21112wm = this.f146085a;
        Context context = this.f146086b;
        ((C20977rm) interfaceC21112wm).getClass();
        return !f146084c.contains(C20523b2.m131838a(context));
    }
}
