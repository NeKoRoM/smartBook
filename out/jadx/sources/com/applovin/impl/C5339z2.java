package com.applovin.impl;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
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

/* JADX INFO: renamed from: com.applovin.impl.z2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C5339z2 extends AbstractC4122a3 {

    /* JADX INFO: renamed from: g */
    private final C4177ah f60754g = new C4177ah();

    /* JADX INFO: renamed from: h */
    private final C5353zg f60755h = new C5353zg();

    /* JADX INFO: renamed from: i */
    private int f60756i = -1;

    /* JADX INFO: renamed from: j */
    private final boolean f60757j;

    /* JADX INFO: renamed from: k */
    private final int f60758k;

    /* JADX INFO: renamed from: l */
    private final b[] f60759l;

    /* JADX INFO: renamed from: m */
    private b f60760m;

    /* JADX INFO: renamed from: n */
    private List f60761n;

    /* JADX INFO: renamed from: o */
    private List f60762o;

    /* JADX INFO: renamed from: p */
    private c f60763p;

    /* JADX INFO: renamed from: q */
    private int f60764q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.z2$a */
    /* JADX INFO: loaded from: classes13.dex */
    static final class a {

        /* JADX INFO: renamed from: c */
        private static final Comparator f60765c = new Comparator() { // from class: com.applovin.impl.v90
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C5339z2.a.m54321a((C5339z2.a) obj, (C5339z2.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C4124a5 f60766a;

        /* JADX INFO: renamed from: b */
        public final int f60767b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, boolean z2, int i6, int i7) {
            C4124a5.b bVarM45791d = new C4124a5.b().m45780a(charSequence).m45786b(alignment).m45776a(f3, i3).m45777a(i4).m45783b(f4).m45785b(i5).m45791d(f5);
            if (z2) {
                bVarM45791d.m45792d(i6);
            }
            this.f60766a = bVarM45791d.m45781a();
            this.f60767b = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m54321a(a aVar, a aVar2) {
            return Integer.compare(aVar2.f60767b, aVar.f60767b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.z2$b */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class b {

        /* JADX INFO: renamed from: A */
        private static final int[] f60768A;

        /* JADX INFO: renamed from: B */
        private static final int[] f60769B;

        /* JADX INFO: renamed from: C */
        private static final boolean[] f60770C;

        /* JADX INFO: renamed from: D */
        private static final int[] f60771D;

        /* JADX INFO: renamed from: E */
        private static final int[] f60772E;

        /* JADX INFO: renamed from: F */
        private static final int[] f60773F;

        /* JADX INFO: renamed from: G */
        private static final int[] f60774G;

        /* JADX INFO: renamed from: w */
        public static final int f60775w = m54325a(2, 2, 2, 0);

        /* JADX INFO: renamed from: x */
        public static final int f60776x;

        /* JADX INFO: renamed from: y */
        public static final int f60777y;

        /* JADX INFO: renamed from: z */
        private static final int[] f60778z;

        /* JADX INFO: renamed from: a */
        private final List f60779a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final SpannableStringBuilder f60780b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        private boolean f60781c;

        /* JADX INFO: renamed from: d */
        private boolean f60782d;

        /* JADX INFO: renamed from: e */
        private int f60783e;

        /* JADX INFO: renamed from: f */
        private boolean f60784f;

        /* JADX INFO: renamed from: g */
        private int f60785g;

        /* JADX INFO: renamed from: h */
        private int f60786h;

        /* JADX INFO: renamed from: i */
        private int f60787i;

        /* JADX INFO: renamed from: j */
        private int f60788j;

        /* JADX INFO: renamed from: k */
        private boolean f60789k;

        /* JADX INFO: renamed from: l */
        private int f60790l;

        /* JADX INFO: renamed from: m */
        private int f60791m;

        /* JADX INFO: renamed from: n */
        private int f60792n;

        /* JADX INFO: renamed from: o */
        private int f60793o;

        /* JADX INFO: renamed from: p */
        private int f60794p;

        /* JADX INFO: renamed from: q */
        private int f60795q;

        /* JADX INFO: renamed from: r */
        private int f60796r;

        /* JADX INFO: renamed from: s */
        private int f60797s;

        /* JADX INFO: renamed from: t */
        private int f60798t;

        /* JADX INFO: renamed from: u */
        private int f60799u;

        /* JADX INFO: renamed from: v */
        private int f60800v;

        static {
            int iM54325a = m54325a(0, 0, 0, 0);
            f60776x = iM54325a;
            int iM54325a2 = m54325a(0, 0, 0, 3);
            f60777y = iM54325a2;
            f60778z = new int[]{0, 0, 0, 0, 0, 2, 0};
            f60768A = new int[]{0, 0, 0, 0, 0, 0, 2};
            f60769B = new int[]{3, 3, 3, 3, 3, 3, 1};
            f60770C = new boolean[]{false, false, false, true, true, true, false};
            f60771D = new int[]{iM54325a, iM54325a2, iM54325a, iM54325a, iM54325a2, iM54325a, iM54325a};
            f60772E = new int[]{0, 1, 2, 3, 4, 3, 4};
            f60773F = new int[]{0, 0, 0, 0, 0, 3, 3};
            f60774G = new int[]{iM54325a, iM54325a, iM54325a, iM54325a, iM54325a, iM54325a2, iM54325a2};
        }

        public b() {
            m54340h();
        }

        /* JADX INFO: renamed from: a */
        public static int m54324a(int i3, int i4, int i5) {
            return m54325a(i3, i4, i5, 0);
        }

        /* JADX INFO: renamed from: a */
        public static int m54325a(int i3, int i4, int i5, int i6) {
            int i7;
            AbstractC4198b1.m46362a(i3, 0, 4);
            AbstractC4198b1.m46362a(i4, 0, 4);
            AbstractC4198b1.m46362a(i5, 0, 4);
            AbstractC4198b1.m46362a(i6, 0, 4);
            if (i6 != 2) {
                i7 = i6 != 3 ? 255 : 0;
            } else {
                i7 = 127;
            }
            return Color.argb(i7, i3 > 1 ? 255 : 0, i4 > 1 ? 255 : 0, i5 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: a */
        public void m54326a() {
            int length = this.f60780b.length();
            if (length > 0) {
                this.f60780b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m54327a(char c3) {
            if (c3 != '\n') {
                this.f60780b.append(c3);
                return;
            }
            this.f60779a.add(m54335c());
            this.f60780b.clear();
            if (this.f60794p != -1) {
                this.f60794p = 0;
            }
            if (this.f60795q != -1) {
                this.f60795q = 0;
            }
            if (this.f60796r != -1) {
                this.f60796r = 0;
            }
            if (this.f60798t != -1) {
                this.f60798t = 0;
            }
            while (true) {
                if ((!this.f60789k || this.f60779a.size() < this.f60788j) && this.f60779a.size() < 15) {
                    return;
                } else {
                    this.f60779a.remove(0);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m54328a(int i3, int i4) {
            if (this.f60800v != i3) {
                m54327a('\n');
            }
            this.f60800v = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m54329a(int i3, int i4, int i5, boolean z2, boolean z3, int i6, int i7) {
            if (this.f60794p != -1) {
                if (!z2) {
                    this.f60780b.setSpan(new StyleSpan(2), this.f60794p, this.f60780b.length(), 33);
                    this.f60794p = -1;
                }
            } else if (z2) {
                this.f60794p = this.f60780b.length();
            }
            if (this.f60795q == -1) {
                if (z3) {
                    this.f60795q = this.f60780b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.f60780b.setSpan(new UnderlineSpan(), this.f60795q, this.f60780b.length(), 33);
                this.f60795q = -1;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m54330a(int i3, int i4, boolean z2, int i5, int i6, int i7, int i8) {
            this.f60793o = i3;
            this.f60790l = i8;
        }

        /* JADX INFO: renamed from: a */
        public void m54331a(boolean z2) {
            this.f60782d = z2;
        }

        /* JADX INFO: renamed from: a */
        public void m54332a(boolean z2, boolean z3, boolean z4, int i3, boolean z5, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f60781c = true;
            this.f60782d = z2;
            this.f60789k = z3;
            this.f60783e = i3;
            this.f60784f = z5;
            this.f60785g = i4;
            this.f60786h = i5;
            this.f60787i = i8;
            int i11 = i6 + 1;
            if (this.f60788j != i11) {
                this.f60788j = i11;
                while (true) {
                    if ((!z3 || this.f60779a.size() < this.f60788j) && this.f60779a.size() < 15) {
                        break;
                    } else {
                        this.f60779a.remove(0);
                    }
                }
            }
            if (i9 != 0 && this.f60791m != i9) {
                this.f60791m = i9;
                int i12 = i9 - 1;
                m54330a(f60771D[i12], f60777y, f60770C[i12], 0, f60768A[i12], f60769B[i12], f60778z[i12]);
            }
            if (i10 == 0 || this.f60792n == i10) {
                return;
            }
            this.f60792n = i10;
            int i13 = i10 - 1;
            m54329a(0, 1, 1, false, false, f60773F[i13], f60772E[i13]);
            m54334b(f60775w, f60774G[i13], f60776x);
        }

        /* JADX INFO: renamed from: b */
        public a m54333b() {
            Layout.Alignment alignment;
            float f3;
            float f4;
            if (m54338f()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i3 = 0; i3 < this.f60779a.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f60779a.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m54335c());
            int i4 = this.f60790l;
            if (i4 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i4 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f60790l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f60784f) {
                f3 = this.f60786h / 99.0f;
                f4 = this.f60785g / 99.0f;
            } else {
                f3 = this.f60786h / 209.0f;
                f4 = this.f60785g / 74.0f;
            }
            float f5 = (f3 * 0.9f) + 0.05f;
            float f6 = (f4 * 0.9f) + 0.05f;
            int i5 = this.f60787i;
            int i6 = i5 / 3;
            int i7 = i5 % 3;
            return new a(spannableStringBuilder, alignment2, f6, 0, i6 == 0 ? 0 : i6 == 1 ? 1 : 2, f5, i7 == 0 ? 0 : i7 == 1 ? 1 : 2, -3.4028235E38f, this.f60793o != f60776x, this.f60793o, this.f60783e);
        }

        /* JADX INFO: renamed from: b */
        public void m54334b(int i3, int i4, int i5) {
            if (this.f60796r != -1 && this.f60797s != i3) {
                this.f60780b.setSpan(new ForegroundColorSpan(this.f60797s), this.f60796r, this.f60780b.length(), 33);
            }
            if (i3 != f60775w) {
                this.f60796r = this.f60780b.length();
                this.f60797s = i3;
            }
            if (this.f60798t != -1 && this.f60799u != i4) {
                this.f60780b.setSpan(new BackgroundColorSpan(this.f60799u), this.f60798t, this.f60780b.length(), 33);
            }
            if (i4 != f60776x) {
                this.f60798t = this.f60780b.length();
                this.f60799u = i4;
            }
        }

        /* JADX INFO: renamed from: c */
        public SpannableString m54335c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f60780b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f60794p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f60794p, length, 33);
                }
                if (this.f60795q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f60795q, length, 33);
                }
                if (this.f60796r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f60797s), this.f60796r, length, 33);
                }
                if (this.f60798t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f60799u), this.f60798t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: d */
        public void m54336d() {
            this.f60779a.clear();
            this.f60780b.clear();
            this.f60794p = -1;
            this.f60795q = -1;
            this.f60796r = -1;
            this.f60798t = -1;
            this.f60800v = 0;
        }

        /* JADX INFO: renamed from: e */
        public boolean m54337e() {
            return this.f60781c;
        }

        /* JADX INFO: renamed from: f */
        public boolean m54338f() {
            return !m54337e() || (this.f60779a.isEmpty() && this.f60780b.length() == 0);
        }

        /* JADX INFO: renamed from: g */
        public boolean m54339g() {
            return this.f60782d;
        }

        /* JADX INFO: renamed from: h */
        public void m54340h() {
            m54336d();
            this.f60781c = false;
            this.f60782d = false;
            this.f60783e = 4;
            this.f60784f = false;
            this.f60785g = 0;
            this.f60786h = 0;
            this.f60787i = 0;
            this.f60788j = 15;
            this.f60789k = true;
            this.f60790l = 0;
            this.f60791m = 0;
            this.f60792n = 0;
            int i3 = f60776x;
            this.f60793o = i3;
            this.f60797s = f60775w;
            this.f60799u = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.z2$c */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final int f60801a;

        /* JADX INFO: renamed from: b */
        public final int f60802b;

        /* JADX INFO: renamed from: c */
        public final byte[] f60803c;

        /* JADX INFO: renamed from: d */
        int f60804d = 0;

        public c(int i3, int i4) {
            this.f60801a = i3;
            this.f60802b = i4;
            this.f60803c = new byte[(i4 * 2) - 1];
        }
    }

    public C5339z2(int i3, List list) {
        this.f60758k = i3 == -1 ? 1 : i3;
        this.f60757j = list != null && AbstractC4782o3.m50361a(list);
        this.f60759l = new b[8];
        for (int i4 = 0; i4 < 8; i4++) {
            this.f60759l[i4] = new b();
        }
        this.f60760m = this.f60759l[0];
    }

    /* JADX INFO: renamed from: a */
    private void m54304a(int i3) {
        if (i3 != 0) {
            if (i3 == 3) {
                this.f60761n = m54314l();
            }
            if (i3 == 8) {
                this.f60760m.m54326a();
                return;
            }
            switch (i3) {
                case 12:
                    m54320r();
                    break;
                case 13:
                    this.f60760m.m54327a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i3 >= 17 && i3 <= 23) {
                        AbstractC4791oc.m50452d("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i3);
                        this.f60755h.m54482d(8);
                    } else if (i3 >= 24 && i3 <= 31) {
                        AbstractC4791oc.m50452d("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i3);
                        this.f60755h.m54482d(16);
                    } else {
                        AbstractC4791oc.m50452d("Cea708Decoder", "Invalid C0 command: " + i3);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    private void m54305b(int i3) {
        int i4 = 1;
        switch (i3) {
            case 128:
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
            case 131:
            case 132:
            case 133:
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                int i5 = i3 - 128;
                if (this.f60764q != i5) {
                    this.f60764q = i5;
                    this.f60760m = this.f60759l[i5];
                }
                break;
            case 136:
                while (i4 <= 8) {
                    if (this.f60755h.m54485f()) {
                        this.f60759l[8 - i4].m54336d();
                    }
                    i4++;
                }
                break;
            case 137:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f60755h.m54485f()) {
                        this.f60759l[8 - i6].m54331a(true);
                    }
                }
                break;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                while (i4 <= 8) {
                    if (this.f60755h.m54485f()) {
                        this.f60759l[8 - i4].m54331a(false);
                    }
                    i4++;
                }
                break;
            case 139:
                for (int i7 = 1; i7 <= 8; i7++) {
                    if (this.f60755h.m54485f()) {
                        b bVar = this.f60759l[8 - i7];
                        bVar.m54331a(!bVar.m54339g());
                    }
                }
                break;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                while (i4 <= 8) {
                    if (this.f60755h.m54485f()) {
                        this.f60759l[8 - i4].m54340h();
                    }
                    i4++;
                }
                break;
            case 141:
                this.f60755h.m54482d(8);
                break;
            case 142:
                break;
            case 143:
                m54320r();
                break;
            case 144:
                if (this.f60760m.m54337e()) {
                    m54315m();
                } else {
                    this.f60755h.m54482d(16);
                }
                break;
            case 145:
                if (this.f60760m.m54337e()) {
                    m54316n();
                } else {
                    this.f60755h.m54482d(24);
                }
                break;
            case 146:
                if (this.f60760m.m54337e()) {
                    m54317o();
                } else {
                    this.f60755h.m54482d(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
            default:
                AbstractC4791oc.m50452d("Cea708Decoder", "Invalid C1 command: " + i3);
                break;
            case 151:
                if (this.f60760m.m54337e()) {
                    m54318p();
                } else {
                    this.f60755h.m54482d(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i8 = i3 - 152;
                m54308e(i8);
                if (this.f60764q != i8) {
                    this.f60764q = i8;
                    this.f60760m = this.f60759l[i8];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m54306c(int i3) {
        if (i3 <= 7) {
            return;
        }
        if (i3 <= 15) {
            this.f60755h.m54482d(8);
        } else if (i3 <= 23) {
            this.f60755h.m54482d(16);
        } else if (i3 <= 31) {
            this.f60755h.m54482d(24);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m54307d(int i3) {
        if (i3 <= 135) {
            this.f60755h.m54482d(32);
            return;
        }
        if (i3 <= 143) {
            this.f60755h.m54482d(40);
        } else if (i3 <= 159) {
            this.f60755h.m54482d(2);
            this.f60755h.m54482d(this.f60755h.m54469a(6) * 8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m54308e(int i3) {
        b bVar = this.f60759l[i3];
        this.f60755h.m54482d(2);
        boolean zM54485f = this.f60755h.m54485f();
        boolean zM54485f2 = this.f60755h.m54485f();
        boolean zM54485f3 = this.f60755h.m54485f();
        int iM54469a = this.f60755h.m54469a(3);
        boolean zM54485f4 = this.f60755h.m54485f();
        int iM54469a2 = this.f60755h.m54469a(7);
        int iM54469a3 = this.f60755h.m54469a(8);
        int iM54469a4 = this.f60755h.m54469a(4);
        int iM54469a5 = this.f60755h.m54469a(4);
        this.f60755h.m54482d(2);
        int iM54469a6 = this.f60755h.m54469a(6);
        this.f60755h.m54482d(2);
        bVar.m54332a(zM54485f, zM54485f2, zM54485f3, iM54469a, zM54485f4, iM54469a2, iM54469a3, iM54469a5, iM54469a6, iM54469a4, this.f60755h.m54469a(3), this.f60755h.m54469a(3));
    }

    /* JADX INFO: renamed from: f */
    private void m54309f(int i3) {
        if (i3 == 127) {
            this.f60760m.m54327a((char) 9835);
        } else {
            this.f60760m.m54327a((char) (i3 & 255));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m54310g(int i3) {
        this.f60760m.m54327a((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: h */
    private void m54311h(int i3) {
        if (i3 == 32) {
            this.f60760m.m54327a(' ');
        }
        if (i3 == 33) {
            this.f60760m.m54327a((char) 160);
            return;
        }
        if (i3 == 37) {
            this.f60760m.m54327a((char) 8230);
            return;
        }
        if (i3 == 42) {
            this.f60760m.m54327a((char) 352);
            return;
        }
        if (i3 == 44) {
            this.f60760m.m54327a((char) 338);
            return;
        }
        if (i3 == 63) {
            this.f60760m.m54327a((char) 376);
            return;
        }
        if (i3 == 57) {
            this.f60760m.m54327a((char) 8482);
            return;
        }
        if (i3 == 58) {
            this.f60760m.m54327a((char) 353);
            return;
        }
        if (i3 == 60) {
            this.f60760m.m54327a((char) 339);
            return;
        }
        if (i3 == 61) {
            this.f60760m.m54327a((char) 8480);
            return;
        }
        switch (i3) {
            case 48:
                this.f60760m.m54327a((char) 9608);
                break;
            case 49:
                this.f60760m.m54327a((char) 8216);
                break;
            case 50:
                this.f60760m.m54327a((char) 8217);
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                this.f60760m.m54327a((char) 8220);
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                this.f60760m.m54327a((char) 8221);
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                this.f60760m.m54327a((char) 8226);
                break;
            default:
                switch (i3) {
                    case 118:
                        this.f60760m.m54327a((char) 8539);
                        break;
                    case 119:
                        this.f60760m.m54327a((char) 8540);
                        break;
                    case 120:
                        this.f60760m.m54327a((char) 8541);
                        break;
                    case 121:
                        this.f60760m.m54327a((char) 8542);
                        break;
                    case 122:
                        this.f60760m.m54327a((char) 9474);
                        break;
                    case 123:
                        this.f60760m.m54327a((char) 9488);
                        break;
                    case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                        this.f60760m.m54327a((char) 9492);
                        break;
                    case 125:
                        this.f60760m.m54327a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f60760m.m54327a((char) 9496);
                        break;
                    case 127:
                        this.f60760m.m54327a((char) 9484);
                        break;
                    default:
                        AbstractC4791oc.m50452d("Cea708Decoder", "Invalid G2 character: " + i3);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m54312i(int i3) {
        if (i3 == 160) {
            this.f60760m.m54327a((char) 13252);
            return;
        }
        AbstractC4791oc.m50452d("Cea708Decoder", "Invalid G3 character: " + i3);
        this.f60760m.m54327a('_');
    }

    /* JADX INFO: renamed from: k */
    private void m54313k() {
        if (this.f60763p == null) {
            return;
        }
        m54319q();
        this.f60763p = null;
    }

    /* JADX INFO: renamed from: l */
    private List m54314l() {
        a aVarM54333b;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 8; i3++) {
            if (!this.f60759l[i3].m54338f() && this.f60759l[i3].m54339g() && (aVarM54333b = this.f60759l[i3].m54333b()) != null) {
                arrayList.add(aVarM54333b);
            }
        }
        Collections.sort(arrayList, a.f60765c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList2.add(((a) arrayList.get(i4)).f60766a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: m */
    private void m54315m() {
        this.f60760m.m54329a(this.f60755h.m54469a(4), this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54485f(), this.f60755h.m54485f(), this.f60755h.m54469a(3), this.f60755h.m54469a(3));
    }

    /* JADX INFO: renamed from: n */
    private void m54316n() {
        int iM54325a = b.m54325a(this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2));
        int iM54325a2 = b.m54325a(this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2));
        this.f60755h.m54482d(2);
        this.f60760m.m54334b(iM54325a, iM54325a2, b.m54324a(this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2)));
    }

    /* JADX INFO: renamed from: o */
    private void m54317o() {
        this.f60755h.m54482d(4);
        int iM54469a = this.f60755h.m54469a(4);
        this.f60755h.m54482d(2);
        this.f60760m.m54328a(iM54469a, this.f60755h.m54469a(6));
    }

    /* JADX INFO: renamed from: p */
    private void m54318p() {
        int iM54325a = b.m54325a(this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2));
        int iM54469a = this.f60755h.m54469a(2);
        int iM54324a = b.m54324a(this.f60755h.m54469a(2), this.f60755h.m54469a(2), this.f60755h.m54469a(2));
        if (this.f60755h.m54485f()) {
            iM54469a |= 4;
        }
        boolean zM54485f = this.f60755h.m54485f();
        int iM54469a2 = this.f60755h.m54469a(2);
        int iM54469a3 = this.f60755h.m54469a(2);
        int iM54469a4 = this.f60755h.m54469a(2);
        this.f60755h.m54482d(8);
        this.f60760m.m54330a(iM54325a, iM54324a, zM54485f, iM54469a, iM54469a2, iM54469a3, iM54469a4);
    }

    /* JADX INFO: renamed from: q */
    private void m54319q() {
        c cVar = this.f60763p;
        if (cVar.f60804d != (cVar.f60802b * 2) - 1) {
            AbstractC4791oc.m50445a("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f60763p.f60802b * 2) - 1) + ", but current index is " + this.f60763p.f60804d + " (sequence number " + this.f60763p.f60801a + ");");
        }
        C5353zg c5353zg = this.f60755h;
        c cVar2 = this.f60763p;
        c5353zg.m54474a(cVar2.f60803c, cVar2.f60804d);
        int iM54469a = this.f60755h.m54469a(3);
        int iM54469a2 = this.f60755h.m54469a(5);
        if (iM54469a == 7) {
            this.f60755h.m54482d(2);
            iM54469a = this.f60755h.m54469a(6);
            if (iM54469a < 7) {
                AbstractC4791oc.m50452d("Cea708Decoder", "Invalid extended service number: " + iM54469a);
            }
        }
        if (iM54469a2 == 0) {
            if (iM54469a != 0) {
                AbstractC4791oc.m50452d("Cea708Decoder", "serviceNumber is non-zero (" + iM54469a + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (iM54469a != this.f60758k) {
            return;
        }
        boolean z2 = false;
        while (this.f60755h.m54476b() > 0) {
            int iM54469a3 = this.f60755h.m54469a(8);
            if (iM54469a3 == 16) {
                int iM54469a4 = this.f60755h.m54469a(8);
                if (iM54469a4 <= 31) {
                    m54306c(iM54469a4);
                } else {
                    if (iM54469a4 <= 127) {
                        m54311h(iM54469a4);
                    } else if (iM54469a4 <= 159) {
                        m54307d(iM54469a4);
                    } else if (iM54469a4 <= 255) {
                        m54312i(iM54469a4);
                    } else {
                        AbstractC4791oc.m50452d("Cea708Decoder", "Invalid extended command: " + iM54469a4);
                    }
                    z2 = true;
                }
            } else if (iM54469a3 <= 31) {
                m54304a(iM54469a3);
            } else {
                if (iM54469a3 <= 127) {
                    m54309f(iM54469a3);
                } else if (iM54469a3 <= 159) {
                    m54305b(iM54469a3);
                } else if (iM54469a3 <= 255) {
                    m54310g(iM54469a3);
                } else {
                    AbstractC4791oc.m50452d("Cea708Decoder", "Invalid base command: " + iM54469a3);
                }
                z2 = true;
            }
        }
        if (z2) {
            this.f60761n = m54314l();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m54320r() {
        for (int i3 = 0; i3 < 8; i3++) {
            this.f60759l[i3].m54340h();
        }
    }

    @Override // com.applovin.impl.AbstractC4122a3, com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo45740a() {
        super.mo45740a();
    }

    @Override // com.applovin.impl.AbstractC4122a3, com.applovin.impl.InterfaceC4800ol
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo45741a(long j3) {
        super.mo45741a(j3);
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: a */
    protected void mo45742a(C4917rl c4917rl) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC4198b1.m46363a(c4917rl.f57078c);
        this.f60754g.m46082a(byteBuffer.array(), byteBuffer.limit());
        while (this.f60754g.m46076a() >= 3) {
            int iM46111w = this.f60754g.m46111w();
            int i3 = iM46111w & 3;
            boolean z2 = (iM46111w & 4) == 4;
            byte bM46111w = (byte) this.f60754g.m46111w();
            byte bM46111w2 = (byte) this.f60754g.m46111w();
            if (i3 == 2 || i3 == 3) {
                if (z2) {
                    if (i3 == 3) {
                        m54313k();
                        int i4 = (bM46111w & 192) >> 6;
                        int i5 = this.f60756i;
                        if (i5 != -1 && i4 != (i5 + 1) % 4) {
                            m54320r();
                            AbstractC4791oc.m50452d("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f60756i + " current=" + i4);
                        }
                        this.f60756i = i4;
                        int i6 = bM46111w & Utf8.REPLACEMENT_BYTE;
                        if (i6 == 0) {
                            i6 = 64;
                        }
                        c cVar = new c(i4, i6);
                        this.f60763p = cVar;
                        byte[] bArr = cVar.f60803c;
                        int i7 = cVar.f60804d;
                        cVar.f60804d = i7 + 1;
                        bArr[i7] = bM46111w2;
                    } else {
                        AbstractC4198b1.m46366a(i3 == 2);
                        c cVar2 = this.f60763p;
                        if (cVar2 == null) {
                            AbstractC4791oc.m50447b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f60803c;
                            int i8 = cVar2.f60804d;
                            bArr2[i8] = bM46111w;
                            cVar2.f60804d = i8 + 2;
                            bArr2[i8 + 1] = bM46111w2;
                        }
                    }
                    c cVar3 = this.f60763p;
                    if (cVar3.f60804d == (cVar3.f60802b * 2) - 1) {
                        m54313k();
                    }
                }
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4122a3, com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: b */
    public void mo45745b() {
        super.mo45745b();
        this.f60761n = null;
        this.f60762o = null;
        this.f60764q = 0;
        this.f60760m = this.f60759l[0];
        m54320r();
        this.f60763p = null;
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo45744a(C4917rl c4917rl) {
        super.mo45744a(c4917rl);
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: e */
    protected InterfaceC4763nl mo45749e() {
        List list = this.f60761n;
        this.f60762o = list;
        return new C4200b3((List) AbstractC4198b1.m46363a(list));
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ C4917rl mo45748d() {
        return super.mo45748d();
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ AbstractC5099sl mo45747c() {
        return super.mo45747c();
    }

    @Override // com.applovin.impl.AbstractC4122a3
    /* JADX INFO: renamed from: j */
    protected boolean mo45754j() {
        return this.f60761n != this.f60762o;
    }
}
