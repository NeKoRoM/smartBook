package com.google.android.exoplayer2.extractor.p197ts;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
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
@Deprecated
public final class TsExtractor implements Extractor {

    /* JADX INFO: renamed from: t */
    public static final ExtractorsFactory f76237t = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.e
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return TsExtractor.m69991v();
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f76238a;

    /* JADX INFO: renamed from: b */
    private final int f76239b;

    /* JADX INFO: renamed from: c */
    private final List f76240c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f76241d;

    /* JADX INFO: renamed from: e */
    private final SparseIntArray f76242e;

    /* JADX INFO: renamed from: f */
    private final TsPayloadReader.Factory f76243f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f76244g;

    /* JADX INFO: renamed from: h */
    private final SparseBooleanArray f76245h;

    /* JADX INFO: renamed from: i */
    private final SparseBooleanArray f76246i;

    /* JADX INFO: renamed from: j */
    private final TsDurationReader f76247j;

    /* JADX INFO: renamed from: k */
    private TsBinarySearchSeeker f76248k;

    /* JADX INFO: renamed from: l */
    private ExtractorOutput f76249l;

    /* JADX INFO: renamed from: m */
    private int f76250m;

    /* JADX INFO: renamed from: n */
    private boolean f76251n;

    /* JADX INFO: renamed from: o */
    private boolean f76252o;

    /* JADX INFO: renamed from: p */
    private boolean f76253p;

    /* JADX INFO: renamed from: q */
    private TsPayloadReader f76254q;

    /* JADX INFO: renamed from: r */
    private int f76255r;

    /* JADX INFO: renamed from: s */
    private int f76256s;

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class PatReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: a */
        private final ParsableBitArray f76257a = new ParsableBitArray(new byte[4]);

        public PatReader() {
        }

