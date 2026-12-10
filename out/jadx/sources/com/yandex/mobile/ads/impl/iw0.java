package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class iw0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iw0$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC21817a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iw0$a$a */
        public static final class a implements InterfaceC21817a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f153941a = new a();

            private a() {
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iw0$a$b */
        /* JADX INFO: loaded from: classes5.dex */
        public static final class b implements InterfaceC21817a {

            /* JADX INFO: renamed from: a */
            @NotNull
            private final List<nk0> f153942a;

            public b(@NotNull List<nk0> causes) {
                Intrinsics.m151744j(causes, "causes");
                this.f153942a = causes;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<nk0> m137603a() {
                return this.f153942a;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.m151739e(this.f153942a, ((b) obj).f153942a);
            }

            public final int hashCode() {
                return this.f153942a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "IncorrectIntegration(causes=" + this.f153942a + ")";
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC21817a m137602a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        aw0 aw0Var = new aw0();
        C21580f1 c21580f1 = new C21580f1();
        C22123nd c22123nd = new C22123nd();
        nk0 e3 = null;
        try {
            aw0Var.mo134103a(hw0.C21754a.f153335b);
            e = null;
        } catch (nk0 e4) {
            e = e4;
        }
        try {
            c21580f1.m136062a(context);
            e = null;
        } catch (nk0 e5) {
            e = e5;
        }
        try {
            wa1.m142379a(context);
            e = null;
        } catch (nk0 e6) {
            e = e6;
        }
        try {
            c22123nd.m139114a();
        } catch (nk0 e7) {
            e3 = e7;
        }
        List listS = CollectionsKt.m151047s(e, e, e, e3);
        return !listS.isEmpty() ? new InterfaceC21817a.b(listS) : InterfaceC21817a.a.f153941a;
    }
}
