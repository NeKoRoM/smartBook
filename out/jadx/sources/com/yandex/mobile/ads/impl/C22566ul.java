package com.yandex.mobile.ads.impl;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ul */
/* JADX INFO: loaded from: classes2.dex */
public final class C22566ul extends AbstractC22702wl {

    /* JADX INFO: renamed from: h */
    private final int f159260h;

    /* JADX INFO: renamed from: i */
    private final int f159261i;

    /* JADX INFO: renamed from: j */
    private final int f159262j;

    /* JADX INFO: renamed from: n */
    @Nullable
    private List<C22460ss> f159266n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private List<C22460ss> f159267o;

    /* JADX INFO: renamed from: p */
    private int f159268p;

    /* JADX INFO: renamed from: q */
    private int f159269q;

    /* JADX INFO: renamed from: r */
    private boolean f159270r;

    /* JADX INFO: renamed from: s */
    private boolean f159271s;

    /* JADX INFO: renamed from: t */
    private byte f159272t;

    /* JADX INFO: renamed from: u */
    private byte f159273u;

    /* JADX INFO: renamed from: w */
    private boolean f159275w;

    /* JADX INFO: renamed from: x */
    private long f159276x;

    /* JADX INFO: renamed from: y */
    private static final int[] f159257y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z */
    private static final int[] f159258z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A */
    private static final int[] f159251A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B */
    private static final int[] f159252B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 97, 98, 99, 100, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 104, 105, 106, 107, 108, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113, IronSourceConstants.FIRST_INSTANCE_RESULT, BuildConfig.API_LEVEL, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: C */
    private static final int[] f159253C = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: D */
    private static final int[] f159254D = {193, InterfaceC13347c3.c.b.INSTANCE_LOAD, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS, InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, 235, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: E */
    private static final int[] f159255E = {195, 227, InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F */
    private static final boolean[] f159256F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g */
    private final ca1 f159259g = new ca1();

    /* JADX INFO: renamed from: l */
    private final ArrayList<a> f159264l = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    private a f159265m = new a(0, 4);

    /* JADX INFO: renamed from: v */
    private int f159274v = 0;

    /* JADX INFO: renamed from: k */
    private final long f159263k = 16000000;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ul$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final ArrayList f159277a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final ArrayList f159278b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final StringBuilder f159279c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        private int f159280d;

        /* JADX INFO: renamed from: e */
        private int f159281e;

        /* JADX INFO: renamed from: f */
        private int f159282f;

        /* JADX INFO: renamed from: g */
        private int f159283g;

        /* JADX INFO: renamed from: h */
        private int f159284h;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ul$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes2.dex */
        private static class C28399a {

            /* JADX INFO: renamed from: a */
            public final int f159285a;

            /* JADX INFO: renamed from: b */
            public final boolean f159286b;

            /* JADX INFO: renamed from: c */
            public int f159287c;

            public C28399a(int i3, int i4, boolean z2) {
                this.f159285a = i3;
                this.f159286b = z2;
                this.f159287c = i4;
            }
        }

        public a(int i3, int i4) {
            m141474b(i3);
            this.f159284h = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public SpannableString m141461b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f159279c);
            int length = spannableStringBuilder.length();
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            int i7 = -1;
            boolean z2 = false;
            int i8 = -1;
            while (i3 < this.f159277a.size()) {
                C28399a c28399a = (C28399a) this.f159277a.get(i3);
                boolean z3 = c28399a.f159286b;
                int i9 = c28399a.f159285a;
                if (i9 != 8) {
                    boolean z4 = i9 == 7;
                    if (i9 != 7) {
                        i8 = C22566ul.f159251A[i9];
                    }
                    z2 = z4;
                }
                int i10 = c28399a.f159287c;
                i3++;
                if (i10 != (i3 < this.f159277a.size() ? ((C28399a) this.f159277a.get(i3)).f159287c : length)) {
                    if (i4 != -1 && !z3) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i10, 33);
                        i4 = -1;
                    } else if (i4 == -1 && z3) {
                        i4 = i10;
                    }
                    if (i5 != -1 && !z2) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i5, i10, 33);
                        i5 = -1;
                    } else if (i5 == -1 && z2) {
                        i5 = i10;
                    }
                    if (i8 != i7) {
                        if (i7 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i7), i6, i10, 33);
                        }
                        i6 = i10;
                        i7 = i8;
                    }
                }
            }
            if (i4 != -1 && i4 != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
            }
            if (i5 != -1 && i5 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i5, length, 33);
            }
            if (i6 != length && i7 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i7), i6, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final C22460ss m141472a(int i3) {
            float f3;
            int i4 = this.f159281e + this.f159282f;
            int i5 = 32 - i4;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i6 = 0; i6 < this.f159278b.size(); i6++) {
                CharSequence charSequenceSubSequence = (CharSequence) this.f159278b.get(i6);
                int i7 = u12.f159069a;
                if (charSequenceSubSequence.length() > i5) {
                    charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i5);
                }
                spannableStringBuilder.append(charSequenceSubSequence);
                spannableStringBuilder.append('\n');
            }
            SpannableString spannableStringM141461b = m141461b();
            int i8 = u12.f159069a;
            int length = spannableStringM141461b.length();
            SpannableString spannableStringSubSequence = spannableStringM141461b;
            if (length > i5) {
                spannableStringSubSequence = spannableStringM141461b.subSequence(0, i5);
            }
            spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length2 = i5 - spannableStringBuilder.length();
            int i9 = i4 - length2;
            if (i3 == Integer.MIN_VALUE) {
                i3 = (this.f159283g != 2 || (Math.abs(i9) >= 3 && length2 >= 0)) ? (this.f159283g != 2 || i9 <= 0) ? 0 : 2 : 1;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    i4 = 32 - length2;
                }
                f3 = ((i4 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f3 = 0.5f;
            }
            int i10 = this.f159280d;
            if (i10 > 7) {
                i10 -= 17;
            } else if (this.f159283g == 1) {
                i10 -= this.f159284h - 1;
            }
            return new C22460ss.a().m140851a(spannableStringBuilder).m140857b(Layout.Alignment.ALIGN_NORMAL).m140849a(1, i10).m140855b(f3).m140856b(i3).m140852a();
        }

        /* JADX INFO: renamed from: a */
        public final void m141473a() {
            int length = this.f159279c.length();
            if (length > 0) {
                this.f159279c.delete(length - 1, length);
                for (int size = this.f159277a.size() - 1; size >= 0; size--) {
                    C28399a c28399a = (C28399a) this.f159277a.get(size);
                    int i3 = c28399a.f159287c;
                    if (i3 != length) {
                        return;
                    }
                    c28399a.f159287c = i3 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m141474b(int i3) {
            this.f159283g = i3;
            this.f159277a.clear();
            this.f159278b.clear();
            this.f159279c.setLength(0);
            this.f159280d = 15;
            this.f159281e = 0;
            this.f159282f = 0;
        }
    }

    public C22566ul(String str, int i3) {
        this.f159260h = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i3 == 1) {
            this.f159262j = 0;
            this.f159261i = 0;
        } else if (i3 == 2) {
            this.f159262j = 1;
            this.f159261i = 0;
        } else if (i3 == 3) {
            this.f159262j = 0;
            this.f159261i = 1;
        } else if (i3 != 4) {
            oo0.m139506d("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f159262j = 0;
            this.f159261i = 0;
        } else {
            this.f159262j = 1;
            this.f159261i = 1;
        }
        m141452a(0);
        m141454j();
        this.f159275w = true;
        this.f159276x = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private void m141452a(int i3) {
        int i4 = this.f159268p;
        if (i4 == i3) {
            return;
        }
        this.f159268p = i3;
        if (i3 == 3) {
            for (int i5 = 0; i5 < this.f159264l.size(); i5++) {
                this.f159264l.get(i5).f159283g = i3;
            }
            return;
        }
        m141454j();
        if (i4 == 3 || i3 == 1 || i3 == 0) {
            this.f159266n = Collections.emptyList();
        }
    }

    /* JADX INFO: renamed from: i */
    private ArrayList m141453i() {
        int size = this.f159264l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i3 = 0; i3 < size; i3++) {
            C22460ss c22460ssM141472a = this.f159264l.get(i3).m141472a(Integer.MIN_VALUE);
            arrayList.add(c22460ssM141472a);
            if (c22460ssM141472a != null) {
                iMin = Math.min(iMin, c22460ssM141472a.f158458j);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            C22460ss c22460ssM141472a2 = (C22460ss) arrayList.get(i4);
            if (c22460ssM141472a2 != null) {
                if (c22460ssM141472a2.f158458j != iMin) {
                    c22460ssM141472a2 = this.f159264l.get(i4).m141472a(iMin);
                    c22460ssM141472a2.getClass();
                }
                arrayList2.add(c22460ssM141472a2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    private void m141454j() {
        this.f159265m.m141474b(this.f159268p);
        this.f159264l.clear();
        this.f159264l.add(this.f159265m);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x020a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0210  */
    /* JADX WARN: Code duplicated, block: B:145:0x0214  */
    /* JADX WARN: Code duplicated, block: B:146:0x0217  */
    /* JADX WARN: Code duplicated, block: B:149:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x021f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0224  */
    /* JADX WARN: Code duplicated, block: B:153:0x022f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0236  */
    /* JADX WARN: Code duplicated, block: B:157:0x0242  */
    /* JADX WARN: Code duplicated, block: B:162:0x0258  */
    /* JADX WARN: Code duplicated, block: B:165:0x0289 A[LOOP:1: B:163:0x027f->B:165:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x0291  */
    /* JADX WARN: Code duplicated, block: B:168:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x029d  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:175:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:178:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:183:0x0308  */
    /* JADX WARN: Code duplicated, block: B:201:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x0162  */
    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: b */
    protected final void mo141456b(ow1 ow1Var) {
        boolean z2;
        int i3;
        a aVar;
        int[] iArr;
        char c3;
        a aVar2;
        char c4;
        int i4;
        int i5;
        int i6;
        int i7;
        a aVar3;
        a aVar4;
        int iMin;
        ByteBuffer byteBuffer = ow1Var.f151161d;
        byteBuffer.getClass();
        this.f159259g.m134756a(byteBuffer.limit(), byteBuffer.array());
        boolean z3 = false;
        while (true) {
            int iM134753a = this.f159259g.m134753a();
            int i8 = this.f159260h;
            if (iM134753a < i8) {
                if (z3) {
                    int i9 = this.f159268p;
                    if (i9 == 1 || i9 == 3) {
                        this.f159266n = m141453i();
                        this.f159276x = m142464g();
                        return;
                    }
                    return;
                }
                return;
            }
            byte bM134782t = i8 == 2 ? (byte) -4 : (byte) this.f159259g.m134782t();
            int iM134782t = this.f159259g.m134782t();
            int iM134782t2 = this.f159259g.m134782t();
            if ((bM134782t & 2) == 0 && (bM134782t & 1) == this.f159261i) {
                byte b3 = (byte) (iM134782t & 127);
                byte b4 = (byte) (iM134782t2 & 127);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.f159270r;
                    if ((bM134782t & 4) == 4) {
                        boolean[] zArr = f159256F;
                        if (zArr[iM134782t] && zArr[iM134782t2]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.f159270r = z2;
                    if (!z2 || (b3 & 240) != 16) {
                        this.f159271s = false;
                        if (!z2) {
                            if (1 > b3 && b3 <= 15) {
                                this.f159275w = false;
                            } else if ((b3 & 247) == 20) {
                                if (b4 == 32 && b4 != 47) {
                                    switch (b4) {
                                        default:
                                            switch (b4) {
                                                case 42:
                                                case 43:
                                                    this.f159275w = false;
                                                    break;
                                            }
                                        case 37:
                                        case C24020c9.f164484K /* 38 */:
                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                            this.f159275w = true;
                                            break;
                                    }
                                } else {
                                    this.f159275w = true;
                                }
                            }
                            if (this.f159275w) {
                                i3 = b3 & 224;
                                if (i3 == 0) {
                                    this.f159274v = (b3 >> 3) & 1;
                                }
                                if (this.f159274v != this.f159262j) {
                                    if (i3 == 0) {
                                        i4 = b3 & 247;
                                        if (i4 == 17 || (b4 & 240) != 48) {
                                            i5 = b3 & 246;
                                            if (i5 != 18 && (b4 & 224) == 32) {
                                                this.f159265m.m141473a();
                                                a aVar5 = this.f159265m;
                                                char c5 = (char) ((b3 & 1) == 0 ? f159254D[b4 & Ascii.f52492US] : f159255E[b4 & Ascii.f52492US]);
                                                if (aVar5.f159279c.length() < 32) {
                                                    aVar5.f159279c.append(c5);
                                                }
                                            } else if (i4 != 17 && (b4 & 240) == 32) {
                                                a aVar6 = this.f159265m;
                                                if (aVar6.f159279c.length() < 32) {
                                                    aVar6.f159279c.append(' ');
                                                }
                                                boolean z5 = (b4 & 1) == 1;
                                                a aVar7 = this.f159265m;
                                                aVar7.f159277a.add(new a.C28399a((b4 >> 1) & 7, aVar7.f159279c.length(), z5));
                                            } else if ((b3 & 240) != 16 && (b4 & 192) == 64) {
                                                int i10 = f159257y[b3 & 7];
                                                if ((b4 & 32) != 0) {
                                                    i10++;
                                                }
                                                a aVar8 = this.f159265m;
                                                if (i10 != aVar8.f159280d) {
                                                    if (this.f159268p != 1 && (!aVar8.f159277a.isEmpty() || !aVar8.f159278b.isEmpty() || aVar8.f159279c.length() != 0)) {
                                                        a aVar9 = new a(this.f159268p, this.f159269q);
                                                        this.f159265m = aVar9;
                                                        this.f159264l.add(aVar9);
                                                    }
                                                    this.f159265m.f159280d = i10;
                                                }
                                                boolean z6 = (b4 & Ascii.DLE) == 16;
                                                boolean z7 = (b4 & 1) == 1;
                                                int i11 = (b4 >> 1) & 7;
                                                a aVar10 = this.f159265m;
                                                aVar10.f159277a.add(new a.C28399a(z6 ? 8 : i11, aVar10.f159279c.length(), z7));
                                                if (z6) {
                                                    this.f159265m.f159281e = f159258z[i11];
                                                }
                                            } else if (i4 != 23 && b4 >= 33 && b4 <= 35) {
                                                this.f159265m.f159282f = b4 - 32;
                                            } else if (i5 == 20 && (b4 & 240) == 32) {
                                                if (b4 == 32) {
                                                    m141452a(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case 37:
                                                            m141452a(1);
                                                            this.f159269q = 2;
                                                            this.f159265m.f159284h = 2;
                                                            break;
                                                        case C24020c9.f164484K /* 38 */:
                                                            m141452a(1);
                                                            this.f159269q = 3;
                                                            this.f159265m.f159284h = 3;
                                                            break;
                                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                            m141452a(1);
                                                            this.f159269q = 4;
                                                            this.f159265m.f159284h = 4;
                                                            break;
                                                        default:
                                                            i6 = this.f159268p;
                                                            if (i6 != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.f159266n = Collections.emptyList();
                                                                            i7 = this.f159268p;
                                                                            if (i7 != 1 || i7 == 3) {
                                                                                m141454j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i6 == 1) {
                                                                                aVar3 = this.f159265m;
                                                                                if (aVar3.f159277a.isEmpty() || !aVar3.f159278b.isEmpty() || aVar3.f159279c.length() != 0) {
                                                                                    aVar4 = this.f159265m;
                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                    aVar4.f159279c.setLength(0);
                                                                                    aVar4.f159277a.clear();
                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                        aVar4.f159278b.remove(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            m141454j();
                                                                            break;
                                                                        case 47:
                                                                            this.f159266n = m141453i();
                                                                            m141454j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f159265m.m141473a();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    m141452a(3);
                                                }
                                            }
                                        } else {
                                            a aVar11 = this.f159265m;
                                            char c6 = (char) f159253C[b4 & Ascii.f52489SI];
                                            if (aVar11.f159279c.length() < 32) {
                                                aVar11.f159279c.append(c6);
                                            }
                                        }
                                    } else {
                                        aVar = this.f159265m;
                                        int i12 = (b3 & Ascii.DEL) - 32;
                                        iArr = f159252B;
                                        c3 = (char) iArr[i12];
                                        if (aVar.f159279c.length() < 32) {
                                            aVar.f159279c.append(c3);
                                        }
                                        if ((b4 & 224) != 0) {
                                            aVar2 = this.f159265m;
                                            c4 = (char) iArr[(b4 & Ascii.DEL) - 32];
                                            if (aVar2.f159279c.length() < 32) {
                                                aVar2.f159279c.append(c4);
                                            }
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            m141454j();
                            z3 = true;
                        }
                    } else if (this.f159271s && this.f159272t == b3 && this.f159273u == b4) {
                        this.f159271s = false;
                    } else {
                        this.f159271s = true;
                        this.f159272t = b3;
                        this.f159273u = b4;
                        if (!z2) {
                            if (1 > b3) {
                                if ((b3 & 247) == 20) {
                                    if (b4 == 32) {
                                        this.f159275w = true;
                                    } else {
                                        this.f159275w = true;
                                    }
                                }
                            } else if ((b3 & 247) == 20) {
                                if (b4 == 32) {
                                    this.f159275w = true;
                                } else {
                                    this.f159275w = true;
                                }
                            }
                            if (this.f159275w) {
                                i3 = b3 & 224;
                                if (i3 == 0) {
                                    this.f159274v = (b3 >> 3) & 1;
                                }
                                if (this.f159274v != this.f159262j) {
                                    if (i3 == 0) {
                                        i4 = b3 & 247;
                                        if (i4 == 17) {
                                            i5 = b3 & 246;
                                            if (i5 != 18) {
                                                if (i4 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i4 != 23) {
                                                            if (i5 == 20) {
                                                                if (b4 == 32) {
                                                                    m141452a(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case 37:
                                                                            m141452a(1);
                                                                            this.f159269q = 2;
                                                                            this.f159265m.f159284h = 2;
                                                                            break;
                                                                        case C24020c9.f164484K /* 38 */:
                                                                            m141452a(1);
                                                                            this.f159269q = 3;
                                                                            this.f159265m.f159284h = 3;
                                                                            break;
                                                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                            m141452a(1);
                                                                            this.f159269q = 4;
                                                                            this.f159265m.f159284h = 4;
                                                                            break;
                                                                        default:
                                                                            i6 = this.f159268p;
                                                                            if (i6 != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.f159266n = Collections.emptyList();
                                                                                            i7 = this.f159268p;
                                                                                            if (i7 != 1) {
                                                                                                m141454j();
                                                                                            } else {
                                                                                                m141454j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i6 == 1) {
                                                                                                aVar3 = this.f159265m;
                                                                                                if (aVar3.f159277a.isEmpty()) {
                                                                                                    aVar4 = this.f159265m;
                                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                                    aVar4.f159279c.setLength(0);
                                                                                                    aVar4.f159277a.clear();
                                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                                        aVar4.f159278b.remove(0);
                                                                                                    }
                                                                                                } else {
                                                                                                    aVar4 = this.f159265m;
                                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                                    aVar4.f159279c.setLength(0);
                                                                                                    aVar4.f159277a.clear();
                                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                                        aVar4.f159278b.remove(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            m141454j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f159266n = m141453i();
                                                                                            m141454j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f159265m.m141473a();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    m141452a(3);
                                                                }
                                                            }
                                                        } else if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i4 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i4 != 23) {
                                                if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i5 == 20) {
                                                if (b4 == 32) {
                                                    m141452a(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case 37:
                                                            m141452a(1);
                                                            this.f159269q = 2;
                                                            this.f159265m.f159284h = 2;
                                                            break;
                                                        case C24020c9.f164484K /* 38 */:
                                                            m141452a(1);
                                                            this.f159269q = 3;
                                                            this.f159265m.f159284h = 3;
                                                            break;
                                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                            m141452a(1);
                                                            this.f159269q = 4;
                                                            this.f159265m.f159284h = 4;
                                                            break;
                                                        default:
                                                            i6 = this.f159268p;
                                                            if (i6 != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.f159266n = Collections.emptyList();
                                                                            i7 = this.f159268p;
                                                                            if (i7 != 1) {
                                                                                m141454j();
                                                                            } else {
                                                                                m141454j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i6 == 1) {
                                                                                aVar3 = this.f159265m;
                                                                                if (aVar3.f159277a.isEmpty()) {
                                                                                    aVar4 = this.f159265m;
                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                    aVar4.f159279c.setLength(0);
                                                                                    aVar4.f159277a.clear();
                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                        aVar4.f159278b.remove(0);
                                                                                    }
                                                                                } else {
                                                                                    aVar4 = this.f159265m;
                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                    aVar4.f159279c.setLength(0);
                                                                                    aVar4.f159277a.clear();
                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                        aVar4.f159278b.remove(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            m141454j();
                                                                            break;
                                                                        case 47:
                                                                            this.f159266n = m141453i();
                                                                            m141454j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f159265m.m141473a();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    m141452a(3);
                                                }
                                            }
                                        } else {
                                            i5 = b3 & 246;
                                            if (i5 != 18) {
                                                if (i4 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i4 != 23) {
                                                            if (i5 == 20) {
                                                                if (b4 == 32) {
                                                                    m141452a(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case 37:
                                                                            m141452a(1);
                                                                            this.f159269q = 2;
                                                                            this.f159265m.f159284h = 2;
                                                                            break;
                                                                        case C24020c9.f164484K /* 38 */:
                                                                            m141452a(1);
                                                                            this.f159269q = 3;
                                                                            this.f159265m.f159284h = 3;
                                                                            break;
                                                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                            m141452a(1);
                                                                            this.f159269q = 4;
                                                                            this.f159265m.f159284h = 4;
                                                                            break;
                                                                        default:
                                                                            i6 = this.f159268p;
                                                                            if (i6 != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.f159266n = Collections.emptyList();
                                                                                            i7 = this.f159268p;
                                                                                            if (i7 != 1) {
                                                                                                m141454j();
                                                                                            } else {
                                                                                                m141454j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i6 == 1) {
                                                                                                aVar3 = this.f159265m;
                                                                                                if (aVar3.f159277a.isEmpty()) {
                                                                                                    aVar4 = this.f159265m;
                                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                                    aVar4.f159279c.setLength(0);
                                                                                                    aVar4.f159277a.clear();
                                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                                        aVar4.f159278b.remove(0);
                                                                                                    }
                                                                                                } else {
                                                                                                    aVar4 = this.f159265m;
                                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                                    aVar4.f159279c.setLength(0);
                                                                                                    aVar4.f159277a.clear();
                                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                                        aVar4.f159278b.remove(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            m141454j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f159266n = m141453i();
                                                                                            m141454j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f159265m.m141473a();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    m141452a(3);
                                                                }
                                                            }
                                                        } else if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i4 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i4 != 23) {
                                                        if (i5 == 20) {
                                                            if (b4 == 32) {
                                                                m141452a(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case 37:
                                                                        m141452a(1);
                                                                        this.f159269q = 2;
                                                                        this.f159265m.f159284h = 2;
                                                                        break;
                                                                    case C24020c9.f164484K /* 38 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 3;
                                                                        this.f159265m.f159284h = 3;
                                                                        break;
                                                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                        m141452a(1);
                                                                        this.f159269q = 4;
                                                                        this.f159265m.f159284h = 4;
                                                                        break;
                                                                    default:
                                                                        i6 = this.f159268p;
                                                                        if (i6 != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.f159266n = Collections.emptyList();
                                                                                        i7 = this.f159268p;
                                                                                        if (i7 != 1) {
                                                                                            m141454j();
                                                                                        } else {
                                                                                            m141454j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i6 == 1) {
                                                                                            aVar3 = this.f159265m;
                                                                                            if (aVar3.f159277a.isEmpty()) {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            } else {
                                                                                                aVar4 = this.f159265m;
                                                                                                aVar4.f159278b.add(aVar4.m141461b());
                                                                                                aVar4.f159279c.setLength(0);
                                                                                                aVar4.f159277a.clear();
                                                                                                iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                                while (aVar4.f159278b.size() >= iMin) {
                                                                                                    aVar4.f159278b.remove(0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        m141454j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f159266n = m141453i();
                                                                                        m141454j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f159265m.m141473a();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                m141452a(3);
                                                            }
                                                        }
                                                    } else if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i4 != 23) {
                                                    if (i5 == 20) {
                                                        if (b4 == 32) {
                                                            m141452a(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case 37:
                                                                    m141452a(1);
                                                                    this.f159269q = 2;
                                                                    this.f159265m.f159284h = 2;
                                                                    break;
                                                                case C24020c9.f164484K /* 38 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 3;
                                                                    this.f159265m.f159284h = 3;
                                                                    break;
                                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                    m141452a(1);
                                                                    this.f159269q = 4;
                                                                    this.f159265m.f159284h = 4;
                                                                    break;
                                                                default:
                                                                    i6 = this.f159268p;
                                                                    if (i6 != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.f159266n = Collections.emptyList();
                                                                                    i7 = this.f159268p;
                                                                                    if (i7 != 1) {
                                                                                        m141454j();
                                                                                    } else {
                                                                                        m141454j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i6 == 1) {
                                                                                        aVar3 = this.f159265m;
                                                                                        if (aVar3.f159277a.isEmpty()) {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        } else {
                                                                                            aVar4 = this.f159265m;
                                                                                            aVar4.f159278b.add(aVar4.m141461b());
                                                                                            aVar4.f159279c.setLength(0);
                                                                                            aVar4.f159277a.clear();
                                                                                            iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                            while (aVar4.f159278b.size() >= iMin) {
                                                                                                aVar4.f159278b.remove(0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m141454j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f159266n = m141453i();
                                                                                    m141454j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f159265m.m141473a();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            m141452a(3);
                                                        }
                                                    }
                                                } else if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i4 != 23) {
                                                if (i5 == 20) {
                                                    if (b4 == 32) {
                                                        m141452a(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case 37:
                                                                m141452a(1);
                                                                this.f159269q = 2;
                                                                this.f159265m.f159284h = 2;
                                                                break;
                                                            case C24020c9.f164484K /* 38 */:
                                                                m141452a(1);
                                                                this.f159269q = 3;
                                                                this.f159265m.f159284h = 3;
                                                                break;
                                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                                m141452a(1);
                                                                this.f159269q = 4;
                                                                this.f159265m.f159284h = 4;
                                                                break;
                                                            default:
                                                                i6 = this.f159268p;
                                                                if (i6 != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.f159266n = Collections.emptyList();
                                                                                i7 = this.f159268p;
                                                                                if (i7 != 1) {
                                                                                    m141454j();
                                                                                } else {
                                                                                    m141454j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i6 == 1) {
                                                                                    aVar3 = this.f159265m;
                                                                                    if (aVar3.f159277a.isEmpty()) {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    } else {
                                                                                        aVar4 = this.f159265m;
                                                                                        aVar4.f159278b.add(aVar4.m141461b());
                                                                                        aVar4.f159279c.setLength(0);
                                                                                        aVar4.f159277a.clear();
                                                                                        iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                        while (aVar4.f159278b.size() >= iMin) {
                                                                                            aVar4.f159278b.remove(0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m141454j();
                                                                                break;
                                                                            case 47:
                                                                                this.f159266n = m141453i();
                                                                                m141454j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f159265m.m141473a();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m141452a(3);
                                                    }
                                                }
                                            } else if (i5 == 20) {
                                                if (b4 == 32) {
                                                    m141452a(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case 37:
                                                            m141452a(1);
                                                            this.f159269q = 2;
                                                            this.f159265m.f159284h = 2;
                                                            break;
                                                        case C24020c9.f164484K /* 38 */:
                                                            m141452a(1);
                                                            this.f159269q = 3;
                                                            this.f159265m.f159284h = 3;
                                                            break;
                                                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                            m141452a(1);
                                                            this.f159269q = 4;
                                                            this.f159265m.f159284h = 4;
                                                            break;
                                                        default:
                                                            i6 = this.f159268p;
                                                            if (i6 != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.f159266n = Collections.emptyList();
                                                                            i7 = this.f159268p;
                                                                            if (i7 != 1) {
                                                                                m141454j();
                                                                            } else {
                                                                                m141454j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i6 == 1) {
                                                                                aVar3 = this.f159265m;
                                                                                if (aVar3.f159277a.isEmpty()) {
                                                                                    aVar4 = this.f159265m;
                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                    aVar4.f159279c.setLength(0);
                                                                                    aVar4.f159277a.clear();
                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                        aVar4.f159278b.remove(0);
                                                                                    }
                                                                                } else {
                                                                                    aVar4 = this.f159265m;
                                                                                    aVar4.f159278b.add(aVar4.m141461b());
                                                                                    aVar4.f159279c.setLength(0);
                                                                                    aVar4.f159277a.clear();
                                                                                    iMin = Math.min(aVar4.f159284h, aVar4.f159280d);
                                                                                    while (aVar4.f159278b.size() >= iMin) {
                                                                                        aVar4.f159278b.remove(0);
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            m141454j();
                                                                            break;
                                                                        case 47:
                                                                            this.f159266n = m141453i();
                                                                            m141454j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f159265m.m141473a();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    m141452a(3);
                                                }
                                            }
                                        }
                                    } else {
                                        aVar = this.f159265m;
                                        int i13 = (b3 & Ascii.DEL) - 32;
                                        iArr = f159252B;
                                        c3 = (char) iArr[i13];
                                        if (aVar.f159279c.length() < 32) {
                                            aVar.f159279c.append(c3);
                                        }
                                        if ((b4 & 224) != 0) {
                                            aVar2 = this.f159265m;
                                            c4 = (char) iArr[(b4 & Ascii.DEL) - 32];
                                            if (aVar2.f159279c.length() < 32) {
                                                aVar2.f159279c.append(c4);
                                            }
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            m141454j();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: c */
    protected final kw1 mo141457c() {
        List<C22460ss> list = this.f159266n;
        this.f159267o = list;
        list.getClass();
        return new C22766xl(list);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl, com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: e */
    public final pw1 mo139944a() throws mw1 {
        pw1 pw1VarM142463f;
        pw1 pw1VarMo139944a = super.mo139944a();
        if (pw1VarMo139944a != null) {
            return pw1VarMo139944a;
        }
        if (this.f159263k == C16907C.TIME_UNSET || this.f159276x == C16907C.TIME_UNSET || m142464g() - this.f159276x < this.f159263k || (pw1VarM142463f = m142463f()) == null) {
            return null;
        }
        this.f159266n = Collections.emptyList();
        this.f159276x = C16907C.TIME_UNSET;
        pw1VarM142463f.m139912a(m142464g(), mo141457c(), Long.MAX_VALUE);
        return pw1VarM142463f;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl, com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void flush() {
        super.flush();
        this.f159266n = null;
        this.f159267o = null;
        m141452a(0);
        this.f159269q = 4;
        this.f159265m.f159284h = 4;
        m141454j();
        this.f159270r = false;
        this.f159271s = false;
        this.f159272t = (byte) 0;
        this.f159273u = (byte) 0;
        this.f159274v = 0;
        this.f159275w = true;
        this.f159276x = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22702wl
    /* JADX INFO: renamed from: h */
    protected final boolean mo141459h() {
        return this.f159266n != this.f159267o;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void release() {
    }
}
