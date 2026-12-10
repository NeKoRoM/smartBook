package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ak */
/* JADX INFO: loaded from: classes4.dex */
public final class C19864Ak {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<C21056uk> f144829a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C20387Vj f144830b;

    /* JADX INFO: renamed from: c */
    private final int f144831c;

    public C19864Ak(@NonNull InterfaceC21191zk<C20387Vj> interfaceC21191zk, @NonNull InterfaceC21191zk<List<C21056uk>> interfaceC21191zk2, @NonNull InterfaceC21191zk<Integer> interfaceC21191zk3) {
        this.f144830b = (C20387Vj) ((C20437Xj) interfaceC21191zk).m131606b();
        this.f144829a = (List) ((C21083vk) interfaceC21191zk2).m133295b();
        this.f144831c = ((Integer) ((C20312Sj) interfaceC21191zk3).m131311a()).intValue();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public int m130045a() {
        return this.f144831c;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public C20387Vj m130046b() {
        return this.f144830b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public List<C21056uk> m130047c() {
        return this.f144829a;
    }
}
