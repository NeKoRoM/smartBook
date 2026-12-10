package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class tj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158807a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lj0 f158808b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<lj0> f158809c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final e52 f158810d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final t52 f158811e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final sh0 f158812f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final JSONObject f158813g;

    /* JADX INFO: renamed from: h */
    private final long f158814h;

    public tj0(@NotNull String videoAdId, @NotNull lj0 recommendedMediaFile, @NotNull ArrayList mediaFiles, @NotNull e52 adPodInfo, @Nullable t52 t52Var, @NotNull sh0 adInfo, @Nullable JSONObject jSONObject, long j3) {
        Intrinsics.m151744j(videoAdId, "videoAdId");
        Intrinsics.m151744j(recommendedMediaFile, "recommendedMediaFile");
        Intrinsics.m151744j(mediaFiles, "mediaFiles");
        Intrinsics.m151744j(adPodInfo, "adPodInfo");
        Intrinsics.m151744j(adInfo, "adInfo");
        this.f158807a = videoAdId;
        this.f158808b = recommendedMediaFile;
        this.f158809c = mediaFiles;
        this.f158810d = adPodInfo;
        this.f158811e = t52Var;
        this.f158812f = adInfo;
        this.f158813g = jSONObject;
        this.f158814h = j3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final sh0 m141109a() {
        return this.f158812f;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final e52 m141110b() {
        return this.f158810d;
    }

    /* JADX INFO: renamed from: c */
    public final long m141111c() {
        return this.f158814h;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final JSONObject m141112d() {
        return this.f158813g;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<lj0> m141113e() {
        return this.f158809c;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final lj0 m141114f() {
        return this.f158808b;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final t52 m141115g() {
        return this.f158811e;
    }

    @NotNull
    public final String toString() {
        return this.f158807a;
    }
}
