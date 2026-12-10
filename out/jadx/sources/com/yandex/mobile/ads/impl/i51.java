package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class i51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22151nx f153470a;

    public /* synthetic */ i51(Context context, C21645g3 c21645g3, C21976l7 c21976l7) {
        this(context, c21645g3, c21976l7, new C22151nx(context, c21976l7, c21645g3));
    }

    @JvmOverloads
    public i51(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull C22151nx exoPlayerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(exoPlayerCreator, "exoPlayerCreator");
        this.f153470a = exoPlayerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final f51 m137231a(@NotNull i42<v51> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        int i3 = m30.f155370d;
        f51 f51VarM138794a = m30.C22039a.m138796a().m138794a(videoAdInfo);
        if (f51VarM138794a != null && !f51VarM138794a.mo136099e()) {
            return f51VarM138794a;
        }
        p30 p30VarM139262a = this.f153470a.m139262a();
        m30.C22039a.m138796a().m138795a(videoAdInfo, p30VarM139262a);
        return p30VarM139262a;
    }
}
