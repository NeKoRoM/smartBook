package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
class ViewOverlayApi18 implements ViewOverlayImpl {

    /* JADX INFO: renamed from: a */
    private final ViewOverlay f83781a;

    ViewOverlayApi18(View view) {
        this.f83781a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: a */
    public void mo77029a(Drawable drawable) {
        this.f83781a.remove(drawable);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* JADX INFO: renamed from: b */
    public void mo77030b(Drawable drawable) {
        this.f83781a.add(drawable);
    }
}
