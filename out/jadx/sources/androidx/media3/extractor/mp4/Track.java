package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class Track {

    /* JADX INFO: renamed from: a */
    public final int f44714a;

    /* JADX INFO: renamed from: b */
    public final int f44715b;

    /* JADX INFO: renamed from: c */
    public final long f44716c;

    /* JADX INFO: renamed from: d */
    public final long f44717d;

    /* JADX INFO: renamed from: e */
    public final long f44718e;

    /* JADX INFO: renamed from: f */
    public final Format f44719f;

    /* JADX INFO: renamed from: g */
    public final int f44720g;

    /* JADX INFO: renamed from: h */
    public final long[] f44721h;

    /* JADX INFO: renamed from: i */
    public final long[] f44722i;

    /* JADX INFO: renamed from: j */
    public final int f44723j;

    /* JADX INFO: renamed from: k */
    private final TrackEncryptionBox[] f44724k;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int i3, int i4, long j3, long j4, long j5, Format format, int i5, TrackEncryptionBox[] trackEncryptionBoxArr, int i6, long[] jArr, long[] jArr2) {
        this.f44714a = i3;
        this.f44715b = i4;
        this.f44716c = j3;
        this.f44717d = j4;
        this.f44718e = j5;
        this.f44719f = format;
        this.f44720g = i5;
        this.f44724k = trackEncryptionBoxArr;
        this.f44723j = i6;
        this.f44721h = jArr;
        this.f44722i = jArr2;
    }

    /* JADX INFO: renamed from: a */
    public TrackEncryptionBox m37830a(int i3) {
        TrackEncryptionBox[] trackEncryptionBoxArr = this.f44724k;
        if (trackEncryptionBoxArr == null) {
            return null;
        }
        return trackEncryptionBoxArr[i3];
    }
}
