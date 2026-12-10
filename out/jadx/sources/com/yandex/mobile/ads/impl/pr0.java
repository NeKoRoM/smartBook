package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class pr0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nr0 f156842a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22449sj f156843b;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ pr0(Context context) {
        nr0 nr0VarM142783a = new xh1(context).m142783a();
        this(context, nr0VarM142783a, new C22449sj(nr0VarM142783a));
    }

    @JvmOverloads
    public pr0(@NotNull Context context, @NotNull nr0 referenceMediaFileInfo, @NotNull C22449sj bitrateProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(referenceMediaFileInfo, "referenceMediaFileInfo");
        Intrinsics.m151744j(bitrateProvider, "bitrateProvider");
        this.f156842a = referenceMediaFileInfo;
        this.f156843b = bitrateProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final mr0 m139857a(@NotNull C21625fs creative) {
        Intrinsics.m151744j(creative, "creative");
        double d3 = -1.0d;
        mr0 mr0Var = null;
        for (mr0 mr0Var2 : creative.m136447g()) {
            double d4 = Intrinsics.m151739e(MimeTypes.VIDEO_MP4, mr0Var2.m138946e()) ? 1.5d : 1.0d;
            int iM140752a = this.f156843b.m140752a(mr0Var2);
            int iM139216a = this.f156842a.m139216a();
            int iMax = (int) Math.max(0.0d, iM140752a);
            double dAbs = d4 / ((iMax < 100 ? 10.0d : ((double) ((int) Math.abs(iM139216a - iMax))) / ((double) iM139216a)) + 1.0d);
            if (dAbs > d3) {
                mr0Var = mr0Var2;
                d3 = dAbs;
            }
        }
        return mr0Var;
    }
}
