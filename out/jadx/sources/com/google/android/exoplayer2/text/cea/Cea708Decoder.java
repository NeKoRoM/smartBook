package com.google.android.exoplayer2.text.cea;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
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

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class Cea708Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f78886g = new ParsableByteArray();

    /* JADX INFO: renamed from: h */
    private final ParsableBitArray f78887h = new ParsableBitArray();

    /* JADX INFO: renamed from: i */
    private int f78888i = -1;

    /* JADX INFO: renamed from: j */
    private final boolean f78889j;

    /* JADX INFO: renamed from: k */
    private final int f78890k;

    /* JADX INFO: renamed from: l */
    private final CueInfoBuilder[] f78891l;

    /* JADX INFO: renamed from: m */
    private CueInfoBuilder f78892m;

    /* JADX INFO: renamed from: n */
    private List f78893n;

    /* JADX INFO: renamed from: o */
    private List f78894o;

    /* JADX INFO: renamed from: p */
    private DtvCcPacket f78895p;

    /* JADX INFO: renamed from: q */
    private int f78896q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    static final class Cea708CueInfo {

        /* JADX INFO: renamed from: c */
        private static final Comparator f78897c = new Comparator() { // from class: com.google.android.exoplayer2.text.cea.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Cea708Decoder.Cea708CueInfo.m72333c((Cea708Decoder.Cea708CueInfo) obj, (Cea708Decoder.Cea708CueInfo) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final Cue f78898a;

        /* JADX INFO: renamed from: b */
        public final int f78899b;

        public Cea708CueInfo(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, boolean z2, int i6, int i7) {
            Cue.Builder builderM72222n = new Cue.Builder().m72223o(charSequence).m72224p(alignment).m72216h(f3, i3).m72217i(i4).m72219k(f4).m72220l(i5).m72222n(f5);
            if (z2) {
                builderM72222n.m72227s(i6);
            }
            this.f78898a = builderM72222n.m72209a();
            this.f78899b = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ int m72333c(Cea708CueInfo cea708CueInfo, Cea708CueInfo cea708CueInfo2) {
            return Integer.compare(cea708CueInfo2.f78899b, cea708CueInfo.f78899b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CueInfoBuilder {

        /* JADX INFO: renamed from: A */
        private static final int[] f78900A;

        /* JADX INFO: renamed from: B */
        private static final int[] f78901B;

        /* JADX INFO: renamed from: C */
        private static final boolean[] f78902C;

        /* JADX INFO: renamed from: D */
        private static final int[] f78903D;

        /* JADX INFO: renamed from: E */
        private static final int[] f78904E;

        /* JADX INFO: renamed from: F */
        private static final int[] f78905F;

        /* JADX INFO: renamed from: G */
        private static final int[] f78906G;

        /* JADX INFO: renamed from: w */
        public static final int f78907w = m72335h(2, 2, 2, 0);

        /* JADX INFO: renamed from: x */
        public static final int f78908x;

        /* JADX INFO: renamed from: y */
        public static final int f78909y;

        /* JADX INFO: renamed from: z */
        private static final int[] f78910z;

        /* JADX INFO: renamed from: a */
        private final List f78911a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final SpannableStringBuilder f78912b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        private boolean f78913c;

        /* JADX INFO: renamed from: d */
        private boolean f78914d;

        /* JADX INFO: renamed from: e */
        private int f78915e;

        /* JADX INFO: renamed from: f */
        private boolean f78916f;

        /* JADX INFO: renamed from: g */
        private int f78917g;

        /* JADX INFO: renamed from: h */
        private int f78918h;

        /* JADX INFO: renamed from: i */
        private int f78919i;

        /* JADX INFO: renamed from: j */
        private int f78920j;

        /* JADX INFO: renamed from: k */
        private boolean f78921k;

        /* JADX INFO: renamed from: l */
        private int f78922l;

        /* JADX INFO: renamed from: m */
        private int f78923m;

        /* JADX INFO: renamed from: n */
        private int f78924n;

        /* JADX INFO: renamed from: o */
        private int f78925o;

        /* JADX INFO: renamed from: p */
        private int f78926p;

        /* JADX INFO: renamed from: q */
        private int f78927q;

        /* JADX INFO: renamed from: r */
        private int f78928r;

        /* JADX INFO: renamed from: s */
        private int f78929s;

        /* JADX INFO: renamed from: t */
        private int f78930t;

        /* JADX INFO: renamed from: u */
        private int f78931u;

        /* JADX INFO: renamed from: v */
        private int f78932v;

        static {
            int iM72335h = m72335h(0, 0, 0, 0);
            f78908x = iM72335h;
            int iM72335h2 = m72335h(0, 0, 0, 3);
            f78909y = iM72335h2;
            f78910z = new int[]{0, 0, 0, 0, 0, 2, 0};
            f78900A = new int[]{0, 0, 0, 0, 0, 0, 2};
            f78901B = new int[]{3, 3, 3, 3, 3, 3, 1};
            f78902C = new boolean[]{false, false, false, true, true, true, false};
            f78903D = new int[]{iM72335h, iM72335h2, iM72335h, iM72335h, iM72335h2, iM72335h, iM72335h};
            f78904E = new int[]{0, 1, 2, 3, 4, 3, 4};
            f78905F = new int[]{0, 0, 0, 0, 0, 3, 3};
            f78906G = new int[]{iM72335h, iM72335h, iM72335h, iM72335h, iM72335h, iM72335h2, iM72335h2};
        }

        public CueInfoBuilder() {
            m72345l();
        }

        /* JADX INFO: renamed from: g */
        public static int m72334g(int i3, int i4, int i5) {
            return m72335h(i3, i4, i5, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: h */
        public static int m72335h(int i3, int i4, int i5, int i6) {
            int i7;
            Assertions.m73584c(i3, 0, 4);
            Assertions.m73584c(i4, 0, 4);
            Assertions.m73584c(i5, 0, 4);
            Assertions.m73584c(i6, 0, 4);
            if (i6 == 0 || i6 == 1) {
                i7 = 255;
            } else if (i6 == 2) {
                i7 = 127;
            } else if (i6 != 3) {
                i7 = 255;
            } else {
                i7 = 0;
            }
            return Color.argb(i7, i3 > 1 ? 255 : 0, i4 > 1 ? 255 : 0, i5 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: a */
        public void m72336a(char c3) {
            if (c3 != '\n') {
                this.f78912b.append(c3);
                return;
            }
            this.f78911a.add(m72339d());
            this.f78912b.clear();
            if (this.f78926p != -1) {
                this.f78926p = 0;
            }
            if (this.f78927q != -1) {
                this.f78927q = 0;
            }
            if (this.f78928r != -1) {
                this.f78928r = 0;
            }
            if (this.f78930t != -1) {
                this.f78930t = 0;
            }
            while (true) {
                if ((!this.f78921k || this.f78911a.size() < this.f78920j) && this.f78911a.size() < 15) {
                    return;
                } else {
                    this.f78911a.remove(0);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m72337b() {
            int length = this.f78912b.length();
            if (length > 0) {
                this.f78912b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: c */
        public Cea708CueInfo m72338c() {
            Layout.Alignment alignment;
            float f3;
            float f4;
            if (m72343j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i3 = 0; i3 < this.f78911a.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f78911a.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m72339d());
            int i4 = this.f78922l;
            if (i4 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i4 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f78922l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f78916f) {
                f3 = this.f78918h / 99.0f;
                f4 = this.f78917g / 99.0f;
            } else {
                f3 = this.f78918h / 209.0f;
                f4 = this.f78917g / 74.0f;
            }
            float f5 = (f3 * 0.9f) + 0.05f;
            float f6 = (f4 * 0.9f) + 0.05f;
            int i5 = this.f78919i;
            return new Cea708CueInfo(spannableStringBuilder, alignment2, f6, 0, i5 / 3 == 0 ? 0 : i5 / 3 == 1 ? 1 : 2, f5, i5 % 3 == 0 ? 0 : i5 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f78925o != f78908x, this.f78925o, this.f78915e);
        }

        /* JADX INFO: renamed from: d */
        public SpannableString m72339d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f78912b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f78926p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f78926p, length, 33);
                }
                if (this.f78927q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f78927q, length, 33);
                }
                if (this.f78928r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f78929s), this.f78928r, length, 33);
                }
                if (this.f78930t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f78931u), this.f78930t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: e */
        public void m72340e() {
            this.f78911a.clear();
            this.f78912b.clear();
            this.f78926p = -1;
            this.f78927q = -1;
            this.f78928r = -1;
            this.f78930t = -1;
            this.f78932v = 0;
        }

        /* JADX INFO: renamed from: f */
        public void m72341f(boolean z2, boolean z3, boolean z4, int i3, boolean z5, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f78913c = true;
            this.f78914d = z2;
            this.f78921k = z3;
            this.f78915e = i3;
            this.f78916f = z5;
            this.f78917g = i4;
            this.f78918h = i5;
            this.f78919i = i8;
            int i11 = i6 + 1;
            if (this.f78920j != i11) {
                this.f78920j = i11;
                while (true) {
                    if ((!z3 || this.f78911a.size() < this.f78920j) && this.f78911a.size() < 15) {
                        break;
                    } else {
                        this.f78911a.remove(0);
                    }
                }
            }
            if (i9 != 0 && this.f78923m != i9) {
                this.f78923m = i9;
                int i12 = i9 - 1;
                m72350q(f78903D[i12], f78909y, f78902C[i12], 0, f78900A[i12], f78901B[i12], f78910z[i12]);
            }
            if (i10 == 0 || this.f78924n == i10) {
                return;
            }
            this.f78924n = i10;
            int i13 = i10 - 1;
            m72346m(0, 1, 1, false, false, f78905F[i13], f78904E[i13]);
            m72347n(f78907w, f78906G[i13], f78908x);
        }

        /* JADX INFO: renamed from: i */
        public boolean m72342i() {
            return this.f78913c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m72343j() {
            return !m72342i() || (this.f78911a.isEmpty() && this.f78912b.length() == 0);
        }

        /* JADX INFO: renamed from: k */
        public boolean m72344k() {
            return this.f78914d;
        }

        /* JADX INFO: renamed from: l */
        public void m72345l() {
            m72340e();
            this.f78913c = false;
            this.f78914d = false;
            this.f78915e = 4;
            this.f78916f = false;
            this.f78917g = 0;
            this.f78918h = 0;
            this.f78919i = 0;
            this.f78920j = 15;
            this.f78921k = true;
            this.f78922l = 0;
            this.f78923m = 0;
            this.f78924n = 0;
            int i3 = f78908x;
            this.f78925o = i3;
            this.f78929s = f78907w;
            this.f78931u = i3;
        }

        /* JADX INFO: renamed from: m */
        public void m72346m(int i3, int i4, int i5, boolean z2, boolean z3, int i6, int i7) {
            if (this.f78926p != -1) {
                if (!z2) {
                    this.f78912b.setSpan(new StyleSpan(2), this.f78926p, this.f78912b.length(), 33);
                    this.f78926p = -1;
                }
            } else if (z2) {
                this.f78926p = this.f78912b.length();
            }
            if (this.f78927q == -1) {
                if (z3) {
                    this.f78927q = this.f78912b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.f78912b.setSpan(new UnderlineSpan(), this.f78927q, this.f78912b.length(), 33);
                this.f78927q = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m72347n(int i3, int i4, int i5) {
            if (this.f78928r != -1 && this.f78929s != i3) {
                this.f78912b.setSpan(new ForegroundColorSpan(this.f78929s), this.f78928r, this.f78912b.length(), 33);
            }
            if (i3 != f78907w) {
                this.f78928r = this.f78912b.length();
                this.f78929s = i3;
            }
            if (this.f78930t != -1 && this.f78931u != i4) {
                this.f78912b.setSpan(new BackgroundColorSpan(this.f78931u), this.f78930t, this.f78912b.length(), 33);
            }
            if (i4 != f78908x) {
                this.f78930t = this.f78912b.length();
                this.f78931u = i4;
            }
        }

        /* JADX INFO: renamed from: o */
        public void m72348o(int i3, int i4) {
            if (this.f78932v != i3) {
                m72336a('\n');
            }
            this.f78932v = i3;
        }

        /* JADX INFO: renamed from: p */
        public void m72349p(boolean z2) {
            this.f78914d = z2;
        }

        /* JADX INFO: renamed from: q */
        public void m72350q(int i3, int i4, boolean z2, int i5, int i6, int i7, int i8) {
            this.f78925o = i3;
            this.f78922l = i8;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class DtvCcPacket {

        /* JADX INFO: renamed from: a */
        public final int f78933a;

        /* JADX INFO: renamed from: b */
        public final int f78934b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78935c;

        /* JADX INFO: renamed from: d */
        int f78936d = 0;

        public DtvCcPacket(int i3, int i4) {
            this.f78933a = i3;
            this.f78934b = i4;
            this.f78935c = new byte[(i4 * 2) - 1];
        }
    }

    public Cea708Decoder(int i3, List list) {
        this.f78890k = i3 == -1 ? 1 : i3;
        this.f78889j = list != null && CodecSpecificDataUtil.m73621i(list);
        this.f78891l = new CueInfoBuilder[8];
        for (int i4 = 0; i4 < 8; i4++) {
            this.f78891l[i4] = new CueInfoBuilder();
        }
        this.f78892m = this.f78891l[0];
    }

    /* JADX INFO: renamed from: A */
    private void m72314A() {
        for (int i3 = 0; i3 < 8; i3++) {
            this.f78891l[i3].m72345l();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m72315k() {
        if (this.f78895p == null) {
            return;
        }
        m72330z();
        this.f78895p = null;
    }

    /* JADX INFO: renamed from: l */
    private List m72316l() {
        Cea708CueInfo cea708CueInfoM72338c;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 8; i3++) {
            if (!this.f78891l[i3].m72343j() && this.f78891l[i3].m72344k() && (cea708CueInfoM72338c = this.f78891l[i3].m72338c()) != null) {
                arrayList.add(cea708CueInfoM72338c);
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.f78897c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList2.add(((Cea708CueInfo) arrayList.get(i4)).f78898a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: m */
    private void m72317m(int i3) {
        if (i3 != 0) {
            if (i3 == 3) {
                this.f78893n = m72316l();
            }
            if (i3 == 8) {
                this.f78892m.m72337b();
                return;
            }
            switch (i3) {
                case 12:
                    m72314A();
                    break;
                case 13:
                    this.f78892m.m72336a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i3 >= 17 && i3 <= 23) {
                        Log.m73742i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i3);
                        this.f78887h.m73827r(8);
                    } else if (i3 >= 24 && i3 <= 31) {
                        Log.m73742i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i3);
                        this.f78887h.m73827r(16);
                    } else {
                        Log.m73742i("Cea708Decoder", "Invalid C0 command: " + i3);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: n */
    private void m72318n(int i3) {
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
                if (this.f78896q != i5) {
                    this.f78896q = i5;
                    this.f78892m = this.f78891l[i5];
                }
                break;
            case 136:
                while (i4 <= 8) {
                    if (this.f78887h.m73816g()) {
                        this.f78891l[8 - i4].m72340e();
                    }
                    i4++;
                }
                break;
            case 137:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f78887h.m73816g()) {
                        this.f78891l[8 - i6].m72349p(true);
                    }
                }
                break;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                while (i4 <= 8) {
                    if (this.f78887h.m73816g()) {
                        this.f78891l[8 - i4].m72349p(false);
                    }
                    i4++;
                }
                break;
            case 139:
                for (int i7 = 1; i7 <= 8; i7++) {
                    if (this.f78887h.m73816g()) {
                        CueInfoBuilder cueInfoBuilder = this.f78891l[8 - i7];
                        cueInfoBuilder.m72349p(!cueInfoBuilder.m72344k());
                    }
                }
                break;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                while (i4 <= 8) {
                    if (this.f78887h.m73816g()) {
                        this.f78891l[8 - i4].m72345l();
                    }
                    i4++;
                }
                break;
            case 141:
                this.f78887h.m73827r(8);
                break;
            case 142:
                break;
            case 143:
                m72314A();
                break;
            case 144:
                if (this.f78892m.m72342i()) {
                    m72326v();
                } else {
                    this.f78887h.m73827r(16);
                }
                break;
            case 145:
                if (this.f78892m.m72342i()) {
                    m72327w();
                } else {
                    this.f78887h.m73827r(24);
                }
                break;
            case 146:
                if (this.f78892m.m72342i()) {
                    m72328x();
                } else {
                    this.f78887h.m73827r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
            default:
                Log.m73742i("Cea708Decoder", "Invalid C1 command: " + i3);
                break;
            case 151:
                if (this.f78892m.m72342i()) {
                    m72329y();
                } else {
                    this.f78887h.m73827r(32);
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
                m72321q(i8);
                if (this.f78896q != i8) {
                    this.f78896q = i8;
                    this.f78892m = this.f78891l[i8];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m72319o(int i3) {
        if (i3 <= 7) {
            return;
        }
        if (i3 <= 15) {
            this.f78887h.m73827r(8);
        } else if (i3 <= 23) {
            this.f78887h.m73827r(16);
        } else if (i3 <= 31) {
            this.f78887h.m73827r(24);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m72320p(int i3) {
        if (i3 <= 135) {
            this.f78887h.m73827r(32);
            return;
        }
        if (i3 <= 143) {
            this.f78887h.m73827r(40);
        } else if (i3 <= 159) {
            this.f78887h.m73827r(2);
            this.f78887h.m73827r(this.f78887h.m73817h(6) * 8);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m72321q(int i3) {
        CueInfoBuilder cueInfoBuilder = this.f78891l[i3];
        this.f78887h.m73827r(2);
        boolean zM73816g = this.f78887h.m73816g();
        boolean zM73816g2 = this.f78887h.m73816g();
        boolean zM73816g3 = this.f78887h.m73816g();
        int iM73817h = this.f78887h.m73817h(3);
        boolean zM73816g4 = this.f78887h.m73816g();
        int iM73817h2 = this.f78887h.m73817h(7);
        int iM73817h3 = this.f78887h.m73817h(8);
        int iM73817h4 = this.f78887h.m73817h(4);
        int iM73817h5 = this.f78887h.m73817h(4);
        this.f78887h.m73827r(2);
        int iM73817h6 = this.f78887h.m73817h(6);
        this.f78887h.m73827r(2);
        cueInfoBuilder.m72341f(zM73816g, zM73816g2, zM73816g3, iM73817h, zM73816g4, iM73817h2, iM73817h3, iM73817h5, iM73817h6, iM73817h4, this.f78887h.m73817h(3), this.f78887h.m73817h(3));
    }

    /* JADX INFO: renamed from: r */
    private void m72322r(int i3) {
        if (i3 == 127) {
            this.f78892m.m72336a((char) 9835);
        } else {
            this.f78892m.m72336a((char) (i3 & 255));
        }
    }

    /* JADX INFO: renamed from: s */
    private void m72323s(int i3) {
        this.f78892m.m72336a((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: t */
    private void m72324t(int i3) {
        if (i3 == 32) {
            this.f78892m.m72336a(' ');
        }
        if (i3 == 33) {
            this.f78892m.m72336a((char) 160);
            return;
        }
        if (i3 == 37) {
            this.f78892m.m72336a((char) 8230);
            return;
        }
        if (i3 == 42) {
            this.f78892m.m72336a((char) 352);
            return;
        }
        if (i3 == 44) {
            this.f78892m.m72336a((char) 338);
            return;
        }
        if (i3 == 63) {
            this.f78892m.m72336a((char) 376);
            return;
        }
        if (i3 == 57) {
            this.f78892m.m72336a((char) 8482);
            return;
        }
        if (i3 == 58) {
            this.f78892m.m72336a((char) 353);
            return;
        }
        if (i3 == 60) {
            this.f78892m.m72336a((char) 339);
            return;
        }
        if (i3 == 61) {
            this.f78892m.m72336a((char) 8480);
            return;
        }
        switch (i3) {
            case 48:
                this.f78892m.m72336a((char) 9608);
                break;
            case 49:
                this.f78892m.m72336a((char) 8216);
                break;
            case 50:
                this.f78892m.m72336a((char) 8217);
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                this.f78892m.m72336a((char) 8220);
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                this.f78892m.m72336a((char) 8221);
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                this.f78892m.m72336a((char) 8226);
                break;
            default:
                switch (i3) {
                    case 118:
                        this.f78892m.m72336a((char) 8539);
                        break;
                    case 119:
                        this.f78892m.m72336a((char) 8540);
                        break;
                    case 120:
                        this.f78892m.m72336a((char) 8541);
                        break;
                    case 121:
                        this.f78892m.m72336a((char) 8542);
                        break;
                    case 122:
                        this.f78892m.m72336a((char) 9474);
                        break;
                    case 123:
                        this.f78892m.m72336a((char) 9488);
                        break;
                    case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                        this.f78892m.m72336a((char) 9492);
                        break;
                    case 125:
                        this.f78892m.m72336a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f78892m.m72336a((char) 9496);
                        break;
                    case 127:
                        this.f78892m.m72336a((char) 9484);
                        break;
                    default:
                        Log.m73742i("Cea708Decoder", "Invalid G2 character: " + i3);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m72325u(int i3) {
        if (i3 == 160) {
            this.f78892m.m72336a((char) 13252);
            return;
        }
        Log.m73742i("Cea708Decoder", "Invalid G3 character: " + i3);
        this.f78892m.m72336a('_');
    }

    /* JADX INFO: renamed from: v */
    private void m72326v() {
        this.f78892m.m72346m(this.f78887h.m73817h(4), this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73816g(), this.f78887h.m73816g(), this.f78887h.m73817h(3), this.f78887h.m73817h(3));
    }

    /* JADX INFO: renamed from: w */
    private void m72327w() {
        int iM72335h = CueInfoBuilder.m72335h(this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2));
        int iM72335h2 = CueInfoBuilder.m72335h(this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2));
        this.f78887h.m73827r(2);
        this.f78892m.m72347n(iM72335h, iM72335h2, CueInfoBuilder.m72334g(this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2)));
    }

    /* JADX INFO: renamed from: x */
    private void m72328x() {
        this.f78887h.m73827r(4);
        int iM73817h = this.f78887h.m73817h(4);
        this.f78887h.m73827r(2);
        this.f78892m.m72348o(iM73817h, this.f78887h.m73817h(6));
    }

    /* JADX INFO: renamed from: y */
    private void m72329y() {
        int iM72335h = CueInfoBuilder.m72335h(this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2));
        int iM73817h = this.f78887h.m73817h(2);
        int iM72334g = CueInfoBuilder.m72334g(this.f78887h.m73817h(2), this.f78887h.m73817h(2), this.f78887h.m73817h(2));
        if (this.f78887h.m73816g()) {
            iM73817h |= 4;
        }
        boolean zM73816g = this.f78887h.m73816g();
        int iM73817h2 = this.f78887h.m73817h(2);
        int iM73817h3 = this.f78887h.m73817h(2);
        int iM73817h4 = this.f78887h.m73817h(2);
        this.f78887h.m73827r(8);
        this.f78892m.m72350q(iM72335h, iM72334g, zM73816g, iM73817h, iM73817h2, iM73817h3, iM73817h4);
    }

    /* JADX INFO: renamed from: z */
    private void m72330z() {
        DtvCcPacket dtvCcPacket = this.f78895p;
        if (dtvCcPacket.f78936d != (dtvCcPacket.f78934b * 2) - 1) {
            Log.m73735b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f78895p.f78934b * 2) - 1) + ", but current index is " + this.f78895p.f78936d + " (sequence number " + this.f78895p.f78933a + ");");
        }
        ParsableBitArray parsableBitArray = this.f78887h;
        DtvCcPacket dtvCcPacket2 = this.f78895p;
        parsableBitArray.m73824o(dtvCcPacket2.f78935c, dtvCcPacket2.f78936d);
        boolean z2 = false;
        while (this.f78887h.m73811b() > 0) {
            int iM73817h = this.f78887h.m73817h(3);
            int iM73817h2 = this.f78887h.m73817h(5);
            if (iM73817h == 7) {
                this.f78887h.m73827r(2);
                iM73817h = this.f78887h.m73817h(6);
                if (iM73817h < 7) {
                    Log.m73742i("Cea708Decoder", "Invalid extended service number: " + iM73817h);
                }
            }
            if (iM73817h2 == 0) {
                if (iM73817h == 0) {
                    break;
                }
                Log.m73742i("Cea708Decoder", "serviceNumber is non-zero (" + iM73817h + ") when blockSize is 0");
                break;
            }
            if (iM73817h != this.f78890k) {
                this.f78887h.m73828s(iM73817h2);
            } else {
                int iM73814e = this.f78887h.m73814e() + (iM73817h2 * 8);
                while (this.f78887h.m73814e() < iM73814e) {
                    int iM73817h3 = this.f78887h.m73817h(8);
                    if (iM73817h3 == 16) {
                        int iM73817h4 = this.f78887h.m73817h(8);
                        if (iM73817h4 <= 31) {
                            m72319o(iM73817h4);
                        } else {
                            if (iM73817h4 <= 127) {
                                m72324t(iM73817h4);
                            } else if (iM73817h4 <= 159) {
                                m72320p(iM73817h4);
                            } else if (iM73817h4 <= 255) {
                                m72325u(iM73817h4);
                            } else {
                                Log.m73742i("Cea708Decoder", "Invalid extended command: " + iM73817h4);
                            }
                            z2 = true;
                        }
                    } else if (iM73817h3 <= 31) {
                        m72317m(iM73817h3);
                    } else {
                        if (iM73817h3 <= 127) {
                            m72322r(iM73817h3);
                        } else if (iM73817h3 <= 159) {
                            m72318n(iM73817h3);
                        } else if (iM73817h3 <= 255) {
                            m72323s(iM73817h3);
                        } else {
                            Log.m73742i("Cea708Decoder", "Invalid base command: " + iM73817h3);
                        }
                        z2 = true;
                    }
                }
            }
        }
        if (z2) {
            this.f78893n = m72316l();
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: a */
    protected Subtitle mo72291a() {
        List list = this.f78893n;
        this.f78894o = list;
        return new CeaSubtitle((List) Assertions.m73586e(list));
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: b */
    protected void mo72292b(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m73586e(subtitleInputBuffer.f75032f);
        this.f78886g.m73851S(byteBuffer.array(), byteBuffer.limit());
        while (this.f78886g.m73855a() >= 3) {
            int iM73840H = this.f78886g.m73840H();
            int i3 = iM73840H & 3;
            boolean z2 = (iM73840H & 4) == 4;
            byte bM73840H = (byte) this.f78886g.m73840H();
            byte bM73840H2 = (byte) this.f78886g.m73840H();
            if (i3 == 2 || i3 == 3) {
                if (z2) {
                    if (i3 == 3) {
                        m72315k();
                        int i4 = (bM73840H & 192) >> 6;
                        int i5 = this.f78888i;
                        if (i5 != -1 && i4 != (i5 + 1) % 4) {
                            m72314A();
                            Log.m73742i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f78888i + " current=" + i4);
                        }
                        this.f78888i = i4;
                        int i6 = bM73840H & Utf8.REPLACEMENT_BYTE;
                        if (i6 == 0) {
                            i6 = 64;
                        }
                        DtvCcPacket dtvCcPacket = new DtvCcPacket(i4, i6);
                        this.f78895p = dtvCcPacket;
                        byte[] bArr = dtvCcPacket.f78935c;
                        int i7 = dtvCcPacket.f78936d;
                        dtvCcPacket.f78936d = i7 + 1;
                        bArr[i7] = bM73840H2;
                    } else {
                        Assertions.m73582a(i3 == 2);
                        DtvCcPacket dtvCcPacket2 = this.f78895p;
                        if (dtvCcPacket2 == null) {
                            Log.m73736c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = dtvCcPacket2.f78935c;
                            int i8 = dtvCcPacket2.f78936d;
                            int i9 = i8 + 1;
                            dtvCcPacket2.f78936d = i9;
                            bArr2[i8] = bM73840H;
                            dtvCcPacket2.f78936d = i8 + 2;
                            bArr2[i9] = bM73840H2;
                        }
                    }
                    DtvCcPacket dtvCcPacket3 = this.f78895p;
                    if (dtvCcPacket3.f78936d == (dtvCcPacket3.f78934b * 2) - 1) {
                        m72315k();
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() {
        return super.dequeueInputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() {
        return super.dequeueOutputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.f78893n = null;
        this.f78894o = null;
        this.f78896q = 0;
        this.f78892m = this.f78891l[0];
        m72314A();
        this.f78895p = null;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: g */
    protected boolean mo72295g() {
        return this.f78893n != this.f78894o;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j3) {
        super.setPositionUs(j3);
    }
}
