package androidx.media3.extractor.text.cea;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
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

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Cea708Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f44907g = new ParsableByteArray();

    /* JADX INFO: renamed from: h */
    private final ParsableBitArray f44908h = new ParsableBitArray();

    /* JADX INFO: renamed from: i */
    private int f44909i = -1;

    /* JADX INFO: renamed from: j */
    private final boolean f44910j;

    /* JADX INFO: renamed from: k */
    private final int f44911k;

    /* JADX INFO: renamed from: l */
    private final CueInfoBuilder[] f44912l;

    /* JADX INFO: renamed from: m */
    private CueInfoBuilder f44913m;

    /* JADX INFO: renamed from: n */
    private List f44914n;

    /* JADX INFO: renamed from: o */
    private List f44915o;

    /* JADX INFO: renamed from: p */
    private DtvCcPacket f44916p;

    /* JADX INFO: renamed from: q */
    private int f44917q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    static final class Cea708CueInfo {

        /* JADX INFO: renamed from: c */
        private static final Comparator f44918c = new Comparator() { // from class: androidx.media3.extractor.text.cea.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Cea708Decoder.Cea708CueInfo.m37998c((Cea708Decoder.Cea708CueInfo) obj, (Cea708Decoder.Cea708CueInfo) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final Cue f44919a;

        /* JADX INFO: renamed from: b */
        public final int f44920b;

        public Cea708CueInfo(CharSequence charSequence, Layout.Alignment alignment, float f3, int i3, int i4, float f4, int i5, float f5, boolean z2, int i6, int i7) {
            Cue.Builder builderM32630n = new Cue.Builder().m32631o(charSequence).m32632p(alignment).m32624h(f3, i3).m32625i(i4).m32627k(f4).m32628l(i5).m32630n(f5);
            if (z2) {
                builderM32630n.m32635s(i6);
            }
            this.f44919a = builderM32630n.m32617a();
            this.f44920b = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ int m37998c(Cea708CueInfo cea708CueInfo, Cea708CueInfo cea708CueInfo2) {
            return Integer.compare(cea708CueInfo2.f44920b, cea708CueInfo.f44920b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CueInfoBuilder {

        /* JADX INFO: renamed from: A */
        private static final int[] f44921A;

        /* JADX INFO: renamed from: B */
        private static final int[] f44922B;

        /* JADX INFO: renamed from: C */
        private static final boolean[] f44923C;

        /* JADX INFO: renamed from: D */
        private static final int[] f44924D;

        /* JADX INFO: renamed from: E */
        private static final int[] f44925E;

        /* JADX INFO: renamed from: F */
        private static final int[] f44926F;

        /* JADX INFO: renamed from: G */
        private static final int[] f44927G;

        /* JADX INFO: renamed from: w */
        public static final int f44928w = m38000h(2, 2, 2, 0);

        /* JADX INFO: renamed from: x */
        public static final int f44929x;

        /* JADX INFO: renamed from: y */
        public static final int f44930y;

        /* JADX INFO: renamed from: z */
        private static final int[] f44931z;

        /* JADX INFO: renamed from: a */
        private final List f44932a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final SpannableStringBuilder f44933b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        private boolean f44934c;

        /* JADX INFO: renamed from: d */
        private boolean f44935d;

        /* JADX INFO: renamed from: e */
        private int f44936e;

        /* JADX INFO: renamed from: f */
        private boolean f44937f;

        /* JADX INFO: renamed from: g */
        private int f44938g;

        /* JADX INFO: renamed from: h */
        private int f44939h;

        /* JADX INFO: renamed from: i */
        private int f44940i;

        /* JADX INFO: renamed from: j */
        private int f44941j;

        /* JADX INFO: renamed from: k */
        private boolean f44942k;

        /* JADX INFO: renamed from: l */
        private int f44943l;

        /* JADX INFO: renamed from: m */
        private int f44944m;

        /* JADX INFO: renamed from: n */
        private int f44945n;

        /* JADX INFO: renamed from: o */
        private int f44946o;

        /* JADX INFO: renamed from: p */
        private int f44947p;

        /* JADX INFO: renamed from: q */
        private int f44948q;

        /* JADX INFO: renamed from: r */
        private int f44949r;

        /* JADX INFO: renamed from: s */
        private int f44950s;

        /* JADX INFO: renamed from: t */
        private int f44951t;

        /* JADX INFO: renamed from: u */
        private int f44952u;

        /* JADX INFO: renamed from: v */
        private int f44953v;

        static {
            int iM38000h = m38000h(0, 0, 0, 0);
            f44929x = iM38000h;
            int iM38000h2 = m38000h(0, 0, 0, 3);
            f44930y = iM38000h2;
            f44931z = new int[]{0, 0, 0, 0, 0, 2, 0};
            f44921A = new int[]{0, 0, 0, 0, 0, 0, 2};
            f44922B = new int[]{3, 3, 3, 3, 3, 3, 1};
            f44923C = new boolean[]{false, false, false, true, true, true, false};
            f44924D = new int[]{iM38000h, iM38000h2, iM38000h, iM38000h, iM38000h2, iM38000h, iM38000h};
            f44925E = new int[]{0, 1, 2, 3, 4, 3, 4};
            f44926F = new int[]{0, 0, 0, 0, 0, 3, 3};
            f44927G = new int[]{iM38000h, iM38000h, iM38000h, iM38000h, iM38000h, iM38000h2, iM38000h2};
        }

        public CueInfoBuilder() {
            m38010l();
        }

        /* JADX INFO: renamed from: g */
        public static int m37999g(int i3, int i4, int i5) {
            return m38000h(i3, i4, i5, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: h */
        public static int m38000h(int i3, int i4, int i5, int i6) {
            int i7;
            Assertions.m32642c(i3, 0, 4);
            Assertions.m32642c(i4, 0, 4);
            Assertions.m32642c(i5, 0, 4);
            Assertions.m32642c(i6, 0, 4);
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
        public void m38001a(char c3) {
            if (c3 != '\n') {
                this.f44933b.append(c3);
                return;
            }
            this.f44932a.add(m38004d());
            this.f44933b.clear();
            if (this.f44947p != -1) {
                this.f44947p = 0;
            }
            if (this.f44948q != -1) {
                this.f44948q = 0;
            }
            if (this.f44949r != -1) {
                this.f44949r = 0;
            }
            if (this.f44951t != -1) {
                this.f44951t = 0;
            }
            while (true) {
                if ((!this.f44942k || this.f44932a.size() < this.f44941j) && this.f44932a.size() < 15) {
                    return;
                } else {
                    this.f44932a.remove(0);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m38002b() {
            int length = this.f44933b.length();
            if (length > 0) {
                this.f44933b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: c */
        public Cea708CueInfo m38003c() {
            Layout.Alignment alignment;
            float f3;
            float f4;
            if (m38008j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i3 = 0; i3 < this.f44932a.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f44932a.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m38004d());
            int i4 = this.f44943l;
            if (i4 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i4 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f44943l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f44937f) {
                f3 = this.f44939h / 99.0f;
                f4 = this.f44938g / 99.0f;
            } else {
                f3 = this.f44939h / 209.0f;
                f4 = this.f44938g / 74.0f;
            }
            float f5 = (f3 * 0.9f) + 0.05f;
            float f6 = (f4 * 0.9f) + 0.05f;
            int i5 = this.f44940i;
            return new Cea708CueInfo(spannableStringBuilder, alignment2, f6, 0, i5 / 3 == 0 ? 0 : i5 / 3 == 1 ? 1 : 2, f5, i5 % 3 == 0 ? 0 : i5 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f44946o != f44929x, this.f44946o, this.f44936e);
        }

        /* JADX INFO: renamed from: d */
        public SpannableString m38004d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f44933b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f44947p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f44947p, length, 33);
                }
                if (this.f44948q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f44948q, length, 33);
                }
                if (this.f44949r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f44950s), this.f44949r, length, 33);
                }
                if (this.f44951t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f44952u), this.f44951t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: e */
        public void m38005e() {
            this.f44932a.clear();
            this.f44933b.clear();
            this.f44947p = -1;
            this.f44948q = -1;
            this.f44949r = -1;
            this.f44951t = -1;
            this.f44953v = 0;
        }

        /* JADX INFO: renamed from: f */
        public void m38006f(boolean z2, boolean z3, boolean z4, int i3, boolean z5, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f44934c = true;
            this.f44935d = z2;
            this.f44942k = z3;
            this.f44936e = i3;
            this.f44937f = z5;
            this.f44938g = i4;
            this.f44939h = i5;
            this.f44940i = i8;
            int i11 = i6 + 1;
            if (this.f44941j != i11) {
                this.f44941j = i11;
                while (true) {
                    if ((!z3 || this.f44932a.size() < this.f44941j) && this.f44932a.size() < 15) {
                        break;
                    } else {
                        this.f44932a.remove(0);
                    }
                }
            }
            if (i9 != 0 && this.f44944m != i9) {
                this.f44944m = i9;
                int i12 = i9 - 1;
                m38015q(f44924D[i12], f44930y, f44923C[i12], 0, f44921A[i12], f44922B[i12], f44931z[i12]);
            }
            if (i10 == 0 || this.f44945n == i10) {
                return;
            }
            this.f44945n = i10;
            int i13 = i10 - 1;
            m38011m(0, 1, 1, false, false, f44926F[i13], f44925E[i13]);
            m38012n(f44928w, f44927G[i13], f44929x);
        }

        /* JADX INFO: renamed from: i */
        public boolean m38007i() {
            return this.f44934c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m38008j() {
            return !m38007i() || (this.f44932a.isEmpty() && this.f44933b.length() == 0);
        }

        /* JADX INFO: renamed from: k */
        public boolean m38009k() {
            return this.f44935d;
        }

        /* JADX INFO: renamed from: l */
        public void m38010l() {
            m38005e();
            this.f44934c = false;
            this.f44935d = false;
            this.f44936e = 4;
            this.f44937f = false;
            this.f44938g = 0;
            this.f44939h = 0;
            this.f44940i = 0;
            this.f44941j = 15;
            this.f44942k = true;
            this.f44943l = 0;
            this.f44944m = 0;
            this.f44945n = 0;
            int i3 = f44929x;
            this.f44946o = i3;
            this.f44950s = f44928w;
            this.f44952u = i3;
        }

        /* JADX INFO: renamed from: m */
        public void m38011m(int i3, int i4, int i5, boolean z2, boolean z3, int i6, int i7) {
            if (this.f44947p != -1) {
                if (!z2) {
                    this.f44933b.setSpan(new StyleSpan(2), this.f44947p, this.f44933b.length(), 33);
                    this.f44947p = -1;
                }
            } else if (z2) {
                this.f44947p = this.f44933b.length();
            }
            if (this.f44948q == -1) {
                if (z3) {
                    this.f44948q = this.f44933b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.f44933b.setSpan(new UnderlineSpan(), this.f44948q, this.f44933b.length(), 33);
                this.f44948q = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m38012n(int i3, int i4, int i5) {
            if (this.f44949r != -1 && this.f44950s != i3) {
                this.f44933b.setSpan(new ForegroundColorSpan(this.f44950s), this.f44949r, this.f44933b.length(), 33);
            }
            if (i3 != f44928w) {
                this.f44949r = this.f44933b.length();
                this.f44950s = i3;
            }
            if (this.f44951t != -1 && this.f44952u != i4) {
                this.f44933b.setSpan(new BackgroundColorSpan(this.f44952u), this.f44951t, this.f44933b.length(), 33);
            }
            if (i4 != f44929x) {
                this.f44951t = this.f44933b.length();
                this.f44952u = i4;
            }
        }

        /* JADX INFO: renamed from: o */
        public void m38013o(int i3, int i4) {
            if (this.f44953v != i3) {
                m38001a('\n');
            }
            this.f44953v = i3;
        }

        /* JADX INFO: renamed from: p */
        public void m38014p(boolean z2) {
            this.f44935d = z2;
        }

        /* JADX INFO: renamed from: q */
        public void m38015q(int i3, int i4, boolean z2, int i5, int i6, int i7, int i8) {
            this.f44946o = i3;
            this.f44943l = i8;
        }
    }

    private static final class DtvCcPacket {

        /* JADX INFO: renamed from: a */
        public final int f44954a;

        /* JADX INFO: renamed from: b */
        public final int f44955b;

        /* JADX INFO: renamed from: c */
        public final byte[] f44956c;

        /* JADX INFO: renamed from: d */
        int f44957d = 0;

        public DtvCcPacket(int i3, int i4) {
            this.f44954a = i3;
            this.f44955b = i4;
            this.f44956c = new byte[(i4 * 2) - 1];
        }
    }

    public Cea708Decoder(int i3, List list) {
        this.f44911k = i3 == -1 ? 1 : i3;
        this.f44910j = list != null && CodecSpecificDataUtil.m32676f(list);
        this.f44912l = new CueInfoBuilder[8];
        for (int i4 = 0; i4 < 8; i4++) {
            this.f44912l[i4] = new CueInfoBuilder();
        }
        this.f44913m = this.f44912l[0];
    }

    /* JADX INFO: renamed from: A */
    private void m37979A() {
        int iM38000h = CueInfoBuilder.m38000h(this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2));
        int iM32816h = this.f44908h.m32816h(2);
        int iM37999g = CueInfoBuilder.m37999g(this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2));
        if (this.f44908h.m32815g()) {
            iM32816h |= 4;
        }
        boolean zM32815g = this.f44908h.m32815g();
        int iM32816h2 = this.f44908h.m32816h(2);
        int iM32816h3 = this.f44908h.m32816h(2);
        int iM32816h4 = this.f44908h.m32816h(2);
        this.f44908h.m32826r(8);
        this.f44913m.m38015q(iM38000h, iM37999g, zM32815g, iM32816h, iM32816h2, iM32816h3, iM32816h4);
    }

    /* JADX INFO: renamed from: B */
    private void m37980B() {
        DtvCcPacket dtvCcPacket = this.f44916p;
        if (dtvCcPacket.f44957d != (dtvCcPacket.f44955b * 2) - 1) {
            Log.m32760b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f44916p.f44955b * 2) - 1) + ", but current index is " + this.f44916p.f44957d + " (sequence number " + this.f44916p.f44954a + ");");
        }
        ParsableBitArray parsableBitArray = this.f44908h;
        DtvCcPacket dtvCcPacket2 = this.f44916p;
        parsableBitArray.m32823o(dtvCcPacket2.f44956c, dtvCcPacket2.f44957d);
        boolean z2 = false;
        while (this.f44908h.m32810b() > 0) {
            int iM32816h = this.f44908h.m32816h(3);
            int iM32816h2 = this.f44908h.m32816h(5);
            if (iM32816h == 7) {
                this.f44908h.m32826r(2);
                iM32816h = this.f44908h.m32816h(6);
                if (iM32816h < 7) {
                    Log.m32767i("Cea708Decoder", "Invalid extended service number: " + iM32816h);
                }
            }
            if (iM32816h2 == 0) {
                if (iM32816h == 0) {
                    break;
                }
                Log.m32767i("Cea708Decoder", "serviceNumber is non-zero (" + iM32816h + ") when blockSize is 0");
                break;
            }
            if (iM32816h != this.f44911k) {
                this.f44908h.m32827s(iM32816h2);
            } else {
                int iM32813e = this.f44908h.m32813e() + (iM32816h2 * 8);
                while (this.f44908h.m32813e() < iM32813e) {
                    int iM32816h3 = this.f44908h.m32816h(8);
                    if (iM32816h3 == 16) {
                        int iM32816h4 = this.f44908h.m32816h(8);
                        if (iM32816h4 <= 31) {
                            m37986q(iM32816h4);
                        } else {
                            if (iM32816h4 <= 127) {
                                m37991v(iM32816h4);
                            } else if (iM32816h4 <= 159) {
                                m37987r(iM32816h4);
                            } else if (iM32816h4 <= 255) {
                                m37992w(iM32816h4);
                            } else {
                                Log.m32767i("Cea708Decoder", "Invalid extended command: " + iM32816h4);
                            }
                            z2 = true;
                        }
                    } else if (iM32816h3 <= 31) {
                        m37984o(iM32816h3);
                    } else {
                        if (iM32816h3 <= 127) {
                            m37989t(iM32816h3);
                        } else if (iM32816h3 <= 159) {
                            m37985p(iM32816h3);
                        } else if (iM32816h3 <= 255) {
                            m37990u(iM32816h3);
                        } else {
                            Log.m32767i("Cea708Decoder", "Invalid base command: " + iM32816h3);
                        }
                        z2 = true;
                    }
                }
            }
        }
        if (z2) {
            this.f44914n = m37983n();
        }
    }

    /* JADX INFO: renamed from: C */
    private void m37981C() {
        for (int i3 = 0; i3 < 8; i3++) {
            this.f44912l[i3].m38010l();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m37982m() {
        if (this.f44916p == null) {
            return;
        }
        m37980B();
        this.f44916p = null;
    }

    /* JADX INFO: renamed from: n */
    private List m37983n() {
        Cea708CueInfo cea708CueInfoM38003c;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 8; i3++) {
            if (!this.f44912l[i3].m38008j() && this.f44912l[i3].m38009k() && (cea708CueInfoM38003c = this.f44912l[i3].m38003c()) != null) {
                arrayList.add(cea708CueInfoM38003c);
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.f44918c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList2.add(((Cea708CueInfo) arrayList.get(i4)).f44919a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: o */
    private void m37984o(int i3) {
        if (i3 != 0) {
            if (i3 == 3) {
                this.f44914n = m37983n();
            }
            if (i3 == 8) {
                this.f44913m.m38002b();
                return;
            }
            switch (i3) {
                case 12:
                    m37981C();
                    break;
                case 13:
                    this.f44913m.m38001a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i3 >= 17 && i3 <= 23) {
                        Log.m32767i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i3);
                        this.f44908h.m32826r(8);
                    } else if (i3 >= 24 && i3 <= 31) {
                        Log.m32767i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i3);
                        this.f44908h.m32826r(16);
                    } else {
                        Log.m32767i("Cea708Decoder", "Invalid C0 command: " + i3);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: p */
    private void m37985p(int i3) {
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
                if (this.f44917q != i5) {
                    this.f44917q = i5;
                    this.f44913m = this.f44912l[i5];
                }
                break;
            case 136:
                while (i4 <= 8) {
                    if (this.f44908h.m32815g()) {
                        this.f44912l[8 - i4].m38005e();
                    }
                    i4++;
                }
                break;
            case 137:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f44908h.m32815g()) {
                        this.f44912l[8 - i6].m38014p(true);
                    }
                }
                break;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                while (i4 <= 8) {
                    if (this.f44908h.m32815g()) {
                        this.f44912l[8 - i4].m38014p(false);
                    }
                    i4++;
                }
                break;
            case 139:
                for (int i7 = 1; i7 <= 8; i7++) {
                    if (this.f44908h.m32815g()) {
                        CueInfoBuilder cueInfoBuilder = this.f44912l[8 - i7];
                        cueInfoBuilder.m38014p(!cueInfoBuilder.m38009k());
                    }
                }
                break;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                while (i4 <= 8) {
                    if (this.f44908h.m32815g()) {
                        this.f44912l[8 - i4].m38010l();
                    }
                    i4++;
                }
                break;
            case 141:
                this.f44908h.m32826r(8);
                break;
            case 142:
                break;
            case 143:
                m37981C();
                break;
            case 144:
                if (this.f44913m.m38007i()) {
                    m37993x();
                } else {
                    this.f44908h.m32826r(16);
                }
                break;
            case 145:
                if (this.f44913m.m38007i()) {
                    m37994y();
                } else {
                    this.f44908h.m32826r(24);
                }
                break;
            case 146:
                if (this.f44913m.m38007i()) {
                    m37995z();
                } else {
                    this.f44908h.m32826r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
            default:
                Log.m32767i("Cea708Decoder", "Invalid C1 command: " + i3);
                break;
            case 151:
                if (this.f44913m.m38007i()) {
                    m37979A();
                } else {
                    this.f44908h.m32826r(32);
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
                m37988s(i8);
                if (this.f44917q != i8) {
                    this.f44917q = i8;
                    this.f44913m = this.f44912l[i8];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m37986q(int i3) {
        if (i3 <= 7) {
            return;
        }
        if (i3 <= 15) {
            this.f44908h.m32826r(8);
        } else if (i3 <= 23) {
            this.f44908h.m32826r(16);
        } else if (i3 <= 31) {
            this.f44908h.m32826r(24);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m37987r(int i3) {
        if (i3 <= 135) {
            this.f44908h.m32826r(32);
            return;
        }
        if (i3 <= 143) {
            this.f44908h.m32826r(40);
        } else if (i3 <= 159) {
            this.f44908h.m32826r(2);
            this.f44908h.m32826r(this.f44908h.m32816h(6) * 8);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m37988s(int i3) {
        CueInfoBuilder cueInfoBuilder = this.f44912l[i3];
        this.f44908h.m32826r(2);
        boolean zM32815g = this.f44908h.m32815g();
        boolean zM32815g2 = this.f44908h.m32815g();
        boolean zM32815g3 = this.f44908h.m32815g();
        int iM32816h = this.f44908h.m32816h(3);
        boolean zM32815g4 = this.f44908h.m32815g();
        int iM32816h2 = this.f44908h.m32816h(7);
        int iM32816h3 = this.f44908h.m32816h(8);
        int iM32816h4 = this.f44908h.m32816h(4);
        int iM32816h5 = this.f44908h.m32816h(4);
        this.f44908h.m32826r(2);
        int iM32816h6 = this.f44908h.m32816h(6);
        this.f44908h.m32826r(2);
        cueInfoBuilder.m38006f(zM32815g, zM32815g2, zM32815g3, iM32816h, zM32815g4, iM32816h2, iM32816h3, iM32816h5, iM32816h6, iM32816h4, this.f44908h.m32816h(3), this.f44908h.m32816h(3));
    }

    /* JADX INFO: renamed from: t */
    private void m37989t(int i3) {
        if (i3 == 127) {
            this.f44913m.m38001a((char) 9835);
        } else {
            this.f44913m.m38001a((char) (i3 & 255));
        }
    }

    /* JADX INFO: renamed from: u */
    private void m37990u(int i3) {
        this.f44913m.m38001a((char) (i3 & 255));
    }

    /* JADX INFO: renamed from: v */
    private void m37991v(int i3) {
        if (i3 == 32) {
            this.f44913m.m38001a(' ');
        }
        if (i3 == 33) {
            this.f44913m.m38001a((char) 160);
            return;
        }
        if (i3 == 37) {
            this.f44913m.m38001a((char) 8230);
            return;
        }
        if (i3 == 42) {
            this.f44913m.m38001a((char) 352);
            return;
        }
        if (i3 == 44) {
            this.f44913m.m38001a((char) 338);
            return;
        }
        if (i3 == 63) {
            this.f44913m.m38001a((char) 376);
            return;
        }
        if (i3 == 57) {
            this.f44913m.m38001a((char) 8482);
            return;
        }
        if (i3 == 58) {
            this.f44913m.m38001a((char) 353);
            return;
        }
        if (i3 == 60) {
            this.f44913m.m38001a((char) 339);
            return;
        }
        if (i3 == 61) {
            this.f44913m.m38001a((char) 8480);
            return;
        }
        switch (i3) {
            case 48:
                this.f44913m.m38001a((char) 9608);
                break;
            case 49:
                this.f44913m.m38001a((char) 8216);
                break;
            case 50:
                this.f44913m.m38001a((char) 8217);
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                this.f44913m.m38001a((char) 8220);
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                this.f44913m.m38001a((char) 8221);
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                this.f44913m.m38001a((char) 8226);
                break;
            default:
                switch (i3) {
                    case 118:
                        this.f44913m.m38001a((char) 8539);
                        break;
                    case 119:
                        this.f44913m.m38001a((char) 8540);
                        break;
                    case 120:
                        this.f44913m.m38001a((char) 8541);
                        break;
                    case 121:
                        this.f44913m.m38001a((char) 8542);
                        break;
                    case 122:
                        this.f44913m.m38001a((char) 9474);
                        break;
                    case 123:
                        this.f44913m.m38001a((char) 9488);
                        break;
                    case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                        this.f44913m.m38001a((char) 9492);
                        break;
                    case 125:
                        this.f44913m.m38001a((char) 9472);
                        break;
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        this.f44913m.m38001a((char) 9496);
                        break;
                    case 127:
                        this.f44913m.m38001a((char) 9484);
                        break;
                    default:
                        Log.m32767i("Cea708Decoder", "Invalid G2 character: " + i3);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m37992w(int i3) {
        if (i3 == 160) {
            this.f44913m.m38001a((char) 13252);
            return;
        }
        Log.m32767i("Cea708Decoder", "Invalid G3 character: " + i3);
        this.f44913m.m38001a('_');
    }

    /* JADX INFO: renamed from: x */
    private void m37993x() {
        this.f44913m.m38011m(this.f44908h.m32816h(4), this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32815g(), this.f44908h.m32815g(), this.f44908h.m32816h(3), this.f44908h.m32816h(3));
    }

    /* JADX INFO: renamed from: y */
    private void m37994y() {
        int iM38000h = CueInfoBuilder.m38000h(this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2));
        int iM38000h2 = CueInfoBuilder.m38000h(this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2));
        this.f44908h.m32826r(2);
        this.f44913m.m38012n(iM38000h, iM38000h2, CueInfoBuilder.m37999g(this.f44908h.m32816h(2), this.f44908h.m32816h(2), this.f44908h.m32816h(2)));
    }

    /* JADX INFO: renamed from: z */
    private void m37995z() {
        this.f44908h.m32826r(4);
        int iM32816h = this.f44908h.m32816h(4);
        this.f44908h.m32826r(2);
        this.f44913m.m38013o(iM32816h, this.f44908h.m32816h(6));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: c */
    protected Subtitle mo37956c() {
        List list = this.f44914n;
        this.f44915o = list;
        return new CeaSubtitle((List) Assertions.m32644e(list));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: d */
    protected void mo37957d(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(subtitleInputBuffer.f40325f);
        this.f44907g.m32850S(byteBuffer.array(), byteBuffer.limit());
        while (this.f44907g.m32854a() >= 3) {
            int iM32839H = this.f44907g.m32839H();
            int i3 = iM32839H & 3;
            boolean z2 = (iM32839H & 4) == 4;
            byte bM32839H = (byte) this.f44907g.m32839H();
            byte bM32839H2 = (byte) this.f44907g.m32839H();
            if (i3 == 2 || i3 == 3) {
                if (z2) {
                    if (i3 == 3) {
                        m37982m();
                        int i4 = (bM32839H & 192) >> 6;
                        int i5 = this.f44909i;
                        if (i5 != -1 && i4 != (i5 + 1) % 4) {
                            m37981C();
                            Log.m32767i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f44909i + " current=" + i4);
                        }
                        this.f44909i = i4;
                        int i6 = bM32839H & Utf8.REPLACEMENT_BYTE;
                        if (i6 == 0) {
                            i6 = 64;
                        }
                        DtvCcPacket dtvCcPacket = new DtvCcPacket(i4, i6);
                        this.f44916p = dtvCcPacket;
                        byte[] bArr = dtvCcPacket.f44956c;
                        int i7 = dtvCcPacket.f44957d;
                        dtvCcPacket.f44957d = i7 + 1;
                        bArr[i7] = bM32839H2;
                    } else {
                        Assertions.m32640a(i3 == 2);
                        DtvCcPacket dtvCcPacket2 = this.f44916p;
                        if (dtvCcPacket2 == null) {
                            Log.m32761c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = dtvCcPacket2.f44956c;
                            int i8 = dtvCcPacket2.f44957d;
                            int i9 = i8 + 1;
                            dtvCcPacket2.f44957d = i9;
                            bArr2[i8] = bM32839H;
                            dtvCcPacket2.f44957d = i8 + 2;
                            bArr2[i9] = bM32839H2;
                        }
                    }
                    DtvCcPacket dtvCcPacket3 = this.f44916p;
                    if (dtvCcPacket3.f44957d == (dtvCcPacket3.f44955b * 2) - 1) {
                        m37982m();
                    }
                }
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() {
        return super.dequeueInputBuffer();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() {
        return super.dequeueOutputBuffer();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public void flush() {
        super.flush();
        this.f44914n = null;
        this.f44915o = null;
        this.f44917q = 0;
        this.f44913m = this.f44912l[0];
        m37981C();
        this.f44916p = null;
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: i */
    protected boolean mo37960i() {
        return this.f44914n != this.f44915o;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.extractor.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j3) {
        super.setPositionUs(j3);
    }
}
