package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qj */
/* JADX INFO: loaded from: classes5.dex */
public final class C22320qj implements InterfaceC22191oj<BitmapDrawable> {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22191oj
    /* JADX INFO: renamed from: a */
    public final boolean mo139475a(Drawable drawable, Bitmap bitmap) {
        BitmapDrawable drawable2 = (BitmapDrawable) drawable;
        Intrinsics.m151744j(drawable2, "drawable");
        Intrinsics.m151744j(bitmap, "bitmap");
        return Intrinsics.m151739e(bitmap, drawable2.getBitmap());
    }
}
