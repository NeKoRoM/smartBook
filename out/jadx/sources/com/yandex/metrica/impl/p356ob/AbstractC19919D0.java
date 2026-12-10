package com.yandex.metrica.impl.p356ob;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19919D0<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C19991Fm<EnumC19944E0, Integer> f144949a;

    public AbstractC19919D0() {
        C19991Fm<EnumC19944E0, Integer> c19991Fm = new C19991Fm<>(0);
        c19991Fm.m130321a(EnumC19944E0.UNDEFINED, 0);
        c19991Fm.m130321a(EnumC19944E0.APP, 1);
        c19991Fm.m130321a(EnumC19944E0.SATELLITE, 2);
        c19991Fm.m130321a(EnumC19944E0.RETAIL, 3);
        this.f144949a = c19991Fm;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected final C19991Fm<EnumC19944E0, Integer> m130150a() {
        return this.f144949a;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo130151a(T t2, T t3);
}
