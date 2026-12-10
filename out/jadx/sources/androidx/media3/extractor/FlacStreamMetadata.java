package androidx.media3.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class FlacStreamMetadata {

    /* JADX INFO: renamed from: a */
    public final int f44035a;

    /* JADX INFO: renamed from: b */
    public final int f44036b;

    /* JADX INFO: renamed from: c */
    public final int f44037c;

    /* JADX INFO: renamed from: d */
    public final int f44038d;

    /* JADX INFO: renamed from: e */
    public final int f44039e;

    /* JADX INFO: renamed from: f */
    public final int f44040f;

    /* JADX INFO: renamed from: g */
    public final int f44041g;

    /* JADX INFO: renamed from: h */
    public final int f44042h;

    /* JADX INFO: renamed from: i */
    public final int f44043i;

    /* JADX INFO: renamed from: j */
    public final long f44044j;

    /* JADX INFO: renamed from: k */
    public final SeekTable f44045k;

    /* JADX INFO: renamed from: l */
    private final Metadata f44046l;

    /* JADX INFO: loaded from: classes14.dex */
    public static class SeekTable {

        /* JADX INFO: renamed from: a */
        public final long[] f44047a;

        /* JADX INFO: renamed from: b */
        public final long[] f44048b;

        public SeekTable(long[] jArr, long[] jArr2) {
            this.f44047a = jArr;
            this.f44048b = jArr2;
        }
    }

    private FlacStreamMetadata(int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, SeekTable seekTable, Metadata metadata) {
        this.f44035a = i3;
        this.f44036b = i4;
        this.f44037c = i5;
        this.f44038d = i6;
        this.f44039e = i7;
        this.f44040f = m37282j(i7);
        this.f44041g = i8;
        this.f44042h = i9;
        this.f44043i = m37281e(i9);
        this.f44044j = j3;
        this.f44045k = seekTable;
        this.f44046l = metadata;
    }

    public FlacStreamMetadata(byte[] bArr, int i3) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.m32824p(i3 * 8);
        this.f44035a = parsableBitArray.m32816h(16);
        this.f44036b = parsableBitArray.m32816h(16);
        this.f44037c = parsableBitArray.m32816h(24);
        this.f44038d = parsableBitArray.m32816h(24);
        int iM32816h = parsableBitArray.m32816h(20);
        this.f44039e = iM32816h;
        this.f44040f = m37282j(iM32816h);
        this.f44041g = parsableBitArray.m32816h(3) + 1;
        int iM32816h2 = parsableBitArray.m32816h(5) + 1;
        this.f44042h = iM32816h2;
        this.f44043i = m37281e(iM32816h2);
        this.f44044j = parsableBitArray.m32818j(36);
        this.f44045k = null;
        this.f44046l = null;
    }

    /* JADX INFO: renamed from: e */
    private static int m37281e(int i3) {
        if (i3 == 8) {
            return 1;
        }
        if (i3 == 12) {
            return 2;
        }
        if (i3 == 16) {
            return 4;
        }
        if (i3 != 20) {
            return i3 != 24 ? -1 : 6;
        }
        return 5;
    }

    /* JADX INFO: renamed from: j */
    private static int m37282j(int i3) {
        switch (i3) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public FlacStreamMetadata m37283a(List list) {
        return new FlacStreamMetadata(this.f44035a, this.f44036b, this.f44037c, this.f44038d, this.f44039e, this.f44041g, this.f44042h, this.f44044j, this.f44045k, m37289h(new Metadata(list)));
    }

    /* JADX INFO: renamed from: b */
    public FlacStreamMetadata m37284b(SeekTable seekTable) {
        return new FlacStreamMetadata(this.f44035a, this.f44036b, this.f44037c, this.f44038d, this.f44039e, this.f44041g, this.f44042h, this.f44044j, seekTable, this.f44046l);
    }

    /* JADX INFO: renamed from: c */
    public FlacStreamMetadata m37285c(List list) {
        return new FlacStreamMetadata(this.f44035a, this.f44036b, this.f44037c, this.f44038d, this.f44039e, this.f44041g, this.f44042h, this.f44044j, this.f44045k, m37289h(VorbisUtil.m37336d(list)));
    }

    /* JADX INFO: renamed from: d */
    public long m37286d() {
        long j3;
        long j4;
        int i3 = this.f44038d;
        if (i3 > 0) {
            j3 = (((long) i3) + ((long) this.f44037c)) / 2;
            j4 = 1;
        } else {
            int i4 = this.f44035a;
            j3 = ((((i4 != this.f44036b || i4 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i4) * ((long) this.f44041g)) * ((long) this.f44042h)) / 8;
            j4 = 64;
        }
        return j3 + j4;
    }

    /* JADX INFO: renamed from: f */
    public long m37287f() {
        long j3 = this.f44044j;
        return j3 == 0 ? C16907C.TIME_UNSET : (j3 * 1000000) / ((long) this.f44039e);
    }

    /* JADX INFO: renamed from: g */
    public Format m37288g(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i3 = this.f44038d;
        if (i3 <= 0) {
            i3 = -1;
        }
        return new Format.Builder().m31909i0(MimeTypes.AUDIO_FLAC).m31901a0(i3).m31885K(this.f44041g).m31910j0(this.f44039e).m31898X(Collections.singletonList(bArr)).m31902b0(m37289h(metadata)).m31882H();
    }

    /* JADX INFO: renamed from: h */
    public Metadata m37289h(Metadata metadata) {
        Metadata metadata2 = this.f44046l;
        return metadata2 == null ? metadata : metadata2.m32104b(metadata);
    }

    /* JADX INFO: renamed from: i */
    public long m37290i(long j3) {
        return Util.m33022q((j3 * ((long) this.f44039e)) / 1000000, 0L, this.f44044j - 1);
    }
}
