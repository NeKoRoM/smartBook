package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class q21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Object f157067a = new Object();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile q21 f157068b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f157069c = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q21$a */
    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static final class C22287a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static q21 m139941a() {
            q21 q21Var;
            q21 q21Var2 = q21.f157068b;
            if (q21Var2 != null) {
                return q21Var2;
            }
            synchronized (q21.f157067a) {
                q21Var = q21.f157068b;
                if (q21Var == null) {
                    q21Var = new q21(0);
                    q21.f157068b = q21Var;
                }
            }
            return q21Var;
        }
    }

    private q21() {
    }

    public /* synthetic */ q21(int i3) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m139940c() {
        return true;
    }
}
