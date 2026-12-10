package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import com.json.C14170v8;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class CacheSpan implements Comparable<CacheSpan> {

    /* JADX INFO: renamed from: b */
    public final String f40243b;

    /* JADX INFO: renamed from: c */
    public final long f40244c;

    /* JADX INFO: renamed from: d */
    public final long f40245d;

    /* JADX INFO: renamed from: f */
    public final boolean f40246f;

    /* JADX INFO: renamed from: g */
    public final File f40247g;

    /* JADX INFO: renamed from: h */
    public final long f40248h;

    public CacheSpan(String str, long j3, long j4, long j5, File file) {
        this.f40243b = str;
        this.f40244c = j3;
        this.f40245d = j4;
        this.f40246f = file != null;
        this.f40247g = file;
        this.f40248h = j5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(CacheSpan cacheSpan) {
        if (!this.f40243b.equals(cacheSpan.f40243b)) {
            return this.f40243b.compareTo(cacheSpan.f40243b);
        }
        long j3 = this.f40244c - cacheSpan.f40244c;
        if (j3 == 0) {
            return 0;
        }
        return j3 < 0 ? -1 : 1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m33242b() {
        return !this.f40246f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m33243c() {
        return this.f40245d == -1;
    }

    public String toString() {
        return C14170v8.i.f104246d + this.f40244c + ", " + this.f40245d + C14170v8.i.f104248e;
    }
}
