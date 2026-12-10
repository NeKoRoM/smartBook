package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {

    /* JADX INFO: renamed from: b */
    protected final int f41406b;

    /* JADX INFO: renamed from: c */
    protected final int f41407c;

    /* JADX INFO: renamed from: d */
    protected final int f41408d;

    /* JADX INFO: renamed from: e */
    protected final int f41409e;

    /* JADX INFO: renamed from: f */
    protected final int f41410f;

    /* JADX INFO: renamed from: g */
    public final int f41411g;

    /* JADX INFO: renamed from: h */
    public final int f41412h;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f41413a = 250000;

        /* JADX INFO: renamed from: b */
        private int f41414b = 750000;

        /* JADX INFO: renamed from: c */
        private int f41415c = 4;

        /* JADX INFO: renamed from: d */
        private int f41416d = 250000;

        /* JADX INFO: renamed from: e */
        private int f41417e = 50000000;

        /* JADX INFO: renamed from: f */
        private int f41418f = 2;

        /* JADX INFO: renamed from: g */
        private int f41419g = 4;

        /* JADX INFO: renamed from: h */
        public DefaultAudioTrackBufferSizeProvider m34762h() {
            return new DefaultAudioTrackBufferSizeProvider(this);
        }
    }

    protected DefaultAudioTrackBufferSizeProvider(Builder builder) {
        this.f41406b = builder.f41413a;
        this.f41407c = builder.f41414b;
        this.f41408d = builder.f41415c;
        this.f41409e = builder.f41416d;
        this.f41410f = builder.f41417e;
        this.f41411g = builder.f41418f;
        this.f41412h = builder.f41419g;
    }

    /* JADX INFO: renamed from: b */
    protected static int m34749b(int i3, int i4, int i5) {
        return Ints.m81710d(((((long) i3) * ((long) i4)) * ((long) i5)) / 1000000);
    }

    /* JADX INFO: renamed from: d */
    protected static int m34750d(int i3) {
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

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioTrackBufferSizeProvider
    /* JADX INFO: renamed from: a */
    public int mo34720a(int i3, int i4, int i5, int i6, int i7, int i8, double d3) {
        return (((Math.max(i3, (int) (((double) m34751c(i3, i4, i5, i6, i7, i8)) * d3)) + i6) - 1) / i6) * i6;
    }

    /* JADX INFO: renamed from: c */
    protected int m34751c(int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i5 == 0) {
            return m34754g(i3, i7, i6);
        }
        if (i5 == 1) {
            return m34752e(i4);
        }
        if (i5 == 2) {
            return m34753f(i4, i8);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: e */
    protected int m34752e(int i3) {
        return Ints.m81710d((((long) this.f41410f) * ((long) m34750d(i3))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX INFO: renamed from: f */
    protected int m34753f(int i3, int i4) {
        int i5;
        int iM34750d;
        int i6 = this.f41409e;
        if (i3 != 5) {
            if (i3 == 8) {
                i5 = this.f41412h;
            }
            if (i4 != -1) {
                iM34750d = IntMath.m81577d(i4, 8, RoundingMode.CEILING);
            } else {
                iM34750d = m34750d(i3);
            }
            return Ints.m81710d((((long) i6) * ((long) iM34750d)) / 1000000);
        }
        i5 = this.f41411g;
        i6 *= i5;
        if (i4 != -1) {
            iM34750d = IntMath.m81577d(i4, 8, RoundingMode.CEILING);
        } else {
            iM34750d = m34750d(i3);
        }
        return Ints.m81710d((((long) i6) * ((long) iM34750d)) / 1000000);
    }

    /* JADX INFO: renamed from: g */
    protected int m34754g(int i3, int i4, int i5) {
        return Util.m33020p(i3 * this.f41408d, m34749b(this.f41406b, i4, i5), m34749b(this.f41407c, i4, i5));
    }
}
