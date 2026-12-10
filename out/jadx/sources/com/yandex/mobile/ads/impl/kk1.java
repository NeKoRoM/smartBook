package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class kk1<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final T f154708a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final InterfaceC22194ok.a f154709b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final sa2 f154710c;

    /* JADX INFO: renamed from: d */
    public boolean f154711d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kk1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC21938a {
        /* JADX INFO: renamed from: a */
        void mo133953a(sa2 sa2Var);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kk1$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface InterfaceC21939b<T> {
        /* JADX INFO: renamed from: a */
        void mo133680a(T t2);
    }

    private kk1(sa2 sa2Var) {
        this.f154711d = false;
        this.f154708a = null;
        this.f154709b = null;
        this.f154710c = sa2Var;
    }

    private kk1(@Nullable T t2, @Nullable InterfaceC22194ok.a aVar) {
        this.f154711d = false;
        this.f154708a = t2;
        this.f154709b = aVar;
        this.f154710c = null;
    }

    /* JADX INFO: renamed from: a */
    public static <T> kk1<T> m138270a(sa2 sa2Var) {
        return new kk1<>(sa2Var);
    }

    /* JADX INFO: renamed from: a */
    public static <T> kk1<T> m138271a(@Nullable T t2, @Nullable InterfaceC22194ok.a aVar) {
        return new kk1<>(t2, aVar);
    }
}
