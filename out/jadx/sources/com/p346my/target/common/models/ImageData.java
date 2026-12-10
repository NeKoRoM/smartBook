package com.p346my.target.common.models;

import android.graphics.Bitmap;
import android.util.LruCache;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17774e5;
import com.p346my.target.AbstractC17864ja;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
public final class ImageData extends AbstractC17774e5 {
    private static final int MIN_CACHE_SIZE = 5242880;
    private volatile boolean useCache;
    private static final int DEFAULT_CACHE_SIZE = 31457280;

    @NonNull
    private static volatile LruCache<String, Bitmap> memcache = new BitmapCache(DEFAULT_CACHE_SIZE);

    /* JADX INFO: loaded from: classes5.dex */
    public static class BitmapCache extends LruCache<String, Bitmap> {
        public BitmapCache(int i3) {
            super(i3);
        }

        @Override // android.util.LruCache
        public int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getAllocationByteCount();
        }
    }

    private ImageData(@NonNull String str) {
        super(str);
    }

    private ImageData(@NonNull String str, int i3, int i4) {
        super(str);
        this.width = i3;
        this.height = i4;
    }

    @AnyThread
    public static void clearCache() {
        memcache.evictAll();
    }

    @NonNull
    public static ImageData newImageData(@NonNull String str) {
        return new ImageData(str);
    }

    @NonNull
    public static ImageData newImageData(@NonNull String str, int i3, int i4) {
        return new ImageData(str, i3, i4);
    }

    @AnyThread
    public static void setCacheSize(int i3) {
        if (i3 < MIN_CACHE_SIZE) {
            AbstractC17864ja.m117087a("ImageData: Setting cache size ignored - size should be >= 5242880");
        } else {
            memcache.resize(i3);
        }
    }

    @Override // com.p346my.target.AbstractC17774e5
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ImageData.class == obj.getClass() && super.equals(obj) && this.useCache == ((ImageData) obj).useCache;
    }

    @Nullable
    public Bitmap getBitmap() {
        return getData();
    }

    @Override // com.p346my.target.AbstractC17774e5
    @Nullable
    public Bitmap getData() {
        return (Bitmap) (this.useCache ? memcache.get(this.url) : super.getData());
    }

    @Override // com.p346my.target.AbstractC17774e5
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.useCache));
    }

    public boolean isUseCache() {
        return this.useCache;
    }

    public void setBitmap(@Nullable Bitmap bitmap) {
        setData(bitmap);
    }

    @Override // com.p346my.target.AbstractC17774e5
    public void setData(@Nullable Bitmap bitmap) {
        if (!this.useCache) {
            super.setData((Object) bitmap);
        } else if (bitmap == null) {
            memcache.remove(this.url);
        } else {
            memcache.put(this.url, bitmap);
        }
    }

    @NonNull
    public String toString() {
        return "ImageData{url='" + this.url + "', width=" + this.width + ", height=" + this.height + ", bitmap=" + getData() + '}';
    }

    public void useCache(boolean z2) {
        if (z2 == this.useCache) {
            return;
        }
        this.useCache = z2;
        if (!z2) {
            super.setData((Object) memcache.remove(this.url));
            return;
        }
        Bitmap bitmap = (Bitmap) super.getData();
        if (bitmap != null) {
            super.setData((Object) null);
            memcache.put(this.url, bitmap);
        }
    }
}
