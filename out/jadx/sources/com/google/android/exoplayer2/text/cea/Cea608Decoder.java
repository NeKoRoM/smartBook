package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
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

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class Cea608Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: h */
    private final int f78858h;

    /* JADX INFO: renamed from: i */
    private final int f78859i;

    /* JADX INFO: renamed from: j */
    private final int f78860j;

    /* JADX INFO: renamed from: k */
    private final long f78861k;

    /* JADX INFO: renamed from: n */
    private List f78864n;

    /* JADX INFO: renamed from: o */
    private List f78865o;

    /* JADX INFO: renamed from: p */
    private int f78866p;

    /* JADX INFO: renamed from: q */
    private int f78867q;

    /* JADX INFO: renamed from: r */
    private boolean f78868r;

    /* JADX INFO: renamed from: s */
    private boolean f78869s;

    /* JADX INFO: renamed from: t */
    private byte f78870t;

    /* JADX INFO: renamed from: u */
    private byte f78871u;

    /* JADX INFO: renamed from: w */
    private boolean f78873w;

    /* JADX INFO: renamed from: x */
    private long f78874x;

    /* JADX INFO: renamed from: y */
    private static final int[] f78855y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z */
    private static final int[] f78856z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A */
    private static final int[] f78849A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B */
    private static final int[] f78850B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, BuildConfig.API_LEVEL, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: C */
    private static final int[] f78851C = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: D */
    private static final int[] f78852D = {193, InterfaceC13347c3.c.b.INSTANCE_LOAD, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, 235, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: E */
    private static final int[] f78853E = {195, 227, InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F */
    private static final boolean[] f78854F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f78857g = new ParsableByteArray();

    /* JADX INFO: renamed from: l */
    private final ArrayList f78862l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private CueBuilder f78863m = new CueBuilder(0, 4);

    /* JADX INFO: renamed from: v */
    private int f78872v = 0;

    /* JADX INFO: loaded from: classes13.dex */
    private static final class CueBuilder {

        /* JADX INFO: renamed from: a */
        private final List f78875a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f78876b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final StringBuilder f78877c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        private int f78878d;

        /* JADX INFO: renamed from: e */
        private int f78879e;

        /* JADX INFO: renamed from: f */
        private int f78880f;

        /* JADX INFO: renamed from: g */
        private int f78881g;

        /* JADX INFO: renamed from: h */
        private int f78882h;

        private static class CueStyle {

            /* JADX INFO: renamed from: a */
            public final int f78883a;

            /* JADX INFO: renamed from: b */
            public final boolean f78884b;

            /* JADX INFO: renamed from: c */
            public int f78885c;

            public CueStyle(int i3, boolean z2, int i4) {
                this.f78883a = i3;
                this.f78884b = z2;
                this.f78885c = i4;
            }
        }

        public CueBuilder(int i3, int i4) {
            m72309j(i3);
            this.f78882h = i4;
        }

        /* JADX INFO: renamed from: h */
        private SpannableString m72301h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f78877c);
            int length = spannableStringBuilder.length();
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            int i7 = -1;
            int i8 = -1;
            boolean z2 = false;
            while (i3 < this.f78875a.size()) {
                CueStyle cueStyle = (CueStyle) this.f78875a.get(i3);
                boolean z3 = cueStyle.f78884b;
                int i9 = cueStyle.f78883a;
                if (i9 != 8) {
                    boolean z4 = i9 == 7;
                    if (i9 != 7) {
                        i8 = Cea608Decoder.f78849A[i9];
                    }
                    z2 = z4;
                }
                int i10 = cueStyle.f78885c;
                i3++;
                if (i10 != (i3 < this.f78875a.size() ? ((CueStyle) this.f78875a.get(i3)).f78885c : length)) {
                    if (i4 != -1 && !z3) {
                        m72304q(spannableStringBuilder, i4, i10);
                        i4 = -1;
                    } else if (i4 == -1 && z3) {
                        i4 = i10;
                    }
                    if (i5 != -1 && !z2) {
                        m72303o(spannableStringBuilder, i5, i10);
                        i5 = -1;
                    } else if (i5 == -1 && z2) {
                        i5 = i10;
                    }
                    if (i8 != i7) {
                        m72302n(spannableStringBuilder, i6, i10, i7);
                        i7 = i8;
                        i6 = i10;
                    }
                }
            }
            if (i4 != -1 && i4 != length) {
                m72304q(spannableStringBuilder, i4, length);
            }
            if (i5 != -1 && i5 != length) {
                m72303o(spannableStringBuilder, i5, length);
            }
            if (i6 != length) {
                m72302n(spannableStringBuilder, i6, length, i7);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: n */
        private static void m72302n(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5) {
            if (i5 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i5), i3, i4, 33);
        }

        /* JADX INFO: renamed from: o */
        private static void m72303o(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
        }

        /* JADX INFO: renamed from: q */
        private static void m72304q(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }

        /* JADX INFO: renamed from: e */
        public void m72305e(char c3) {
            if (this.f78877c.length() < 32) {
                this.f78877c.append(c3);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m72306f() {
            int length = this.f78877c.length();
            if (length > 0) {
                this.f78877c.delete(length - 1, length);
                for (int size = this.f78875a.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = (CueStyle) this.f78875a.get(size);
                    int i3 = cueStyle.f78885c;
                    if (i3 != length) {
                        return;
                    }
                    cueStyle.f78885c = i3 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public Cue m72307g(int i3) {
            float f3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f78876b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f78876b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m72301h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f78879e + this.f78880f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (i3 == Integer.MIN_VALUE) {
                i3 = (this.f78881g != 2 || (Math.abs(i6) >= 3 && length >= 0)) ? (this.f78881g != 2 || i6 <= 0) ? 0 : 2 : 1;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    i5 = 32 - length;
                }
                f3 = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f3 = 0.5f;
            }
            int i7 = this.f78878d;
            if (i7 > 7) {
                i7 -= 17;
            } else if (this.f78881g == 1) {
                i7 -= this.f78882h - 1;
            }
            return new Cue.Builder().m72223o(spannableStringBuilder).m72224p(Layout.Alignment.ALIGN_NORMAL).m72216h(i7, 1).m72219k(f3).m72220l(i3).m72209a();
        }

        /* JADX INFO: renamed from: i */
        public boolean m72308i() {
            return this.f78875a.isEmpty() && this.f78876b.isEmpty() && this.f78877c.length() == 0;
        }

        /* JADX INFO: renamed from: j */
        public void m72309j(int i3) {
            this.f78881g = i3;
            this.f78875a.clear();
            this.f78876b.clear();
            this.f78877c.setLength(0);
            this.f78878d = 15;
            this.f78879e = 0;
            this.f78880f = 0;
        }

        /* JADX INFO: renamed from: k */
        public void m72310k() {
            this.f78876b.add(m72301h());
            this.f78877c.setLength(0);
            this.f78875a.clear();
            int iMin = Math.min(this.f78882h, this.f78878d);
            while (this.f78876b.size() >= iMin) {
                this.f78876b.remove(0);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m72311l(int i3) {
            this.f78881g = i3;
        }

        /* JADX INFO: renamed from: m */
        public void m72312m(int i3) {
            this.f78882h = i3;
        }

        /* JADX INFO: renamed from: p */
        public void m72313p(int i3, boolean z2) {
            this.f78875a.add(new CueStyle(i3, z2, this.f78877c.length()));
        }
    }

    public Cea608Decoder(String str, int i3, long j3) {
        this.f78861k = j3 > 0 ? j3 * 1000 : -9223372036854775807L;
        this.f78858h = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i3 == 1) {
            this.f78860j = 0;
            this.f78859i = 0;
        } else if (i3 == 2) {
            this.f78860j = 1;
            this.f78859i = 0;
        } else if (i3 == 3) {
            this.f78860j = 0;
            this.f78859i = 1;
        } else if (i3 != 4) {
            Log.m73742i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f78860j = 0;
            this.f78859i = 0;
        } else {
            this.f78860j = 1;
            this.f78859i = 1;
        }
        m72271I(0);
        m72270H();
        this.f78873w = true;
        this.f78874x = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    private static boolean m72263A(byte b3) {
        return (b3 & 240) == 16;
    }

    /* JADX INFO: renamed from: B */
    private boolean m72264B(boolean z2, byte b3, byte b4) {
        if (!z2 || !m72263A(b3)) {
            this.f78869s = false;
        } else {
            if (this.f78869s && this.f78870t == b3 && this.f78871u == b4) {
                this.f78869s = false;
                return true;
            }
            this.f78869s = true;
            this.f78870t = b3;
            this.f78871u = b4;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m72265C(byte b3) {
        return (b3 & 246) == 20;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m72266D(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 48;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m72267E(byte b3, byte b4) {
        return (b3 & 247) == 23 && b4 >= 33 && b4 <= 35;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m72268F(byte b3) {
        return 1 <= b3 && b3 <= 15;
    }

    /* JADX INFO: renamed from: G */
    private void m72269G(byte b3, byte b4) {
        if (m72268F(b3)) {
            this.f78873w = false;
            return;
        }
        if (m72265C(b3)) {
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
                                this.f78873w = false;
                                break;
                        }
                }
            }
            this.f78873w = true;
        }
    }

    /* JADX INFO: renamed from: H */
    private void m72270H() {
        this.f78863m.m72309j(this.f78866p);
        this.f78862l.clear();
        this.f78862l.add(this.f78863m);
    }

    /* JADX INFO: renamed from: I */
    private void m72271I(int i3) {
        int i4 = this.f78866p;
        if (i4 == i3) {
            return;
        }
        this.f78866p = i3;
        if (i3 == 3) {
            for (int i5 = 0; i5 < this.f78862l.size(); i5++) {
                ((CueBuilder) this.f78862l.get(i5)).m72311l(i3);
            }
            return;
        }
        m72270H();
        if (i4 == 3 || i3 == 1 || i3 == 0) {
            this.f78864n = Collections.emptyList();
        }
    }

    /* JADX INFO: renamed from: J */
    private void m72272J(int i3) {
        this.f78867q = i3;
        this.f78863m.m72312m(i3);
    }

    /* JADX INFO: renamed from: K */
    private boolean m72273K() {
        return (this.f78861k == C16907C.TIME_UNSET || this.f78874x == C16907C.TIME_UNSET || m72353f() - this.f78874x < this.f78861k) ? false : true;
    }

    /* JADX INFO: renamed from: L */
    private boolean m72274L(byte b3) {
        if (m72286v(b3)) {
            this.f78872v = m72277m(b3);
        }
        return this.f78872v == this.f78860j;
    }

    /* JADX INFO: renamed from: l */
    private static char m72276l(byte b3) {
        return (char) f78850B[(b3 & Ascii.DEL) - 32];
    }

    /* JADX INFO: renamed from: m */
    private static int m72277m(byte b3) {
        return (b3 >> 3) & 1;
    }

    /* JADX INFO: renamed from: n */
    private List m72278n() {
        int size = this.f78862l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i3 = 0; i3 < size; i3++) {
            Cue cueM72307g = ((CueBuilder) this.f78862l.get(i3)).m72307g(Integer.MIN_VALUE);
            arrayList.add(cueM72307g);
            if (cueM72307g != null) {
                iMin = Math.min(iMin, cueM72307g.f78775k);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            Cue cue = (Cue) arrayList.get(i4);
            if (cue != null) {
                if (cue.f78775k != iMin) {
                    cue = (Cue) Assertions.m73586e(((CueBuilder) this.f78862l.get(i4)).m72307g(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: o */
    private static char m72279o(byte b3) {
        return (char) f78852D[b3 & Ascii.f52492US];
    }

    /* JADX INFO: renamed from: p */
    private static char m72280p(byte b3) {
        return (char) f78853E[b3 & Ascii.f52492US];
    }

    /* JADX INFO: renamed from: q */
    private static char m72281q(byte b3, byte b4) {
        return (b3 & 1) == 0 ? m72279o(b4) : m72280p(b4);
    }

    /* JADX INFO: renamed from: r */
    private static char m72282r(byte b3) {
        return (char) f78851C[b3 & Ascii.f52489SI];
    }

    /* JADX INFO: renamed from: s */
    private void m72283s(byte b3) {
        this.f78863m.m72305e(' ');
        this.f78863m.m72313p((b3 >> 1) & 7, (b3 & 1) == 1);
    }

    /* JADX INFO: renamed from: t */
    private void m72284t(byte b3) {
        if (b3 == 32) {
            m72271I(2);
            return;
        }
        if (b3 == 41) {
            m72271I(3);
            return;
        }
        switch (b3) {
            case 37:
                m72271I(1);
                m72272J(2);
                break;
            case C24020c9.f164484K /* 38 */:
                m72271I(1);
                m72272J(3);
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                m72271I(1);
                m72272J(4);
                break;
            default:
                int i3 = this.f78866p;
                if (i3 != 0) {
                    if (b3 != 33) {
                        switch (b3) {
                            case 44:
                                this.f78864n = Collections.emptyList();
                                int i4 = this.f78866p;
                                if (i4 == 1 || i4 == 3) {
                                    m72270H();
                                }
                                break;
                            case 45:
                                if (i3 == 1 && !this.f78863m.m72308i()) {
                                    this.f78863m.m72310k();
                                    break;
                                }
                                break;
                            case 46:
                                m72270H();
                                break;
                            case 47:
                                this.f78864n = m72278n();
                                m72270H();
                                break;
                        }
                    } else {
                        this.f78863m.m72306f();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m72285u(byte b3, byte b4) {
        int i3 = f78855y[b3 & 7];
        if ((b4 & 32) != 0) {
            i3++;
        }
        if (i3 != this.f78863m.f78878d) {
            if (this.f78866p != 1 && !this.f78863m.m72308i()) {
                CueBuilder cueBuilder = new CueBuilder(this.f78866p, this.f78867q);
                this.f78863m = cueBuilder;
                this.f78862l.add(cueBuilder);
            }
            this.f78863m.f78878d = i3;
        }
        boolean z2 = (b4 & Ascii.DLE) == 16;
        boolean z3 = (b4 & 1) == 1;
        int i4 = (b4 >> 1) & 7;
        this.f78863m.m72313p(z2 ? 8 : i4, z3);
        if (z2) {
            this.f78863m.f78879e = f78856z[i4];
        }
    }

    /* JADX INFO: renamed from: v */
    private static boolean m72286v(byte b3) {
        return (b3 & 224) == 0;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m72287w(byte b3, byte b4) {
        return (b3 & 246) == 18 && (b4 & 224) == 32;
    }

    /* JADX INFO: renamed from: x */
    private static boolean m72288x(byte b3, byte b4) {
        return (b3 & 247) == 17 && (b4 & 240) == 32;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m72289y(byte b3, byte b4) {
        return (b3 & 246) == 20 && (b4 & 240) == 32;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m72290z(byte b3, byte b4) {
        return (b3 & 240) == 16 && (b4 & 192) == 64;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: a */
    protected Subtitle mo72291a() {
        List list = this.f78864n;
        this.f78865o = list;
        return new CeaSubtitle((List) Assertions.m73586e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: b */
    protected void mo72292b(SubtitleInputBuffer subtitleInputBuffer) {
        boolean z2;
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m73586e(subtitleInputBuffer.f75032f);
        this.f78857g.m73851S(byteBuffer.array(), byteBuffer.limit());
        boolean z3 = false;
        while (true) {
            int iM73855a = this.f78857g.m73855a();
            int i3 = this.f78858h;
            if (iM73855a < i3) {
                break;
            }
            int iM73840H = i3 == 2 ? -4 : this.f78857g.m73840H();
            int iM73840H2 = this.f78857g.m73840H();
            int iM73840H3 = this.f78857g.m73840H();
            if ((iM73840H & 2) == 0 && (iM73840H & 1) == this.f78859i) {
                byte b3 = (byte) (iM73840H2 & 127);
                byte b4 = (byte) (iM73840H3 & 127);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.f78868r;
                    if ((iM73840H & 4) == 4) {
                        boolean[] zArr = f78854F;
                        if (zArr[iM73840H2] && zArr[iM73840H3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.f78868r = z2;
                    if (!m72264B(z2, b3, b4)) {
                        if (this.f78868r) {
                            m72269G(b3, b4);
                            if (this.f78873w && m72274L(b3)) {
                                if (!m72286v(b3)) {
                                    this.f78863m.m72305e(m72276l(b3));
                                    if ((b4 & 224) != 0) {
                                        this.f78863m.m72305e(m72276l(b4));
                                    }
                                } else if (m72266D(b3, b4)) {
                                    this.f78863m.m72305e(m72282r(b4));
                                } else if (m72287w(b3, b4)) {
                                    this.f78863m.m72306f();
                                    this.f78863m.m72305e(m72281q(b3, b4));
                                } else if (m72288x(b3, b4)) {
                                    m72283s(b4);
                                } else if (m72290z(b3, b4)) {
                                    m72285u(b3, b4);
                                } else if (m72267E(b3, b4)) {
                                    this.f78863m.f78880f = b4 - 32;
                                } else if (m72289y(b3, b4)) {
                                    m72284t(b4);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            m72270H();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i4 = this.f78866p;
            if (i4 == 1 || i4 == 3) {
                this.f78864n = m72278n();
                this.f78874x = m72353f();
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() {
        return super.dequeueInputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* JADX INFO: renamed from: d */
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        SubtitleOutputBuffer subtitleOutputBufferM72352e;
        SubtitleOutputBuffer subtitleOutputBufferDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (subtitleOutputBufferDequeueOutputBuffer != null) {
            return subtitleOutputBufferDequeueOutputBuffer;
        }
        if (!m72273K() || (subtitleOutputBufferM72352e = m72352e()) == null) {
            return null;
        }
        this.f78864n = Collections.emptyList();
        this.f78874x = C16907C.TIME_UNSET;
        subtitleOutputBufferM72352e.m72250n(m72353f(), mo72291a(), Long.MAX_VALUE);
        return subtitleOutputBufferM72352e;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.f78864n = null;
        this.f78865o = null;
        m72271I(0);
        m72272J(4);
        m72270H();
        this.f78868r = false;
        this.f78869s = false;
        this.f78870t = (byte) 0;
        this.f78871u = (byte) 0;
        this.f78872v = 0;
        this.f78873w = true;
        this.f78874x = C16907C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: g */
    protected boolean mo72295g() {
        return this.f78864n != this.f78865o;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j3) {
        super.setPositionUs(j3);
    }
}
