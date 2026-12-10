package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.UriUtil;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class RangedUri {

    /* JADX INFO: renamed from: a */
    public final long f77722a;

    /* JADX INFO: renamed from: b */
    public final long f77723b;

    /* JADX INFO: renamed from: c */
    private final String f77724c;

    /* JADX INFO: renamed from: d */
    private int f77725d;

    public RangedUri(String str, long j3, long j4) {
        this.f77724c = str == null ? "" : str;
        this.f77722a = j3;
        this.f77723b = j4;
    }

    /* JADX INFO: renamed from: a */
    public RangedUri m71470a(RangedUri rangedUri, String str) {
        String strM71472c = m71472c(str);
        if (rangedUri != null && strM71472c.equals(rangedUri.m71472c(str))) {
            long j3 = this.f77723b;
            if (j3 != -1) {
                long j4 = this.f77722a;
                if (j4 + j3 == rangedUri.f77722a) {
                    long j5 = rangedUri.f77723b;
                    return new RangedUri(strM71472c, j4, j5 != -1 ? j3 + j5 : -1L);
                }
            }
            long j6 = rangedUri.f77723b;
            if (j6 != -1) {
                long j7 = rangedUri.f77722a;
                if (j7 + j6 == this.f77722a) {
                    return new RangedUri(strM71472c, j7, j3 != -1 ? j6 + j3 : -1L);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Uri m71471b(String str) {
        return UriUtil.m73956e(str, this.f77724c);
    }

    /* JADX INFO: renamed from: c */
    public String m71472c(String str) {
        return UriUtil.m73955d(str, this.f77724c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RangedUri.class != obj.getClass()) {
            return false;
        }
        RangedUri rangedUri = (RangedUri) obj;
        return this.f77722a == rangedUri.f77722a && this.f77723b == rangedUri.f77723b && this.f77724c.equals(rangedUri.f77724c);
    }

    public int hashCode() {
        if (this.f77725d == 0) {
            this.f77725d = ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + ((int) this.f77722a)) * 31) + ((int) this.f77723b)) * 31) + this.f77724c.hashCode();
        }
        return this.f77725d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f77724c + ", start=" + this.f77722a + ", length=" + this.f77723b + ")";
    }
}
