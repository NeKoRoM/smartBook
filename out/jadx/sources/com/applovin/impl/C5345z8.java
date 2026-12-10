package com.applovin.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.z8 */
/* JADX INFO: loaded from: classes11.dex */
public final class C5345z8 {

    /* JADX INFO: renamed from: a */
    public final int f60856a;

    /* JADX INFO: renamed from: b */
    public final int f60857b;

    /* JADX INFO: renamed from: c */
    public final int f60858c;

    /* JADX INFO: renamed from: d */
    public final int f60859d;

    /* JADX INFO: renamed from: e */
    public final int f60860e;

    /* JADX INFO: renamed from: f */
    public final int f60861f;

    /* JADX INFO: renamed from: g */
    public final int f60862g;

    /* JADX INFO: renamed from: h */
    public final int f60863h;

    /* JADX INFO: renamed from: i */
    public final int f60864i;

    /* JADX INFO: renamed from: j */
    public final long f60865j;

    /* JADX INFO: renamed from: k */
    public final a f60866k;

    /* JADX INFO: renamed from: l */
    private final C4175af f60867l;

    /* JADX INFO: renamed from: com.applovin.impl.z8$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long[] f60868a;

        /* JADX INFO: renamed from: b */
        public final long[] f60869b;

        public a(long[] jArr, long[] jArr2) {
            this.f60868a = jArr;
            this.f60869b = jArr2;
        }
    }

    private C5345z8(int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, a aVar, C4175af c4175af) {
        this.f60856a = i3;
        this.f60857b = i4;
        this.f60858c = i5;
        this.f60859d = i6;
        this.f60860e = i7;
        this.f60861f = m54411b(i7);
        this.f60862g = i8;
        this.f60863h = i9;
        this.f60864i = m54409a(i9);
        this.f60865j = j3;
        this.f60866k = aVar;
        this.f60867l = c4175af;
    }

    public C5345z8(byte[] bArr, int i3) {
        C5353zg c5353zg = new C5353zg(bArr);
        c5353zg.m54480c(i3 * 8);
        this.f60856a = c5353zg.m54469a(16);
        this.f60857b = c5353zg.m54469a(16);
        this.f60858c = c5353zg.m54469a(24);
        this.f60859d = c5353zg.m54469a(24);
        int iM54469a = c5353zg.m54469a(20);
        this.f60860e = iM54469a;
        this.f60861f = m54411b(iM54469a);
        this.f60862g = c5353zg.m54469a(3) + 1;
        int iM54469a2 = c5353zg.m54469a(5) + 1;
        this.f60863h = iM54469a2;
        this.f60864i = m54409a(iM54469a2);
        this.f60865j = c5353zg.m54477b(36);
        this.f60866k = null;
        this.f60867l = null;
    }

    /* JADX INFO: renamed from: a */
    private static int m54409a(int i3) {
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

    /* JADX INFO: renamed from: a */
    private static C4175af m54410a(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = (String) list.get(i3);
            String[] strArrM53974b = AbstractC5288xp.m53974b(str, C14170v8.i.f104242b);
            if (strArrM53974b.length != 2) {
                AbstractC4791oc.m50452d("FlacStreamMetadata", "Failed to parse Vorbis comment: " + str);
            } else {
                arrayList.add(new C4299dr(strArrM53974b[0], strArrM53974b[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C4175af(arrayList);
    }

    /* JADX INFO: renamed from: b */
    private static int m54411b(int i3) {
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
    public long m54412a() {
        long j3;
        long j4;
        int i3 = this.f60859d;
        if (i3 > 0) {
            j3 = (((long) i3) + ((long) this.f60858c)) / 2;
            j4 = 1;
        } else {
            int i4 = this.f60856a;
            j3 = ((((i4 != this.f60857b || i4 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i4) * ((long) this.f60862g)) * ((long) this.f60863h)) / 8;
            j4 = 64;
        }
        return j3 + j4;
    }

    /* JADX INFO: renamed from: a */
    public long m54413a(long j3) {
        return AbstractC5288xp.m53964b((j3 * ((long) this.f60860e)) / 1000000, 0L, this.f60865j - 1);
    }

    /* JADX INFO: renamed from: a */
    public C4175af m54414a(C4175af c4175af) {
        C4175af c4175af2 = this.f60867l;
        return c4175af2 == null ? c4175af : c4175af2.m46059a(c4175af);
    }

    /* JADX INFO: renamed from: a */
    public C4318e9 m54415a(byte[] bArr, C4175af c4175af) {
        bArr[4] = -128;
        int i3 = this.f60859d;
        if (i3 <= 0) {
            i3 = -1;
        }
        return new C4318e9.b().m47560f(MimeTypes.AUDIO_FLAC).m47563i(i3).m47553c(this.f60862g).m47568n(this.f60860e).m47547a(Collections.singletonList(bArr)).m47543a(m54414a(c4175af)).m47549a();
    }

    /* JADX INFO: renamed from: a */
    public C5345z8 m54416a(a aVar) {
        return new C5345z8(this.f60856a, this.f60857b, this.f60858c, this.f60859d, this.f60860e, this.f60862g, this.f60863h, this.f60865j, aVar, this.f60867l);
    }

    /* JADX INFO: renamed from: a */
    public C5345z8 m54417a(List list) {
        return new C5345z8(this.f60856a, this.f60857b, this.f60858c, this.f60859d, this.f60860e, this.f60862g, this.f60863h, this.f60865j, this.f60866k, m54414a(m54410a(Collections.emptyList(), list)));
    }

    /* JADX INFO: renamed from: b */
    public long m54418b() {
        long j3 = this.f60865j;
        return j3 == 0 ? C16907C.TIME_UNSET : (j3 * 1000000) / ((long) this.f60860e);
    }

    /* JADX INFO: renamed from: b */
    public C5345z8 m54419b(List list) {
        return new C5345z8(this.f60856a, this.f60857b, this.f60858c, this.f60859d, this.f60860e, this.f60862g, this.f60863h, this.f60865j, this.f60866k, m54414a(m54410a(list, Collections.emptyList())));
    }
}
