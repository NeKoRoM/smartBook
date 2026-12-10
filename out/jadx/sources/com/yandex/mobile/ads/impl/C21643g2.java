package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g2 */
/* JADX INFO: loaded from: classes.dex */
public final class C21643g2 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Set<ak1> f152609b = SetsKt.m151246i(ak1.f149975c, ak1.f149977e, ak1.f149976d);

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f152610c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile C21643g2 f152611d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f152612e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21515e2 f152613a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g2$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static C21643g2 m136537a(Context context) {
            C21643g2 c21643g2;
            int i3 = C21643g2.f152612e;
            int i4 = C21581f2.f152261d;
            C21515e2 adBlockerStateStorage = C21581f2.a.m136075a(context).m136074c();
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adBlockerStateStorage, "adBlockerStateStorage");
            C21643g2 c21643g3 = C21643g2.f152611d;
            if (c21643g3 != null) {
                return c21643g3;
            }
            synchronized (C21643g2.f152610c) {
                c21643g2 = C21643g2.f152611d;
                if (c21643g2 == null) {
                    c21643g2 = new C21643g2(adBlockerStateStorage, 0);
                    C21643g2.f152611d = c21643g2;
                }
            }
            return c21643g2;
        }
    }

    private C21643g2(C21515e2 c21515e2) {
        this.f152613a = c21515e2;
    }

    public /* synthetic */ C21643g2(C21515e2 c21515e2, int i3) {
        this(c21515e2);
    }

    /* JADX INFO: renamed from: a */
    public final void m136535a(@NotNull ak1 requestType, @Nullable Integer num) {
        Intrinsics.m151744j(requestType, "requestType");
        if (f152609b.contains(requestType)) {
            if (num == null || num.intValue() >= 500) {
                this.f152613a.m135638c();
            } else {
                this.f152613a.m135636a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136536a(@Nullable Boolean bool, @NotNull EnumC22870z1 requestPolicy) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        if (bool != null) {
            C21515e2.m135635a(this.f152613a, bool, requestPolicy, Long.valueOf(System.currentTimeMillis()), null, 8);
        }
    }
}
