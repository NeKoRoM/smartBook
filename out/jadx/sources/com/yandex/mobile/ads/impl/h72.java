package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<?> f153096a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final t82 f153097b;

    public h72(@NotNull i42<?> videoAdInfo, @NotNull t82 videoViewProvider) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        this.f153096a = videoAdInfo;
        this.f153097b = videoViewProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m136911a() {
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        View view = this.f153097b.getView();
        Integer numValueOf = view != null ? Integer.valueOf(view.getHeight()) : null;
        Integer numValueOf2 = view != null ? Integer.valueOf(view.getWidth()) : null;
        mr0 mr0VarM137221c = this.f153096a.m137221c();
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        ej1Var.m135833b(numValueOf, "view_container_height");
        if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        ej1Var.m135833b(numValueOf2, "view_container_width");
        ej1Var.m135833b(mr0VarM137221c.m138945d() > 0 ? Integer.valueOf(mr0VarM137221c.m138945d()) : null, "video_height");
        ej1Var.m135833b(mr0VarM137221c.m138949h() > 0 ? Integer.valueOf(mr0VarM137221c.m138949h()) : null, "video_width");
        ej1Var.m135833b(mr0VarM137221c.m138944c(), "video_codec");
        ej1Var.m135833b(mr0VarM137221c.m138946e(), "video_mime_type");
        ej1Var.m135833b(mr0VarM137221c.m138948g(), "video_vmaf");
        return MapsKt.m151196g(TuplesKt.m150704a("video_playback_info", ej1Var.m135832b()));
    }
}
