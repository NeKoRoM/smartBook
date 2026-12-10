package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.AbstractC9871f;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class SampleQueue implements TrackOutput {

    /* JADX INFO: renamed from: A */
    private Format f77187A;

    /* JADX INFO: renamed from: B */
    private Format f77188B;

    /* JADX INFO: renamed from: C */
    private long f77189C;

    /* JADX INFO: renamed from: D */
    private boolean f77190D;

    /* JADX INFO: renamed from: E */
    private boolean f77191E;

    /* JADX INFO: renamed from: F */
    private long f77192F;

    /* JADX INFO: renamed from: G */
    private boolean f77193G;

    /* JADX INFO: renamed from: a */
    private final SampleDataQueue f77194a;

    /* JADX INFO: renamed from: d */
    private final DrmSessionManager f77197d;

    /* JADX INFO: renamed from: e */
    private final DrmSessionEventListener.EventDispatcher f77198e;

    /* JADX INFO: renamed from: f */
    private UpstreamFormatChangedListener f77199f;

    /* JADX INFO: renamed from: g */
    private Format f77200g;

    /* JADX INFO: renamed from: h */
    private DrmSession f77201h;

    /* JADX INFO: renamed from: p */
    private int f77209p;

    /* JADX INFO: renamed from: q */
    private int f77210q;

    /* JADX INFO: renamed from: r */
    private int f77211r;

    /* JADX INFO: renamed from: s */
    private int f77212s;

    /* JADX INFO: renamed from: w */
    private boolean f77216w;

    /* JADX INFO: renamed from: z */
    private boolean f77219z;

    /* JADX INFO: renamed from: b */
    private final SampleExtrasHolder f77195b = new SampleExtrasHolder();

    /* JADX INFO: renamed from: i */
    private int f77202i = 1000;

    /* JADX INFO: renamed from: j */
    private long[] f77203j = new long[1000];

    /* JADX INFO: renamed from: k */
    private long[] f77204k = new long[1000];

    /* JADX INFO: renamed from: n */
    private long[] f77207n = new long[1000];

    /* JADX INFO: renamed from: m */
    private int[] f77206m = new int[1000];

    /* JADX INFO: renamed from: l */
    private int[] f77205l = new int[1000];

    /* JADX INFO: renamed from: o */
    private TrackOutput.CryptoData[] f77208o = new TrackOutput.CryptoData[1000];

    /* JADX INFO: renamed from: c */
    private final SpannedData f77196c = new SpannedData(new Consumer() { // from class: com.google.android.exoplayer2.source.x
        @Override // com.google.android.exoplayer2.util.Consumer
        public final void accept(Object obj) {
            SampleQueue.m70947L((SampleQueue.SharedSampleMetadata) obj);
        }
    });

    /* JADX INFO: renamed from: t */
    private long f77213t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u */
    private long f77214u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    private long f77215v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    private boolean f77218y = true;

    /* JADX INFO: renamed from: x */
    private boolean f77217x = true;

    static final class SampleExtrasHolder {

        /* JADX INFO: renamed from: a */
        public int f77220a;

        /* JADX INFO: renamed from: b */
        public long f77221b;

        /* JADX INFO: renamed from: c */
        public TrackOutput.CryptoData f77222c;

        SampleExtrasHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class SharedSampleMetadata {

        /* JADX INFO: renamed from: a */
        public final Format f77223a;

        /* JADX INFO: renamed from: b */
        public final DrmSessionManager.DrmSessionReference f77224b;

        private SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.f77223a = format;
            this.f77224b = drmSessionReference;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface UpstreamFormatChangedListener {
        /* JADX INFO: renamed from: a */
        void mo70905a(Format format);
    }

    protected SampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.f77197d = drmSessionManager;
        this.f77198e = eventDispatcher;
        this.f77194a = new SampleDataQueue(allocator);
    }

    /* JADX INFO: renamed from: B */
    private long m70944B(int i3) {
        long jMax = Long.MIN_VALUE;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int iM70945D = m70945D(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            jMax = Math.max(jMax, this.f77207n[iM70945D]);
            if ((this.f77206m[iM70945D] & 1) != 0) {
                break;
            }
            iM70945D--;
            if (iM70945D == -1) {
                iM70945D = this.f77202i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: D */
    private int m70945D(int i3) {
        int i4 = this.f77211r + i3;
        int i5 = this.f77202i;
        return i4 < i5 ? i4 : i4 - i5;
    }

    /* JADX INFO: renamed from: H */
    private boolean m70946H() {
        return this.f77212s != this.f77209p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m70947L(SharedSampleMetadata sharedSampleMetadata) {
        sharedSampleMetadata.f77224b.release();
    }

    /* JADX INFO: renamed from: M */
    private boolean m70948M(int i3) {
        DrmSession drmSession = this.f77201h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f77206m[i3] & 1073741824) == 0 && this.f77201h.playClearSamplesWithoutKeys());
    }

    /* JADX INFO: renamed from: O */
    private void m70949O(Format format, FormatHolder formatHolder) {
        Format format2 = this.f77200g;
        boolean z2 = format2 == null;
        DrmInitData drmInitData = z2 ? null : format2.f73600q;
        this.f77200g = format;
        DrmInitData drmInitData2 = format.f73600q;
        DrmSessionManager drmSessionManager = this.f77197d;
        formatHolder.f73643b = drmSessionManager != null ? format.m67571c(drmSessionManager.mo69157c(format)) : format;
        formatHolder.f73642a = this.f77201h;
        if (this.f77197d == null) {
            return;
        }
        if (z2 || !Util.m74015c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f77201h;
            DrmSession drmSessionMo69155a = this.f77197d.mo69155a(this.f77198e, format);
            this.f77201h = drmSessionMo69155a;
            formatHolder.f73642a = drmSessionMo69155a;
            if (drmSession != null) {
                drmSession.mo69113a(this.f77198e);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private synchronized int m70950P(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z2, boolean z3, SampleExtrasHolder sampleExtrasHolder) {
        try {
            decoderInputBuffer.f75033g = false;
            if (!m70946H()) {
                if (!z3 && !this.f77216w) {
                    Format format = this.f77188B;
                    if (format == null || (!z2 && format == this.f77200g)) {
                        return -3;
                    }
                    m70949O((Format) Assertions.m73586e(format), formatHolder);
                    return -5;
                }
                decoderInputBuffer.m69052l(4);
                return -4;
            }
            Format format2 = ((SharedSampleMetadata) this.f77196c.m71022e(m70966C())).f77223a;
            if (!z2 && format2 == this.f77200g) {
                int iM70945D = m70945D(this.f77212s);
                if (!m70948M(iM70945D)) {
                    decoderInputBuffer.f75033g = true;
                    return -3;
                }
                decoderInputBuffer.m69052l(this.f77206m[iM70945D]);
                if (this.f77212s == this.f77209p - 1 && (z3 || this.f77216w)) {
                    decoderInputBuffer.m69042a(DriveFile.MODE_WRITE_ONLY);
                }
                long j3 = this.f77207n[iM70945D];
                decoderInputBuffer.f75034h = j3;
                if (j3 < this.f77213t) {
                    decoderInputBuffer.m69042a(Integer.MIN_VALUE);
                }
                sampleExtrasHolder.f77220a = this.f77205l[iM70945D];
                sampleExtrasHolder.f77221b = this.f77204k[iM70945D];
                sampleExtrasHolder.f77222c = this.f77208o[iM70945D];
                return -4;
            }
            m70949O(format2, formatHolder);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m70951U() {
        DrmSession drmSession = this.f77201h;
        if (drmSession != null) {
            drmSession.mo69113a(this.f77198e);
            this.f77201h = null;
            this.f77200g = null;
        }
    }

    /* JADX INFO: renamed from: X */
    private synchronized void m70952X() {
        this.f77212s = 0;
        this.f77194a.m70936o();
    }

    /* JADX INFO: renamed from: c0 */
    private synchronized boolean m70953c0(Format format) {
        try {
            this.f77218y = false;
            if (Util.m74015c(format, this.f77188B)) {
                return false;
            }
            if (this.f77196c.m71024g() || !((SharedSampleMetadata) this.f77196c.m71023f()).f77223a.equals(format)) {
                this.f77188B = format;
            } else {
                this.f77188B = ((SharedSampleMetadata) this.f77196c.m71023f()).f77223a;
            }
            Format format2 = this.f77188B;
            this.f77190D = MimeTypes.m73764a(format2.f73597n, format2.f73594k);
            this.f77191E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized boolean m70955h(long j3) {
        if (this.f77209p == 0) {
            return j3 > this.f77214u;
        }
        if (m70965A() >= j3) {
            return false;
        }
        m70963t(this.f77210q + m70957j(j3));
        return true;
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m70956i(long j3, int i3, long j4, int i4, TrackOutput.CryptoData cryptoData) {
        try {
            int i5 = this.f77209p;
            if (i5 > 0) {
                int iM70945D = m70945D(i5 - 1);
                Assertions.m73582a(this.f77204k[iM70945D] + ((long) this.f77205l[iM70945D]) <= j4);
            }
            this.f77216w = (536870912 & i3) != 0;
            this.f77215v = Math.max(this.f77215v, j3);
            int iM70945D2 = m70945D(this.f77209p);
            this.f77207n[iM70945D2] = j3;
            this.f77204k[iM70945D2] = j4;
            this.f77205l[iM70945D2] = i4;
            this.f77206m[iM70945D2] = i3;
            this.f77208o[iM70945D2] = cryptoData;
            this.f77203j[iM70945D2] = this.f77189C;
            if (this.f77196c.m71024g() || !((SharedSampleMetadata) this.f77196c.m71023f()).f77223a.equals(this.f77188B)) {
                DrmSessionManager drmSessionManager = this.f77197d;
                this.f77196c.m71018a(m70969G(), new SharedSampleMetadata((Format) Assertions.m73586e(this.f77188B), drmSessionManager != null ? drmSessionManager.mo69156b(this.f77198e, this.f77188B) : DrmSessionManager.DrmSessionReference.f75167a));
            }
            int i6 = this.f77209p + 1;
            this.f77209p = i6;
            int i7 = this.f77202i;
            if (i6 == i7) {
                int i8 = i7 + 1000;
                long[] jArr = new long[i8];
                long[] jArr2 = new long[i8];
                long[] jArr3 = new long[i8];
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i8];
                int i9 = this.f77211r;
                int i10 = i7 - i9;
                System.arraycopy(this.f77204k, i9, jArr2, 0, i10);
                System.arraycopy(this.f77207n, this.f77211r, jArr3, 0, i10);
                System.arraycopy(this.f77206m, this.f77211r, iArr, 0, i10);
                System.arraycopy(this.f77205l, this.f77211r, iArr2, 0, i10);
                System.arraycopy(this.f77208o, this.f77211r, cryptoDataArr, 0, i10);
                System.arraycopy(this.f77203j, this.f77211r, jArr, 0, i10);
                int i11 = this.f77211r;
                System.arraycopy(this.f77204k, 0, jArr2, i10, i11);
                System.arraycopy(this.f77207n, 0, jArr3, i10, i11);
                System.arraycopy(this.f77206m, 0, iArr, i10, i11);
                System.arraycopy(this.f77205l, 0, iArr2, i10, i11);
                System.arraycopy(this.f77208o, 0, cryptoDataArr, i10, i11);
                System.arraycopy(this.f77203j, 0, jArr, i10, i11);
                this.f77204k = jArr2;
                this.f77207n = jArr3;
                this.f77206m = iArr;
                this.f77205l = iArr2;
                this.f77208o = cryptoDataArr;
                this.f77203j = jArr;
                this.f77211r = 0;
                this.f77202i = i8;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private int m70957j(long j3) {
        int i3 = this.f77209p;
        int iM70945D = m70945D(i3 - 1);
        while (i3 > this.f77212s && this.f77207n[iM70945D] >= j3) {
            i3--;
            iM70945D--;
            if (iM70945D == -1) {
                iM70945D = this.f77202i - 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static SampleQueue m70958k(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return new SampleQueue(allocator, (DrmSessionManager) Assertions.m73586e(drmSessionManager), (DrmSessionEventListener.EventDispatcher) Assertions.m73586e(eventDispatcher));
    }

    /* JADX INFO: renamed from: l */
    public static SampleQueue m70959l(Allocator allocator) {
        return new SampleQueue(allocator, null, null);
    }

    /* JADX INFO: renamed from: m */
    private synchronized long m70960m(long j3, boolean z2, boolean z3) {
        int i3;
        try {
            int i4 = this.f77209p;
            if (i4 != 0) {
                long[] jArr = this.f77207n;
                int i5 = this.f77211r;
                if (j3 >= jArr[i5]) {
                    if (z3 && (i3 = this.f77212s) != i4) {
                        i4 = i3 + 1;
                    }
                    int iM70964v = m70964v(i5, i4, j3, z2);
                    if (iM70964v == -1) {
                        return -1L;
                    }
                    return m70962p(iM70964v);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    private synchronized long m70961n() {
        int i3 = this.f77209p;
        if (i3 == 0) {
            return -1L;
        }
        return m70962p(i3);
    }

    /* JADX INFO: renamed from: p */
    private long m70962p(int i3) {
        this.f77214u = Math.max(this.f77214u, m70944B(i3));
        this.f77209p -= i3;
        int i4 = this.f77210q + i3;
        this.f77210q = i4;
        int i5 = this.f77211r + i3;
        this.f77211r = i5;
        int i6 = this.f77202i;
        if (i5 >= i6) {
            this.f77211r = i5 - i6;
        }
        int i7 = this.f77212s - i3;
        this.f77212s = i7;
        if (i7 < 0) {
            this.f77212s = 0;
        }
        this.f77196c.m71021d(i4);
        if (this.f77209p != 0) {
            return this.f77204k[this.f77211r];
        }
        int i8 = this.f77211r;
        if (i8 == 0) {
            i8 = this.f77202i;
        }
        int i9 = i8 - 1;
        return this.f77204k[i9] + ((long) this.f77205l[i9]);
    }

    /* JADX INFO: renamed from: t */
    private long m70963t(int i3) {
        int iM70969G = m70969G() - i3;
        boolean z2 = false;
        Assertions.m73582a(iM70969G >= 0 && iM70969G <= this.f77209p - this.f77212s);
        int i4 = this.f77209p - iM70969G;
        this.f77209p = i4;
        this.f77215v = Math.max(this.f77214u, m70944B(i4));
        if (iM70969G == 0 && this.f77216w) {
            z2 = true;
        }
        this.f77216w = z2;
        this.f77196c.m71020c(i3);
        int i5 = this.f77209p;
        if (i5 == 0) {
            return 0L;
        }
        int iM70945D = m70945D(i5 - 1);
        return this.f77204k[iM70945D] + ((long) this.f77205l[iM70945D]);
    }

    /* JADX INFO: renamed from: v */
    private int m70964v(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.f77207n[i3];
            if (j4 > j3) {
                return i5;
            }
            if (!z2 || (this.f77206m[i3] & 1) != 0) {
                if (j4 == j3) {
                    return i6;
                }
                i5 = i6;
            }
            i3++;
            if (i3 == this.f77202i) {
                i3 = 0;
            }
        }
        return i5;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized long m70965A() {
        return Math.max(this.f77214u, m70944B(this.f77212s));
    }

    /* JADX INFO: renamed from: C */
    public final int m70966C() {
        return this.f77210q + this.f77212s;
    }

    /* JADX INFO: renamed from: E */
    public final synchronized int m70967E(long j3, boolean z2) {
        int iM70945D = m70945D(this.f77212s);
        if (m70946H() && j3 >= this.f77207n[iM70945D]) {
            if (j3 > this.f77215v && z2) {
                return this.f77209p - this.f77212s;
            }
            int iM70964v = m70964v(iM70945D, this.f77209p - this.f77212s, j3, true);
            if (iM70964v == -1) {
                return 0;
            }
            return iM70964v;
        }
        return 0;
    }

    /* JADX INFO: renamed from: F */
    public final synchronized Format m70968F() {
        return this.f77218y ? null : this.f77188B;
    }

    /* JADX INFO: renamed from: G */
    public final int m70969G() {
        return this.f77210q + this.f77209p;
    }

    /* JADX INFO: renamed from: I */
    protected final void m70970I() {
        this.f77219z = true;
    }

    /* JADX INFO: renamed from: J */
    public final synchronized boolean m70971J() {
        return this.f77216w;
    }

    /* JADX INFO: renamed from: K */
    public synchronized boolean m70972K(boolean z2) {
        Format format;
        boolean z3 = true;
        if (m70946H()) {
            if (((SharedSampleMetadata) this.f77196c.m71022e(m70966C())).f77223a != this.f77200g) {
                return true;
            }
            return m70948M(m70945D(this.f77212s));
        }
        if (!z2 && !this.f77216w && ((format = this.f77188B) == null || format == this.f77200g)) {
            z3 = false;
        }
        return z3;
    }

    /* JADX INFO: renamed from: N */
    public void m70973N() throws DrmSession.DrmSessionException {
        DrmSession drmSession = this.f77201h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.m73586e(this.f77201h.getError()));
        }
    }

    /* JADX INFO: renamed from: Q */
    public final synchronized long m70974Q() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return m70946H() ? this.f77203j[m70945D(this.f77212s)] : this.f77189C;
    }

    /* JADX INFO: renamed from: R */
    public void m70975R() {
        m70990r();
        m70951U();
    }

    /* JADX INFO: renamed from: S */
    public int m70976S(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3, boolean z2) {
        int iM70950P = m70950P(formatHolder, decoderInputBuffer, (i3 & 2) != 0, z2, this.f77195b);
        if (iM70950P == -4 && !decoderInputBuffer.m69048h()) {
            boolean z3 = (i3 & 1) != 0;
            if ((i3 & 4) == 0) {
                if (z3) {
                    this.f77194a.m70933f(decoderInputBuffer, this.f77195b);
                } else {
                    this.f77194a.m70934m(decoderInputBuffer, this.f77195b);
                }
            }
            if (!z3) {
                this.f77212s++;
            }
        }
        return iM70950P;
    }

    /* JADX INFO: renamed from: T */
    public void m70977T() {
        m70979W(true);
        m70951U();
    }

    /* JADX INFO: renamed from: V */
    public final void m70978V() {
        m70979W(false);
    }

    /* JADX INFO: renamed from: W */
    public void m70979W(boolean z2) {
        this.f77194a.m70935n();
        this.f77209p = 0;
        this.f77210q = 0;
        this.f77211r = 0;
        this.f77212s = 0;
        this.f77217x = true;
        this.f77213t = Long.MIN_VALUE;
        this.f77214u = Long.MIN_VALUE;
        this.f77215v = Long.MIN_VALUE;
        this.f77216w = false;
        this.f77196c.m71019b();
        if (z2) {
            this.f77187A = null;
            this.f77188B = null;
            this.f77218y = true;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final synchronized boolean m70980Y(int i3) {
        m70952X();
        int i4 = this.f77210q;
        if (i3 >= i4 && i3 <= this.f77209p + i4) {
            this.f77213t = Long.MIN_VALUE;
            this.f77212s = i3 - i4;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public final synchronized boolean m70981Z(long j3, boolean z2) {
        m70952X();
        int iM70945D = m70945D(this.f77212s);
        if (m70946H() && j3 >= this.f77207n[iM70945D] && (j3 <= this.f77215v || z2)) {
            int iM70964v = m70964v(iM70945D, this.f77209p - this.f77212s, j3, true);
            if (iM70964v == -1) {
                return false;
            }
            this.f77213t = j3;
            this.f77212s += iM70964v;
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: a */
    public final int mo69329a(DataReader dataReader, int i3, boolean z2, int i4) {
        return this.f77194a.m70937p(dataReader, i3, z2);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m70982a0(long j3) {
        if (this.f77192F != j3) {
            this.f77192F = j3;
            m70970I();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo69330b(DataReader dataReader, int i3, boolean z2) {
        return AbstractC9871f.m69459a(this, dataReader, i3, z2);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m70983b0(long j3) {
        this.f77213t = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo69331c(ParsableByteArray parsableByteArray, int i3) {
        AbstractC9871f.m69460b(this, parsableByteArray, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: d */
    public final void mo69332d(Format format) {
        Format formatMo70993w = mo70993w(format);
        this.f77219z = false;
        this.f77187A = format;
        boolean zM70953c0 = m70953c0(formatMo70993w);
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.f77199f;
        if (upstreamFormatChangedListener == null || !zM70953c0) {
            return;
        }
        upstreamFormatChangedListener.mo70905a(formatMo70993w);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m70984d0(UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.f77199f = upstreamFormatChangedListener;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: e */
    public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
        int i6;
        if (this.f77219z) {
            mo69332d((Format) Assertions.m73590i(this.f77187A));
        }
        int i7 = i3 & 1;
        boolean z2 = i7 != 0;
        if (this.f77217x) {
            if (!z2) {
                return;
            } else {
                this.f77217x = false;
            }
        }
        long j4 = this.f77192F + j3;
        if (!this.f77190D) {
            i6 = i3;
        } else {
            if (j4 < this.f77213t) {
                return;
            }
            if (i7 == 0) {
                if (!this.f77191E) {
                    Log.m73742i("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f77188B);
                    this.f77191E = true;
                }
                i6 = i3 | 1;
            } else {
                i6 = i3;
            }
        }
        if (this.f77193G) {
            if (!z2 || !m70955h(j4)) {
                return;
            } else {
                this.f77193G = false;
            }
        }
        m70956i(j4, i6, (this.f77194a.m70932e() - ((long) i4)) - ((long) i5), i4, cryptoData);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: e0 */
    public final synchronized void m70985e0(int i3) {
        boolean z2;
        if (i3 >= 0) {
            try {
                if (this.f77212s + i3 <= this.f77209p) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z2 = false;
        }
        Assertions.m73582a(z2);
        this.f77212s += i3;
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: f */
    public final void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4) {
        this.f77194a.m70938q(parsableByteArray, i3);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m70986f0(long j3) {
        this.f77189C = j3;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m70987g0() {
        this.f77193G = true;
    }

    /* JADX INFO: renamed from: o */
    public synchronized long m70988o() {
        int i3 = this.f77212s;
        if (i3 == 0) {
            return -1L;
        }
        return m70962p(i3);
    }

    /* JADX INFO: renamed from: q */
    public final void m70989q(long j3, boolean z2, boolean z3) {
        this.f77194a.m70930b(m70960m(j3, z2, z3));
    }

    /* JADX INFO: renamed from: r */
    public final void m70990r() {
        this.f77194a.m70930b(m70961n());
    }

    /* JADX INFO: renamed from: s */
    public final void m70991s() {
        this.f77194a.m70930b(m70988o());
    }

    /* JADX INFO: renamed from: u */
    public final void m70992u(int i3) {
        this.f77194a.m70931c(m70963t(i3));
    }

    /* JADX INFO: renamed from: w */
    protected Format mo70993w(Format format) {
        return (this.f77192F == 0 || format.f73601r == Long.MAX_VALUE) ? format : format.m67570b().m67638k0(format.f73601r + this.f77192F).m67608G();
    }

    /* JADX INFO: renamed from: x */
    public final int m70994x() {
        return this.f77210q;
    }

    /* JADX INFO: renamed from: y */
    public final synchronized long m70995y() {
        return this.f77209p == 0 ? Long.MIN_VALUE : this.f77207n[this.f77211r];
    }

    /* JADX INFO: renamed from: z */
    public final synchronized long m70996z() {
        return this.f77215v;
    }
}
