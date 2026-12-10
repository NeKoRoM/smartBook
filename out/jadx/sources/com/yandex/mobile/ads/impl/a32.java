package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class a32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v32 f149770a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21625fs f149771b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final mr0 f149772c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final mu1 f149773d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f149774e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final JSONObject f149775f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final C22488t8 f149776g;

    public a32(@NotNull v32 videoAd, @NotNull C21625fs creative, @NotNull mr0 mediaFile, @Nullable mu1 mu1Var, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable C22488t8 c22488t8) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(mediaFile, "mediaFile");
        this.f149770a = videoAd;
        this.f149771b = creative;
        this.f149772c = mediaFile;
        this.f149773d = mu1Var;
        this.f149774e = str;
        this.f149775f = jSONObject;
        this.f149776g = c22488t8;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22488t8 m133784a() {
        return this.f149776g;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21625fs m133785b() {
        return this.f149771b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final mr0 m133786c() {
        return this.f149772c;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final mu1 m133787d() {
        return this.f149773d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final v32 m133788e() {
        return this.f149770a;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m133789f() {
        return this.f149774e;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final JSONObject m133790g() {
        return this.f149775f;
    }
}
