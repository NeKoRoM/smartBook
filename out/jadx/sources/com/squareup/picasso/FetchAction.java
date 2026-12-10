package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
class FetchAction extends Action<Object> {

    /* JADX INFO: renamed from: m */
    private final Object f130981m;

    /* JADX INFO: renamed from: n */
    private Callback f130982n;

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: a */
    void mo119498a() {
        super.mo119498a();
        this.f130982n = null;
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: b */
    void mo119499b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        Callback callback = this.f130982n;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: c */
    void mo119500c(Exception exc) {
        Callback callback = this.f130982n;
        if (callback != null) {
            callback.mo119543a(exc);
        }
    }

    @Override // com.squareup.picasso.Action
    /* JADX INFO: renamed from: k */
    Object mo119508k() {
        return this.f130981m;
    }
}
