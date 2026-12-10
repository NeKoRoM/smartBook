package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public class SsManifest implements FilterableManifest<SsManifest> {

    /* JADX INFO: renamed from: a */
    public final int f78678a;

    /* JADX INFO: renamed from: b */
    public final int f78679b;

    /* JADX INFO: renamed from: c */
    public final int f78680c;

    /* JADX INFO: renamed from: d */
    public final boolean f78681d;

    /* JADX INFO: renamed from: e */
    public final ProtectionElement f78682e;

    /* JADX INFO: renamed from: f */
    public final StreamElement[] f78683f;

    /* JADX INFO: renamed from: g */
    public final long f78684g;

    /* JADX INFO: renamed from: h */
    public final long f78685h;

    /* JADX INFO: loaded from: classes7.dex */
    public static class ProtectionElement {

        /* JADX INFO: renamed from: a */
        public final UUID f78686a;

        /* JADX INFO: renamed from: b */
        public final byte[] f78687b;

        /* JADX INFO: renamed from: c */
        public final TrackEncryptionBox[] f78688c;

        public ProtectionElement(UUID uuid, byte[] bArr, TrackEncryptionBox[] trackEncryptionBoxArr) {
            this.f78686a = uuid;
            this.f78687b = bArr;
            this.f78688c = trackEncryptionBoxArr;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class StreamElement {

        /* JADX INFO: renamed from: a */
        public final int f78689a;

        /* JADX INFO: renamed from: b */
        public final String f78690b;

        /* JADX INFO: renamed from: c */
        public final long f78691c;

        /* JADX INFO: renamed from: d */
        public final String f78692d;

        /* JADX INFO: renamed from: e */
        public final int f78693e;

        /* JADX INFO: renamed from: f */
        public final int f78694f;

        /* JADX INFO: renamed from: g */
        public final int f78695g;

        /* JADX INFO: renamed from: h */
        public final int f78696h;

        /* JADX INFO: renamed from: i */
        public final String f78697i;

        /* JADX INFO: renamed from: j */
        public final Format[] f78698j;

        /* JADX INFO: renamed from: k */
        public final int f78699k;

        /* JADX INFO: renamed from: l */
        private final String f78700l;

        /* JADX INFO: renamed from: m */
        private final String f78701m;

        /* JADX INFO: renamed from: n */
        private final List f78702n;

        /* JADX INFO: renamed from: o */
        private final long[] f78703o;

        /* JADX INFO: renamed from: p */
        private final long f78704p;

        public StreamElement(String str, String str2, int i3, String str3, long j3, String str4, int i4, int i5, int i6, int i7, String str5, Format[] formatArr, List list, long j4) {
            this(str, str2, i3, str3, j3, str4, i4, i5, i6, i7, str5, formatArr, list, Util.m73988P0(list, 1000000L, j3), Util.m73986O0(j4, 1000000L, j3));
        }

        private StreamElement(String str, String str2, int i3, String str3, long j3, String str4, int i4, int i5, int i6, int i7, String str5, Format[] formatArr, List list, long[] jArr, long j4) {
            this.f78700l = str;
            this.f78701m = str2;
            this.f78689a = i3;
            this.f78690b = str3;
            this.f78691c = j3;
            this.f78692d = str4;
            this.f78693e = i4;
            this.f78694f = i5;
            this.f78695g = i6;
            this.f78696h = i7;
            this.f78697i = str5;
            this.f78698j = formatArr;
            this.f78702n = list;
            this.f78703o = jArr;
            this.f78704p = j4;
            this.f78699k = list.size();
        }

        /* JADX INFO: renamed from: a */
        public Uri m72174a(int i3, int i4) {
            Assertions.m73588g(this.f78698j != null);
            Assertions.m73588g(this.f78702n != null);
            Assertions.m73588g(i4 < this.f78702n.size());
            String string = Integer.toString(this.f78698j[i3].f73593j);
            String string2 = ((Long) this.f78702n.get(i4)).toString();
            return UriUtil.m73956e(this.f78700l, this.f78701m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        /* JADX INFO: renamed from: b */
        public StreamElement m72175b(Format[] formatArr) {
            return new StreamElement(this.f78700l, this.f78701m, this.f78689a, this.f78690b, this.f78691c, this.f78692d, this.f78693e, this.f78694f, this.f78695g, this.f78696h, this.f78697i, formatArr, this.f78702n, this.f78703o, this.f78704p);
        }

        /* JADX INFO: renamed from: c */
        public long m72176c(int i3) {
            if (i3 == this.f78699k - 1) {
                return this.f78704p;
            }
            long[] jArr = this.f78703o;
            return jArr[i3 + 1] - jArr[i3];
        }

        /* JADX INFO: renamed from: d */
        public int m72177d(long j3) {
            return Util.m74033i(this.f78703o, j3, true, true);
        }

        /* JADX INFO: renamed from: e */
        public long m72178e(int i3) {
            return this.f78703o[i3];
        }
    }

    private SsManifest(int i3, int i4, long j3, long j4, int i5, boolean z2, ProtectionElement protectionElement, StreamElement[] streamElementArr) {
        this.f78678a = i3;
        this.f78679b = i4;
        this.f78684g = j3;
        this.f78685h = j4;
        this.f78680c = i5;
        this.f78681d = z2;
        this.f78682e = protectionElement;
        this.f78683f = streamElementArr;
    }

    public SsManifest(int i3, int i4, long j3, long j4, long j5, int i5, boolean z2, ProtectionElement protectionElement, StreamElement[] streamElementArr) {
        this(i3, i4, j4 == 0 ? -9223372036854775807L : Util.m73986O0(j4, 1000000L, j3), j5 != 0 ? Util.m73986O0(j5, 1000000L, j3) : C16907C.TIME_UNSET, i5, z2, protectionElement, streamElementArr);
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SsManifest copy(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StreamElement streamElement = null;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i3);
            StreamElement streamElement2 = this.f78683f[streamKey.f76844c];
            if (streamElement2 != streamElement && streamElement != null) {
                arrayList2.add(streamElement.m72175b((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(streamElement2.f78698j[streamKey.f76845d]);
            i3++;
            streamElement = streamElement2;
        }
        if (streamElement != null) {
            arrayList2.add(streamElement.m72175b((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new SsManifest(this.f78678a, this.f78679b, this.f78684g, this.f78685h, this.f78680c, this.f78681d, this.f78682e, (StreamElement[]) arrayList2.toArray(new StreamElement[0]));
    }
}
