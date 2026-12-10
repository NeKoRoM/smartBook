package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n61 implements t82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f155807a;

    public n61(@NotNull s82 videoViewAdapter) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        this.f155807a = videoViewAdapter;
    }

    @Override // com.yandex.mobile.ads.impl.t82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<g42> mo137502a() {
        return CollectionsKt.m151042n();
    }

    @Override // com.yandex.mobile.ads.impl.t82
    @Nullable
    public final View getView() {
        return this.f155807a.m142356b();
    }
}
