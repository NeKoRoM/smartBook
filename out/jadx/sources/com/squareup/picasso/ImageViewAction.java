package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
class ImageViewAction extends Action<ImageView> {

    /* JADX INFO: renamed from: m */
    Callback f130983m;

    ImageViewAction(Picasso picasso, ImageView imageView, Request request, int i3, int i4, int i5, Drawable drawable, String str, Object obj, Callback callback, boolean z2) {
        super(picasso, imageView, request, i3, i4, i5, drawable, str, obj, z2);
        this.f130983m = callback;
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: a */
    void mo119498a() {
        super.mo119498a();
        if (this.f130983m != null) {
            this.f130983m = null;
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: b */
    public void mo119499b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.f130911c.get();
        if (imageView == null) {
            return;
        }
        Picasso picasso = this.f130909a;
        PicassoDrawable.m119610c(imageView, picasso.f131025e, bitmap, loadedFrom, this.f130912d, picasso.f131033m);
        Callback callback = this.f130983m;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: c */
    public void mo119500c(Exception exc) {
        ImageView imageView = (ImageView) this.f130911c.get();
        if (imageView == null) {
            return;
        }
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        int i3 = this.f130915g;
        if (i3 != 0) {
            imageView.setImageResource(i3);
        } else {
            Drawable drawable2 = this.f130916h;
            if (drawable2 != null) {
                imageView.setImageDrawable(drawable2);
            }
        }
        Callback callback = this.f130983m;
        if (callback != null) {
            callback.mo119543a(exc);
        }
    }
}
