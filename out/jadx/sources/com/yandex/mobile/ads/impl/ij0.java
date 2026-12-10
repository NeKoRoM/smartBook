package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ij0 implements vf0 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ hj0 f153799a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List<C22061me<?>> f153800b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ hf0 f153801c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ hj0.InterfaceC21738a f153802d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ i42<tj0> f153803e;

    ij0(hj0 hj0Var, List list, hf0 hf0Var, sj0 sj0Var, i42 i42Var) {
        this.f153799a = hj0Var;
        this.f153800b = list;
        this.f153801c = hf0Var;
        this.f153802d = sj0Var;
        this.f153803e = i42Var;
    }

    @Override // com.yandex.mobile.ads.impl.vf0
    /* JADX INFO: renamed from: a */
    public final void mo136528a(@NotNull Map<String, Bitmap> images) {
        Intrinsics.m151744j(images, "images");
        this.f153799a.f153233b.m143497a(EnumC22809y4.f161267n);
        this.f153799a.f153235d.m140299a(this.f153799a.f153234c.m135784a(this.f153800b, images), images);
        this.f153801c.mo136988a(images);
        this.f153802d.mo137039h(this.f153803e);
    }
}
