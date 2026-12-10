package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public abstract class hw0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hw0$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C21754a extends Lambda implements Function1<nk0, Unit> {

        /* JADX INFO: renamed from: b */
        public static final C21754a f153335b = new C21754a();

        C21754a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            nk0 it = (nk0) obj;
            Intrinsics.m151744j(it, "it");
            throw it;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137098a() {
        mo134103a(C21754a.f153335b);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo134103a(@NotNull Function1<? super nk0, Unit> function1);
}
