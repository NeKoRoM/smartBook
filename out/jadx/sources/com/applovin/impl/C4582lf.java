package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.lf */
/* JADX INFO: loaded from: classes8.dex */
final class C4582lf {

    /* JADX INFO: renamed from: a */
    public final long f56085a;

    /* JADX INFO: renamed from: b */
    public final List f56086b;

    /* JADX INFO: renamed from: com.applovin.impl.lf$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f56087a;

        /* JADX INFO: renamed from: b */
        public final String f56088b;

        /* JADX INFO: renamed from: c */
        public final long f56089c;

        /* JADX INFO: renamed from: d */
        public final long f56090d;

        public a(String str, String str2, long j3, long j4) {
            this.f56087a = str;
            this.f56088b = str2;
            this.f56089c = j3;
            this.f56090d = j4;
        }
    }

    public C4582lf(long j3, List list) {
        this.f56085a = j3;
        this.f56086b = list;
    }

    /* JADX INFO: renamed from: a */
    public C4720mf m49542a(long j3) {
        long j4;
        if (this.f56086b.size() < 2) {
            return null;
        }
        long j5 = j3;
        long j6 = -1;
        long j7 = -1;
        long j8 = -1;
        long j9 = -1;
        boolean z2 = false;
        for (int size = this.f56086b.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f56086b.get(size);
            boolean zEquals = MimeTypes.VIDEO_MP4.equals(aVar.f56087a) | z2;
            if (size == 0) {
                j5 -= aVar.f56090d;
                j4 = 0;
            } else {
                j4 = j5 - aVar.f56089c;
            }
            long j10 = j5;
            j5 = j4;
            if (!zEquals || j5 == j10) {
                z2 = zEquals;
            } else {
                j9 = j10 - j5;
                j8 = j5;
                z2 = false;
            }
            if (size == 0) {
                j6 = j5;
                j7 = j10;
            }
        }
        if (j8 == -1 || j9 == -1 || j6 == -1 || j7 == -1) {
            return null;
        }
        return new C4720mf(j6, j7, this.f56085a, j8, j9);
    }
}
