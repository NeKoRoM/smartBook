package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Joiner;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class Format implements Bundleable {

    /* JADX INFO: renamed from: K */
    private static final Format f73542K = new Builder().m67608G();

    /* JADX INFO: renamed from: L */
    private static final String f73543L = Util.m74051q0(0);

    /* JADX INFO: renamed from: M */
    private static final String f73544M = Util.m74051q0(1);

    /* JADX INFO: renamed from: N */
    private static final String f73545N = Util.m74051q0(2);

    /* JADX INFO: renamed from: O */
    private static final String f73546O = Util.m74051q0(3);

    /* JADX INFO: renamed from: P */
    private static final String f73547P = Util.m74051q0(4);

    /* JADX INFO: renamed from: Q */
    private static final String f73548Q = Util.m74051q0(5);

    /* JADX INFO: renamed from: R */
    private static final String f73549R = Util.m74051q0(6);

    /* JADX INFO: renamed from: S */
    private static final String f73550S = Util.m74051q0(7);

    /* JADX INFO: renamed from: T */
    private static final String f73551T = Util.m74051q0(8);

    /* JADX INFO: renamed from: U */
    private static final String f73552U = Util.m74051q0(9);

    /* JADX INFO: renamed from: V */
    private static final String f73553V = Util.m74051q0(10);

    /* JADX INFO: renamed from: W */
    private static final String f73554W = Util.m74051q0(11);

    /* JADX INFO: renamed from: X */
    private static final String f73555X = Util.m74051q0(12);

    /* JADX INFO: renamed from: Y */
    private static final String f73556Y = Util.m74051q0(13);

    /* JADX INFO: renamed from: Z */
    private static final String f73557Z = Util.m74051q0(14);

    /* JADX INFO: renamed from: a0 */
    private static final String f73558a0 = Util.m74051q0(15);

    /* JADX INFO: renamed from: b0 */
    private static final String f73559b0 = Util.m74051q0(16);

    /* JADX INFO: renamed from: c0 */
    private static final String f73560c0 = Util.m74051q0(17);

    /* JADX INFO: renamed from: d0 */
    private static final String f73561d0 = Util.m74051q0(18);

    /* JADX INFO: renamed from: e0 */
    private static final String f73562e0 = Util.m74051q0(19);

    /* JADX INFO: renamed from: f0 */
    private static final String f73563f0 = Util.m74051q0(20);

    /* JADX INFO: renamed from: g0 */
    private static final String f73564g0 = Util.m74051q0(21);

    /* JADX INFO: renamed from: h0 */
    private static final String f73565h0 = Util.m74051q0(22);

    /* JADX INFO: renamed from: i0 */
    private static final String f73566i0 = Util.m74051q0(23);

    /* JADX INFO: renamed from: j0 */
    private static final String f73567j0 = Util.m74051q0(24);

    /* JADX INFO: renamed from: k0 */
    private static final String f73568k0 = Util.m74051q0(25);

    /* JADX INFO: renamed from: l0 */
    private static final String f73569l0 = Util.m74051q0(26);

    /* JADX INFO: renamed from: m0 */
    private static final String f73570m0 = Util.m74051q0(27);

    /* JADX INFO: renamed from: n0 */
    private static final String f73571n0 = Util.m74051q0(28);

    /* JADX INFO: renamed from: o0 */
    private static final String f73572o0 = Util.m74051q0(29);

    /* JADX INFO: renamed from: p0 */
    private static final String f73573p0 = Util.m74051q0(30);

    /* JADX INFO: renamed from: q0 */
    private static final String f73574q0 = Util.m74051q0(31);

    /* JADX INFO: renamed from: r0 */
    public static final Bundleable.Creator f73575r0 = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.j0
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Format.m67567e(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final int f73576A;

    /* JADX INFO: renamed from: B */
    public final int f73577B;

    /* JADX INFO: renamed from: C */
    public final int f73578C;

    /* JADX INFO: renamed from: D */
    public final int f73579D;

    /* JADX INFO: renamed from: E */
    public final int f73580E;

    /* JADX INFO: renamed from: F */
    public final int f73581F;

    /* JADX INFO: renamed from: G */
    public final int f73582G;

    /* JADX INFO: renamed from: H */
    public final int f73583H;

    /* JADX INFO: renamed from: I */
    public final int f73584I;

    /* JADX INFO: renamed from: J */
    private int f73585J;

    /* JADX INFO: renamed from: b */
    public final String f73586b;

    /* JADX INFO: renamed from: c */
    public final String f73587c;

    /* JADX INFO: renamed from: d */
    public final String f73588d;

    /* JADX INFO: renamed from: f */
    public final int f73589f;

    /* JADX INFO: renamed from: g */
    public final int f73590g;

    /* JADX INFO: renamed from: h */
    public final int f73591h;

    /* JADX INFO: renamed from: i */
    public final int f73592i;

    /* JADX INFO: renamed from: j */
    public final int f73593j;

    /* JADX INFO: renamed from: k */
    public final String f73594k;

    /* JADX INFO: renamed from: l */
    public final Metadata f73595l;

    /* JADX INFO: renamed from: m */
    public final String f73596m;

    /* JADX INFO: renamed from: n */
    public final String f73597n;

    /* JADX INFO: renamed from: o */
    public final int f73598o;

    /* JADX INFO: renamed from: p */
    public final List f73599p;

    /* JADX INFO: renamed from: q */
    public final DrmInitData f73600q;

    /* JADX INFO: renamed from: r */
    public final long f73601r;

    /* JADX INFO: renamed from: s */
    public final int f73602s;

    /* JADX INFO: renamed from: t */
    public final int f73603t;

    /* JADX INFO: renamed from: u */
    public final float f73604u;

    /* JADX INFO: renamed from: v */
    public final int f73605v;

    /* JADX INFO: renamed from: w */
    public final float f73606w;

    /* JADX INFO: renamed from: x */
    public final byte[] f73607x;

    /* JADX INFO: renamed from: y */
    public final int f73608y;

    /* JADX INFO: renamed from: z */
    public final ColorInfo f73609z;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        private int f73610A;

        /* JADX INFO: renamed from: B */
        private int f73611B;

        /* JADX INFO: renamed from: C */
        private int f73612C;

        /* JADX INFO: renamed from: D */
        private int f73613D;

        /* JADX INFO: renamed from: E */
        private int f73614E;

        /* JADX INFO: renamed from: F */
        private int f73615F;

        /* JADX INFO: renamed from: a */
        private String f73616a;

        /* JADX INFO: renamed from: b */
        private String f73617b;

        /* JADX INFO: renamed from: c */
        private String f73618c;

        /* JADX INFO: renamed from: d */
        private int f73619d;

        /* JADX INFO: renamed from: e */
        private int f73620e;

        /* JADX INFO: renamed from: f */
        private int f73621f;

        /* JADX INFO: renamed from: g */
        private int f73622g;

        /* JADX INFO: renamed from: h */
        private String f73623h;

        /* JADX INFO: renamed from: i */
        private Metadata f73624i;

        /* JADX INFO: renamed from: j */
        private String f73625j;

        /* JADX INFO: renamed from: k */
        private String f73626k;

        /* JADX INFO: renamed from: l */
        private int f73627l;

        /* JADX INFO: renamed from: m */
        private List f73628m;

        /* JADX INFO: renamed from: n */
        private DrmInitData f73629n;

        /* JADX INFO: renamed from: o */
        private long f73630o;

        /* JADX INFO: renamed from: p */
        private int f73631p;

        /* JADX INFO: renamed from: q */
        private int f73632q;

        /* JADX INFO: renamed from: r */
        private float f73633r;

        /* JADX INFO: renamed from: s */
        private int f73634s;

        /* JADX INFO: renamed from: t */
        private float f73635t;

        /* JADX INFO: renamed from: u */
        private byte[] f73636u;

        /* JADX INFO: renamed from: v */
        private int f73637v;

        /* JADX INFO: renamed from: w */
        private ColorInfo f73638w;

        /* JADX INFO: renamed from: x */
        private int f73639x;

        /* JADX INFO: renamed from: y */
        private int f73640y;

        /* JADX INFO: renamed from: z */
        private int f73641z;

        public Builder() {
            this.f73621f = -1;
            this.f73622g = -1;
            this.f73627l = -1;
            this.f73630o = Long.MAX_VALUE;
            this.f73631p = -1;
            this.f73632q = -1;
            this.f73633r = -1.0f;
            this.f73635t = 1.0f;
            this.f73637v = -1;
            this.f73639x = -1;
            this.f73640y = -1;
            this.f73641z = -1;
            this.f73612C = -1;
            this.f73613D = -1;
            this.f73614E = -1;
            this.f73615F = 0;
        }

        private Builder(Format format) {
            this.f73616a = format.f73586b;
            this.f73617b = format.f73587c;
            this.f73618c = format.f73588d;
            this.f73619d = format.f73589f;
            this.f73620e = format.f73590g;
            this.f73621f = format.f73591h;
            this.f73622g = format.f73592i;
            this.f73623h = format.f73594k;
            this.f73624i = format.f73595l;
            this.f73625j = format.f73596m;
            this.f73626k = format.f73597n;
            this.f73627l = format.f73598o;
            this.f73628m = format.f73599p;
            this.f73629n = format.f73600q;
            this.f73630o = format.f73601r;
            this.f73631p = format.f73602s;
            this.f73632q = format.f73603t;
            this.f73633r = format.f73604u;
            this.f73634s = format.f73605v;
            this.f73635t = format.f73606w;
            this.f73636u = format.f73607x;
            this.f73637v = format.f73608y;
            this.f73638w = format.f73609z;
            this.f73639x = format.f73576A;
            this.f73640y = format.f73577B;
            this.f73641z = format.f73578C;
            this.f73610A = format.f73579D;
            this.f73611B = format.f73580E;
            this.f73612C = format.f73581F;
            this.f73613D = format.f73582G;
            this.f73614E = format.f73583H;
            this.f73615F = format.f73584I;
        }

        /* JADX INFO: renamed from: G */
        public Format m67608G() {
            return new Format(this);
        }

        /* JADX INFO: renamed from: H */
        public Builder m67609H(int i3) {
            this.f73612C = i3;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public Builder m67610I(int i3) {
            this.f73621f = i3;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder m67611J(int i3) {
            this.f73639x = i3;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public Builder m67612K(String str) {
            this.f73623h = str;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public Builder m67613L(ColorInfo colorInfo) {
            this.f73638w = colorInfo;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public Builder m67614M(String str) {
            this.f73625j = str;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public Builder m67615N(int i3) {
            this.f73615F = i3;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public Builder m67616O(DrmInitData drmInitData) {
            this.f73629n = drmInitData;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public Builder m67617P(int i3) {
            this.f73610A = i3;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public Builder m67618Q(int i3) {
            this.f73611B = i3;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public Builder m67619R(float f3) {
            this.f73633r = f3;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public Builder m67620S(int i3) {
            this.f73632q = i3;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public Builder m67621T(int i3) {
            this.f73616a = Integer.toString(i3);
            return this;
        }

        /* JADX INFO: renamed from: U */
        public Builder m67622U(String str) {
            this.f73616a = str;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public Builder m67623V(List list) {
            this.f73628m = list;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public Builder m67624W(String str) {
            this.f73617b = str;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public Builder m67625X(String str) {
            this.f73618c = str;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public Builder m67626Y(int i3) {
            this.f73627l = i3;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public Builder m67627Z(Metadata metadata) {
            this.f73624i = metadata;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public Builder m67628a0(int i3) {
            this.f73641z = i3;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public Builder m67629b0(int i3) {
            this.f73622g = i3;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public Builder m67630c0(float f3) {
            this.f73635t = f3;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public Builder m67631d0(byte[] bArr) {
            this.f73636u = bArr;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public Builder m67632e0(int i3) {
            this.f73620e = i3;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public Builder m67633f0(int i3) {
            this.f73634s = i3;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public Builder m67634g0(String str) {
            this.f73626k = str;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public Builder m67635h0(int i3) {
            this.f73640y = i3;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public Builder m67636i0(int i3) {
            this.f73619d = i3;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public Builder m67637j0(int i3) {
            this.f73637v = i3;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public Builder m67638k0(long j3) {
            this.f73630o = j3;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public Builder m67639l0(int i3) {
            this.f73613D = i3;
            return this;
        }

        /* JADX INFO: renamed from: m0 */
        public Builder m67640m0(int i3) {
            this.f73614E = i3;
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public Builder m67641n0(int i3) {
            this.f73631p = i3;
            return this;
        }
    }

    private Format(Builder builder) {
        this.f73586b = builder.f73616a;
        this.f73587c = builder.f73617b;
        this.f73588d = Util.m73964D0(builder.f73618c);
        this.f73589f = builder.f73619d;
        this.f73590g = builder.f73620e;
        int i3 = builder.f73621f;
        this.f73591h = i3;
        int i4 = builder.f73622g;
        this.f73592i = i4;
        this.f73593j = i4 != -1 ? i4 : i3;
        this.f73594k = builder.f73623h;
        this.f73595l = builder.f73624i;
        this.f73596m = builder.f73625j;
        this.f73597n = builder.f73626k;
        this.f73598o = builder.f73627l;
        this.f73599p = builder.f73628m == null ? Collections.emptyList() : builder.f73628m;
        DrmInitData drmInitData = builder.f73629n;
        this.f73600q = drmInitData;
        this.f73601r = builder.f73630o;
        this.f73602s = builder.f73631p;
        this.f73603t = builder.f73632q;
        this.f73604u = builder.f73633r;
        this.f73605v = builder.f73634s == -1 ? 0 : builder.f73634s;
        this.f73606w = builder.f73635t == -1.0f ? 1.0f : builder.f73635t;
        this.f73607x = builder.f73636u;
        this.f73608y = builder.f73637v;
        this.f73609z = builder.f73638w;
        this.f73576A = builder.f73639x;
        this.f73577B = builder.f73640y;
        this.f73578C = builder.f73641z;
        this.f73579D = builder.f73610A == -1 ? 0 : builder.f73610A;
        this.f73580E = builder.f73611B != -1 ? builder.f73611B : 0;
        this.f73581F = builder.f73612C;
        this.f73582G = builder.f73613D;
        this.f73583H = builder.f73614E;
        if (builder.f73615F != 0 || drmInitData == null) {
            this.f73584I = builder.f73615F;
        } else {
            this.f73584I = 1;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Object m67566d(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Format m67567e(Bundle bundle) {
        Builder builder = new Builder();
        BundleableUtil.m73604c(bundle);
        String string = bundle.getString(f73543L);
        Format format = f73542K;
        builder.m67622U((String) m67566d(string, format.f73586b)).m67624W((String) m67566d(bundle.getString(f73544M), format.f73587c)).m67625X((String) m67566d(bundle.getString(f73545N), format.f73588d)).m67636i0(bundle.getInt(f73546O, format.f73589f)).m67632e0(bundle.getInt(f73547P, format.f73590g)).m67610I(bundle.getInt(f73548Q, format.f73591h)).m67629b0(bundle.getInt(f73549R, format.f73592i)).m67612K((String) m67566d(bundle.getString(f73550S), format.f73594k)).m67627Z((Metadata) m67566d((Metadata) bundle.getParcelable(f73551T), format.f73595l)).m67614M((String) m67566d(bundle.getString(f73552U), format.f73596m)).m67634g0((String) m67566d(bundle.getString(f73553V), format.f73597n)).m67626Y(bundle.getInt(f73554W, format.f73598o));
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(m67568h(i3));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i3++;
        }
        Builder builderM67616O = builder.m67623V(arrayList).m67616O((DrmInitData) bundle.getParcelable(f73556Y));
        String str = f73557Z;
        Format format2 = f73542K;
        builderM67616O.m67638k0(bundle.getLong(str, format2.f73601r)).m67641n0(bundle.getInt(f73558a0, format2.f73602s)).m67620S(bundle.getInt(f73559b0, format2.f73603t)).m67619R(bundle.getFloat(f73560c0, format2.f73604u)).m67633f0(bundle.getInt(f73561d0, format2.f73605v)).m67630c0(bundle.getFloat(f73562e0, format2.f73606w)).m67631d0(bundle.getByteArray(f73563f0)).m67637j0(bundle.getInt(f73564g0, format2.f73608y));
        Bundle bundle2 = bundle.getBundle(f73565h0);
        if (bundle2 != null) {
            builder.m67613L((ColorInfo) ColorInfo.f80661n.fromBundle(bundle2));
        }
        builder.m67611J(bundle.getInt(f73566i0, format2.f73576A)).m67635h0(bundle.getInt(f73567j0, format2.f73577B)).m67628a0(bundle.getInt(f73568k0, format2.f73578C)).m67617P(bundle.getInt(f73569l0, format2.f73579D)).m67618Q(bundle.getInt(f73570m0, format2.f73580E)).m67609H(bundle.getInt(f73571n0, format2.f73581F)).m67639l0(bundle.getInt(f73573p0, format2.f73582G)).m67640m0(bundle.getInt(f73574q0, format2.f73583H)).m67615N(bundle.getInt(f73572o0, format2.f73584I));
        return builder.m67608G();
    }

    /* JADX INFO: renamed from: h */
    private static String m67568h(int i3) {
        return f73555X + "_" + Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: j */
    public static String m67569j(Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f73586b);
        sb.append(", mimeType=");
        sb.append(format.f73597n);
        if (format.f73593j != -1) {
            sb.append(", bitrate=");
            sb.append(format.f73593j);
        }
        if (format.f73594k != null) {
            sb.append(", codecs=");
            sb.append(format.f73594k);
        }
        if (format.f73600q != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i3 = 0;
            while (true) {
                DrmInitData drmInitData = format.f73600q;
                if (i3 >= drmInitData.f75153f) {
                    break;
                }
                UUID uuid = drmInitData.m69179e(i3).f75155c;
                if (uuid.equals(C9702C.f73343b)) {
                    linkedHashSet.add(C16907C.CENC_TYPE_cenc);
                } else if (uuid.equals(C9702C.f73344c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C9702C.f73346e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C9702C.f73345d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C9702C.f73342a)) {
                    linkedHashSet.add(GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i3++;
            }
            sb.append(", drm=[");
            Joiner.m79243h(',').m79246c(sb, linkedHashSet);
            sb.append(']');
        }
        if (format.f73602s != -1 && format.f73603t != -1) {
            sb.append(", res=");
            sb.append(format.f73602s);
            sb.append("x");
            sb.append(format.f73603t);
        }
        ColorInfo colorInfo = format.f73609z;
        if (colorInfo != null && colorInfo.m74100g()) {
            sb.append(", color=");
            sb.append(format.f73609z.m74101k());
        }
        if (format.f73604u != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f73604u);
        }
        if (format.f73576A != -1) {
            sb.append(", channels=");
            sb.append(format.f73576A);
        }
        if (format.f73577B != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f73577B);
        }
        if (format.f73588d != null) {
            sb.append(", language=");
            sb.append(format.f73588d);
        }
        if (format.f73587c != null) {
            sb.append(", label=");
            sb.append(format.f73587c);
        }
        if (format.f73589f != 0) {
            ArrayList arrayList = new ArrayList();
            if ((format.f73589f & 4) != 0) {
                arrayList.add("auto");
            }
            if ((format.f73589f & 1) != 0) {
                arrayList.add("default");
            }
            if ((format.f73589f & 2) != 0) {
                arrayList.add("forced");
            }
            sb.append(", selectionFlags=[");
            Joiner.m79243h(',').m79246c(sb, arrayList);
            sb.append(C14170v8.i.f104248e);
        }
        if (format.f73590g != 0) {
            ArrayList arrayList2 = new ArrayList();
            if ((format.f73590g & 1) != 0) {
                arrayList2.add(C14170v8.h.f104162Z);
            }
            if ((format.f73590g & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((format.f73590g & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((format.f73590g & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((format.f73590g & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((format.f73590g & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((format.f73590g & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((format.f73590g & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((format.f73590g & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((format.f73590g & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((format.f73590g & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((format.f73590g & C13781a.f101803n) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((format.f73590g & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((format.f73590g & Segment.SIZE) != 0) {
                arrayList2.add("easy-read");
            }
            if ((format.f73590g & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                arrayList2.add("trick-play");
            }
            sb.append(", roleFlags=[");
            Joiner.m79243h(',').m79246c(sb, arrayList2);
            sb.append(C14170v8.i.f104248e);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public Builder m67570b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: c */
    public Format m67571c(int i3) {
        return m67570b().m67615N(i3).m67608G();
    }

    public boolean equals(Object obj) {
        int i3;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i4 = this.f73585J;
        return (i4 == 0 || (i3 = format.f73585J) == 0 || i4 == i3) && this.f73589f == format.f73589f && this.f73590g == format.f73590g && this.f73591h == format.f73591h && this.f73592i == format.f73592i && this.f73598o == format.f73598o && this.f73601r == format.f73601r && this.f73602s == format.f73602s && this.f73603t == format.f73603t && this.f73605v == format.f73605v && this.f73608y == format.f73608y && this.f73576A == format.f73576A && this.f73577B == format.f73577B && this.f73578C == format.f73578C && this.f73579D == format.f73579D && this.f73580E == format.f73580E && this.f73581F == format.f73581F && this.f73582G == format.f73582G && this.f73583H == format.f73583H && this.f73584I == format.f73584I && Float.compare(this.f73604u, format.f73604u) == 0 && Float.compare(this.f73606w, format.f73606w) == 0 && Util.m74015c(this.f73586b, format.f73586b) && Util.m74015c(this.f73587c, format.f73587c) && Util.m74015c(this.f73594k, format.f73594k) && Util.m74015c(this.f73596m, format.f73596m) && Util.m74015c(this.f73597n, format.f73597n) && Util.m74015c(this.f73588d, format.f73588d) && Arrays.equals(this.f73607x, format.f73607x) && Util.m74015c(this.f73595l, format.f73595l) && Util.m74015c(this.f73609z, format.f73609z) && Util.m74015c(this.f73600q, format.f73600q) && m67573g(format);
    }

    /* JADX INFO: renamed from: f */
    public int m67572f() {
        int i3;
        int i4 = this.f73602s;
        if (i4 == -1 || (i3 = this.f73603t) == -1) {
            return -1;
        }
        return i4 * i3;
    }

    /* JADX INFO: renamed from: g */
    public boolean m67573g(Format format) {
        if (this.f73599p.size() != format.f73599p.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f73599p.size(); i3++) {
            if (!Arrays.equals((byte[]) this.f73599p.get(i3), (byte[]) format.f73599p.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f73585J == 0) {
            String str = this.f73586b;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f73587c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f73588d;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f73589f) * 31) + this.f73590g) * 31) + this.f73591h) * 31) + this.f73592i) * 31;
            String str4 = this.f73594k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f73595l;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f73596m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f73597n;
            this.f73585J = ((((((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f73598o) * 31) + ((int) this.f73601r)) * 31) + this.f73602s) * 31) + this.f73603t) * 31) + Float.floatToIntBits(this.f73604u)) * 31) + this.f73605v) * 31) + Float.floatToIntBits(this.f73606w)) * 31) + this.f73608y) * 31) + this.f73576A) * 31) + this.f73577B) * 31) + this.f73578C) * 31) + this.f73579D) * 31) + this.f73580E) * 31) + this.f73581F) * 31) + this.f73582G) * 31) + this.f73583H) * 31) + this.f73584I;
        }
        return this.f73585J;
    }

    /* JADX INFO: renamed from: i */
    public Bundle m67574i(boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putString(f73543L, this.f73586b);
        bundle.putString(f73544M, this.f73587c);
        bundle.putString(f73545N, this.f73588d);
        bundle.putInt(f73546O, this.f73589f);
        bundle.putInt(f73547P, this.f73590g);
        bundle.putInt(f73548Q, this.f73591h);
        bundle.putInt(f73549R, this.f73592i);
        bundle.putString(f73550S, this.f73594k);
        if (!z2) {
            bundle.putParcelable(f73551T, this.f73595l);
        }
        bundle.putString(f73552U, this.f73596m);
        bundle.putString(f73553V, this.f73597n);
        bundle.putInt(f73554W, this.f73598o);
        for (int i3 = 0; i3 < this.f73599p.size(); i3++) {
            bundle.putByteArray(m67568h(i3), (byte[]) this.f73599p.get(i3));
        }
        bundle.putParcelable(f73556Y, this.f73600q);
        bundle.putLong(f73557Z, this.f73601r);
        bundle.putInt(f73558a0, this.f73602s);
        bundle.putInt(f73559b0, this.f73603t);
        bundle.putFloat(f73560c0, this.f73604u);
        bundle.putInt(f73561d0, this.f73605v);
        bundle.putFloat(f73562e0, this.f73606w);
        bundle.putByteArray(f73563f0, this.f73607x);
        bundle.putInt(f73564g0, this.f73608y);
        ColorInfo colorInfo = this.f73609z;
        if (colorInfo != null) {
            bundle.putBundle(f73565h0, colorInfo.toBundle());
        }
        bundle.putInt(f73566i0, this.f73576A);
        bundle.putInt(f73567j0, this.f73577B);
        bundle.putInt(f73568k0, this.f73578C);
        bundle.putInt(f73569l0, this.f73579D);
        bundle.putInt(f73570m0, this.f73580E);
        bundle.putInt(f73571n0, this.f73581F);
        bundle.putInt(f73573p0, this.f73582G);
        bundle.putInt(f73574q0, this.f73583H);
        bundle.putInt(f73572o0, this.f73584I);
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public Format m67575k(Format format) {
        String str;
        if (this == format) {
            return this;
        }
        int iM73774k = MimeTypes.m73774k(this.f73597n);
        String str2 = format.f73586b;
        String str3 = format.f73587c;
        if (str3 == null) {
            str3 = this.f73587c;
        }
        String str4 = this.f73588d;
        if ((iM73774k == 3 || iM73774k == 1) && (str = format.f73588d) != null) {
            str4 = str;
        }
        int i3 = this.f73591h;
        if (i3 == -1) {
            i3 = format.f73591h;
        }
        int i4 = this.f73592i;
        if (i4 == -1) {
            i4 = format.f73592i;
        }
        String str5 = this.f73594k;
        if (str5 == null) {
            String strM73979L = Util.m73979L(format.f73594k, iM73774k);
            if (Util.m74002W0(strM73979L).length == 1) {
                str5 = strM73979L;
            }
        }
        Metadata metadata = this.f73595l;
        Metadata metadataM70269b = metadata == null ? format.f73595l : metadata.m70269b(format.f73595l);
        float f3 = this.f73604u;
        if (f3 == -1.0f && iM73774k == 2) {
            f3 = format.f73604u;
        }
        return m67570b().m67622U(str2).m67624W(str3).m67625X(str4).m67636i0(this.f73589f | format.f73589f).m67632e0(this.f73590g | format.f73590g).m67610I(i3).m67629b0(i4).m67612K(str5).m67627Z(metadataM70269b).m67616O(DrmInitData.m69176d(format.f73600q, this.f73600q)).m67619R(f3).m67608G();
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        return m67574i(false);
    }

    public String toString() {
        return "Format(" + this.f73586b + ", " + this.f73587c + ", " + this.f73596m + ", " + this.f73597n + ", " + this.f73594k + ", " + this.f73593j + ", " + this.f73588d + ", [" + this.f73602s + ", " + this.f73603t + ", " + this.f73604u + ", " + this.f73609z + "], [" + this.f73576A + ", " + this.f73577B + "])";
    }
}
