package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y31 implements vf0 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ x31 f161252a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ rz0 f161253b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ hf0 f161254c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ x31.InterfaceC22728a f161255d;

    y31(x31 x31Var, rz0 rz0Var, we1 we1Var, x31.InterfaceC22728a interfaceC22728a) {
        this.f161252a = x31Var;
        this.f161253b = rz0Var;
        this.f161254c = we1Var;
        this.f161255d = interfaceC22728a;
    }

    @Override // com.yandex.mobile.ads.impl.vf0
    /* JADX INFO: renamed from: a */
    public final void mo136528a(@NotNull Map<String, Bitmap> images) {
        Intrinsics.m151744j(images, "images");
        this.f161252a.f160732a.m143497a(EnumC22809y4.f161267n);
        rf0 rf0Var = this.f161252a.f160734c;
        rz0 nativeAdBlock = this.f161253b;
        rf0Var.getClass();
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(images, "images");
        Iterator<fz0> it = nativeAdBlock.m140588c().m140599e().iterator();
        while (it.hasNext()) {
            List<C22061me<?>> listM136491b = it.next().m136491b();
            if (!listM136491b.isEmpty()) {
                rf0Var.m140299a(listM136491b, images);
            }
        }
        C21543ef c21543ef = this.f161252a.f160733b;
        rz0 nativeAdBlock2 = this.f161253b;
        c21543ef.getClass();
        Intrinsics.m151744j(nativeAdBlock2, "nativeAdBlock");
        Intrinsics.m151744j(images, "images");
        for (fz0 fz0Var : nativeAdBlock2.m140588c().m140599e()) {
            List<C22061me<?>> listM136491b2 = fz0Var.m136491b();
            if (!listM136491b2.isEmpty()) {
                fz0Var.m136490a(c21543ef.m135784a(listM136491b2, images));
            }
        }
        this.f161254c.mo136988a(images);
        this.f161255d.mo135688a();
    }
}
