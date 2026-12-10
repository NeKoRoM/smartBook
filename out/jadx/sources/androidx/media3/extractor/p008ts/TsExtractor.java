package androidx.media3.extractor.p008ts;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class TsExtractor implements Extractor {

    /* JADX INFO: renamed from: t */
    public static final ExtractorsFactory f45537t = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.e
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return TsExtractor.m38429w();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f45538a;

    /* JADX INFO: renamed from: b */
    private final int f45539b;

    /* JADX INFO: renamed from: c */
    private final List f45540c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f45541d;

    /* JADX INFO: renamed from: e */
    private final SparseIntArray f45542e;

    /* JADX INFO: renamed from: f */
    private final TsPayloadReader.Factory f45543f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f45544g;

    /* JADX INFO: renamed from: h */
    private final SparseBooleanArray f45545h;

    /* JADX INFO: renamed from: i */
    private final SparseBooleanArray f45546i;

    /* JADX INFO: renamed from: j */
    private final TsDurationReader f45547j;

    /* JADX INFO: renamed from: k */
    private TsBinarySearchSeeker f45548k;

    /* JADX INFO: renamed from: l */
    private ExtractorOutput f45549l;

    /* JADX INFO: renamed from: m */
    private int f45550m;

    /* JADX INFO: renamed from: n */
    private boolean f45551n;

    /* JADX INFO: renamed from: o */
    private boolean f45552o;

    /* JADX INFO: renamed from: p */
    private boolean f45553p;

    /* JADX INFO: renamed from: q */
    private TsPayloadReader f45554q;

    /* JADX INFO: renamed from: r */
    private int f45555r;

    /* JADX INFO: renamed from: s */
    private int f45556s;

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class PatReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: a */
        private final ParsableBitArray f45557a = new ParsableBitArray(new byte[4]);

        public PatReader() {
        }

        @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
        /* JADX INFO: renamed from: a */
        public void mo38367a(ParsableByteArray parsableByteArray) {
            if (parsableByteArray.m32839H() == 0 && (parsableByteArray.m32839H() & 128) != 0) {
                parsableByteArray.m32853V(6);
                int iM32854a = parsableByteArray.m32854a() / 4;
                for (int i3 = 0; i3 < iM32854a; i3++) {
                    parsableByteArray.m32862k(this.f45557a, 4);
                    int iM32816h = this.f45557a.m32816h(16);
                    this.f45557a.m32826r(3);
                    if (iM32816h == 0) {
                        this.f45557a.m32826r(13);
                    } else {
                        int iM32816h2 = this.f45557a.m32816h(13);
                        if (TsExtractor.this.f45544g.get(iM32816h2) == null) {
                            TsExtractor.this.f45544g.put(iM32816h2, new SectionReader(TsExtractor.this.new PmtReader(iM32816h2)));
                            TsExtractor.m38417k(TsExtractor.this);
                        }
                    }
                }
                if (TsExtractor.this.f45538a != 2) {
                    TsExtractor.this.f45544g.remove(0);
                }
            }
        }

        @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
        /* JADX INFO: renamed from: b */
        public void mo38368b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class PmtReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: a */
        private final ParsableBitArray f45559a = new ParsableBitArray(new byte[5]);

        /* JADX INFO: renamed from: b */
        private final SparseArray f45560b = new SparseArray();

        /* JADX INFO: renamed from: c */
        private final SparseIntArray f45561c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        private final int f45562d;

        public PmtReader(int i3) {
            this.f45562d = i3;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0043  */
        /* JADX WARN: Code duplicated, block: B:24:0x0056  */
        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        /* JADX INFO: renamed from: c */
        private TsPayloadReader.EsInfo m38433c(ParsableByteArray parsableByteArray, int i3) {
            int iM32858f = parsableByteArray.m32858f();
            int i4 = i3 + iM32858f;
            int i5 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (parsableByteArray.m32858f() < i4) {
                int iM32839H = parsableByteArray.m32839H();
                int iM32858f2 = parsableByteArray.m32858f() + parsableByteArray.m32839H();
                if (iM32858f2 > i4) {
                    break;
                }
                if (iM32839H == 5) {
                    long jM32841J = parsableByteArray.m32841J();
                    if (jM32841J == 1094921523) {
                        i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (jM32841J == 1161904947) {
                        i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (jM32841J == 1094921524) {
                        i5 = 172;
                    } else if (jM32841J == 1212503619) {
                        i5 = 36;
                    }
                } else if (iM32839H == 106) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (iM32839H == 122) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else if (iM32839H == 127) {
                    if (parsableByteArray.m32839H() == 21) {
                        i5 = 172;
                    }
                } else if (iM32839H == 123) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_DTS;
                } else if (iM32839H == 10) {
                    strTrim = parsableByteArray.m32836E(3).trim();
                } else if (iM32839H == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (parsableByteArray.m32858f() < iM32858f2) {
                        String strTrim2 = parsableByteArray.m32836E(3).trim();
                        int iM32839H2 = parsableByteArray.m32839H();
                        byte[] bArr = new byte[4];
                        parsableByteArray.m32863l(bArr, 0, 4);
                        arrayList2.add(new TsPayloadReader.DvbSubtitleInfo(strTrim2, iM32839H2, bArr));
                    }
                    arrayList = arrayList2;
                    i5 = 89;
                } else if (iM32839H == 111) {
                    i5 = 257;
                }
                parsableByteArray.m32853V(iM32858f2 - parsableByteArray.m32858f());
            }
            parsableByteArray.m32852U(i4);
            return new TsPayloadReader.EsInfo(i5, strTrim, arrayList, Arrays.copyOfRange(parsableByteArray.m32857e(), iM32858f, i4));
        }

        @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
        /* JADX INFO: renamed from: a */
        public void mo38367a(ParsableByteArray parsableByteArray) {
            TimestampAdjuster timestampAdjuster;
            if (parsableByteArray.m32839H() != 2) {
                return;
            }
            if (TsExtractor.this.f45538a == 1 || TsExtractor.this.f45538a == 2 || TsExtractor.this.f45550m == 1) {
                timestampAdjuster = (TimestampAdjuster) TsExtractor.this.f45540c.get(0);
            } else {
                timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f45540c.get(0)).m32908d());
                TsExtractor.this.f45540c.add(timestampAdjuster);
            }
            if ((parsableByteArray.m32839H() & 128) == 0) {
                return;
            }
            parsableByteArray.m32853V(1);
            int iM32845N = parsableByteArray.m32845N();
            int i3 = 3;
            parsableByteArray.m32853V(3);
            parsableByteArray.m32862k(this.f45559a, 2);
            this.f45559a.m32826r(3);
            int i4 = 13;
            TsExtractor.this.f45556s = this.f45559a.m32816h(13);
            parsableByteArray.m32862k(this.f45559a, 2);
            int i5 = 4;
            this.f45559a.m32826r(4);
            parsableByteArray.m32853V(this.f45559a.m32816h(12));
            if (TsExtractor.this.f45538a == 2 && TsExtractor.this.f45554q == null) {
                TsPayloadReader.EsInfo esInfo = new TsPayloadReader.EsInfo(21, null, null, Util.f39948f);
                TsExtractor tsExtractor = TsExtractor.this;
                tsExtractor.f45554q = tsExtractor.f45543f.mo38301a(21, esInfo);
                if (TsExtractor.this.f45554q != null) {
                    TsExtractor.this.f45554q.mo38374b(timestampAdjuster, TsExtractor.this.f45549l, new TsPayloadReader.TrackIdGenerator(iM32845N, 21, Segment.SIZE));
                }
            }
            this.f45560b.clear();
            this.f45561c.clear();
            int iM32854a = parsableByteArray.m32854a();
            while (iM32854a > 0) {
                parsableByteArray.m32862k(this.f45559a, 5);
                int iM32816h = this.f45559a.m32816h(8);
                this.f45559a.m32826r(i3);
                int iM32816h2 = this.f45559a.m32816h(i4);
                this.f45559a.m32826r(i5);
                int iM32816h3 = this.f45559a.m32816h(12);
                TsPayloadReader.EsInfo esInfoM38433c = m38433c(parsableByteArray, iM32816h3);
                if (iM32816h == 6 || iM32816h == 5) {
                    iM32816h = esInfoM38433c.f45567a;
                }
                iM32854a -= iM32816h3 + 5;
                int i6 = TsExtractor.this.f45538a == 2 ? iM32816h : iM32816h2;
                if (!TsExtractor.this.f45545h.get(i6)) {
                    TsPayloadReader tsPayloadReaderMo38301a = (TsExtractor.this.f45538a == 2 && iM32816h == 21) ? TsExtractor.this.f45554q : TsExtractor.this.f45543f.mo38301a(iM32816h, esInfoM38433c);
                    if (TsExtractor.this.f45538a != 2 || iM32816h2 < this.f45561c.get(i6, Segment.SIZE)) {
                        this.f45561c.put(i6, iM32816h2);
                        this.f45560b.put(i6, tsPayloadReaderMo38301a);
                    }
                }
                i3 = 3;
                i5 = 4;
                i4 = 13;
            }
            int size = this.f45561c.size();
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.f45561c.keyAt(i7);
                int iValueAt = this.f45561c.valueAt(i7);
                TsExtractor.this.f45545h.put(iKeyAt, true);
                TsExtractor.this.f45546i.put(iValueAt, true);
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.f45560b.valueAt(i7);
                if (tsPayloadReader != null) {
                    if (tsPayloadReader != TsExtractor.this.f45554q) {
                        tsPayloadReader.mo38374b(timestampAdjuster, TsExtractor.this.f45549l, new TsPayloadReader.TrackIdGenerator(iM32845N, iKeyAt, Segment.SIZE));
                    }
                    TsExtractor.this.f45544g.put(iValueAt, tsPayloadReader);
                }
            }
            if (TsExtractor.this.f45538a == 2) {
                if (TsExtractor.this.f45551n) {
                    return;
                }
                TsExtractor.this.f45549l.endTracks();
                TsExtractor.this.f45550m = 0;
                TsExtractor.this.f45551n = true;
                return;
            }
            TsExtractor.this.f45544g.remove(this.f45562d);
            TsExtractor tsExtractor2 = TsExtractor.this;
            tsExtractor2.f45550m = tsExtractor2.f45538a == 1 ? 0 : TsExtractor.this.f45550m - 1;
            if (TsExtractor.this.f45550m == 0) {
                TsExtractor.this.f45549l.endTracks();
                TsExtractor.this.f45551n = true;
            }
        }

        @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
        /* JADX INFO: renamed from: b */
        public void mo38368b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }
    }

    public TsExtractor() {
        this(0);
    }

    public TsExtractor(int i3) {
        this(1, i3, 112800);
    }

    public TsExtractor(int i3, int i4, int i5) {
        this(i3, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(i4), i5);
    }

    public TsExtractor(int i3, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory) {
        this(i3, timestampAdjuster, factory, 112800);
    }

    public TsExtractor(int i3, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory, int i4) {
        this.f45543f = (TsPayloadReader.Factory) Assertions.m32644e(factory);
        this.f45539b = i4;
        this.f45538a = i3;
        if (i3 == 1 || i3 == 2) {
            this.f45540c = Collections.singletonList(timestampAdjuster);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f45540c = arrayList;
            arrayList.add(timestampAdjuster);
        }
        this.f45541d = new ParsableByteArray(new byte[9400], 0);
        this.f45545h = new SparseBooleanArray();
        this.f45546i = new SparseBooleanArray();
        this.f45544g = new SparseArray();
        this.f45542e = new SparseIntArray();
        this.f45547j = new TsDurationReader(i4);
        this.f45549l = ExtractorOutput.f44029i8;
        this.f45556s = -1;
        m38431y();
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ int m38417k(TsExtractor tsExtractor) {
        int i3 = tsExtractor.f45550m;
        tsExtractor.f45550m = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: u */
    private boolean m38427u(ExtractorInput extractorInput) {
        byte[] bArrM32857e = this.f45541d.m32857e();
        if (9400 - this.f45541d.m32858f() < 188) {
            int iM32854a = this.f45541d.m32854a();
            if (iM32854a > 0) {
                System.arraycopy(bArrM32857e, this.f45541d.m32858f(), bArrM32857e, 0, iM32854a);
            }
            this.f45541d.m32850S(bArrM32857e, iM32854a);
        }
        while (this.f45541d.m32854a() < 188) {
            int iM32859g = this.f45541d.m32859g();
            int i3 = extractorInput.read(bArrM32857e, iM32859g, 9400 - iM32859g);
            if (i3 == -1) {
                return false;
            }
            this.f45541d.m32851T(iM32859g + i3);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private int m38428v() throws ParserException {
        int iM32858f = this.f45541d.m32858f();
        int iM32859g = this.f45541d.m32859g();
        int iM38438a = TsUtil.m38438a(this.f45541d.m32857e(), iM32858f, iM32859g);
        this.f45541d.m32852U(iM38438a);
        int i3 = iM38438a + 188;
        if (i3 > iM32859g) {
            int i4 = this.f45555r + (iM38438a - iM32858f);
            this.f45555r = i4;
            if (this.f45538a == 2 && i4 > 376) {
                throw ParserException.m32133a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f45555r = 0;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static /* synthetic */ Extractor[] m38429w() {
        return new Extractor[]{new TsExtractor()};
    }

    /* JADX INFO: renamed from: x */
    private void m38430x(long j3) {
        if (this.f45552o) {
            return;
        }
        this.f45552o = true;
        if (this.f45547j.m38407b() == C16907C.TIME_UNSET) {
            this.f45549l.mo35208c(new SeekMap.Unseekable(this.f45547j.m38407b()));
            return;
        }
        TsBinarySearchSeeker tsBinarySearchSeeker = new TsBinarySearchSeeker(this.f45547j.m38408c(), this.f45547j.m38407b(), j3, this.f45556s, this.f45539b);
        this.f45548k = tsBinarySearchSeeker;
        this.f45549l.mo35208c(tsBinarySearchSeeker.m37184b());
    }

    /* JADX INFO: renamed from: y */
    private void m38431y() {
        this.f45545h.clear();
        this.f45544g.clear();
        SparseArray sparseArrayCreateInitialPayloadReaders = this.f45543f.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f45544g.put(sparseArrayCreateInitialPayloadReaders.keyAt(i3), (TsPayloadReader) sparseArrayCreateInitialPayloadReaders.valueAt(i3));
        }
        this.f45544g.put(0, new SectionReader(new PatReader()));
        this.f45554q = null;
    }

    /* JADX INFO: renamed from: z */
    private boolean m38432z(int i3) {
        return this.f45538a == 2 || this.f45551n || !this.f45546i.get(i3, false);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        long length = extractorInput.getLength();
        if (this.f45551n) {
            if (length != -1 && this.f45538a != 2 && !this.f45547j.m38409d()) {
                return this.f45547j.m38410e(extractorInput, positionHolder, this.f45556s);
            }
            m38430x(length);
            if (this.f45553p) {
                this.f45553p = false;
                seek(0L, 0L);
                if (extractorInput.getPosition() != 0) {
                    positionHolder.f44084a = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker tsBinarySearchSeeker = this.f45548k;
            if (tsBinarySearchSeeker != null && tsBinarySearchSeeker.m37186d()) {
                return this.f45548k.m37185c(extractorInput, positionHolder);
            }
        }
        if (!m38427u(extractorInput)) {
            for (int i3 = 0; i3 < this.f45544g.size(); i3++) {
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.f45544g.valueAt(i3);
                if (tsPayloadReader instanceof PesReader) {
                    tsPayloadReader.mo38373a(new ParsableByteArray(), 1);
                }
            }
            return -1;
        }
        int iM38428v = m38428v();
        int iM32859g = this.f45541d.m32859g();
        if (iM38428v > iM32859g) {
            return 0;
        }
        int iM32867q = this.f45541d.m32867q();
        if ((8388608 & iM32867q) != 0) {
            this.f45541d.m32852U(iM38428v);
            return 0;
        }
        int i4 = (4194304 & iM32867q) != 0 ? 1 : 0;
        int i5 = (2096896 & iM32867q) >> 8;
        boolean z2 = (iM32867q & 32) != 0;
        TsPayloadReader tsPayloadReader2 = (iM32867q & 16) != 0 ? (TsPayloadReader) this.f45544g.get(i5) : null;
        if (tsPayloadReader2 == null) {
            this.f45541d.m32852U(iM38428v);
            return 0;
        }
        if (this.f45538a != 2) {
            int i6 = iM32867q & 15;
            int i7 = this.f45542e.get(i5, i6 - 1);
            this.f45542e.put(i5, i6);
            if (i7 == i6) {
                this.f45541d.m32852U(iM38428v);
                return 0;
            }
            if (i6 != ((i7 + 1) & 15)) {
                tsPayloadReader2.seek();
            }
        }
        if (z2) {
            int iM32839H = this.f45541d.m32839H();
            i4 |= (this.f45541d.m32839H() & 64) != 0 ? 2 : 0;
            this.f45541d.m32853V(iM32839H - 1);
        }
        boolean z3 = this.f45551n;
        if (m38432z(i5)) {
            this.f45541d.m32851T(iM38428v);
            tsPayloadReader2.mo38373a(this.f45541d, i4);
            this.f45541d.m32851T(iM32859g);
        }
        if (this.f45538a != 2 && !z3 && this.f45551n && length != -1) {
            this.f45553p = true;
        }
        this.f45541d.m32852U(iM38428v);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        byte[] bArrM32857e = this.f45541d.m32857e();
        extractorInput.peekFully(bArrM32857e, 0, 940);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    extractorInput.skipFully(i3);
                    return true;
                }
                if (bArrM32857e[(i4 * 188) + i3] != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f45549l = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        TsBinarySearchSeeker tsBinarySearchSeeker;
        Assertions.m32646g(this.f45538a != 2);
        int size = this.f45540c.size();
        for (int i3 = 0; i3 < size; i3++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f45540c.get(i3);
            boolean z2 = timestampAdjuster.m32910f() == C16907C.TIME_UNSET;
            if (!z2) {
                long jM32908d = timestampAdjuster.m32908d();
                z2 = (jM32908d == C16907C.TIME_UNSET || jM32908d == 0 || jM32908d == j4) ? false : true;
            }
            if (z2) {
                timestampAdjuster.m32912i(j4);
            }
        }
        if (j4 != 0 && (tsBinarySearchSeeker = this.f45548k) != null) {
            tsBinarySearchSeeker.m37190h(j4);
        }
        this.f45541d.m32848Q(0);
        this.f45542e.clear();
        for (int i4 = 0; i4 < this.f45544g.size(); i4++) {
            ((TsPayloadReader) this.f45544g.valueAt(i4)).seek();
        }
        this.f45555r = 0;
    }
}
