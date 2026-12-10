package com.google.android.exoplayer2.upstream.cache;

import com.json.C14170v8;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class CacheSpan implements Comparable<CacheSpan> {

    /* JADX INFO: renamed from: b */
    public final String f80280b;

    /* JADX INFO: renamed from: c */
    public final long f80281c;

    /* JADX INFO: renamed from: d */
    public final long f80282d;

    /* JADX INFO: renamed from: f */
    public final boolean f80283f;

    /* JADX INFO: renamed from: g */
    public final File f80284g;

    /* JADX INFO: renamed from: h */
    public final long f80285h;

    public CacheSpan(String str, long j3, long j4, long j5, File file) {
        this.f80280b = str;
        this.f80281c = j3;
        this.f80282d = j4;
        this.f80283f = file != null;
        this.f80284g = file;
        this.f80285h = j5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(CacheSpan cacheSpan) {
        if (!this.f80280b.equals(cacheSpan.f80280b)) {
            return this.f80280b.compareTo(cacheSpan.f80280b);
        }
        long j3 = this.f80281c - cacheSpan.f80281c;
        if (j3 == 0) {
            return 0;
        }
        return j3 < 0 ? -1 : 1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m73454b() {
        return !this.f80283f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m73455c() {
        return this.f80282d == -1;
    }

    public String toString() {
        return C14170v8.i.f104246d + this.f80281c + ", " + this.f80282d + C14170v8.i.f104248e;
    }
}
