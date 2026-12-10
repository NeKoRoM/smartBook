package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ua */
/* JADX INFO: loaded from: classes10.dex */
public class C21046ua implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20938qa f148860a;

    public C21046ua() {
        this(new C20938qa());
    }

    @VisibleForTesting
    C21046ua(@NonNull C20938qa c20938qa) {
        this.f148860a = c20938qa;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C19957Ed mo130023a(@NonNull C20782kg.y yVar) {
        return new C19957Ed(yVar.f148079b, yVar.f148080c, C20345U2.m131421a((Object[]) yVar.f148081d) ? null : this.f148860a.mo130023a(yVar.f148081d));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.y mo130024b(@NonNull C19957Ed c19957Ed) {
        C20782kg.y yVar = new C20782kg.y();
        yVar.f148079b = c19957Ed.f145071a;
        yVar.f148080c = c19957Ed.f145072b;
        List<C20181Nc> list = c19957Ed.f145073c;
        yVar.f148081d = list == null ? new C20782kg.y.a[0] : this.f148860a.mo130024b(list);
        return yVar;
    }
}
