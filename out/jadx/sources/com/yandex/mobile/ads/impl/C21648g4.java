package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g4 */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C21648g4 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String f152655c = "https://mobile.yandexadexchange.net";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f152656a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wo0 f152657b;

    public /* synthetic */ C21648g4(wp1 wp1Var) {
        this(wp1Var, new wo0());
    }

    public C21648g4(@NotNull wp1 sdkSettings, @NotNull wo0 manifestAnalyzer) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(manifestAnalyzer, "manifestAnalyzer");
        this.f152656a = sdkSettings;
        this.f152657b = manifestAnalyzer;
    }

    /* JADX INFO: renamed from: a */
    private static String m136585a(String str) {
        if (str == null) {
            return null;
        }
        return "https://" + str;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136586a(@NotNull Context context, @NotNull C21785id identifiers, @NotNull ue0 identifiersType) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(identifiers, "identifiers");
        Intrinsics.m151744j(identifiersType, "identifiersType");
        un1 un1VarM142488a = this.f152656a.m142488a(context);
        String strM141528d = un1VarM142488a != null ? un1VarM142488a.m141528d() : null;
        String strM137425a = identifiers.m137425a();
        this.f152657b.getClass();
        String strM136585a = m136585a(wo0.m142473a(context));
        if (strM136585a != null) {
            return strM136585a;
        }
        int iOrdinal = identifiersType.ordinal();
        if (iOrdinal == 0) {
            strM137425a = m136585a(strM141528d);
            if (strM137425a == null) {
                return f152655c;
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (strM137425a == null) {
                return f152655c;
            }
        }
        return strM137425a;
    }
}
