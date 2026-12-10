package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class Cea608Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: h */
    private final int f44879h;

    /* JADX INFO: renamed from: i */
    private final int f44880i;

    /* JADX INFO: renamed from: j */
    private final int f44881j;

    /* JADX INFO: renamed from: k */
    private final long f44882k;

    /* JADX INFO: renamed from: n */
    private List f44885n;

    /* JADX INFO: renamed from: o */
    private List f44886o;

    /* JADX INFO: renamed from: p */
    private int f44887p;

    /* JADX INFO: renamed from: q */
    private int f44888q;

    /* JADX INFO: renamed from: r */
    private boolean f44889r;

    /* JADX INFO: renamed from: s */
    private boolean f44890s;

    /* JADX INFO: renamed from: t */
    private byte f44891t;

    /* JADX INFO: renamed from: u */
    private byte f44892u;

    /* JADX INFO: renamed from: w */
    private boolean f44894w;

    /* JADX INFO: renamed from: x */
    private long f44895x;

    /* JADX INFO: renamed from: y */
    private static final int[] f44876y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z */
    private static final int[] f44877z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A */
    private static final int[] f44870A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B */
    private static final int[] f44871B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, BuildConfig.API_LEVEL, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: C */
    private static final int[] f44872C = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: D */
    private static final int[] f44873D = {193, InterfaceC13347c3.c.b.INSTANCE_LOAD, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, 235, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: E */
    private static final int[] f44874E = {195, 227, InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F */
    private static final boolean[] f44875F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f44878g = new ParsableByteArray();

    /* JADX INFO: renamed from: l */
    private final ArrayList f44883l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private CueBuilder f44884m = new CueBuilder(0, 4);

    /* JADX INFO: renamed from: v */
    private int f44893v = 0;

    /* JADX INFO: loaded from: classes13.dex */
    private static final class CueBuilder {

        /* JADX INFO: renamed from: a */
        private final List f44896a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f44897b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final StringBuilder f44898c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        private int f44899d;

        /* JADX INFO: renamed from: e */
        private int f44900e;

        /* JADX INFO: renamed from: f */
        private int f44901f;

        /* JADX INFO: renamed from: g */
        private int f44902g;

        /* JADX INFO: renamed from: h */
        private int f44903h;

        /* JADX INFO: loaded from: classes14.dex */
        private static class CueStyle {

            /* JADX INFO: renamed from: a */
            public final int f44904a;

            /* JADX INFO: renamed from: b */
            public final boolean f44905b;

            /* JADX INFO: renamed from: c */
            public int f44906c;

            public CueStyle(int i3, boolean z2, int i4) {
                this.f44904a = i3;
                this.f44905b = z2;
                this.f44906c = i4;
            }
        }

        public CueBuilder(int i3, int i4) {
            m37974j(i3);
            this.f44903h = i4;
        }

        /* JADX INFO: renamed from: h */
        private SpannableString m37966h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f44898c);
            int length = spannableStringBuilder.length();
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            int i7 = -1;
            int i8 = -1;
            boolean z2 = false;
            while (i3 < this.f44896a.size()) {
                CueStyle cueStyle = (CueStyle) this.f44896a.get(i3);
                boolean z3 = cueStyle.f44905b;
                int i9 = cueStyle.f44904a;
                if (i9 != 8) {
                    boolean z4 = i9 == 7;
                    if (i9 != 7) {
                        i8 = Cea608Decoder.f44870A[i9];
                    }
                    z2 = z4;
                }
                int i10 = cueStyle.f44906c;
                i3++;
                if (i10 != (i3 < this.f44896a.size() ? ((CueStyle) this.f44896a.get(i3)).f44906c : length)) {
                    if (i4 != -1 && !z3) {
                        m37969q(spannableStringBuilder, i4, i10);
                        i4 = -1;
                    } else if (i4 == -1 && z3) {
                        i4 = i10;
                    }
                    if (i5 != -1 && !z2) {
                        m37968o(spannableStringBuilder, i5, i10);
                        i5 = -1;
                    } else if (i5 == -1 && z2) {
                        i5 = i10;
                    }
                    if (i8 != i7) {
                        m37967n(spannableStringBuilder, i6, i10, i7);
                        i7 = i8;
                        i6 = i10;
                    }
                }
            }
            if (i4 != -1 && i4 != length) {
                m37969q(spannableStringBuilder, i4, length);
            }
            if (i5 != -1 && i5 != length) {
                m37968o(spannableStringBuilder, i5, length);
            }
            if (i6 != length) {
                m37967n(spannableStringBuilder, i6, length, i7);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: n */
        private static void m37967n(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5) {
            if (i5 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i5), i3, i4, 33);
        }

        /* JADX INFO: renamed from: o */
        private static void m37968o(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
        }

        /* JADX INFO: renamed from: q */
        private static void m37969q(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }

        /* JADX INFO: renamed from: e */
        public void m37970e(char c3) {
            if (this.f44898c.length() < 32) {
                this.f44898c.append(c3);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m37971f() {
            int length = this.f44898c.length();
            if (length > 0) {
                this.f44898c.delete(length - 1, length);
                for (int size = this.f44896a.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = (CueStyle) this.f44896a.get(size);
                    int i3 = cueStyle.f44906c;
                    if (i3 != length) {
                        return;
                    }
                    cueStyle.f44906c = i3 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public Cue m37972g(int i3) {
            float f3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f44897b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f44897b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m37966h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f44900e + this.f44901f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (i3 == Integer.MIN_VALUE) {
                i3 = (this.f44902g != 2 || (Math.abs(i6) >= 3 && length >= 0)) ? (this.f44902g != 2 || i6 <= 0) ? 0 : 2 : 1;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    i5 = 32 - length;
                }
                f3 = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f3 = 0.5f;
            }
            int i7 = this.f44899d;
            if (i7 > 7) {
                i7 -= 17;
            } else if (this.f44902g == 1) {
                i7 -= this.f44903h - 1;
            }
            return new Cue.Builder().m32631o(spannableStringBuilder).m32632p(Layout.Alignment.ALIGN_NORMAL).m32624h(i7, 1).m32627k(f3).m32628l(i3).m32617a();
        }

        /* JADX INFO: renamed from: i */
        public boolean m37973i() {
            return this.f44896a.isEmpty() && this.f44897b.isEmpty() && this.f44898c.length() == 0;
        }

        /* JADX INFO: renamed from: j */
        public void m37974j(int i3) {
            this.f44902g = i3;
            this.f44896a.clear();
            this.f44897b.clear();
            this.f44898c.setLength(0);
            this.f44899d = 15;
            this.f44900e = 0;
            this.f44901f = 0;
        }

        /* JADX INFO: renamed from: k */
        public void m37975k() {
            this.f44897b.add(m37966h());
            this.f44898c.setLength(0);
            this.f44896a.clear();
            int iMin = Math.min(this.f44903h, this.f44899d);
            while (this.f44897b.size() >= iMin) {
                this.f44897b.remove(0);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m37976l(int i3) {
            this.f44902g = i3;
        }

        /* JADX INFO: renamed from: m */
        public void m37977m(int i3) {
            this.f44903h = i3;
        }

        /* JADX INFO: renamed from: p */
        public void m37978p(int i3, boolean z2) {
            this.f44896a.add(new CueStyle(i3, z2, this.f44898c.length()));
        }
    }

    public Cea608Decoder(String str, int i3, long j3) {
        this.f44882k = j3 > 0 ? j3 * 1000 : -9223372036854775807L;
        this.f44879h = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i3 == 1) {
            this.f44881j = 0;
            this.f44880i = 0;
        } else if (i3 == 2) {
            this.f44881j = 1;
            this.f44880i = 0;
        } else if (i3 == 3) {
            this.f44881j = 0;
            this.f44880i = 1;
        } else if (i3 != 4) {
            Log.m32767i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f44881j = 0;
            this.f44880i = 0;
        } else {
            this.f44881j = 1;
            this.f44880i = 1;
        }
        m37938K(0);
        m37937J();
        this.f44894w = true;
        this.f44895x = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    private static boolean m37928A(byte b3, byte b4) {
        return (b3 & 246) == 20 && (b4 & 240) == 32;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m37929B(byte b3, byte b4) {
        return (b3 & 240) == 16 && (b4 & 192) == 64;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m37930C(byte b3) {
        return (b3 & 240) == 16;
    }

    /* JADX INFO: renamed from: D */
    private boolean m37931D(boolean z2, byte b3, byte b4) {
        if (!z2 || !m37930C(b3)) {
            this.f44890s = false;
        } else {
            if (this.f44890s && this.f44891t == b3 && this.f44892u == b4) {
                this.f44890s = false;
                return true;
            }
            this.f44890s = true;
            this.f44891t = b3;
            this.f44892u = b4;
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m37932E(byte b3) {
        return (b3 & 246) == 20;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m37933F(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 48;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m37934G(byte b3, byte b4) {
        return (b3 & 247) == 23 && b4 >= 33 && b4 <= 35;
    }

    /* JADX INFO: renamed from: H */
    private static boolean m37935H(byte b3) {
        return 1 <= b3 && b3 <= 15;
    }

    /* JADX INFO: renamed from: I */
    private void m37936I(byte b3, byte b4) {
        if (m37935H(b3)) {
            this.f44894w = false;
            return;
        }
        if (m37932E(b3)) {
            if (b4 != 32 && b4 != 47) {
                switch (b4) {
                    case 37:
                    case C24020c9.f164484K /* 38 */:
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        break;
                    default:
                        switch (b4) {
                            case 42:
                            case 43:
                                this.f44894w = false;
                                break;
                        }
                }
            }
            this.f44894w = true;
        }
    }

    /* JADX INFO: renamed from: J */
    private void m37937J() {
        this.f44884m.m37974j(this.f44887p);
        this.f44883l.clear();
        this.f44883l.add(this.f44884m);
    }

    /* JADX INFO: renamed from: K */
    private void m37938K(int i3) {
        int i4 = this.f44887p;
        if (i4 == i3) {
            return;
        }
        this.f44887p = i3;
        if (i3 == 3) {
            for (int i5 = 0; i5 < this.f44883l.size(); i5++) {
                ((CueBuilder) this.f44883l.get(i5)).m37976l(i3);
            }
            return;
        }
        m37937J();
        if (i4 == 3 || i3 == 1 || i3 == 0) {
            this.f44885n = Collections.emptyList();
        }
    }

    /* JADX INFO: renamed from: L */
    private void m37939L(int i3) {
        this.f44888q = i3;
        this.f44884m.m37977m(i3);
    }

    /* JADX INFO: renamed from: M */
    private boolean m37940M() {
        return (this.f44882k == C16907C.TIME_UNSET || this.f44895x == C16907C.TIME_UNSET || m38018h() - this.f44895x < this.f44882k) ? false : true;
    }

    /* JADX INFO: renamed from: N */
    private boolean m37941N(byte b3) {
        if (m37953x(b3)) {
            this.f44893v = m37944o(b3);
        }
        return this.f44893v == this.f44881j;
    }

    /* JADX INFO: renamed from: n */
    private static char m37943n(byte b3) {
        return (char) f44871B[(b3 & Ascii.DEL) - 32];
    }

    /* JADX INFO: renamed from: o */
    private static int m37944o(byte b3) {
        return (b3 >> 3) & 1;
    }

    /* JADX INFO: renamed from: p */
    private List m37945p() {
        int size = this.f44883l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i3 = 0; i3 < size; i3++) {
            Cue cueM37972g = ((CueBuilder) this.f44883l.get(i3)).m37972g(Integer.MIN_VALUE);
            arrayList.add(cueM37972g);
            if (cueM37972g != null) {
                iMin = Math.min(iMin, cueM37972g.f39796k);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            Cue cue = (Cue) arrayList.get(i4);
            if (cue != null) {
                if (cue.f39796k != iMin) {
                    cue = (Cue) Assertions.m32644e(((CueBuilder) this.f44883l.get(i4)).m37972g(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: q */
    private static char m37946q(byte b3) {
        return (char) f44873D[b3 & Ascii.f52492US];
    }

    /* JADX INFO: renamed from: r */
    private static char m37947r(byte b3) {
        return (char) f44874E[b3 & Ascii.f52492US];
    }

    /* JADX INFO: renamed from: s */
    private static char m37948s(byte b3, byte b4) {
        return (b3 & 1) == 0 ? m37946q(b4) : m37947r(b4);
    }

    /* JADX INFO: renamed from: t */
    private static char m37949t(byte b3) {
        return (char) f44872C[b3 & Ascii.f52489SI];
    }

    /* JADX INFO: renamed from: u */
    private void m37950u(byte b3) {
        this.f44884m.m37970e(' ');
        this.f44884m.m37978p((b3 >> 1) & 7, (b3 & 1) == 1);
    }

    /* JADX INFO: renamed from: v */
    private void m37951v(byte b3) {
        if (b3 == 32) {
            m37938K(2);
            return;
        }
        if (b3 == 41) {
            m37938K(3);
            return;
        }
        switch (b3) {
            case 37:
                m37938K(1);
                m37939L(2);
                break;
            case C24020c9.f164484K /* 38 */:
                m37938K(1);
                m37939L(3);
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                m37938K(1);
                m37939L(4);
                break;
            default:
                int i3 = this.f44887p;
                if (i3 != 0) {
                    if (b3 != 33) {
                        switch (b3) {
                            case 44:
                                this.f44885n = Collections.emptyList();
                                int i4 = this.f44887p;
                                if (i4 == 1 || i4 == 3) {
                                    m37937J();
                                }
                                break;
                            case 45:
                                if (i3 == 1 && !this.f44884m.m37973i()) {
                                    this.f44884m.m37975k();
                                    break;
                                }
                                break;
                            case 46:
                                m37937J();
                                break;
                            case 47:
                                this.f44885n = m37945p();
                                m37937J();
                                break;
                        }
                    } else {
                        this.f44884m.m37971f();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m37952w(byte b3, byte b4) {
        int i3 = f44876y[b3 & 7];
        if ((b4 & 32) != 0) {
            i3++;
        }
        if (i3 != this.f44884m.f44899d) {
            if (this.f44887p != 1 && !this.f44884m.m37973i()) {
                CueBuilder cueBuilder = new CueBuilder(this.f44887p, this.f44888q);
                this.f44884m = cueBuilder;
                this.f44883l.add(cueBuilder);
            }
            this.f44884m.f44899d = i3;
        }
        boolean z2 = (b4 & Ascii.DLE) == 16;
        boolean z3 = (b4 & 1) == 1;
        int i4 = (b4 >> 1) & 7;
        this.f44884m.m37978p(z2 ? 8 : i4, z3);
        if (z2) {
            this.f44884m.f44900e = f44877z[i4];
        }
    }

    /* JADX INFO: renamed from: x */
    private static boolean m37953x(byte b3) {
        return (b3 & 224) == 0;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m37954y(byte b3, byte b4) {
        return (b3 & 246) == 18 && (b4 & 224) == 32;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m37955z(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 32;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: c */
    protected Subtitle mo37956c() {
        List list = this.f44885n;
        this.f44886o = list;
        return new CeaSubtitle((List) Assertions.m32644e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: d */
    protected void mo37957d(SubtitleInputBuffer subtitleInputBuffer) {
        boolean z2;
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(subtitleInputBuffer.f40325f);
        this.f44878g.m32850S(byteBuffer.array(), byteBuffer.limit());
        boolean z3 = false;
        while (true) {
            int iM32854a = this.f44878g.m32854a();
            int i3 = this.f44879h;
            if (iM32854a < i3) {
                break;
            }
            int iM32839H = i3 == 2 ? -4 : this.f44878g.m32839H();
            int iM32839H2 = this.f44878g.m32839H();
            int iM32839H3 = this.f44878g.m32839H();
            if ((iM32839H & 2) == 0 && (iM32839H & 1) == this.f44880i) {
                byte b3 = (byte) (iM32839H2 & 127);
                byte b4 = (byte) (iM32839H3 & 127);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.f44889r;
                    if ((iM32839H & 4) == 4) {
                        boolean[] zArr = f44875F;
                        if (zArr[iM32839H2] && zArr[iM32839H3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.f44889r = z2;
                    if (!m37931D(z2, b3, b4)) {
                        if (this.f44889r) {
                            m37936I(b3, b4);
                            if (this.f44894w && m37941N(b3)) {
                                if (!m37953x(b3)) {
                                    this.f44884m.m37970e(m37943n(b3));
                                    if ((b4 & 224) != 0) {
                                        this.f44884m.m37970e(m37943n(b4));
                                    }
                                } else if (m37933F(b3, b4)) {
                                    this.f44884m.m37970e(m37949t(b4));
                                } else if (m37954y(b3, b4)) {
                                    this.f44884m.m37971f();
                                    this.f44884m.m37970e(m37948s(b3, b4));
                                } else if (m37955z(b3, b4)) {
                                    m37950u(b4);
                                } else if (m37929B(b3, b4)) {
                                    m37952w(b3, b4);
                                } else if (m37934G(b3, b4)) {
                                    this.f44884m.f44901f = b4 - 32;
                                } else if (m37928A(b3, b4)) {
                                    m37951v(b4);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            m37937J();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i4 = this.f44887p;
            if (i4 == 1 || i4 == 3) {
                this.f44885n = m37945p();
                this.f44895x = m38018h();
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() {
        return super.dequeueInputBuffer();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: f */
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        SubtitleOutputBuffer subtitleOutputBufferM38017g;
        SubtitleOutputBuffer subtitleOutputBufferDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (subtitleOutputBufferDequeueOutputBuffer != null) {
            return subtitleOutputBufferDequeueOutputBuffer;
        }
        if (!m37940M() || (subtitleOutputBufferM38017g = m38017g()) == null) {
            return null;
        }
        this.f44885n = Collections.emptyList();
        this.f44895x = C16907C.TIME_UNSET;
        subtitleOutputBufferM38017g.m37915n(m38018h(), mo37956c(), Long.MAX_VALUE);
        return subtitleOutputBufferM38017g;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public void flush() {
        super.flush();
        this.f44885n = null;
        this.f44886o = null;
        m37938K(0);
        m37939L(4);
        m37937J();
        this.f44889r = false;
        this.f44890s = false;
        this.f44891t = (byte) 0;
        this.f44892u = (byte) 0;
        this.f44893v = 0;
        this.f44894w = true;
        this.f44895x = C16907C.TIME_UNSET;
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: i */
    protected boolean mo37960i() {
        return this.f44885n != this.f44886o;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public void release() {
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.extractor.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j3) {
        super.setPositionUs(j3);
    }
}
