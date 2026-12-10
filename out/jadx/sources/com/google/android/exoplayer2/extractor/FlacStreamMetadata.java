package com.google.android.exoplayer2.extractor;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class FlacStreamMetadata {

    /* JADX INFO: renamed from: a */
    public final int f75292a;

    /* JADX INFO: renamed from: b */
    public final int f75293b;

    /* JADX INFO: renamed from: c */
    public final int f75294c;

    /* JADX INFO: renamed from: d */
    public final int f75295d;

    /* JADX INFO: renamed from: e */
    public final int f75296e;

    /* JADX INFO: renamed from: f */
    public final int f75297f;

    /* JADX INFO: renamed from: g */
    public final int f75298g;

    /* JADX INFO: renamed from: h */
    public final int f75299h;

    /* JADX INFO: renamed from: i */
    public final int f75300i;

    /* JADX INFO: renamed from: j */
    public final long f75301j;

    /* JADX INFO: renamed from: k */
    public final SeekTable f75302k;

    /* JADX INFO: renamed from: l */
    private final Metadata f75303l;

    /* JADX INFO: loaded from: classes14.dex */
    public static class SeekTable {

        /* JADX INFO: renamed from: a */
        public final long[] f75304a;

        /* JADX INFO: renamed from: b */
        public final long[] f75305b;

        public SeekTable(long[] jArr, long[] jArr2) {
            this.f75304a = jArr;
            this.f75305b = jArr2;
        }
    }

    private FlacStreamMetadata(int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, SeekTable seekTable, Metadata metadata) {
        this.f75292a = i3;
        this.f75293b = i4;
        this.f75294c = i5;
        this.f75295d = i6;
        this.f75296e = i7;
        this.f75297f = m69365j(i7);
        this.f75298g = i8;
        this.f75299h = i9;
        this.f75300i = m69364e(i9);
        this.f75301j = j3;
        this.f75302k = seekTable;
        this.f75303l = metadata;
    }

    public FlacStreamMetadata(byte[] bArr, int i3) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.m73825p(i3 * 8);
        this.f75292a = parsableBitArray.m73817h(16);
        this.f75293b = parsableBitArray.m73817h(16);
        this.f75294c = parsableBitArray.m73817h(24);
        this.f75295d = parsableBitArray.m73817h(24);
        int iM73817h = parsableBitArray.m73817h(20);
        this.f75296e = iM73817h;
        this.f75297f = m69365j(iM73817h);
        this.f75298g = parsableBitArray.m73817h(3) + 1;
        int iM73817h2 = parsableBitArray.m73817h(5) + 1;
        this.f75299h = iM73817h2;
        this.f75300i = m69364e(iM73817h2);
        this.f75301j = parsableBitArray.m73819j(36);
        this.f75302k = null;
        this.f75303l = null;
    }

    /* JADX INFO: renamed from: e */
    private static int m69364e(int i3) {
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
    private static int m69365j(int i3) {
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
    public FlacStreamMetadata m69366a(List list) {
        return new FlacStreamMetadata(this.f75292a, this.f75293b, this.f75294c, this.f75295d, this.f75296e, this.f75298g, this.f75299h, this.f75301j, this.f75302k, m69372h(new Metadata(list)));
    }

    /* JADX INFO: renamed from: b */
    public FlacStreamMetadata m69367b(SeekTable seekTable) {
        return new FlacStreamMetadata(this.f75292a, this.f75293b, this.f75294c, this.f75295d, this.f75296e, this.f75298g, this.f75299h, this.f75301j, seekTable, this.f75303l);
    }

    /* JADX INFO: renamed from: c */
    public FlacStreamMetadata m69368c(List list) {
        return new FlacStreamMetadata(this.f75292a, this.f75293b, this.f75294c, this.f75295d, this.f75296e, this.f75298g, this.f75299h, this.f75301j, this.f75302k, m69372h(VorbisUtil.m69390c(list)));
    }

    /* JADX INFO: renamed from: d */
    public long m69369d() {
        long j3;
        long j4;
        int i3 = this.f75295d;
        if (i3 > 0) {
            j3 = (((long) i3) + ((long) this.f75294c)) / 2;
            j4 = 1;
        } else {
            int i4 = this.f75292a;
            j3 = ((((i4 != this.f75293b || i4 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i4) * ((long) this.f75298g)) * ((long) this.f75299h)) / 8;
            j4 = 64;
        }
        return j3 + j4;
    }

    /* JADX INFO: renamed from: f */
    public long m69370f() {
        long j3 = this.f75301j;
        return j3 == 0 ? C16907C.TIME_UNSET : (j3 * 1000000) / ((long) this.f75296e);
    }

    /* JADX INFO: renamed from: g */
    public Format m69371g(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i3 = this.f75295d;
        if (i3 <= 0) {
            i3 = -1;
        }
        return new Format.Builder().m67634g0(MimeTypes.AUDIO_FLAC).m67626Y(i3).m67611J(this.f75298g).m67635h0(this.f75296e).m67623V(Collections.singletonList(bArr)).m67627Z(m69372h(metadata)).m67608G();
    }

    /* JADX INFO: renamed from: h */
    public Metadata m69372h(Metadata metadata) {
        Metadata metadata2 = this.f75303l;
        return metadata2 == null ? metadata : metadata2.m70269b(metadata);
    }

    /* JADX INFO: renamed from: i */
    public long m69373i(long j3) {
        return Util.m74052r((j3 * ((long) this.f75296e)) / 1000000, 0L, this.f75301j - 1);
    }
}
