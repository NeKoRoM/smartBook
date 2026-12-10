package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {

    /* JADX INFO: renamed from: a */
    protected final int f74837a;

    /* JADX INFO: renamed from: b */
    protected final int f74838b;

    /* JADX INFO: renamed from: c */
    protected final int f74839c;

    /* JADX INFO: renamed from: d */
    protected final int f74840d;

    /* JADX INFO: renamed from: e */
    protected final int f74841e;

    /* JADX INFO: renamed from: f */
    public final int f74842f;

    public static class Builder {
    }

    /* JADX INFO: renamed from: b */
    protected static int m68890b(int i3, int i4, int i5) {
        return Ints.m81710d(((((long) i3) * ((long) i4)) * ((long) i5)) / 1000000);
    }

    /* JADX INFO: renamed from: d */
    protected static int m68891d(int i3) {
        switch (i3) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioTrackBufferSizeProvider
    /* JADX INFO: renamed from: a */
    public int mo68873a(int i3, int i4, int i5, int i6, int i7, int i8, double d3) {
        return (((Math.max(i3, (int) (((double) m68892c(i3, i4, i5, i6, i7, i8)) * d3)) + i6) - 1) / i6) * i6;
    }

    /* JADX INFO: renamed from: c */
    protected int m68892c(int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i5 == 0) {
            return m68895g(i3, i7, i6);
        }
        if (i5 == 1) {
            return m68893e(i4);
        }
        if (i5 == 2) {
            return m68894f(i4, i8);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: e */
    protected int m68893e(int i3) {
        return Ints.m81710d((((long) this.f74841e) * ((long) m68891d(i3))) / 1000000);
    }

    /* JADX INFO: renamed from: f */
    protected int m68894f(int i3, int i4) {
        int i5 = this.f74840d;
        if (i3 == 5) {
            i5 *= this.f74842f;
        }
        return Ints.m81710d((((long) i5) * ((long) (i4 != -1 ? IntMath.m81577d(i4, 8, RoundingMode.CEILING) : m68891d(i3)))) / 1000000);
    }

    /* JADX INFO: renamed from: g */
    protected int m68895g(int i3, int i4, int i5) {
        return Util.m74050q(i3 * this.f74839c, m68890b(this.f74837a, i4, i5), m68890b(this.f74838b, i4, i5));
    }
}
