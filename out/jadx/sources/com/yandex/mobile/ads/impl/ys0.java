package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ys0<T extends C17678a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final T f161556a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediationNetwork f161557b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l40 f161558c;

    public ys0(@NotNull T mediatedAdapter, @NotNull MediationNetwork mediationNetwork, @NotNull l40 extrasCreator) {
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(extrasCreator, "extrasCreator");
        this.f161556a = mediatedAdapter;
        this.f161557b = mediationNetwork;
        this.f161558c = extrasCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final T m143332a() {
        return this.f161556a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m143333a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f161558c.mo138379a(context);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final MediationNetwork m143334b() {
        return this.f161557b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, String> m143335c() {
        return this.f161558c.mo138380a(this.f161557b);
    }
}
