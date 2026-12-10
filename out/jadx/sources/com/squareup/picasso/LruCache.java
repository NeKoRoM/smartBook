package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes11.dex */
public final class LruCache implements Cache {

    /* JADX INFO: renamed from: a */
    final android.util.LruCache f130984a;

    /* JADX INFO: loaded from: classes7.dex */
    static final class BitmapAndSize {

        /* JADX INFO: renamed from: a */
        final Bitmap f130986a;

        /* JADX INFO: renamed from: b */
        final int f130987b;

        BitmapAndSize(Bitmap bitmap, int i3) {
            this.f130986a = bitmap;
            this.f130987b = i3;
        }
    }

    public LruCache(int i3) {
        this.f130984a = new android.util.LruCache<String, BitmapAndSize>(i3) { // from class: com.squareup.picasso.LruCache.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, BitmapAndSize bitmapAndSize) {
                return bitmapAndSize.f130987b;
            }
        };
    }

    public LruCache(Context context) {
        this(Utils.m119665b(context));
    }

    @Override // com.squareup.picasso.Cache
    /* JADX INFO: renamed from: a */
    public int mo119541a() {
        return this.f130984a.maxSize();
    }

    @Override // com.squareup.picasso.Cache
    /* JADX INFO: renamed from: b */
    public void mo119542b(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int iM119672i = Utils.m119672i(bitmap);
        if (iM119672i > mo119541a()) {
            this.f130984a.remove(str);
        } else {
            this.f130984a.put(str, new BitmapAndSize(bitmap, iM119672i));
        }
    }

    @Override // com.squareup.picasso.Cache
    public Bitmap get(String str) {
        BitmapAndSize bitmapAndSize = (BitmapAndSize) this.f130984a.get(str);
        if (bitmapAndSize != null) {
            return bitmapAndSize.f130986a;
        }
        return null;
    }

    @Override // com.squareup.picasso.Cache
    public int size() {
        return this.f130984a.size();
    }
}
