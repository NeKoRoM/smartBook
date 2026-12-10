package androidx.media3.exoplayer.source;

import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.AbstractC3087g;
import androidx.media3.extractor.TrackOutput;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public class SampleQueue implements TrackOutput {

    /* JADX INFO: renamed from: A */
    private Format f42782A;

    /* JADX INFO: renamed from: B */
    private Format f42783B;

    /* JADX INFO: renamed from: C */
    private long f42784C;

    /* JADX INFO: renamed from: E */
    private boolean f42786E;

    /* JADX INFO: renamed from: F */
    private long f42787F;

    /* JADX INFO: renamed from: G */
    private boolean f42788G;

    /* JADX INFO: renamed from: a */
    private final SampleDataQueue f42789a;

    /* JADX INFO: renamed from: d */
    private final DrmSessionManager f42792d;

    /* JADX INFO: renamed from: e */
    private final DrmSessionEventListener.EventDispatcher f42793e;

    /* JADX INFO: renamed from: f */
    private UpstreamFormatChangedListener f42794f;

    /* JADX INFO: renamed from: g */
    private Format f42795g;

    /* JADX INFO: renamed from: h */
    private DrmSession f42796h;

    /* JADX INFO: renamed from: p */
    private int f42804p;

    /* JADX INFO: renamed from: q */
    private int f42805q;

    /* JADX INFO: renamed from: r */
    private int f42806r;

    /* JADX INFO: renamed from: s */
    private int f42807s;

    /* JADX INFO: renamed from: w */
    private boolean f42811w;

    /* JADX INFO: renamed from: z */
    private boolean f42814z;

    /* JADX INFO: renamed from: b */
    private final SampleExtrasHolder f42790b = new SampleExtrasHolder();

    /* JADX INFO: renamed from: i */
    private int f42797i = 1000;

    /* JADX INFO: renamed from: j */
    private long[] f42798j = new long[1000];

    /* JADX INFO: renamed from: k */
    private long[] f42799k = new long[1000];

    /* JADX INFO: renamed from: n */
    private long[] f42802n = new long[1000];

    /* JADX INFO: renamed from: m */
    private int[] f42801m = new int[1000];

    /* JADX INFO: renamed from: l */
    private int[] f42800l = new int[1000];

    /* JADX INFO: renamed from: o */
    private TrackOutput.CryptoData[] f42803o = new TrackOutput.CryptoData[1000];

    /* JADX INFO: renamed from: c */
    private final SpannedData f42791c = new SpannedData(new Consumer() { // from class: androidx.media3.exoplayer.source.a0
        @Override // androidx.media3.common.util.Consumer
        public final void accept(Object obj) {
            SampleQueue.m36138I((SampleQueue.SharedSampleMetadata) obj);
        }
    });

    /* JADX INFO: renamed from: t */
    private long f42808t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u */
    private long f42809u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    private long f42810v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    private boolean f42813y = true;

    /* JADX INFO: renamed from: x */
    private boolean f42812x = true;

    /* JADX INFO: renamed from: D */
    private boolean f42785D = true;

    /* JADX INFO: loaded from: classes14.dex */
    static final class SampleExtrasHolder {

        /* JADX INFO: renamed from: a */
        public int f42815a;

        /* JADX INFO: renamed from: b */
        public long f42816b;

        /* JADX INFO: renamed from: c */
        public TrackOutput.CryptoData f42817c;

        SampleExtrasHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    static final class SharedSampleMetadata {

        /* JADX INFO: renamed from: a */
        public final Format f42818a;

        /* JADX INFO: renamed from: b */
        public final DrmSessionManager.DrmSessionReference f42819b;

        private SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.f42818a = format;
            this.f42819b = drmSessionReference;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface UpstreamFormatChangedListener {
        /* JADX INFO: renamed from: a */
        void mo35205a(Format format);
    }

    protected SampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.f42792d = drmSessionManager;
        this.f42793e = eventDispatcher;
        this.f42789a = new SampleDataQueue(allocator);
    }

    /* JADX INFO: renamed from: A */
    private int m36136A(int i3) {
        int i4 = this.f42806r + i3;
        int i5 = this.f42797i;
        return i4 < i5 ? i4 : i4 - i5;
    }

    /* JADX INFO: renamed from: E */
    private boolean m36137E() {
        return this.f42807s != this.f42804p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m36138I(SharedSampleMetadata sharedSampleMetadata) {
        sharedSampleMetadata.f42819b.release();
    }

    /* JADX INFO: renamed from: J */
    private boolean m36139J(int i3) {
        DrmSession drmSession = this.f42796h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f42801m[i3] & 1073741824) == 0 && this.f42796h.playClearSamplesWithoutKeys());
    }

    /* JADX INFO: renamed from: L */
    private void m36140L(Format format, FormatHolder formatHolder) {
        Format format2 = this.f42795g;
        boolean z2 = format2 == null;
        DrmInitData drmInitData = format2 == null ? null : format2.f38950q;
        this.f42795g = format;
        DrmInitData drmInitData2 = format.f38950q;
        DrmSessionManager drmSessionManager = this.f42792d;
        formatHolder.f40669b = drmSessionManager != null ? format.m31844c(drmSessionManager.mo34947a(format)) : format;
        formatHolder.f40668a = this.f42796h;
        if (this.f42792d == null) {
            return;
        }
        if (z2 || !Util.m32981c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f42796h;
            DrmSession drmSessionMo34949c = this.f42792d.mo34949c(this.f42793e, format);
            this.f42796h = drmSessionMo34949c;
            formatHolder.f40668a = drmSessionMo34949c;
            if (drmSession != null) {
                drmSession.mo34905a(this.f42793e);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private synchronized int m36141M(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z2, boolean z3, SampleExtrasHolder sampleExtrasHolder) {
        try {
            decoderInputBuffer.f40326g = false;
            if (!m36137E()) {
                if (!z3 && !this.f42811w) {
                    Format format = this.f42783B;
                    if (format == null || (!z2 && format == this.f42795g)) {
                        return -3;
                    }
                    m36140L((Format) Assertions.m32644e(format), formatHolder);
                    return -5;
                }
                decoderInputBuffer.m33359l(4);
                decoderInputBuffer.f40327h = Long.MIN_VALUE;
                return -4;
            }
            Format format2 = ((SharedSampleMetadata) this.f42791c.m36210e(m36184z())).f42818a;
            if (!z2 && format2 == this.f42795g) {
                int iM36136A = m36136A(this.f42807s);
                if (!m36139J(iM36136A)) {
                    decoderInputBuffer.f40326g = true;
                    return -3;
                }
                decoderInputBuffer.m33359l(this.f42801m[iM36136A]);
                if (this.f42807s == this.f42804p - 1 && (z3 || this.f42811w)) {
                    decoderInputBuffer.m33349a(DriveFile.MODE_WRITE_ONLY);
                }
                long j3 = this.f42802n[iM36136A];
                decoderInputBuffer.f40327h = j3;
                if (j3 < this.f42808t) {
                    decoderInputBuffer.m33349a(Integer.MIN_VALUE);
                }
                sampleExtrasHolder.f42815a = this.f42800l[iM36136A];
                sampleExtrasHolder.f42816b = this.f42799k[iM36136A];
                sampleExtrasHolder.f42817c = this.f42803o[iM36136A];
                return -4;
            }
            m36140L(format2, formatHolder);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: R */
    private void m36142R() {
        DrmSession drmSession = this.f42796h;
        if (drmSession != null) {
            drmSession.mo34905a(this.f42793e);
            this.f42796h = null;
            this.f42795g = null;
        }
    }

    /* JADX INFO: renamed from: U */
    private synchronized void m36143U() {
        this.f42807s = 0;
        this.f42789a.m36128o();
    }

    /* JADX INFO: renamed from: Z */
    private synchronized boolean m36144Z(Format format) {
        try {
            this.f42813y = false;
            if (Util.m32981c(format, this.f42783B)) {
                return false;
            }
            if (this.f42791c.m36212g() || !((SharedSampleMetadata) this.f42791c.m36211f()).f42818a.equals(format)) {
                this.f42783B = format;
            } else {
                this.f42783B = ((SharedSampleMetadata) this.f42791c.m36211f()).f42818a;
            }
            boolean z2 = this.f42785D;
            Format format2 = this.f42783B;
            this.f42785D = z2 & MimeTypes.m32113a(format2.f38947n, format2.f38944k);
            this.f42786E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized boolean m36146h(long j3) {
        if (this.f42804p == 0) {
            return j3 > this.f42809u;
        }
        if (m36183x() >= j3) {
            return false;
        }
        m36153q(this.f42805q + m36148j(j3));
        return true;
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m36147i(long j3, int i3, long j4, int i4, TrackOutput.CryptoData cryptoData) {
        try {
            int i5 = this.f42804p;
            if (i5 > 0) {
                int iM36136A = m36136A(i5 - 1);
                Assertions.m32640a(this.f42799k[iM36136A] + ((long) this.f42800l[iM36136A]) <= j4);
            }
            this.f42811w = (536870912 & i3) != 0;
            this.f42810v = Math.max(this.f42810v, j3);
            int iM36136A2 = m36136A(this.f42804p);
            this.f42802n[iM36136A2] = j3;
            this.f42799k[iM36136A2] = j4;
            this.f42800l[iM36136A2] = i4;
            this.f42801m[iM36136A2] = i3;
            this.f42803o[iM36136A2] = cryptoData;
            this.f42798j[iM36136A2] = this.f42784C;
            if (this.f42791c.m36212g() || !((SharedSampleMetadata) this.f42791c.m36211f()).f42818a.equals(this.f42783B)) {
                Format format = (Format) Assertions.m32644e(this.f42783B);
                DrmSessionManager drmSessionManager = this.f42792d;
                this.f42791c.m36206a(m36159D(), new SharedSampleMetadata(format, drmSessionManager != null ? drmSessionManager.mo34950d(this.f42793e, format) : DrmSessionManager.DrmSessionReference.f41615a));
            }
            int i6 = this.f42804p + 1;
            this.f42804p = i6;
            int i7 = this.f42797i;
            if (i6 == i7) {
                int i8 = i7 + 1000;
                long[] jArr = new long[i8];
                long[] jArr2 = new long[i8];
                long[] jArr3 = new long[i8];
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i8];
                int i9 = this.f42806r;
                int i10 = i7 - i9;
                System.arraycopy(this.f42799k, i9, jArr2, 0, i10);
                System.arraycopy(this.f42802n, this.f42806r, jArr3, 0, i10);
                System.arraycopy(this.f42801m, this.f42806r, iArr, 0, i10);
                System.arraycopy(this.f42800l, this.f42806r, iArr2, 0, i10);
                System.arraycopy(this.f42803o, this.f42806r, cryptoDataArr, 0, i10);
                System.arraycopy(this.f42798j, this.f42806r, jArr, 0, i10);
                int i11 = this.f42806r;
                System.arraycopy(this.f42799k, 0, jArr2, i10, i11);
                System.arraycopy(this.f42802n, 0, jArr3, i10, i11);
                System.arraycopy(this.f42801m, 0, iArr, i10, i11);
                System.arraycopy(this.f42800l, 0, iArr2, i10, i11);
                System.arraycopy(this.f42803o, 0, cryptoDataArr, i10, i11);
                System.arraycopy(this.f42798j, 0, jArr, i10, i11);
                this.f42799k = jArr2;
                this.f42802n = jArr3;
                this.f42801m = iArr;
                this.f42800l = iArr2;
                this.f42803o = cryptoDataArr;
                this.f42798j = jArr;
                this.f42806r = 0;
                this.f42797i = i8;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private int m36148j(long j3) {
        int i3 = this.f42804p;
        int iM36136A = m36136A(i3 - 1);
        while (i3 > this.f42807s && this.f42802n[iM36136A] >= j3) {
            i3--;
            iM36136A--;
            if (iM36136A == -1) {
                iM36136A = this.f42797i - 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: k */
    public static SampleQueue m36149k(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return new SampleQueue(allocator, (DrmSessionManager) Assertions.m32644e(drmSessionManager), (DrmSessionEventListener.EventDispatcher) Assertions.m32644e(eventDispatcher));
    }

    /* JADX INFO: renamed from: l */
    private synchronized long m36150l(long j3, boolean z2, boolean z3) {
        int i3;
        try {
            int i4 = this.f42804p;
            if (i4 != 0) {
                long[] jArr = this.f42802n;
                int i5 = this.f42806r;
                if (j3 >= jArr[i5]) {
                    if (z3 && (i3 = this.f42807s) != i4) {
                        i4 = i3 + 1;
                    }
                    int iM36155t = m36155t(i5, i4, j3, z2);
                    if (iM36155t == -1) {
                        return -1L;
                    }
                    return m36152n(iM36155t);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private synchronized long m36151m() {
        int i3 = this.f42804p;
        if (i3 == 0) {
            return -1L;
        }
        return m36152n(i3);
    }

    /* JADX INFO: renamed from: n */
    private long m36152n(int i3) {
        this.f42809u = Math.max(this.f42809u, m36156y(i3));
        this.f42804p -= i3;
        int i4 = this.f42805q + i3;
        this.f42805q = i4;
        int i5 = this.f42806r + i3;
        this.f42806r = i5;
        int i6 = this.f42797i;
        if (i5 >= i6) {
            this.f42806r = i5 - i6;
        }
        int i7 = this.f42807s - i3;
        this.f42807s = i7;
        if (i7 < 0) {
            this.f42807s = 0;
        }
        this.f42791c.m36209d(i4);
        if (this.f42804p != 0) {
            return this.f42799k[this.f42806r];
        }
        int i8 = this.f42806r;
        if (i8 == 0) {
            i8 = this.f42797i;
        }
        int i9 = i8 - 1;
        return this.f42799k[i9] + ((long) this.f42800l[i9]);
    }

    /* JADX INFO: renamed from: q */
    private long m36153q(int i3) {
        int iM36159D = m36159D() - i3;
        boolean z2 = false;
        Assertions.m32640a(iM36159D >= 0 && iM36159D <= this.f42804p - this.f42807s);
        int i4 = this.f42804p - iM36159D;
        this.f42804p = i4;
        this.f42810v = Math.max(this.f42809u, m36156y(i4));
        if (iM36159D == 0 && this.f42811w) {
            z2 = true;
        }
        this.f42811w = z2;
        this.f42791c.m36208c(i3);
        int i5 = this.f42804p;
        if (i5 == 0) {
            return 0L;
        }
        int iM36136A = m36136A(i5 - 1);
        return this.f42799k[iM36136A] + ((long) this.f42800l[iM36136A]);
    }

    /* JADX INFO: renamed from: s */
    private int m36154s(int i3, int i4, long j3, boolean z2) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.f42802n[i3] >= j3) {
                return i5;
            }
            i3++;
            if (i3 == this.f42797i) {
                i3 = 0;
            }
        }
        if (z2) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    private int m36155t(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.f42802n[i3];
            if (j4 > j3) {
                return i5;
            }
            if (!z2 || (this.f42801m[i3] & 1) != 0) {
                if (j4 == j3) {
                    return i6;
                }
                i5 = i6;
            }
            i3++;
            if (i3 == this.f42797i) {
                i3 = 0;
            }
        }
        return i5;
    }

    /* JADX INFO: renamed from: y */
    private long m36156y(int i3) {
        long jMax = Long.MIN_VALUE;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int iM36136A = m36136A(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            jMax = Math.max(jMax, this.f42802n[iM36136A]);
            if ((this.f42801m[iM36136A] & 1) != 0) {
                break;
            }
            iM36136A--;
            if (iM36136A == -1) {
                iM36136A = this.f42797i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized int m36157B(long j3, boolean z2) {
        int iM36136A = m36136A(this.f42807s);
        if (m36137E() && j3 >= this.f42802n[iM36136A]) {
            if (j3 > this.f42810v && z2) {
                return this.f42804p - this.f42807s;
            }
            int iM36155t = m36155t(iM36136A, this.f42804p - this.f42807s, j3, true);
            if (iM36155t == -1) {
                return 0;
            }
            return iM36155t;
        }
        return 0;
    }

    /* JADX INFO: renamed from: C */
    public final synchronized Format m36158C() {
        return this.f42813y ? null : this.f42783B;
    }

    /* JADX INFO: renamed from: D */
    public final int m36159D() {
        return this.f42805q + this.f42804p;
    }

    /* JADX INFO: renamed from: F */
    protected final void m36160F() {
        this.f42814z = true;
    }

    /* JADX INFO: renamed from: G */
    public final synchronized boolean m36161G() {
        return this.f42811w;
    }

    /* JADX INFO: renamed from: H */
    public synchronized boolean m36162H(boolean z2) {
        Format format;
        boolean z3 = true;
        if (m36137E()) {
            if (((SharedSampleMetadata) this.f42791c.m36210e(m36184z())).f42818a != this.f42795g) {
                return true;
            }
            return m36139J(m36136A(this.f42807s));
        }
        if (!z2 && !this.f42811w && ((format = this.f42783B) == null || format == this.f42795g)) {
            z3 = false;
        }
        return z3;
    }

    /* JADX INFO: renamed from: K */
    public void m36163K() throws DrmSession.DrmSessionException {
        DrmSession drmSession = this.f42796h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.m32644e(this.f42796h.getError()));
        }
    }

    /* JADX INFO: renamed from: N */
    public final synchronized long m36164N() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return m36137E() ? this.f42798j[m36136A(this.f42807s)] : this.f42784C;
    }

    /* JADX INFO: renamed from: O */
    public void m36165O() {
        m36179p();
        m36142R();
    }

    /* JADX INFO: renamed from: P */
    public int m36166P(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3, boolean z2) {
        int iM36141M = m36141M(formatHolder, decoderInputBuffer, (i3 & 2) != 0, z2, this.f42790b);
        if (iM36141M == -4 && !decoderInputBuffer.m33355h()) {
            boolean z3 = (i3 & 1) != 0;
            if ((i3 & 4) == 0) {
                if (z3) {
                    this.f42789a.m36125f(decoderInputBuffer, this.f42790b);
                } else {
                    this.f42789a.m36126m(decoderInputBuffer, this.f42790b);
                }
            }
            if (!z3) {
                this.f42807s++;
            }
        }
        return iM36141M;
    }

    /* JADX INFO: renamed from: Q */
    public void m36167Q() {
        m36169T(true);
        m36142R();
    }

    /* JADX INFO: renamed from: S */
    public final void m36168S() {
        m36169T(false);
    }

    /* JADX INFO: renamed from: T */
    public void m36169T(boolean z2) {
        this.f42789a.m36127n();
        this.f42804p = 0;
        this.f42805q = 0;
        this.f42806r = 0;
        this.f42807s = 0;
        this.f42812x = true;
        this.f42808t = Long.MIN_VALUE;
        this.f42809u = Long.MIN_VALUE;
        this.f42810v = Long.MIN_VALUE;
        this.f42811w = false;
        this.f42791c.m36207b();
        if (z2) {
            this.f42782A = null;
            this.f42783B = null;
            this.f42813y = true;
            this.f42785D = true;
        }
    }

    /* JADX INFO: renamed from: V */
    public final synchronized boolean m36170V(int i3) {
        m36143U();
        int i4 = this.f42805q;
        if (i3 >= i4 && i3 <= this.f42804p + i4) {
            this.f42808t = Long.MIN_VALUE;
            this.f42807s = i3 - i4;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    public final synchronized boolean m36171W(long j3, boolean z2) {
        try {
            m36143U();
            int iM36136A = m36136A(this.f42807s);
            if (m36137E() && j3 >= this.f42802n[iM36136A] && (j3 <= this.f42810v || z2)) {
                int iM36154s = this.f42785D ? m36154s(iM36136A, this.f42804p - this.f42807s, j3, z2) : m36155t(iM36136A, this.f42804p - this.f42807s, j3, true);
                if (iM36154s == -1) {
                    return false;
                }
                this.f42808t = j3;
                this.f42807s += iM36154s;
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m36172X(long j3) {
        if (this.f42787F != j3) {
            this.f42787F = j3;
            m36160F();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m36173Y(long j3) {
        this.f42808t = j3;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: a */
    public final void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4) {
        this.f42789a.m36130q(parsableByteArray, i3);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m36174a0(UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.f42794f = upstreamFormatChangedListener;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo35221b(ParsableByteArray parsableByteArray, int i3) {
        AbstractC3087g.m37446b(this, parsableByteArray, i3);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: b0 */
    public final synchronized void m36175b0(int i3) {
        boolean z2;
        if (i3 >= 0) {
            try {
                if (this.f42807s + i3 <= this.f42804p) {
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
        Assertions.m32640a(z2);
        this.f42807s += i3;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: c */
    public final int mo35222c(DataReader dataReader, int i3, boolean z2, int i4) {
        return this.f42789a.m36129p(dataReader, i3, z2);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m36176c0(long j3) {
        this.f42784C = j3;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: d */
    public final void mo35223d(Format format) {
        Format formatMo35229u = mo35229u(format);
        this.f42814z = false;
        this.f42782A = format;
        boolean zM36144Z = m36144Z(formatMo35229u);
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.f42794f;
        if (upstreamFormatChangedListener == null || !zM36144Z) {
            return;
        }
        upstreamFormatChangedListener.mo35205a(formatMo35229u);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m36177d0() {
        this.f42788G = true;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: e */
    public /* synthetic */ int mo35224e(DataReader dataReader, int i3, boolean z2) {
        return AbstractC3087g.m37445a(this, dataReader, i3, z2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: f */
    public void mo35225f(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
        int i6;
        if (this.f42814z) {
            mo35223d((Format) Assertions.m32648i(this.f42782A));
        }
        int i7 = i3 & 1;
        boolean z2 = i7 != 0;
        if (this.f42812x) {
            if (!z2) {
                return;
            } else {
                this.f42812x = false;
            }
        }
        long j4 = this.f42787F + j3;
        if (!this.f42785D) {
            i6 = i3;
        } else {
            if (j4 < this.f42808t) {
                return;
            }
            if (i7 == 0) {
                if (!this.f42786E) {
                    Log.m32767i("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f42783B);
                    this.f42786E = true;
                }
                i6 = i3 | 1;
            } else {
                i6 = i3;
            }
        }
        if (this.f42788G) {
            if (!z2 || !m36146h(j4)) {
                return;
            } else {
                this.f42788G = false;
            }
        }
        m36147i(j4, i6, (this.f42789a.m36124e() - ((long) i4)) - ((long) i5), i4, cryptoData);
    }

    /* JADX INFO: renamed from: o */
    public final void m36178o(long j3, boolean z2, boolean z3) {
        this.f42789a.m36122b(m36150l(j3, z2, z3));
    }

    /* JADX INFO: renamed from: p */
    public final void m36179p() {
        this.f42789a.m36122b(m36151m());
    }

    /* JADX INFO: renamed from: r */
    public final void m36180r(int i3) {
        this.f42789a.m36123c(m36153q(i3));
    }

    /* JADX INFO: renamed from: u */
    protected Format mo35229u(Format format) {
        return (this.f42787F == 0 || format.f38951r == Long.MAX_VALUE) ? format : format.m31843b().m31913m0(format.f38951r + this.f42787F).m31882H();
    }

    /* JADX INFO: renamed from: v */
    public final int m36181v() {
        return this.f42805q;
    }

    /* JADX INFO: renamed from: w */
    public final synchronized long m36182w() {
        return this.f42810v;
    }

    /* JADX INFO: renamed from: x */
    public final synchronized long m36183x() {
        return Math.max(this.f42809u, m36156y(this.f42807s));
    }

    /* JADX INFO: renamed from: z */
    public final int m36184z() {
        return this.f42805q + this.f42807s;
    }
}
