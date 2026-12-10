package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes9.dex */
final class TargetAction extends Action<Target> {
    TargetAction(Picasso picasso, Target target, Request request, int i3, int i4, Drawable drawable, String str, Object obj, int i5) {
        super(picasso, target, request, i3, i4, i5, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: b */
    void mo119499b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        Target target = (Target) mo119508k();
        if (target != null) {
            target.onBitmapLoaded(bitmap, loadedFrom);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: c */
    void mo119500c(Exception exc) {
        Target target = (Target) mo119508k();
        if (target != null) {
            if (this.f130915g != 0) {
                target.onBitmapFailed(exc, this.f130909a.f131025e.getResources().getDrawable(this.f130915g));
            } else {
                target.onBitmapFailed(exc, this.f130916h);
            }
        }
    }
}
