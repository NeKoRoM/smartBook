package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class SeekPoint {

    /* JADX INFO: renamed from: c */
    public static final SeekPoint f44089c = new SeekPoint(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f44090a;

    /* JADX INFO: renamed from: b */
    public final long f44091b;

    public SeekPoint(long j3, long j4) {
        this.f44090a = j3;
        this.f44091b = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekPoint.class != obj.getClass()) {
            return false;
        }
        SeekPoint seekPoint = (SeekPoint) obj;
        return this.f44090a == seekPoint.f44090a && this.f44091b == seekPoint.f44091b;
    }

    public int hashCode() {
        return (((int) this.f44090a) * 31) + ((int) this.f44091b);
    }

    public String toString() {
        return "[timeUs=" + this.f44090a + ", position=" + this.f44091b + C14170v8.i.f104248e;
    }
}
