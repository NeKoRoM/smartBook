package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;

/* JADX INFO: loaded from: classes9.dex */
public interface ImageRegionDecoder {
    /* JADX INFO: renamed from: a */
    void mo60822a();

    /* JADX INFO: renamed from: b */
    Point mo60823b(Context context, Uri uri);

    /* JADX INFO: renamed from: c */
    Bitmap mo60824c(Rect rect, int i3);

    boolean isReady();
}
