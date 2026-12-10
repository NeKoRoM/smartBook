package com.yandex.div.core.images;

import android.graphics.Bitmap;
import android.net.Uri;
import com.yandex.div.core.annotations.PublicApi;

/* JADX INFO: loaded from: classes5.dex */
@PublicApi
public class CachedBitmap {

    /* JADX INFO: renamed from: a */
    private final Bitmap f132188a;

    /* JADX INFO: renamed from: b */
    private final Uri f132189b;

    /* JADX INFO: renamed from: c */
    private final byte[] f132190c;

    /* JADX INFO: renamed from: d */
    private final BitmapSource f132191d;

    public CachedBitmap(Bitmap bitmap, Uri uri, BitmapSource bitmapSource) {
        this(bitmap, null, uri, bitmapSource);
    }

    public CachedBitmap(Bitmap bitmap, byte[] bArr, Uri uri, BitmapSource bitmapSource) {
        this.f132188a = bitmap;
        this.f132189b = uri;
        this.f132190c = bArr;
        this.f132191d = bitmapSource;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m120518a() {
        return this.f132188a;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m120519b() {
        return this.f132190c;
    }

    /* JADX INFO: renamed from: c */
    public Uri m120520c() {
        return this.f132189b;
    }

    /* JADX INFO: renamed from: d */
    public BitmapSource m120521d() {
        return this.f132191d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CachedBitmap cachedBitmap = (CachedBitmap) obj;
        if (!this.f132188a.equals(cachedBitmap.m120518a()) || this.f132191d != cachedBitmap.m120521d()) {
            return false;
        }
        Uri uriM120520c = cachedBitmap.m120520c();
        Uri uri = this.f132189b;
        if (uri != null) {
            return uri.equals(uriM120520c);
        }
        return uriM120520c == null;
    }

    public int hashCode() {
        int iHashCode = ((this.f132188a.hashCode() * 31) + this.f132191d.hashCode()) * 31;
        Uri uri = this.f132189b;
        return iHashCode + (uri != null ? uri.hashCode() : 0);
    }
}
