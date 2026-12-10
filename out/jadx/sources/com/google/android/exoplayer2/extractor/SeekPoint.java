package com.google.android.exoplayer2.extractor;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class SeekPoint {

    /* JADX INFO: renamed from: c */
    public static final SeekPoint f75320c = new SeekPoint(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f75321a;

    /* JADX INFO: renamed from: b */
    public final long f75322b;

    public SeekPoint(long j3, long j4) {
        this.f75321a = j3;
        this.f75322b = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekPoint.class != obj.getClass()) {
            return false;
        }
        SeekPoint seekPoint = (SeekPoint) obj;
        return this.f75321a == seekPoint.f75321a && this.f75322b == seekPoint.f75322b;
    }

    public int hashCode() {
        return (((int) this.f75321a) * 31) + ((int) this.f75322b);
    }

    public String toString() {
        return "[timeUs=" + this.f75321a + ", position=" + this.f75322b + C14170v8.i.f104248e;
    }
}
