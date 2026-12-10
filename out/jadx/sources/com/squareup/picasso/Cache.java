package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public interface Cache {

    /* JADX INFO: renamed from: com.squareup.picasso.Cache$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static class C183851 implements Cache {
        @Override // com.squareup.picasso.Cache
        /* JADX INFO: renamed from: a */
        public int mo119541a() {
            return 0;
        }

        @Override // com.squareup.picasso.Cache
        /* JADX INFO: renamed from: b */
        public void mo119542b(String str, Bitmap bitmap) {
        }

        @Override // com.squareup.picasso.Cache
        public Bitmap get(String str) {
            return null;
        }

        @Override // com.squareup.picasso.Cache
        public int size() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo119541a();

    /* JADX INFO: renamed from: b */
    void mo119542b(String str, Bitmap bitmap);

    Bitmap get(String str);

    int size();
}
