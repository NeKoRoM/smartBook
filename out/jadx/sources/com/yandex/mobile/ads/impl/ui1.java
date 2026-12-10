package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ui1 implements C22133nj.b {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ vi1 f159231a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ j61 f159232b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ wi1 f159233c;

    ui1(vi1 vi1Var, j61 j61Var, wi1 wi1Var) {
        this.f159231a = vi1Var;
        this.f159232b = j61Var;
        this.f159233c = wi1Var;
    }

    @Override // com.yandex.mobile.ads.impl.C22133nj.b
    /* JADX INFO: renamed from: a */
    public final void mo139162a(@NotNull Bitmap bitmap) {
        Intrinsics.m151744j(bitmap, "bitmap");
        ti1 ti1Var = this.f159231a.f159887d;
        j61 j61Var = this.f159232b;
        wi1 wi1Var = this.f159233c;
        ti1Var.getClass();
        ti1.m141106a(j61Var, wi1Var, bitmap);
    }
}