        @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
        /* JADX INFO: renamed from: a */
        public void mo69929a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
        /* JADX INFO: renamed from: c */
        public void mo69930c(ParsableByteArray parsableByteArray) {
            if (parsableByteArray.m73840H() == 0 && (parsableByteArray.m73840H() & 128) != 0) {
                parsableByteArray.m73854V(6);
                int iM73855a = parsableByteArray.m73855a() / 4;
                for (int i3 = 0; i3 < iM73855a; i3++) {
                    parsableByteArray.m73863k(this.f76257a, 4);
                    int iM73817h = this.f76257a.m73817h(16);
                    this.f76257a.m73827r(3);
                    if (iM73817h == 0) {
                        this.f76257a.m73827r(13);
                    } else {
                        int iM73817h2 = this.f76257a.m73817h(13);
                        if (TsExtractor.this.f76244g.get(iM73817h2) == null) {
                            TsExtractor.this.f76244g.put(iM73817h2, new SectionReader(TsExtractor.this.new PmtReader(iM73817h2)));
                            TsExtractor.m69979j(TsExtractor.this);
                        }
                    }
                }
                if (TsExtractor.this.f76238a != 2) {
                    TsExtractor.this.f76244g.remove(0);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class PmtReader implements SectionPayloadReader {

        /* JADX INFO: renamed from: a */
        private final ParsableBitArray f76259a = new ParsableBitArray(new byte[5]);

        /* JADX INFO: renamed from: b */
        private final SparseArray f76260b = new SparseArray();

        /* JADX INFO: renamed from: c */
        private final SparseIntArray f76261c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        private final int f76262d;

        public PmtReader(int i3) {
            this.f76262d = i3;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0043  */
        /* JADX WARN: Code duplicated, block: B:24:0x0056  */
        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        /* JADX INFO: renamed from: b */
        private TsPayloadReader.EsInfo m69995b(ParsableByteArray parsableByteArray, int i3) {
            int iM73859f = parsableByteArray.m73859f();
            int i4 = i3 + iM73859f;
            int i5 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (parsableByteArray.m73859f() < i4) {
                int iM73840H = parsableByteArray.m73840H();
                int iM73859f2 = parsableByteArray.m73859f() + parsableByteArray.m73840H();
                if (iM73859f2 > i4) {
                    break;
                }
                if (iM73840H == 5) {
                    long jM73842J = parsableByteArray.m73842J();
                    if (jM73842J == 1094921523) {
                        i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (jM73842J == 1161904947) {
                        i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (jM73842J == 1094921524) {
                        i5 = 172;
                    } else if (jM73842J == 1212503619) {
                        i5 = 36;
                    }
                } else if (iM73840H == 106) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (iM73840H == 122) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else if (iM73840H == 127) {
                    if (parsableByteArray.m73840H() == 21) {
                        i5 = 172;
                    }
                } else if (iM73840H == 123) {
                    i5 = com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_DTS;
                } else if (iM73840H == 10) {
                    strTrim = parsableByteArray.m73837E(3).trim();
                } else if (iM73840H == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (parsableByteArray.m73859f() < iM73859f2) {
                        String strTrim2 = parsableByteArray.m73837E(3).trim();
                        int iM73840H2 = parsableByteArray.m73840H();
                        byte[] bArr = new byte[4];
                        parsableByteArray.m73864l(bArr, 0, 4);
                        arrayList2.add(new TsPayloadReader.DvbSubtitleInfo(strTrim2, iM73840H2, bArr));
                    }
                    arrayList = arrayList2;
                    i5 = 89;
                } else if (iM73840H == 111) {
                    i5 = 257;
                }
                parsableByteArray.m73854V(iM73859f2 - parsableByteArray.m73859f());
            }
            parsableByteArray.m73853U(i4);
            return new TsPayloadReader.EsInfo(i5, strTrim, arrayList, Arrays.copyOfRange(parsableByteArray.m73858e(), iM73859f, i4));
        }

        @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
        /* JADX INFO: renamed from: a */
        public void mo69929a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
        /* JADX INFO: renamed from: c */
        public void mo69930c(ParsableByteArray parsableByteArray) {
            TimestampAdjuster timestampAdjuster;
            if (parsableByteArray.m73840H() != 2) {
                return;
            }
            if (TsExtractor.this.f76238a == 1 || TsExtractor.this.f76238a == 2 || TsExtractor.this.f76250m == 1) {
                timestampAdjuster = (TimestampAdjuster) TsExtractor.this.f76240c.get(0);
            } else {
                timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f76240c.get(0)).m73942c());
                TsExtractor.this.f76240c.add(timestampAdjuster);
            }
            if ((parsableByteArray.m73840H() & 128) == 0) {
                return;
            }
            parsableByteArray.m73854V(1);
            int iM73846N = parsableByteArray.m73846N();
            int i3 = 3;
            parsableByteArray.m73854V(3);
            parsableByteArray.m73863k(this.f76259a, 2);
            this.f76259a.m73827r(3);
            int i4 = 13;
            TsExtractor.this.f76256s = this.f76259a.m73817h(13);
            parsableByteArray.m73863k(this.f76259a, 2);
            int i5 = 4;
            this.f76259a.m73827r(4);
            parsableByteArray.m73854V(this.f76259a.m73817h(12));
            if (TsExtractor.this.f76238a == 2 && TsExtractor.this.f76254q == null) {
                TsPayloadReader.EsInfo esInfo = new TsPayloadReader.EsInfo(21, null, null, Util.f80622f);
                TsExtractor tsExtractor = TsExtractor.this;
                tsExtractor.f76254q = tsExtractor.f76243f.mo69865a(21, esInfo);
                if (TsExtractor.this.f76254q != null) {
                    TsExtractor.this.f76254q.mo69935a(timestampAdjuster, TsExtractor.this.f76249l, new TsPayloadReader.TrackIdGenerator(iM73846N, 21, Segment.SIZE));
                }
            }
            this.f76260b.clear();
            this.f76261c.clear();
            int iM73855a = parsableByteArray.m73855a();
            while (iM73855a > 0) {
                parsableByteArray.m73863k(this.f76259a, 5);
                int iM73817h = this.f76259a.m73817h(8);
                this.f76259a.m73827r(i3);
                int iM73817h2 = this.f76259a.m73817h(i4);
                this.f76259a.m73827r(i5);
                int iM73817h3 = this.f76259a.m73817h(12);
                TsPayloadReader.EsInfo esInfoM69995b = m69995b(parsableByteArray, iM73817h3);
                if (iM73817h == 6 || iM73817h == 5) {
                    iM73817h = esInfoM69995b.f76267a;
                }
                iM73855a -= iM73817h3 + 5;
                int i6 = TsExtractor.this.f76238a == 2 ? iM73817h : iM73817h2;
                if (!TsExtractor.this.f76245h.get(i6)) {
                    TsPayloadReader tsPayloadReaderMo69865a = (TsExtractor.this.f76238a == 2 && iM73817h == 21) ? TsExtractor.this.f76254q : TsExtractor.this.f76243f.mo69865a(iM73817h, esInfoM69995b);
                    if (TsExtractor.this.f76238a != 2 || iM73817h2 < this.f76261c.get(i6, Segment.SIZE)) {
                        this.f76261c.put(i6, iM73817h2);
                        this.f76260b.put(i6, tsPayloadReaderMo69865a);
                    }
                }
                i3 = 3;
                i5 = 4;
                i4 = 13;
            }
            int size = this.f76261c.size();
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.f76261c.keyAt(i7);
                int iValueAt = this.f76261c.valueAt(i7);
                TsExtractor.this.f76245h.put(iKeyAt, true);
                TsExtractor.this.f76246i.put(iValueAt, true);
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.f76260b.valueAt(i7);
                if (tsPayloadReader != null) {
                    if (tsPayloadReader != TsExtractor.this.f76254q) {
                        tsPayloadReader.mo69935a(timestampAdjuster, TsExtractor.this.f76249l, new TsPayloadReader.TrackIdGenerator(iM73846N, iKeyAt, Segment.SIZE));
                    }
                    TsExtractor.this.f76244g.put(iValueAt, tsPayloadReader);
                }
            }
            if (TsExtractor.this.f76238a == 2) {
                if (TsExtractor.this.f76251n) {
                    return;
                }
                TsExtractor.this.f76249l.endTracks();
                TsExtractor.this.f76250m = 0;
                TsExtractor.this.f76251n = true;
                return;
            }
            TsExtractor.this.f76244g.remove(this.f76262d);
            TsExtractor tsExtractor2 = TsExtractor.this;
            tsExtractor2.f76250m = tsExtractor2.f76238a == 1 ? 0 : TsExtractor.this.f76250m - 1;
            if (TsExtractor.this.f76250m == 0) {
                TsExtractor.this.f76249l.endTracks();
                TsExtractor.this.f76251n = true;
            }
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
        this.f76243f = (TsPayloadReader.Factory) Assertions.m73586e(factory);
        this.f76239b = i4;
        this.f76238a = i3;
        if (i3 == 1 || i3 == 2) {
            this.f76240c = Collections.singletonList(timestampAdjuster);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f76240c = arrayList;
            arrayList.add(timestampAdjuster);
        }
        this.f76241d = new ParsableByteArray(new byte[9400], 0);
        this.f76245h = new SparseBooleanArray();
        this.f76246i = new SparseBooleanArray();
        this.f76244g = new SparseArray();
        this.f76242e = new SparseIntArray();
        this.f76247j = new TsDurationReader(i4);
        this.f76249l = ExtractorOutput.f75286q8;
        this.f76256s = -1;
        m69993x();
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ int m69979j(TsExtractor tsExtractor) {
        int i3 = tsExtractor.f76250m;
        tsExtractor.f76250m = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: t */
    private boolean m69989t(ExtractorInput extractorInput) {
        byte[] bArrM73858e = this.f76241d.m73858e();
        if (9400 - this.f76241d.m73859f() < 188) {
            int iM73855a = this.f76241d.m73855a();
            if (iM73855a > 0) {
                System.arraycopy(bArrM73858e, this.f76241d.m73859f(), bArrM73858e, 0, iM73855a);
            }
            this.f76241d.m73851S(bArrM73858e, iM73855a);
        }
        while (this.f76241d.m73855a() < 188) {
            int iM73860g = this.f76241d.m73860g();
            int i3 = extractorInput.read(bArrM73858e, iM73860g, 9400 - iM73860g);
            if (i3 == -1) {
                return false;
            }
            this.f76241d.m73852T(iM73860g + i3);
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    private int m69990u() throws ParserException {
        int iM73859f = this.f76241d.m73859f();
        int iM73860g = this.f76241d.m73860g();
        int iM70000a = TsUtil.m70000a(this.f76241d.m73858e(), iM73859f, iM73860g);
        this.f76241d.m73853U(iM70000a);
        int i3 = iM70000a + 188;
        if (i3 > iM73860g) {
            int i4 = this.f76255r + (iM70000a - iM73859f);
            this.f76255r = i4;
            if (this.f76238a == 2 && i4 > 376) {
                throw ParserException.m67974a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f76255r = 0;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Extractor[] m69991v() {
        return new Extractor[]{new TsExtractor()};
    }

    /* JADX INFO: renamed from: w */
    private void m69992w(long j3) {
        if (this.f76252o) {
            return;
        }
        this.f76252o = true;
        if (this.f76247j.m69969b() == C16907C.TIME_UNSET) {
            this.f76249l.mo69328e(new SeekMap.Unseekable(this.f76247j.m69969b()));
            return;
        }
        TsBinarySearchSeeker tsBinarySearchSeeker = new TsBinarySearchSeeker(this.f76247j.m69970c(), this.f76247j.m69969b(), j3, this.f76256s, this.f76239b);
        this.f76248k = tsBinarySearchSeeker;
        this.f76249l.mo69328e(tsBinarySearchSeeker.m69265b());
    }

    /* JADX INFO: renamed from: x */
    private void m69993x() {
        this.f76245h.clear();
        this.f76244g.clear();
        SparseArray sparseArrayCreateInitialPayloadReaders = this.f76243f.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f76244g.put(sparseArrayCreateInitialPayloadReaders.keyAt(i3), (TsPayloadReader) sparseArrayCreateInitialPayloadReaders.valueAt(i3));
        }
        this.f76244g.put(0, new SectionReader(new PatReader()));
        this.f76254q = null;
    }

    /* JADX INFO: renamed from: y */
    private boolean m69994y(int i3) {
        return this.f76238a == 2 || this.f76251n || !this.f76246i.get(i3, false);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f76249l = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        byte[] bArrM73858e = this.f76241d.m73858e();
        extractorInput.peekFully(bArrM73858e, 0, 940);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    extractorInput.skipFully(i3);
                    return true;
                }
                if (bArrM73858e[(i4 * 188) + i3] != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        long length = extractorInput.getLength();
        if (this.f76251n) {
            if (length != -1 && this.f76238a != 2 && !this.f76247j.m69971d()) {
                return this.f76247j.m69972e(extractorInput, positionHolder, this.f76256s);
            }
            m69992w(length);
            if (this.f76253p) {
                this.f76253p = false;
                seek(0L, 0L);
                if (extractorInput.getPosition() != 0) {
                    positionHolder.f75315a = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker tsBinarySearchSeeker = this.f76248k;
            if (tsBinarySearchSeeker != null && tsBinarySearchSeeker.m69267d()) {
                return this.f76248k.m69266c(extractorInput, positionHolder);
            }
        }
        if (!m69989t(extractorInput)) {
            return -1;
        }
        int iM69990u = m69990u();
        int iM73860g = this.f76241d.m73860g();
        if (iM69990u > iM73860g) {
            return 0;
        }
        int iM73868q = this.f76241d.m73868q();
        if ((8388608 & iM73868q) != 0) {
            this.f76241d.m73853U(iM69990u);
            return 0;
        }
        int i3 = (4194304 & iM73868q) != 0 ? 1 : 0;
        int i4 = (2096896 & iM73868q) >> 8;
        boolean z2 = (iM73868q & 32) != 0;
        TsPayloadReader tsPayloadReader = (iM73868q & 16) != 0 ? (TsPayloadReader) this.f76244g.get(i4) : null;
        if (tsPayloadReader == null) {
            this.f76241d.m73853U(iM69990u);
            return 0;
        }
        if (this.f76238a != 2) {
            int i5 = iM73868q & 15;
            int i6 = this.f76242e.get(i4, i5 - 1);
            this.f76242e.put(i4, i5);
            if (i6 == i5) {
                this.f76241d.m73853U(iM69990u);
                return 0;
            }
            if (i5 != ((i6 + 1) & 15)) {
                tsPayloadReader.seek();
            }
        }
        if (z2) {
            int iM73840H = this.f76241d.m73840H();
            i3 |= (this.f76241d.m73840H() & 64) != 0 ? 2 : 0;
            this.f76241d.m73854V(iM73840H - 1);
        }
        boolean z3 = this.f76251n;
        if (m69994y(i4)) {
            this.f76241d.m73852T(iM69990u);
            tsPayloadReader.mo69936b(this.f76241d, i3);
            this.f76241d.m73852T(iM73860g);
        }
        if (this.f76238a != 2 && !z3 && this.f76251n && length != -1) {
            this.f76253p = true;
        }
        this.f76241d.m73853U(iM69990u);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        TsBinarySearchSeeker tsBinarySearchSeeker;
        Assertions.m73588g(this.f76238a != 2);
        int size = this.f76240c.size();
        for (int i3 = 0; i3 < size; i3++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f76240c.get(i3);
            boolean z2 = timestampAdjuster.m73944e() == C16907C.TIME_UNSET;
            if (!z2) {
                long jM73942c = timestampAdjuster.m73942c();
                z2 = (jM73942c == C16907C.TIME_UNSET || jM73942c == 0 || jM73942c == j4) ? false : true;
            }
            if (z2) {
                timestampAdjuster.m73946h(j4);
            }
        }
        if (j4 != 0 && (tsBinarySearchSeeker = this.f76248k) != null) {
            tsBinarySearchSeeker.m69271h(j4);
        }
        this.f76241d.m73849Q(0);
        this.f76242e.clear();
        for (int i4 = 0; i4 < this.f76244g.size(); i4++) {
            ((TsPayloadReader) this.f76244g.valueAt(i4)).seek();
        }
        this.f76255r = 0;
    }
}
