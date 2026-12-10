package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ej1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Map<String, Object> f151985a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C21576f f151986b;

    public /* synthetic */ ej1(Map map, int i3) {
        this((Map<String, ? extends Object>) ((i3 & 1) != 0 ? MapsKt.m151206k() : map), (C21576f) null);
    }

    @JvmOverloads
    public ej1(@NotNull Map<String, ? extends Object> reportData, @Nullable C21576f c21576f) {
        Intrinsics.m151744j(reportData, "reportData");
        reportData = TypeIntrinsics.m151811o(reportData) ? reportData : null;
        this.f151985a = reportData == null ? new LinkedHashMap<>() : reportData;
        this.f151986b = c21576f;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21576f m135827a() {
        return this.f151986b;
    }

    /* JADX INFO: renamed from: a */
    public final void m135828a(@Nullable C21576f c21576f) {
        this.f151986b = c21576f;
    }

    /* JADX INFO: renamed from: a */
    public final void m135829a(@Nullable Object obj, @NotNull String key) {
        Intrinsics.m151744j(key, "key");
        if (obj != null) {
            this.f151985a.put(key, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135830a(@Nullable List list) {
        Intrinsics.m151744j("active_experiments", C14170v8.h.f104159W);
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        this.f151985a.put("active_experiments", list);
    }

    /* JADX INFO: renamed from: a */
    public final void m135831a(@NotNull Map<String, ? extends Object> data) {
        Intrinsics.m151744j(data, "data");
        this.f151985a.putAll(data);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, Object> m135832b() {
        return this.f151985a;
    }

    /* JADX INFO: renamed from: b */
    public final void m135833b(@Nullable Object obj, @NotNull String key) {
        Intrinsics.m151744j(key, "key");
        if (obj != null) {
            this.f151985a.put(key, obj);
        } else {
            Intrinsics.m151744j(key, "key");
            this.f151985a.put(key, "undefined");
        }
    }
}
