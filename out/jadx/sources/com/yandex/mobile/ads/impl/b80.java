package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.flac.PictureFrame;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class b80 {

    /* JADX INFO: renamed from: a */
    public final int f150234a;

    /* JADX INFO: renamed from: b */
    public final int f150235b;

    /* JADX INFO: renamed from: c */
    public final int f150236c;

    /* JADX INFO: renamed from: d */
    public final int f150237d;

    /* JADX INFO: renamed from: e */
    public final int f150238e;

    /* JADX INFO: renamed from: f */
    public final int f150239f;

    /* JADX INFO: renamed from: g */
    public final int f150240g;

    /* JADX INFO: renamed from: h */
    public final int f150241h;

    /* JADX INFO: renamed from: i */
    public final int f150242i;

    /* JADX INFO: renamed from: j */
    public final long f150243j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final C21316a f150244k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final Metadata f150245l;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b80$a */
    public static class C21316a {

        /* JADX INFO: renamed from: a */
        public final long[] f150246a;

        /* JADX INFO: renamed from: b */
        public final long[] f150247b;

        public C21316a(long[] jArr, long[] jArr2) {
            this.f150246a = jArr;
            this.f150247b = jArr2;
        }
    }

    private b80(int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, @Nullable C21316a c21316a, @Nullable Metadata metadata) {
        this.f150234a = i3;
        this.f150235b = i4;
        this.f150236c = i5;
        this.f150237d = i6;
        this.f150238e = i7;
        this.f150239f = m134239b(i7);
        this.f150240g = i8;
        this.f150241h = i9;
        this.f150242i = m134238a(i9);
        this.f150243j = j3;
        this.f150244k = c21316a;
        this.f150245l = metadata;
    }

    public b80(int i3, byte[] bArr) {
        ba1 ba1Var = new ba1(bArr);
        ba1Var.m134272c(i3 * 8);
        this.f150234a = ba1Var.m134269b(16);
        this.f150235b = ba1Var.m134269b(16);
        this.f150236c = ba1Var.m134269b(24);
        this.f150237d = ba1Var.m134269b(24);
        int iM134269b = ba1Var.m134269b(20);
        this.f150238e = iM134269b;
        this.f150239f = m134239b(iM134269b);
        this.f150240g = ba1Var.m134269b(3) + 1;
        int iM134269b2 = ba1Var.m134269b(5) + 1;
        this.f150241h = iM134269b2;
        this.f150242i = m134238a(iM134269b2);
        this.f150243j = ba1Var.m134278g();
        this.f150244k = null;
        this.f150245l = null;
    }

    /* JADX INFO: renamed from: a */
    private static int m134238a(int i3) {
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

    /* JADX INFO: renamed from: b */
    private static int m134239b(int i3) {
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
    public final long m134240a() {
        long j3;
        long j4;
        int i3 = this.f150237d;
        if (i3 > 0) {
            j3 = (((long) i3) + ((long) this.f150236c)) / 2;
            j4 = 1;
        } else {
            int i4 = this.f150234a;
            j3 = ((((i4 != this.f150235b || i4 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i4) * ((long) this.f150240g)) * ((long) this.f150241h)) / 8;
            j4 = 64;
        }
        return j3 + j4;
    }

    /* JADX INFO: renamed from: a */
    public final long m134241a(long j3) {
        long j4 = (j3 * ((long) this.f150238e)) / 1000000;
        long j5 = this.f150243j - 1;
        int i3 = u12.f159069a;
        return Math.max(0L, Math.min(j4, j5));
    }

    /* JADX INFO: renamed from: a */
    public final b80 m134242a(@Nullable C21316a c21316a) {
        return new b80(this.f150234a, this.f150235b, this.f150236c, this.f150237d, this.f150238e, this.f150240g, this.f150241h, this.f150243j, c21316a, this.f150245l);
    }

    /* JADX INFO: renamed from: a */
    public final b80 m134243a(List<PictureFrame> list) {
        Metadata metadata = new Metadata(list);
        Metadata metadata2 = this.f150245l;
        if (metadata2 != null) {
            metadata = metadata2.m116244a(metadata);
        }
        return new b80(this.f150234a, this.f150235b, this.f150236c, this.f150237d, this.f150238e, this.f150240g, this.f150241h, this.f150243j, this.f150244k, metadata);
    }

    /* JADX INFO: renamed from: a */
    public final k80 m134244a(byte[] bArr, @Nullable Metadata metadata) {
        bArr[4] = -128;
        int i3 = this.f150237d;
        if (i3 <= 0) {
            i3 = -1;
        }
        Metadata metadata2 = this.f150245l;
        if (metadata2 != null) {
            metadata = metadata2.m116244a(metadata);
        }
        return new k80.C21912a().m138037e(MimeTypes.AUDIO_FLAC).m138040h(i3).m138032c(this.f150240g).m138044l(this.f150238e).m138024a(Collections.singletonList(bArr)).m138021a(metadata).m138026a();
    }

    /* JADX INFO: renamed from: b */
    public final long m134245b() {
        long j3 = this.f150243j;
        return j3 == 0 ? C16907C.TIME_UNSET : (j3 * 1000000) / ((long) this.f150238e);
    }

    /* JADX INFO: renamed from: b */
    public final b80 m134246b(List<String> list) {
        Metadata metadataM135749a = eb2.m135749a(list);
        Metadata metadata = this.f150245l;
        if (metadata != null) {
            metadataM135749a = metadata.m116244a(metadataM135749a);
        }
        return new b80(this.f150234a, this.f150235b, this.f150236c, this.f150237d, this.f150238e, this.f150240g, this.f150241h, this.f150243j, this.f150244k, metadataM135749a);
    }
}
