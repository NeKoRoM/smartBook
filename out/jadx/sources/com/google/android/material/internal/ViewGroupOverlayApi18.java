package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.ViewGroupOverlay;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {

    /* JADX INFO: renamed from: a */
    private final ViewGroupOverlay f83774a;

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: a */
    public void mo77029a(Drawable drawable) {
        this.f83774a.remove(drawable);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: b */
    public void mo77030b(Drawable drawable) {
        this.f83774a.add(drawable);
    }
}
