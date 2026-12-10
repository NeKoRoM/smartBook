package net.p414sf.jazzlib;

import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes8.dex */
public class Inflater {

    /* JADX INFO: renamed from: q */
    private static final int[] f183854q = {3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 23, 27, 31, 35, 43, 51, 59, 67, 83, 99, BuildConfig.API_LEVEL, 131, 163, 195, 227, 258};

    /* JADX INFO: renamed from: r */
    private static final int[] f183855r = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0};

    /* JADX INFO: renamed from: s */
    private static final int[] f183856s = {1, 2, 3, 4, 5, 7, 9, 13, 17, 25, 33, 49, 65, 97, TsExtractor.TS_STREAM_TYPE_AC3, 193, 257, 385, 513, 769, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, 1537, 2049, 3073, 4097, 6145, 8193, 12289, 16385, 24577};

    /* JADX INFO: renamed from: t */
    private static final int[] f183857t = {0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13};

    /* JADX INFO: renamed from: a */
    private int f183858a;

    /* JADX INFO: renamed from: b */
    private int f183859b;

    /* JADX INFO: renamed from: c */
    private int f183860c;

    /* JADX INFO: renamed from: d */
    private int f183861d;

    /* JADX INFO: renamed from: e */
    private int f183862e;

    /* JADX INFO: renamed from: f */
    private int f183863f;

    /* JADX INFO: renamed from: g */
    private boolean f183864g;

    /* JADX INFO: renamed from: h */
    private int f183865h;

    /* JADX INFO: renamed from: i */
    private int f183866i;

    /* JADX INFO: renamed from: j */
    private final boolean f183867j;

    /* JADX INFO: renamed from: m */
    private InflaterDynHeader f183870m;

    /* JADX INFO: renamed from: n */
    private InflaterHuffmanTree f183871n;

    /* JADX INFO: renamed from: o */
    private InflaterHuffmanTree f183872o;

    /* JADX INFO: renamed from: p */
    private Adler32 f183873p = new Adler32();

    /* JADX INFO: renamed from: k */
    private StreamManipulator f183868k = new StreamManipulator();

    /* JADX INFO: renamed from: l */
    private OutputWindow f183869l = new OutputWindow();

    public Inflater(boolean z2) {
        this.f183867j = z2;
        this.f183858a = z2 ? 2 : 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m161644a() throws DataFormatException {
        switch (this.f183858a) {
            case 0:
                return m161647d();
            case 1:
                return m161646c();
            case 2:
                if (this.f183864g) {
                    if (this.f183867j) {
                        this.f183858a = 12;
                        return false;
                    }
                    this.f183868k.m161688i();
                    this.f183860c = 32;
                    this.f183858a = 11;
                    return true;
                }
                int iM161685f = this.f183868k.m161685f(3);
                if (iM161685f < 0) {
                    return false;
                }
                this.f183868k.m161681b(3);
                if ((iM161685f & 1) != 0) {
                    this.f183864g = true;
                }
                int i3 = iM161685f >> 1;
                if (i3 == 0) {
                    this.f183868k.m161688i();
                    this.f183858a = 3;
                } else if (i3 == 1) {
                    this.f183871n = InflaterHuffmanTree.f183888b;
                    this.f183872o = InflaterHuffmanTree.f183889c;
                    this.f183858a = 7;
                } else {
                    if (i3 != 2) {
                        throw new DataFormatException("Unknown block type " + iM161685f);
                    }
                    this.f183870m = new InflaterDynHeader();
                    this.f183858a = 6;
                }
                return true;
            case 3:
                int iM161685f2 = this.f183868k.m161685f(16);
                this.f183863f = iM161685f2;
                if (iM161685f2 >= 0) {
                    this.f183868k.m161681b(16);
                    this.f183858a = 4;
                    break;
                } else {
                    return false;
                }
            case 4:
                int iM161685f3 = this.f183868k.m161685f(16);
                if (iM161685f3 < 0) {
                    return false;
                }
                this.f183868k.m161681b(16);
                if (iM161685f3 != (this.f183863f ^ Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                    throw new DataFormatException("broken uncompressed block");
                }
                this.f183858a = 5;
                break;
            case 5:
                int iM161666b = this.f183863f - this.f183869l.m161666b(this.f183868k, this.f183863f);
                this.f183863f = iM161666b;
                if (iM161666b != 0) {
                    return !this.f183868k.m161684e();
                }
                this.f183858a = 2;
                return true;
            case 6:
                if (!this.f183870m.m161660c(this.f183868k)) {
                    return false;
                }
                this.f183871n = this.f183870m.m161659b();
                this.f183872o = this.f183870m.m161658a();
                this.f183858a = 7;
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                return m161648e();
            case 11:
                return m161645b();
            case 12:
                return false;
            default:
                throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m161645b() throws DataFormatException {
        while (this.f183860c > 0) {
            int iM161685f = this.f183868k.m161685f(8);
            if (iM161685f < 0) {
                return false;
            }
            this.f183868k.m161681b(8);
            this.f183859b = iM161685f | (this.f183859b << 8);
            this.f183860c -= 8;
        }
        if (((int) this.f183873p.m161593a()) == this.f183859b) {
            this.f183858a = 12;
            return false;
        }
        throw new DataFormatException("Adler chksum doesn't match: " + Integer.toHexString((int) this.f183873p.m161593a()) + " vs. " + Integer.toHexString(this.f183859b));
    }

    /* JADX INFO: renamed from: c */
    private boolean m161646c() {
        int iM161685f;
        while (this.f183860c > 0 && (iM161685f = this.f183868k.m161685f(8)) >= 0) {
            this.f183868k.m161681b(8);
            this.f183859b = iM161685f | (this.f183859b << 8);
            this.f183860c -= 8;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private boolean m161647d() throws DataFormatException {
        int iM161685f = this.f183868k.m161685f(16);
        if (iM161685f < 0) {
            return false;
        }
        this.f183868k.m161681b(16);
        int i3 = (iM161685f >> 8) | (iM161685f << 8);
        if ((65535 & i3) % 31 != 0) {
            throw new DataFormatException("Header checksum illegal");
        }
        if ((i3 & 3840) != 2048) {
            throw new DataFormatException("Compression Method unknown");
        }
        if ((i3 & 32) == 0) {
            this.f183858a = 2;
        } else {
            this.f183858a = 1;
            this.f183860c = 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    private boolean m161648e() throws DataFormatException {
        int i3;
        int iM161685f;
        int iM161662b;
        int i4;
        int iM161685f2;
        int iM161668d = this.f183869l.m161668d();
        while (iM161668d >= 258) {
            switch (this.f183858a) {
                case 7:
                    do {
                        int iM161662b2 = this.f183871n.m161662b(this.f183868k);
                        if ((iM161662b2 & (-256)) == 0) {
                            this.f183869l.m161671h(iM161662b2);
                            iM161668d--;
                        } else {
                            if (iM161662b2 < 257) {
                                if (iM161662b2 < 0) {
                                    return false;
                                }
                                this.f183872o = null;
                                this.f183871n = null;
                                this.f183858a = 2;
                                return true;
                            }
                            try {
                                int i5 = iM161662b2 - 257;
                                this.f183861d = f183854q[i5];
                                this.f183860c = f183855r[i5];
                                i4 = this.f183860c;
                                if (i4 > 0) {
                                    this.f183858a = 8;
                                    iM161685f2 = this.f183868k.m161685f(i4);
                                    if (iM161685f2 < 0) {
                                        return false;
                                    }
                                    this.f183868k.m161681b(this.f183860c);
                                    this.f183861d += iM161685f2;
                                }
                                this.f183858a = 9;
                                iM161662b = this.f183872o.m161662b(this.f183868k);
                                if (iM161662b < 0) {
                                    return false;
                                }
                                try {
                                    this.f183862e = f183856s[iM161662b];
                                    this.f183860c = f183857t[iM161662b];
                                    i3 = this.f183860c;
                                    if (i3 > 0) {
                                        this.f183858a = 10;
                                        iM161685f = this.f183868k.m161685f(i3);
                                        if (iM161685f < 0) {
                                            return false;
                                        }
                                        this.f183868k.m161681b(this.f183860c);
                                        this.f183862e += iM161685f;
                                    }
                                    this.f183869l.m161669e(this.f183861d, this.f183862e);
                                    iM161668d -= this.f183861d;
                                    this.f183858a = 7;
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    throw new DataFormatException("Illegal rep dist code");
                                }
                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                throw new DataFormatException("Illegal rep length code");
                            }
                        }
                        break;
                    } while (iM161668d >= 258);
                    return true;
                case 8:
                    i4 = this.f183860c;
                    if (i4 > 0) {
                        this.f183858a = 8;
                        iM161685f2 = this.f183868k.m161685f(i4);
                        if (iM161685f2 < 0) {
                            return false;
                        }
                        this.f183868k.m161681b(this.f183860c);
                        this.f183861d += iM161685f2;
                    }
                    this.f183858a = 9;
                case 9:
                    iM161662b = this.f183872o.m161662b(this.f183868k);
                    if (iM161662b < 0) {
                        return false;
                    }
                    this.f183862e = f183856s[iM161662b];
                    this.f183860c = f183857t[iM161662b];
                    break;
                case 10:
                    i3 = this.f183860c;
                    if (i3 > 0) {
                        this.f183858a = 10;
                        iM161685f = this.f183868k.m161685f(i3);
                        if (iM161685f < 0) {
                            return false;
                        }
                        this.f183868k.m161681b(this.f183860c);
                        this.f183862e += iM161685f;
                    }
                    this.f183869l.m161669e(this.f183861d, this.f183862e);
                    iM161668d -= this.f183861d;
                    this.f183858a = 7;
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m161649f() {
        return this.f183858a == 12 && this.f183869l.m161667c() == 0;
    }

    protected void finalize() {
    }

    /* JADX INFO: renamed from: g */
    public int m161650g() {
        return this.f183868k.m161683d();
    }

    /* JADX INFO: renamed from: h */
    public int m161651h() {
        return this.f183866i - m161650g();
    }

    /* JADX INFO: renamed from: i */
    public int m161652i() {
        return this.f183865h;
    }

    /* JADX INFO: renamed from: j */
    public int m161653j(byte[] bArr, int i3, int i4) {
        int i5;
        int i6 = 0;
        if (i4 == 0) {
            return 0;
        }
        if (i3 < 0 || i3 > (i5 = i3 + i4) || i5 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        while (true) {
            if (this.f183858a != 11) {
                int iM161665a = this.f183869l.m161665a(bArr, i3, i4);
                this.f183873p.update(bArr, i3, iM161665a);
                i3 += iM161665a;
                i6 += iM161665a;
                this.f183865h += iM161665a;
                i4 -= iM161665a;
                if (i4 == 0) {
                    return i6;
                }
            }
            if (!m161644a() && (this.f183869l.m161667c() <= 0 || this.f183858a == 11)) {
                return i6;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m161654k() {
        return this.f183858a == 1 && this.f183860c == 0;
    }

    /* JADX INFO: renamed from: l */
    public boolean m161655l() {
        return this.f183868k.m161684e();
    }

    /* JADX INFO: renamed from: m */
    public void m161656m() {
        this.f183858a = this.f183867j ? 2 : 0;
        this.f183865h = 0;
        this.f183866i = 0;
        this.f183868k.m161686g();
        this.f183869l.m161670f();
        this.f183870m = null;
        this.f183871n = null;
        this.f183872o = null;
        this.f183864g = false;
        this.f183873p.m161594b();
    }

    /* JADX INFO: renamed from: n */
    public void m161657n(byte[] bArr, int i3, int i4) {
        this.f183868k.m161687h(bArr, i3, i4);
        this.f183866i += i4;
    }
}
