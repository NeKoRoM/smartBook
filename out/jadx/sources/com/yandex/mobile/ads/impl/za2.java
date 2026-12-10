package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class za2<T> implements AbstractC22190oi.a<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final sj1<T> f161861a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.za2$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22882a {
        private C22882a() {
        }

        public /* synthetic */ C22882a(int i3) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static b42 m143534b(sa2 sa2Var) {
            if (sa2Var instanceof t10) {
                return b42.C21310a.m134209a((t10) sa2Var);
            }
            if (sa2Var instanceof ea1) {
                return b42.C21310a.m134208a();
            }
            d71 d71Var = sa2Var.f158277b;
            if (d71Var == null) {
                return b42.C21310a.m134210a(sa2Var.getMessage());
            }
            int i3 = d71Var.f151316a;
            if (i3 >= 500) {
                return b42.C21310a.m134211b();
            }
            byte[] data = d71Var.f151317b;
            Intrinsics.m151743i(data, "data");
            String str = ("Network Error.  Code: " + i3 + ".") + " Data: \n" + new String(data, Charsets.UTF_8);
            dl0.m135498c(new Object[0]);
            return b42.C21310a.m134212b(str);
        }
    }

    public za2(@Nullable sj1<T> sj1Var) {
        this.f161861a = sj1Var;
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(@NotNull sa2 error) {
        Intrinsics.m151744j(error, "error");
        if (this.f161861a != null) {
            this.f161861a.mo135243a(C22882a.m143534b(error));
        }
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(@NotNull T response) {
        Intrinsics.m151744j(response, "response");
        sj1<T> sj1Var = this.f161861a;
        if (sj1Var != null) {
            sj1Var.mo135244a(response);
        }
    }
}
