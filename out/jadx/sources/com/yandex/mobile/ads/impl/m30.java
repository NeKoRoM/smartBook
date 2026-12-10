package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m30 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f155368b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile m30 f155369c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f155370d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final l30 f155371a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m30$a */
    @SourceDebugExtension
    public static final class C22039a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static m30 m138796a() {
            m30 m30Var;
            m30 m30Var2 = m30.f155369c;
            if (m30Var2 != null) {
                return m30Var2;
            }
            synchronized (m30.f155368b) {
                m30Var = m30.f155369c;
                if (m30Var == null) {
                    m30Var = new m30(0);
                    m30.f155369c = m30Var;
                }
            }
            return m30Var;
        }
    }

    private m30() {
        this.f155371a = new l30(p72.m139752a());
    }

    public /* synthetic */ m30(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final f51 m138794a(@NotNull i42<?> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        return this.f155371a.get(videoAdInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m138795a(@NotNull i42 videoAdInfo, @NotNull p30 exoVideoAdPlayer) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(exoVideoAdPlayer, "exoVideoAdPlayer");
        this.f155371a.put(videoAdInfo, exoVideoAdPlayer);
    }
}
