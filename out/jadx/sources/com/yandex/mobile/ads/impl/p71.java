package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: classes5.dex */
public final class p71 extends LruCache<String, Bitmap> {
    p71(int i3) {
        super(i3);
    }

    @Override // android.util.LruCache
    public final int sizeOf(String str, Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        return bitmap2 != null ? bitmap2.getByteCount() / 1024 : super.sizeOf(str, null);
    }
}
