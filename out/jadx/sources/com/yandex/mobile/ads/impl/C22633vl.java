package com.yandex.mobile.ads.impl;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vl */
/* JADX INFO: loaded from: classes4.dex */
public final class C22633vl extends AbstractC22702wl {

    /* JADX INFO: renamed from: g */
    private final ca1 f159898g = new ca1();

    /* JADX INFO: renamed from: h */
    private final ba1 f159899h = new ba1();

    /* JADX INFO: renamed from: i */
    private int f159900i = -1;

    /* JADX INFO: renamed from: j */
    private final int f159901j;

    /* JADX INFO: renamed from: k */
    private final b[] f159902k;

    /* JADX INFO: renamed from: l */
    private b f159903l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private List<C22460ss> f159904m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private List<C22460ss> f159905n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private c f159906o;

    /* JADX INFO: renamed from: p */
    private int f159907p;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vl$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class a {

        /* JADX INFO: renamed from: c */
        private static final Comparator<a> f159908c = new Comparator() { // from class: com.yandex.mobile.ads.impl.lv2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C22633vl.a.m142017a((C22633vl.a) obj, (C22633vl.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C22460ss f159909a;

        /* JADX INFO: renamed from: b */
        public final int f159910b;

        public a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f3, int i3, float f4, int i4, boolean z2, int i5, int i6) {
            C22460ss.a aVarM140862d = new C22460ss.a().m140851a(spannableStringBuilder).m140857b(alignment).m140849a(0, f3).m140848a(i3).m140855b(f4).m140856b(i4).m140862d(-3.4028235E38f);
            if (z2) {
                aVarM140862d.m140864d(i5);
            }
            this.f159909a = aVarM140862d.m140852a();
            this.f159910b = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m142017a(a aVar, a aVar2) {
            return Integer.compare(aVar2.f159910b, aVar.f159910b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vl$b */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class b {

        /* JADX INFO: renamed from: A */
        private static final int[] f159911A;

        /* JADX INFO: renamed from: B */
        private static final boolean[] f159912B;

        /* JADX INFO: renamed from: C */
        private static final int[] f159913C;

        /* JADX INFO: renamed from: D */
        private static final int[] f159914D;

        /* JADX INFO: renamed from: E */
        private static final int[] f159915E;

        /* JADX INFO: renamed from: F */
        private static final int[] f159916F;

        /* JADX INFO: renamed from: w */
        public static final int f159917w = m142035a(2, 2, 2, 0);

        /* JADX INFO: renamed from: x */
        public static final int f159918x;

        /* JADX INFO: renamed from: y */
        private static final int[] f159919y;

        /* JADX INFO: renamed from: z */
        private static final int[] f159920z;

        /* JADX INFO: renamed from: a */
        private final ArrayList f159921a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final SpannableStringBuilder f159922b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        private boolean f159923c;

        /* JADX INFO: renamed from: d */
        private boolean f159924d;

        /* JADX INFO: renamed from: e */
        private int f159925e;

        /* JADX INFO: renamed from: f */
        private boolean f159926f;

        /* JADX INFO: renamed from: g */
        private int f159927g;

        /* JADX INFO: renamed from: h */
        private int f159928h;

        /* JADX INFO: renamed from: i */
        private int f159929i;

        /* JADX INFO: renamed from: j */
        private int f159930j;

        /* JADX INFO: renamed from: k */
        private boolean f159931k;

        /* JADX INFO: renamed from: l */
        private int f159932l;

        /* JADX INFO: renamed from: m */
        private int f159933m;

        /* JADX INFO: renamed from: n */
        private int f159934n;

        /* JADX INFO: renamed from: o */
        private int f159935o;

        /* JADX INFO: renamed from: p */
        private int f159936p;

        /* JADX INFO: renamed from: q */
        private int f159937q;

        /* JADX INFO: renamed from: r */
        private int f159938r;

        /* JADX INFO: renamed from: s */
        private int f159939s;

        /* JADX INFO: renamed from: t */
        private int f159940t;

        /* JADX INFO: renamed from: u */
        private int f159941u;

        /* JADX INFO: renamed from: v */
        private int f159942v;

        static {
            int iM142035a = m142035a(0, 0, 0, 0);
            f159918x = iM142035a;
            int iM142035a2 = m142035a(0, 0, 0, 3);
            f159919y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f159920z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f159911A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f159912B = new boolean[]{false, false, false, true, true, true, false};
            f159913C = new int[]{iM142035a, iM142035a2, iM142035a, iM142035a, iM142035a2, iM142035a, iM142035a};
            f159914D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f159915E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f159916F = new int[]{iM142035a, iM142035a, iM142035a, iM142035a, iM142035a, iM142035a2, iM142035a2};
        }

        public b() {
            m142066b();
        }

        /* JADX INFO: renamed from: a */
        public static int m142035a(int i3, int i4, int i5, int i6) {
            int i7;
            C21988le.m138529a(i3, 4);
            C21988le.m138529a(i4, 4);
            C21988le.m138529a(i5, 4);
            C21988le.m138529a(i6, 4);
            if (i6 != 2) {
                i7 = i6 != 3 ? 255 : 0;
            } else {
                i7 = 127;
            }
            return Color.argb(i7, i3 > 1 ? 255 : 0, i4 > 1 ? 255 : 0, i5 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: a */
        public final SpannableString m142062a() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f159922b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f159936p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f159936p, length, 33);
                }
                if (this.f159937q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f159937q, length, 33);
                }
                if (this.f159938r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f159939s), this.f159938r, length, 33);
                }
                if (this.f159940t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f159941u), this.f159940t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: a */
        public final void m142063a(char c3) {
            if (c3 != '\n') {
                this.f159922b.append(c3);
                return;
            }
            this.f159921a.add(m142062a());
            this.f159922b.clear();
            if (this.f159936p != -1) {
                this.f159936p = 0;
            }
            if (this.f159937q != -1) {
                this.f159937q = 0;
            }
            if (this.f159938r != -1) {
                this.f159938r = 0;
            }
            if (this.f159940t != -1) {
                this.f159940t = 0;
            }
            while (true) {
                if ((!this.f159931k || this.f159921a.size() < this.f159930j) && this.f159921a.size() < 15) {
                    return;
                } else {
                    this.f159921a.remove(0);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142064a(int i3, int i4) {
            if (this.f159938r != -1 && this.f159939s != i3) {
                this.f159922b.setSpan(new ForegroundColorSpan(this.f159939s), this.f159938r, this.f159922b.length(), 33);
            }
            if (i3 != f159917w) {
                this.f159938r = this.f159922b.length();
                this.f159939s = i3;
            }
            if (this.f159940t != -1 && this.f159941u != i4) {
                this.f159922b.setSpan(new BackgroundColorSpan(this.f159941u), this.f159940t, this.f159922b.length(), 33);
            }
            if (i4 != f159918x) {
                this.f159940t = this.f159922b.length();
                this.f159941u = i4;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142065a(boolean z2, boolean z3) {
            if (this.f159936p != -1) {
                if (!z2) {
                    this.f159922b.setSpan(new StyleSpan(2), this.f159936p, this.f159922b.length(), 33);
                    this.f159936p = -1;
                }
            } else if (z2) {
                this.f159936p = this.f159922b.length();
            }
            if (this.f159937q == -1) {
                if (z3) {
                    this.f159937q = this.f159922b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.f159922b.setSpan(new UnderlineSpan(), this.f159937q, this.f159922b.length(), 33);
                this.f159937q = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m142066b() {
            this.f159921a.clear();
            this.f159922b.clear();
            this.f159936p = -1;
            this.f159937q = -1;
            this.f159938r = -1;
            this.f159940t = -1;
            this.f159942v = 0;
            this.f159923c = false;
            this.f159924d = false;
            this.f159925e = 4;
            this.f159926f = false;
            this.f159927g = 0;
            this.f159928h = 0;
            this.f159929i = 0;
            this.f159930j = 15;
            this.f159931k = true;
            this.f159932l = 0;
            this.f159933m = 0;
            this.f159934n = 0;
            int i3 = f159918x;
            this.f159935o = i3;
            this.f159939s = f159917w;
            this.f159941u = i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vl$c */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final int f159943a;

        /* JADX INFO: renamed from: b */
        public final int f159944b;

        /* JADX INFO: renamed from: c */
        public final byte[] f159945c;

        /* JADX INFO: renamed from: d */
        int f159946d = 0;

        public c(int i3, int i4) {
            this.f159943a = i3;
            this.f159944b = i4;
            this.f159945c = new byte[(i4 * 2) - 1];
        }
    }

    public C22633vl(int i3, @Nullable List<byte[]> list) {
        this.f159901j = i3 == -1 ? 1 : i3;
        if (list != null) {
            C21560eo.m135880a(list);
        }
        this.f159902k = new b[8];
        for (int i4 = 0; i4 < 8; i4++) {
            this.f159902k[i4] = new b();
        }
        this.f159903l = this.f159902k[0];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:233:0x0639  */
    /* JADX INFO: renamed from: i */
    private void m142015i() {
        c cVar = this.f159906o;
        if (cVar == null) {
            return;
        }
        int i3 = 2;
        if (cVar.f159946d != (cVar.f159944b * 2) - 1) {
            oo0.m139501a("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f159906o.f159944b * 2) - 1) + ", but current index is " + this.f159906o.f159946d + " (sequence number " + this.f159906o.f159943a + ");");
        }
        ba1 ba1Var = this.f159899h;
        c cVar2 = this.f159906o;
        ba1Var.m134266a(cVar2.f159946d, cVar2.f159945c);
        boolean z2 = false;
        while (this.f159899h.m134268b() > 0) {
            int i4 = 3;
            int iM134269b = this.f159899h.m134269b(3);
            int iM134269b2 = this.f159899h.m134269b(5);
            int i5 = 7;
            if (iM134269b == 7) {
                this.f159899h.m134274d(i3);
                iM134269b = this.f159899h.m134269b(6);
                if (iM134269b < 7) {
                    hn0.m137068a("Invalid extended service number: ", iM134269b, "Cea708Decoder");
                }
            }
            if (iM134269b2 == 0) {
                if (iM134269b != 0) {
                    oo0.m139506d("Cea708Decoder", "serviceNumber is non-zero (" + iM134269b + ") when blockSize is 0");
                }
                if (z2) {
                    this.f159904m = m142016j();
                }
                this.f159906o = null;
            }
            if (iM134269b != this.f159901j) {
                this.f159899h.m134276e(iM134269b2);
            } else {
                int iM134275e = (iM134269b2 * 8) + this.f159899h.m134275e();
                while (this.f159899h.m134275e() < iM134275e) {
                    int iM134269b3 = this.f159899h.m134269b(8);
                    if (iM134269b3 == 16) {
                        int iM134269b4 = this.f159899h.m134269b(8);
                        if (iM134269b4 <= 31) {
                            i5 = 7;
                            if (iM134269b4 > 7) {
                                if (iM134269b4 <= 15) {
                                    this.f159899h.m134274d(8);
                                } else if (iM134269b4 <= 23) {
                                    this.f159899h.m134274d(16);
                                } else if (iM134269b4 <= 31) {
                                    this.f159899h.m134274d(24);
                                }
                            }
                        } else {
                            i5 = 7;
                            if (iM134269b4 <= 127) {
                                if (iM134269b4 == 32) {
                                    this.f159903l.m142063a(' ');
                                } else if (iM134269b4 == 33) {
                                    this.f159903l.m142063a((char) 160);
                                } else if (iM134269b4 == 37) {
                                    this.f159903l.m142063a((char) 8230);
                                } else if (iM134269b4 == 42) {
                                    this.f159903l.m142063a((char) 352);
                                } else if (iM134269b4 == 44) {
                                    this.f159903l.m142063a((char) 338);
                                } else if (iM134269b4 == 63) {
                                    this.f159903l.m142063a((char) 376);
                                } else if (iM134269b4 == 57) {
                                    this.f159903l.m142063a((char) 8482);
                                } else if (iM134269b4 == 58) {
                                    this.f159903l.m142063a((char) 353);
                                } else if (iM134269b4 == 60) {
                                    this.f159903l.m142063a((char) 339);
                                } else if (iM134269b4 != 61) {
                                    switch (iM134269b4) {
                                        case 48:
                                            this.f159903l.m142063a((char) 9608);
                                            break;
                                        case 49:
                                            this.f159903l.m142063a((char) 8216);
                                            break;
                                        case 50:
                                            this.f159903l.m142063a((char) 8217);
                                            break;
                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                            this.f159903l.m142063a((char) 8220);
                                            break;
                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                            this.f159903l.m142063a((char) 8221);
                                            break;
                                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                            this.f159903l.m142063a((char) 8226);
                                            break;
                                        default:
                                            switch (iM134269b4) {
                                                case 118:
                                                    this.f159903l.m142063a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.f159903l.m142063a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f159903l.m142063a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f159903l.m142063a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.f159903l.m142063a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.f159903l.m142063a((char) 9488);
                                                    break;
                                                case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                                    this.f159903l.m142063a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f159903l.m142063a((char) 9472);
                                                    break;
                                                case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                                    this.f159903l.m142063a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f159903l.m142063a((char) 9484);
                                                    break;
                                                default:
                                                    hn0.m137068a("Invalid G2 character: ", iM134269b4, "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.f159903l.m142063a((char) 8480);
                                }
                                z2 = true;
                            } else if (iM134269b4 <= 159) {
                                if (iM134269b4 <= 135) {
                                    this.f159899h.m134274d(32);
                                } else if (iM134269b4 <= 143) {
                                    this.f159899h.m134274d(40);
                                } else if (iM134269b4 <= 159) {
                                    this.f159899h.m134274d(2);
                                    this.f159899h.m134274d(this.f159899h.m134269b(6) * 8);
                                }
                            } else if (iM134269b4 <= 255) {
                                if (iM134269b4 == 160) {
                                    this.f159903l.m142063a((char) 13252);
                                } else {
                                    hn0.m137068a("Invalid G3 character: ", iM134269b4, "Cea708Decoder");
                                    this.f159903l.m142063a('_');
                                }
                                z2 = true;
                            } else {
                                hn0.m137068a("Invalid extended command: ", iM134269b4, "Cea708Decoder");
                            }
                        }
                    } else if (iM134269b3 > 31) {
                        if (iM134269b3 > 127) {
                            if (iM134269b3 <= 159) {
                                switch (iM134269b3) {
                                    case 128:
                                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                        int i6 = iM134269b3 - 128;
                                        if (this.f159907p != i6) {
                                            this.f159907p = i6;
                                            this.f159903l = this.f159902k[i6];
                                        }
                                        break;
                                    case 136:
                                        for (int i7 = 1; i7 <= 8; i7++) {
                                            if (this.f159899h.m134277f()) {
                                                b bVar = this.f159902k[8 - i7];
                                                bVar.f159921a.clear();
                                                bVar.f159922b.clear();
                                                bVar.f159936p = -1;
                                                bVar.f159937q = -1;
                                                bVar.f159938r = -1;
                                                bVar.f159940t = -1;
                                                bVar.f159942v = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (this.f159899h.m134277f()) {
                                                this.f159902k[8 - i8].f159924d = true;
                                            }
                                        }
                                        i5 = 7;
                                        break;
                                    case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (this.f159899h.m134277f()) {
                                                this.f159902k[8 - i9].f159924d = false;
                                            }
                                        }
                                        i5 = 7;
                                        break;
                                    case 139:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (this.f159899h.m134277f()) {
                                                b bVar2 = this.f159902k[8 - i10];
                                                bVar2.f159924d = !bVar2.f159924d;
                                            }
                                        }
                                        i5 = 7;
                                        break;
                                    case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (this.f159899h.m134277f()) {
                                                this.f159902k[8 - i11].m142066b();
                                            }
                                        }
                                        i5 = 7;
                                        break;
                                    case 141:
                                        this.f159899h.m134274d(8);
                                        i5 = 7;
                                        break;
                                    case 142:
                                        break;
                                    case 143:
                                        for (int i12 = 0; i12 < 8; i12++) {
                                            this.f159902k[i12].m142066b();
                                        }
                                        i5 = 7;
                                        break;
                                    case 144:
                                        if (this.f159903l.f159923c) {
                                            this.f159899h.m134269b(4);
                                            this.f159899h.m134269b(2);
                                            this.f159899h.m134269b(2);
                                            boolean zM134277f = this.f159899h.m134277f();
                                            boolean zM134277f2 = this.f159899h.m134277f();
                                            i4 = 3;
                                            this.f159899h.m134269b(3);
                                            this.f159899h.m134269b(3);
                                            this.f159903l.m142065a(zM134277f, zM134277f2);
                                            i5 = 7;
                                        } else {
                                            this.f159899h.m134274d(16);
                                            i4 = 3;
                                            i5 = 7;
                                        }
                                        break;
                                    case 145:
                                        if (this.f159903l.f159923c) {
                                            int iM142035a = b.m142035a(this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2));
                                            int iM142035a2 = b.m142035a(this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2));
                                            this.f159899h.m134274d(2);
                                            b.m142035a(this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2), 0);
                                            this.f159903l.m142064a(iM142035a, iM142035a2);
                                        } else {
                                            this.f159899h.m134274d(24);
                                        }
                                        i4 = 3;
                                        i5 = 7;
                                        break;
                                    case 146:
                                        if (this.f159903l.f159923c) {
                                            this.f159899h.m134274d(4);
                                            int iM134269b5 = this.f159899h.m134269b(4);
                                            this.f159899h.m134274d(2);
                                            this.f159899h.m134269b(6);
                                            b bVar3 = this.f159903l;
                                            if (bVar3.f159942v != iM134269b5) {
                                                bVar3.m142063a('\n');
                                            }
                                            bVar3.f159942v = iM134269b5;
                                        } else {
                                            this.f159899h.m134274d(16);
                                        }
                                        i4 = 3;
                                        i5 = 7;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                                    default:
                                        hn0.m137068a("Invalid C1 command: ", iM134269b3, "Cea708Decoder");
                                        break;
                                    case 151:
                                        if (this.f159903l.f159923c) {
                                            int iM142035a3 = b.m142035a(this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2));
                                            this.f159899h.m134269b(2);
                                            b.m142035a(this.f159899h.m134269b(2), this.f159899h.m134269b(2), this.f159899h.m134269b(2), 0);
                                            this.f159899h.m134277f();
                                            this.f159899h.m134277f();
                                            this.f159899h.m134269b(2);
                                            this.f159899h.m134269b(2);
                                            int iM134269b6 = this.f159899h.m134269b(2);
                                            this.f159899h.m134274d(8);
                                            b bVar4 = this.f159903l;
                                            bVar4.f159935o = iM142035a3;
                                            bVar4.f159932l = iM134269b6;
                                        } else {
                                            this.f159899h.m134274d(32);
                                        }
                                        i4 = 3;
                                        i5 = 7;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i13 = iM134269b3 - 152;
                                        b bVar5 = this.f159902k[i13];
                                        this.f159899h.m134274d(i3);
                                        boolean zM134277f3 = this.f159899h.m134277f();
                                        boolean zM134277f4 = this.f159899h.m134277f();
                                        this.f159899h.m134277f();
                                        int iM134269b7 = this.f159899h.m134269b(i4);
                                        boolean zM134277f5 = this.f159899h.m134277f();
                                        int iM134269b8 = this.f159899h.m134269b(i5);
                                        int iM134269b9 = this.f159899h.m134269b(8);
                                        int iM134269b10 = this.f159899h.m134269b(4);
                                        int iM134269b11 = this.f159899h.m134269b(4);
                                        this.f159899h.m134274d(i3);
                                        this.f159899h.m134269b(6);
                                        this.f159899h.m134274d(i3);
                                        int iM134269b12 = this.f159899h.m134269b(3);
                                        int iM134269b13 = this.f159899h.m134269b(3);
                                        bVar5.f159923c = true;
                                        bVar5.f159924d = zM134277f3;
                                        bVar5.f159931k = zM134277f4;
                                        bVar5.f159925e = iM134269b7;
                                        bVar5.f159926f = zM134277f5;
                                        bVar5.f159927g = iM134269b8;
                                        bVar5.f159928h = iM134269b9;
                                        bVar5.f159929i = iM134269b10;
                                        int i14 = iM134269b11 + 1;
                                        if (bVar5.f159930j != i14) {
                                            bVar5.f159930j = i14;
                                            while (true) {
                                                if ((zM134277f4 && bVar5.f159921a.size() >= bVar5.f159930j) || bVar5.f159921a.size() >= 15) {
                                                    bVar5.f159921a.remove(0);
                                                }
                                            }
                                        }
                                        if (iM134269b12 != 0 && bVar5.f159933m != iM134269b12) {
                                            bVar5.f159933m = iM134269b12;
                                            int i15 = iM134269b12 - 1;
                                            int i16 = b.f159913C[i15];
                                            boolean z3 = b.f159912B[i15];
                                            int i17 = b.f159920z[i15];
                                            int i18 = b.f159911A[i15];
                                            int i19 = b.f159919y[i15];
                                            bVar5.f159935o = i16;
                                            bVar5.f159932l = i19;
                                        }
                                        if (iM134269b13 != 0 && bVar5.f159934n != iM134269b13) {
                                            bVar5.f159934n = iM134269b13;
                                            int i20 = iM134269b13 - 1;
                                            int i21 = b.f159915E[i20];
                                            int i22 = b.f159914D[i20];
                                            bVar5.m142065a(false, false);
                                            bVar5.m142064a(b.f159917w, b.f159916F[i20]);
                                        }
                                        if (this.f159907p != i13) {
                                            this.f159907p = i13;
                                            this.f159903l = this.f159902k[i13];
                                        }
                                        i4 = 3;
                                        i5 = 7;
                                        break;
                                }
                                z2 = true;
                            } else if (iM134269b3 <= 255) {
                                this.f159903l.m142063a((char) (iM134269b3 & 255));
                            } else {
                                hn0.m137068a("Invalid base command: ", iM134269b3, "Cea708Decoder");
                                i5 = 7;
                            }
                            i5 = 7;
                            z2 = true;
                        } else if (iM134269b3 == 127) {
                            this.f159903l.m142063a((char) 9835);
                        } else {
                            this.f159903l.m142063a((char) (iM134269b3 & 255));
                        }
                        z2 = true;
                    } else if (iM134269b3 != 0) {
                        if (iM134269b3 == i4) {
                            this.f159904m = m142016j();
                        } else if (iM134269b3 != 8) {
                            switch (iM134269b3) {
                                case 12:
                                    for (int i23 = 0; i23 < 8; i23++) {
                                        this.f159902k[i23].m142066b();
                                    }
                                    break;
                                case 13:
                                    this.f159903l.m142063a('\n');
                                    break;
                                case 14:
                                    break;
                                default:
                                    if (iM134269b3 >= 17 && iM134269b3 <= 23) {
                                        hn0.m137068a("Currently unsupported COMMAND_EXT1 Command: ", iM134269b3, "Cea708Decoder");
                                        this.f159899h.m134274d(8);
                                    } else if (iM134269b3 < 24 || iM134269b3 > 31) {
                                        hn0.m137068a("Invalid C0 command: ", iM134269b3, "Cea708Decoder");
                                    } else {
                                        hn0.m137068a("Currently unsupported COMMAND_P16 Command: ", iM134269b3, "Cea708Decoder");
                                        this.f159899h.m134274d(16);
                                    }
                                    break;
                            }
                        } else {
                            b bVar6 = this.f159903l;
                            int length = bVar6.f159922b.length();
                            if (length > 0) {
                                bVar6.f159922b.delete(length - 1, length);
                            }
                        }
                    }
                    i3 = 2;
                }
                i3 = 2;
            }
        }
        if (z2) {
            this.f159904m = m142016j();
        }
        this.f159906o = null;
    }

    /* JADX INFO: renamed from: j */
    private List<C22460ss> m142016j() {
        a aVar;
        Layout.Alignment alignment;
        float f3;
        float f4;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 8; i3++) {
            b bVar = this.f159902k[i3];
            if (bVar.f159923c && (!bVar.f159921a.isEmpty() || bVar.f159922b.length() != 0)) {
                b bVar2 = this.f159902k[i3];
                if (bVar2.f159924d) {
                    if (!bVar2.f159923c || (bVar2.f159921a.isEmpty() && bVar2.f159922b.length() == 0)) {
                        aVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i4 = 0; i4 < bVar2.f159921a.size(); i4++) {
                            spannableStringBuilder.append((CharSequence) bVar2.f159921a.get(i4));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) bVar2.m142062a());
                        int i5 = bVar2.f159932l;
                        if (i5 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i5 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i5 != 2) {
                            if (i5 != 3) {
                                throw new IllegalArgumentException("Unexpected justification value: " + bVar2.f159932l);
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        if (bVar2.f159926f) {
                            f3 = bVar2.f159928h / 99.0f;
                            f4 = bVar2.f159927g / 99.0f;
                        } else {
                            f3 = bVar2.f159928h / 209.0f;
                            f4 = bVar2.f159927g / 74.0f;
                        }
                        float f5 = (f3 * 0.9f) + 0.05f;
                        float f6 = (f4 * 0.9f) + 0.05f;
                        int i6 = bVar2.f159929i;
                        int i7 = i6 / 3;
                        int i8 = i6 % 3;
                        aVar = new a(spannableStringBuilder, alignment, f6, i7 == 0 ? 0 : i7 == 1 ? 1 : 2, f5, i8 == 0 ? 0 : i8 == 1 ? 1 : 2, bVar2.f159935o != b.f159918x, bVar2.f159935o, bVar2.f159925e);
                    }
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        arrayList.add(aVar2);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, a.f159908c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList2.add(((a) arrayList.get(i9)).f159909a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: b */
    protected final void mo141456b(ow1 ow1Var) {
        ByteBuffer byteBuffer = ow1Var.f151161d;
        byteBuffer.getClass();
        this.f159898g.m134756a(byteBuffer.limit(), byteBuffer.array());
        while (this.f159898g.m134753a() >= 3) {
            int iM134782t = this.f159898g.m134782t();
            int i3 = iM134782t & 3;
            boolean z2 = (iM134782t & 4) == 4;
            byte bM134782t = (byte) this.f159898g.m134782t();
            byte bM134782t2 = (byte) this.f159898g.m134782t();
            if (i3 == 2 || i3 == 3) {
                if (z2) {
                    if (i3 == 3) {
                        m142015i();
                        int i4 = (bM134782t & 192) >> 6;
                        int i5 = this.f159900i;
                        if (i5 != -1 && i4 != (i5 + 1) % 4) {
                            for (int i6 = 0; i6 < 8; i6++) {
                                this.f159902k[i6].m142066b();
                            }
                            oo0.m139506d("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f159900i + " current=" + i4);
                        }
                        this.f159900i = i4;
                        int i7 = bM134782t & Utf8.REPLACEMENT_BYTE;
                        if (i7 == 0) {
                            i7 = 64;
                        }
                        c cVar = new c(i4, i7);
                        this.f159906o = cVar;
                        byte[] bArr = cVar.f159945c;
                        cVar.f159946d = 1;
                        bArr[0] = bM134782t2;
                    } else {
                        if (i3 != 2) {
                            throw new IllegalArgumentException();
                        }
                        c cVar2 = this.f159906o;
                        if (cVar2 == null) {
                            oo0.m139503b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f159945c;
                            int i8 = cVar2.f159946d;
                            bArr2[i8] = bM134782t;
                            cVar2.f159946d = i8 + 2;
                            bArr2[i8 + 1] = bM134782t2;
                        }
                    }
                    c cVar3 = this.f159906o;
                    if (cVar3.f159946d == (cVar3.f159944b * 2) - 1) {
                        m142015i();
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: c */
    protected final kw1 mo141457c() {
        List<C22460ss> list = this.f159904m;
        this.f159905n = list;
        list.getClass();
        return new C22766xl(list);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl, com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void flush() {
        super.flush();
        this.f159904m = null;
        this.f159905n = null;
        this.f159907p = 0;
        this.f159903l = this.f159902k[0];
        for (int i3 = 0; i3 < 8; i3++) {
            this.f159902k[i3].m142066b();
        }
        this.f159906o = null;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: h */
    protected final boolean mo141459h() {
        return this.f159904m != this.f159905n;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final /* bridge */ /* synthetic */ void release() {
    }
}
