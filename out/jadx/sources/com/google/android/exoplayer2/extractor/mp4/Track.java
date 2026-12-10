package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class Track {

    /* JADX INFO: renamed from: a */
    public final int f75806a;

    /* JADX INFO: renamed from: b */
    public final int f75807b;

    /* JADX INFO: renamed from: c */
    public final long f75808c;

    /* JADX INFO: renamed from: d */
    public final long f75809d;

    /* JADX INFO: renamed from: e */
    public final long f75810e;

    /* JADX INFO: renamed from: f */
    public final Format f75811f;

    /* JADX INFO: renamed from: g */
    public final int f75812g;

    /* JADX INFO: renamed from: h */
    public final long[] f75813h;

    /* JADX INFO: renamed from: i */
    public final long[] f75814i;

    /* JADX INFO: renamed from: j */
    public final int f75815j;

    /* JADX INFO: renamed from: k */
    private final TrackEncryptionBox[] f75816k;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int i3, int i4, long j3, long j4, long j5, Format format, int i5, TrackEncryptionBox[] trackEncryptionBoxArr, int i6, long[] jArr, long[] jArr2) {
        this.f75806a = i3;
        this.f75807b = i4;
        this.f75808c = j3;
        this.f75809d = j4;
        this.f75810e = j5;
        this.f75811f = format;
        this.f75812g = i5;
        this.f75816k = trackEncryptionBoxArr;
        this.f75815j = i6;
        this.f75813h = jArr;
        this.f75814i = jArr2;
    }

    /* JADX INFO: renamed from: a */
    public TrackEncryptionBox m69765a(int i3) {
        TrackEncryptionBox[] trackEncryptionBoxArr = this.f75816k;
        if (trackEncryptionBoxArr == null) {
            return null;
        }
        return trackEncryptionBoxArr[i3];
    }
}
