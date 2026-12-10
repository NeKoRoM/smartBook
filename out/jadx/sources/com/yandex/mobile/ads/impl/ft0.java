package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class ft0<T extends C17678a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<MediationNetwork> f152535a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l40 f152536b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final it0<T> f152537c;

    /* JADX INFO: renamed from: d */
    private int f152538d;

    public /* synthetic */ ft0(List list, rt0 rt0Var, mt0 mt0Var) {
        this(list, rt0Var, mt0Var, new it0(mt0Var));
    }

    public ft0(@NotNull List mediationNetworks, @NotNull rt0 extrasCreator, @NotNull mt0 mediatedAdapterReporter, @NotNull it0 mediatedAdapterCreator) {
        Intrinsics.m151744j(mediationNetworks, "mediationNetworks");
        Intrinsics.m151744j(extrasCreator, "extrasCreator");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediatedAdapterCreator, "mediatedAdapterCreator");
        this.f152535a = mediationNetworks;
        this.f152536b = extrasCreator;
        this.f152537c = mediatedAdapterCreator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<T> m136462a(@NotNull Context context, @NotNull Class<T> clazz) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(clazz, "clazz");
        while (this.f152538d < this.f152535a.size()) {
            List<MediationNetwork> list = this.f152535a;
            int i3 = this.f152538d;
            this.f152538d = i3 + 1;
            MediationNetwork mediationNetwork = list.get(i3);
            C17678a c17678aM137594a = this.f152537c.m137594a(context, mediationNetwork, clazz);
            if (c17678aM137594a != null) {
                return new ys0<>(c17678aM137594a, mediationNetwork, this.f152536b);
            }
        }
        return null;
    }
}
