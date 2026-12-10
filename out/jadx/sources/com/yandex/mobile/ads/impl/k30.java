package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k30 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f154382c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile k30 f154383d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f154384e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j30 f154385a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private sr1 f154386b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k30$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21899a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static k30 m137921a() {
            k30 k30Var;
            k30 k30Var2 = k30.f154383d;
            if (k30Var2 != null) {
                return k30Var2;
            }
            synchronized (k30.f154382c) {
                k30Var = k30.f154383d;
                if (k30Var == null) {
                    k30Var = new k30(0);
                    k30.f154383d = k30Var;
                }
            }
            return k30Var;
        }
    }

    private k30() {
        this.f154385a = new j30();
    }

    public /* synthetic */ k30(int i3) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22134nk m137920a(@NotNull Context context) {
        sr1 sr1VarM137679a;
        Intrinsics.m151744j(context, "context");
        synchronized (f154382c) {
            sr1VarM137679a = this.f154386b;
            if (sr1VarM137679a == null) {
                sr1VarM137679a = this.f154385a.m137679a(context);
                this.f154386b = sr1VarM137679a;
            }
        }
        return sr1VarM137679a;
    }
}
