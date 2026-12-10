package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
public final class Format implements Bundleable {

    /* JADX INFO: renamed from: L */
    private static final Format f38891L = new Builder().m31882H();

    /* JADX INFO: renamed from: M */
    private static final String f38892M = Util.m33029t0(0);

    /* JADX INFO: renamed from: N */
    private static final String f38893N = Util.m33029t0(1);

    /* JADX INFO: renamed from: O */
    private static final String f38894O = Util.m33029t0(2);

    /* JADX INFO: renamed from: P */
    private static final String f38895P = Util.m33029t0(3);

    /* JADX INFO: renamed from: Q */
    private static final String f38896Q = Util.m33029t0(4);

    /* JADX INFO: renamed from: R */
    private static final String f38897R = Util.m33029t0(5);

    /* JADX INFO: renamed from: S */
    private static final String f38898S = Util.m33029t0(6);

    /* JADX INFO: renamed from: T */
    private static final String f38899T = Util.m33029t0(7);

    /* JADX INFO: renamed from: U */
    private static final String f38900U = Util.m33029t0(8);

    /* JADX INFO: renamed from: V */
    private static final String f38901V = Util.m33029t0(9);

    /* JADX INFO: renamed from: W */
    private static final String f38902W = Util.m33029t0(10);

    /* JADX INFO: renamed from: X */
    private static final String f38903X = Util.m33029t0(11);

    /* JADX INFO: renamed from: Y */
    private static final String f38904Y = Util.m33029t0(12);

    /* JADX INFO: renamed from: Z */
    private static final String f38905Z = Util.m33029t0(13);

    /* JADX INFO: renamed from: a0 */
    private static final String f38906a0 = Util.m33029t0(14);

    /* JADX INFO: renamed from: b0 */
    private static final String f38907b0 = Util.m33029t0(15);

    /* JADX INFO: renamed from: c0 */
    private static final String f38908c0 = Util.m33029t0(16);

    /* JADX INFO: renamed from: d0 */
    private static final String f38909d0 = Util.m33029t0(17);

    /* JADX INFO: renamed from: e0 */
    private static final String f38910e0 = Util.m33029t0(18);

    /* JADX INFO: renamed from: f0 */
    private static final String f38911f0 = Util.m33029t0(19);

    /* JADX INFO: renamed from: g0 */
    private static final String f38912g0 = Util.m33029t0(20);

    /* JADX INFO: renamed from: h0 */
    private static final String f38913h0 = Util.m33029t0(21);

    /* JADX INFO: renamed from: i0 */
    private static final String f38914i0 = Util.m33029t0(22);

    /* JADX INFO: renamed from: j0 */
    private static final String f38915j0 = Util.m33029t0(23);

    /* JADX INFO: renamed from: k0 */
    private static final String f38916k0 = Util.m33029t0(24);

    /* JADX INFO: renamed from: l0 */
    private static final String f38917l0 = Util.m33029t0(25);

    /* JADX INFO: renamed from: m0 */
    private static final String f38918m0 = Util.m33029t0(26);

    /* JADX INFO: renamed from: n0 */
    private static final String f38919n0 = Util.m33029t0(27);

    /* JADX INFO: renamed from: o0 */
    private static final String f38920o0 = Util.m33029t0(28);

    /* JADX INFO: renamed from: p0 */
    private static final String f38921p0 = Util.m33029t0(29);

    /* JADX INFO: renamed from: q0 */
    private static final String f38922q0 = Util.m33029t0(30);

    /* JADX INFO: renamed from: r0 */
    private static final String f38923r0 = Util.m33029t0(31);

    /* JADX INFO: renamed from: s0 */
    public static final Bundleable.Creator f38924s0 = new Bundleable.Creator() { // from class: androidx.media3.common.k
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Format.m31840e(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final int f38925A;

    /* JADX INFO: renamed from: B */
    public final int f38926B;

    /* JADX INFO: renamed from: C */
    public final int f38927C;

    /* JADX INFO: renamed from: D */
    public final int f38928D;

    /* JADX INFO: renamed from: E */
    public final int f38929E;

    /* JADX INFO: renamed from: F */
    public final int f38930F;

    /* JADX INFO: renamed from: G */
    public final int f38931G;

    /* JADX INFO: renamed from: H */
    public final int f38932H;

    /* JADX INFO: renamed from: I */
    public final int f38933I;

    /* JADX INFO: renamed from: J */
    public final int f38934J;

    /* JADX INFO: renamed from: K */
    private int f38935K;

    /* JADX INFO: renamed from: b */
    public final String f38936b;

    /* JADX INFO: renamed from: c */
    public final String f38937c;

    /* JADX INFO: renamed from: d */
    public final String f38938d;

    /* JADX INFO: renamed from: f */
    public final int f38939f;

    /* JADX INFO: renamed from: g */
    public final int f38940g;

    /* JADX INFO: renamed from: h */
    public final int f38941h;

    /* JADX INFO: renamed from: i */
    public final int f38942i;

    /* JADX INFO: renamed from: j */
    public final int f38943j;

    /* JADX INFO: renamed from: k */
    public final String f38944k;

    /* JADX INFO: renamed from: l */
    public final Metadata f38945l;

    /* JADX INFO: renamed from: m */
    public final String f38946m;

    /* JADX INFO: renamed from: n */
    public final String f38947n;

    /* JADX INFO: renamed from: o */
    public final int f38948o;

    /* JADX INFO: renamed from: p */
    public final List f38949p;

    /* JADX INFO: renamed from: q */
    public final DrmInitData f38950q;

    /* JADX INFO: renamed from: r */
    public final long f38951r;

    /* JADX INFO: renamed from: s */
    public final int f38952s;

    /* JADX INFO: renamed from: t */
    public final int f38953t;

    /* JADX INFO: renamed from: u */
    public final float f38954u;

    /* JADX INFO: renamed from: v */
    public final int f38955v;

    /* JADX INFO: renamed from: w */
    public final float f38956w;

    /* JADX INFO: renamed from: x */
    public final byte[] f38957x;

    /* JADX INFO: renamed from: y */
    public final int f38958y;

    /* JADX INFO: renamed from: z */
    public final ColorInfo f38959z;

    /* JADX INFO: loaded from: classes4.dex */
    @UnstableApi
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        private int f38960A;

        /* JADX INFO: renamed from: B */
        private int f38961B;

        /* JADX INFO: renamed from: C */
        private int f38962C;

        /* JADX INFO: renamed from: D */
        private int f38963D;

        /* JADX INFO: renamed from: E */
        private int f38964E;

        /* JADX INFO: renamed from: F */
        private int f38965F;

        /* JADX INFO: renamed from: G */
        private int f38966G;

        /* JADX INFO: renamed from: a */
        private String f38967a;

        /* JADX INFO: renamed from: b */
        private String f38968b;

        /* JADX INFO: renamed from: c */
        private String f38969c;

        /* JADX INFO: renamed from: d */
        private int f38970d;

        /* JADX INFO: renamed from: e */
        private int f38971e;

        /* JADX INFO: renamed from: f */
        private int f38972f;

        /* JADX INFO: renamed from: g */
        private int f38973g;

        /* JADX INFO: renamed from: h */
        private String f38974h;

        /* JADX INFO: renamed from: i */
        private Metadata f38975i;

        /* JADX INFO: renamed from: j */
        private String f38976j;

        /* JADX INFO: renamed from: k */
        private String f38977k;

        /* JADX INFO: renamed from: l */
        private int f38978l;

        /* JADX INFO: renamed from: m */
        private List f38979m;

        /* JADX INFO: renamed from: n */
        private DrmInitData f38980n;

        /* JADX INFO: renamed from: o */
        private long f38981o;

        /* JADX INFO: renamed from: p */
        private int f38982p;

        /* JADX INFO: renamed from: q */
        private int f38983q;

        /* JADX INFO: renamed from: r */
        private float f38984r;

        /* JADX INFO: renamed from: s */
        private int f38985s;

        /* JADX INFO: renamed from: t */
        private float f38986t;

        /* JADX INFO: renamed from: u */
        private byte[] f38987u;

        /* JADX INFO: renamed from: v */
        private int f38988v;

        /* JADX INFO: renamed from: w */
        private ColorInfo f38989w;

        /* JADX INFO: renamed from: x */
        private int f38990x;

        /* JADX INFO: renamed from: y */
        private int f38991y;

        /* JADX INFO: renamed from: z */
        private int f38992z;

        public Builder() {
            this.f38972f = -1;
            this.f38973g = -1;
            this.f38978l = -1;
            this.f38981o = Long.MAX_VALUE;
            this.f38982p = -1;
            this.f38983q = -1;
            this.f38984r = -1.0f;
            this.f38986t = 1.0f;
            this.f38988v = -1;
            this.f38990x = -1;
            this.f38991y = -1;
            this.f38992z = -1;
            this.f38962C = -1;
            this.f38963D = 1;
            this.f38964E = -1;
            this.f38965F = -1;
            this.f38966G = 0;
        }

        private Builder(Format format) {
            this.f38967a = format.f38936b;
            this.f38968b = format.f38937c;
            this.f38969c = format.f38938d;
            this.f38970d = format.f38939f;
            this.f38971e = format.f38940g;
            this.f38972f = format.f38941h;
            this.f38973g = format.f38942i;
            this.f38974h = format.f38944k;
            this.f38975i = format.f38945l;
            this.f38976j = format.f38946m;
            this.f38977k = format.f38947n;
            this.f38978l = format.f38948o;
            this.f38979m = format.f38949p;
            this.f38980n = format.f38950q;
            this.f38981o = format.f38951r;
            this.f38982p = format.f38952s;
            this.f38983q = format.f38953t;
            this.f38984r = format.f38954u;
            this.f38985s = format.f38955v;
            this.f38986t = format.f38956w;
            this.f38987u = format.f38957x;
            this.f38988v = format.f38958y;
            this.f38989w = format.f38959z;
            this.f38990x = format.f38925A;
            this.f38991y = format.f38926B;
            this.f38992z = format.f38927C;
            this.f38960A = format.f38928D;
            this.f38961B = format.f38929E;
            this.f38962C = format.f38930F;
            this.f38963D = format.f38931G;
            this.f38964E = format.f38932H;
            this.f38965F = format.f38933I;
            this.f38966G = format.f38934J;
        }

        /* JADX INFO: renamed from: H */
        public Format m31882H() {
            return new Format(this);
        }

        /* JADX INFO: renamed from: I */
        public Builder m31883I(int i3) {
            this.f38962C = i3;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder m31884J(int i3) {
            this.f38972f = i3;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public Builder m31885K(int i3) {
            this.f38990x = i3;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public Builder m31886L(String str) {
            this.f38974h = str;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public Builder m31887M(ColorInfo colorInfo) {
            this.f38989w = colorInfo;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public Builder m31888N(String str) {
            this.f38976j = str;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public Builder m31889O(int i3) {
            this.f38966G = i3;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public Builder m31890P(int i3) {
            this.f38963D = i3;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public Builder m31891Q(DrmInitData drmInitData) {
            this.f38980n = drmInitData;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public Builder m31892R(int i3) {
            this.f38960A = i3;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public Builder m31893S(int i3) {
            this.f38961B = i3;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public Builder m31894T(float f3) {
            this.f38984r = f3;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public Builder m31895U(int i3) {
            this.f38983q = i3;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public Builder m31896V(int i3) {
            this.f38967a = Integer.toString(i3);
            return this;
        }

        /* JADX INFO: renamed from: W */
        public Builder m31897W(String str) {
            this.f38967a = str;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public Builder m31898X(List list) {
            this.f38979m = list;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public Builder m31899Y(String str) {
            this.f38968b = str;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public Builder m31900Z(String str) {
            this.f38969c = str;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public Builder m31901a0(int i3) {
            this.f38978l = i3;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public Builder m31902b0(Metadata metadata) {
            this.f38975i = metadata;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public Builder m31903c0(int i3) {
            this.f38992z = i3;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public Builder m31904d0(int i3) {
            this.f38973g = i3;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public Builder m31905e0(float f3) {
            this.f38986t = f3;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public Builder m31906f0(byte[] bArr) {
            this.f38987u = bArr;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public Builder m31907g0(int i3) {
            this.f38971e = i3;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public Builder m31908h0(int i3) {
            this.f38985s = i3;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public Builder m31909i0(String str) {
            this.f38977k = str;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public Builder m31910j0(int i3) {
            this.f38991y = i3;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public Builder m31911k0(int i3) {
            this.f38970d = i3;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public Builder m31912l0(int i3) {
            this.f38988v = i3;
            return this;
        }

        /* JADX INFO: renamed from: m0 */
        public Builder m31913m0(long j3) {
            this.f38981o = j3;
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public Builder m31914n0(int i3) {
            this.f38964E = i3;
            return this;
        }

        /* JADX INFO: renamed from: o0 */
        public Builder m31915o0(int i3) {
            this.f38965F = i3;
            return this;
        }

        /* JADX INFO: renamed from: p0 */
        public Builder m31916p0(int i3) {
            this.f38982p = i3;
            return this;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @UnstableApi
    public @interface CueReplacementBehavior {
    }

    private Format(Builder builder) {
        this.f38936b = builder.f38967a;
        this.f38937c = builder.f38968b;
        this.f38938d = Util.m32940I0(builder.f38969c);
        this.f38939f = builder.f38970d;
        this.f38940g = builder.f38971e;
        int i3 = builder.f38972f;
        this.f38941h = i3;
        int i4 = builder.f38973g;
        this.f38942i = i4;
        this.f38943j = i4 != -1 ? i4 : i3;
        this.f38944k = builder.f38974h;
        this.f38945l = builder.f38975i;
        this.f38946m = builder.f38976j;
        this.f38947n = builder.f38977k;
        this.f38948o = builder.f38978l;
        this.f38949p = builder.f38979m == null ? Collections.emptyList() : builder.f38979m;
        DrmInitData drmInitData = builder.f38980n;
        this.f38950q = drmInitData;
        this.f38951r = builder.f38981o;
        this.f38952s = builder.f38982p;
        this.f38953t = builder.f38983q;
        this.f38954u = builder.f38984r;
        this.f38955v = builder.f38985s == -1 ? 0 : builder.f38985s;
        this.f38956w = builder.f38986t == -1.0f ? 1.0f : builder.f38986t;
        this.f38957x = builder.f38987u;
        this.f38958y = builder.f38988v;
        this.f38959z = builder.f38989w;
        this.f38925A = builder.f38990x;
        this.f38926B = builder.f38991y;
        this.f38927C = builder.f38992z;
        this.f38928D = builder.f38960A == -1 ? 0 : builder.f38960A;
        this.f38929E = builder.f38961B != -1 ? builder.f38961B : 0;
        this.f38930F = builder.f38962C;
        this.f38931G = builder.f38963D;
        this.f38932H = builder.f38964E;
        this.f38933I = builder.f38965F;
        if (builder.f38966G != 0 || drmInitData == null) {
            this.f38934J = builder.f38966G;
        } else {
            this.f38934J = 1;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Object m31839d(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Format m31840e(Bundle bundle) {
        Builder builder = new Builder();
        BundleableUtil.m32662c(bundle);
        String string = bundle.getString(f38892M);
        Format format = f38891L;
        builder.m31897W((String) m31839d(string, format.f38936b)).m31899Y((String) m31839d(bundle.getString(f38893N), format.f38937c)).m31900Z((String) m31839d(bundle.getString(f38894O), format.f38938d)).m31911k0(bundle.getInt(f38895P, format.f38939f)).m31907g0(bundle.getInt(f38896Q, format.f38940g)).m31884J(bundle.getInt(f38897R, format.f38941h)).m31904d0(bundle.getInt(f38898S, format.f38942i)).m31886L((String) m31839d(bundle.getString(f38899T), format.f38944k)).m31902b0((Metadata) m31839d((Metadata) bundle.getParcelable(f38900U), format.f38945l)).m31888N((String) m31839d(bundle.getString(f38901V), format.f38946m)).m31909i0((String) m31839d(bundle.getString(f38902W), format.f38947n)).m31901a0(bundle.getInt(f38903X, format.f38948o));
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(m31841h(i3));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i3++;
        }
        Builder builderM31891Q = builder.m31898X(arrayList).m31891Q((DrmInitData) bundle.getParcelable(f38905Z));
        String str = f38906a0;
        Format format2 = f38891L;
        builderM31891Q.m31913m0(bundle.getLong(str, format2.f38951r)).m31916p0(bundle.getInt(f38907b0, format2.f38952s)).m31895U(bundle.getInt(f38908c0, format2.f38953t)).m31894T(bundle.getFloat(f38909d0, format2.f38954u)).m31908h0(bundle.getInt(f38910e0, format2.f38955v)).m31905e0(bundle.getFloat(f38911f0, format2.f38956w)).m31906f0(bundle.getByteArray(f38912g0)).m31912l0(bundle.getInt(f38913h0, format2.f38958y));
        Bundle bundle2 = bundle.getBundle(f38914i0);
        if (bundle2 != null) {
            builder.m31887M((ColorInfo) ColorInfo.f38850r.fromBundle(bundle2));
        }
        builder.m31885K(bundle.getInt(f38915j0, format2.f38925A)).m31910j0(bundle.getInt(f38916k0, format2.f38926B)).m31903c0(bundle.getInt(f38917l0, format2.f38927C)).m31892R(bundle.getInt(f38918m0, format2.f38928D)).m31893S(bundle.getInt(f38919n0, format2.f38929E)).m31883I(bundle.getInt(f38920o0, format2.f38930F)).m31914n0(bundle.getInt(f38922q0, format2.f38932H)).m31915o0(bundle.getInt(f38923r0, format2.f38933I)).m31889O(bundle.getInt(f38921p0, format2.f38934J));
        return builder.m31882H();
    }

    /* JADX INFO: renamed from: h */
    private static String m31841h(int i3) {
        return f38904Y + "_" + Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: j */
    public static String m31842j(Format format) {
        if (format == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.f38936b);
        sb.append(", mimeType=");
        sb.append(format.f38947n);
        if (format.f38946m != null) {
            sb.append(", container=");
            sb.append(format.f38946m);
        }
        if (format.f38943j != -1) {
            sb.append(", bitrate=");
            sb.append(format.f38943j);
        }
        if (format.f38944k != null) {
            sb.append(", codecs=");
            sb.append(format.f38944k);
        }
        if (format.f38950q != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i3 = 0;
            while (true) {
                DrmInitData drmInitData = format.f38950q;
                if (i3 >= drmInitData.f38882f) {
                    break;
                }
                UUID uuid = drmInitData.m31818e(i3).f38884c;
                if (uuid.equals(C2433C.f38838b)) {
                    linkedHashSet.add(C16907C.CENC_TYPE_cenc);
                } else if (uuid.equals(C2433C.f38839c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C2433C.f38841e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C2433C.f38840d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C2433C.f38837a)) {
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
        if (format.f38952s != -1 && format.f38953t != -1) {
            sb.append(", res=");
            sb.append(format.f38952s);
            sb.append("x");
            sb.append(format.f38953t);
        }
        ColorInfo colorInfo = format.f38959z;
        if (colorInfo != null && colorInfo.m31795j()) {
            sb.append(", color=");
            sb.append(format.f38959z.m31796o());
        }
        if (format.f38954u != -1.0f) {
            sb.append(", fps=");
            sb.append(format.f38954u);
        }
        if (format.f38925A != -1) {
            sb.append(", channels=");
            sb.append(format.f38925A);
        }
        if (format.f38926B != -1) {
            sb.append(", sample_rate=");
            sb.append(format.f38926B);
        }
        if (format.f38938d != null) {
            sb.append(", language=");
            sb.append(format.f38938d);
        }
        if (format.f38937c != null) {
            sb.append(", label=");
            sb.append(format.f38937c);
        }
        if (format.f38939f != 0) {
            ArrayList arrayList = new ArrayList();
            if ((format.f38939f & 4) != 0) {
                arrayList.add("auto");
            }
            if ((format.f38939f & 1) != 0) {
                arrayList.add("default");
            }
            if ((format.f38939f & 2) != 0) {
                arrayList.add("forced");
            }
            sb.append(", selectionFlags=[");
            Joiner.m79243h(',').m79246c(sb, arrayList);
            sb.append(C14170v8.i.f104248e);
        }
        if (format.f38940g != 0) {
            ArrayList arrayList2 = new ArrayList();
            if ((format.f38940g & 1) != 0) {
                arrayList2.add(C14170v8.h.f104162Z);
            }
            if ((format.f38940g & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((format.f38940g & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((format.f38940g & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((format.f38940g & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((format.f38940g & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((format.f38940g & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((format.f38940g & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((format.f38940g & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((format.f38940g & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((format.f38940g & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((format.f38940g & C13781a.f101803n) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((format.f38940g & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((format.f38940g & Segment.SIZE) != 0) {
                arrayList2.add("easy-read");
            }
            if ((format.f38940g & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                arrayList2.add("trick-play");
            }
            sb.append(", roleFlags=[");
            Joiner.m79243h(',').m79246c(sb, arrayList2);
            sb.append(C14170v8.i.f104248e);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public Builder m31843b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: c */
    public Format m31844c(int i3) {
        return m31843b().m31889O(i3).m31882H();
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
        int i4 = this.f38935K;
        return (i4 == 0 || (i3 = format.f38935K) == 0 || i4 == i3) && this.f38939f == format.f38939f && this.f38940g == format.f38940g && this.f38941h == format.f38941h && this.f38942i == format.f38942i && this.f38948o == format.f38948o && this.f38951r == format.f38951r && this.f38952s == format.f38952s && this.f38953t == format.f38953t && this.f38955v == format.f38955v && this.f38958y == format.f38958y && this.f38925A == format.f38925A && this.f38926B == format.f38926B && this.f38927C == format.f38927C && this.f38928D == format.f38928D && this.f38929E == format.f38929E && this.f38930F == format.f38930F && this.f38932H == format.f38932H && this.f38933I == format.f38933I && this.f38934J == format.f38934J && Float.compare(this.f38954u, format.f38954u) == 0 && Float.compare(this.f38956w, format.f38956w) == 0 && Util.m32981c(this.f38936b, format.f38936b) && Util.m32981c(this.f38937c, format.f38937c) && Util.m32981c(this.f38944k, format.f38944k) && Util.m32981c(this.f38946m, format.f38946m) && Util.m32981c(this.f38947n, format.f38947n) && Util.m32981c(this.f38938d, format.f38938d) && Arrays.equals(this.f38957x, format.f38957x) && Util.m32981c(this.f38945l, format.f38945l) && Util.m32981c(this.f38959z, format.f38959z) && Util.m32981c(this.f38950q, format.f38950q) && m31846g(format);
    }

    /* JADX INFO: renamed from: f */
    public int m31845f() {
        int i3;
        int i4 = this.f38952s;
        if (i4 == -1 || (i3 = this.f38953t) == -1) {
            return -1;
        }
        return i4 * i3;
    }

    /* JADX INFO: renamed from: g */
    public boolean m31846g(Format format) {
        if (this.f38949p.size() != format.f38949p.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f38949p.size(); i3++) {
            if (!Arrays.equals((byte[]) this.f38949p.get(i3), (byte[]) format.f38949p.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f38935K == 0) {
            String str = this.f38936b;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f38937c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f38938d;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f38939f) * 31) + this.f38940g) * 31) + this.f38941h) * 31) + this.f38942i) * 31;
            String str4 = this.f38944k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f38945l;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f38946m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f38947n;
            this.f38935K = ((((((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f38948o) * 31) + ((int) this.f38951r)) * 31) + this.f38952s) * 31) + this.f38953t) * 31) + Float.floatToIntBits(this.f38954u)) * 31) + this.f38955v) * 31) + Float.floatToIntBits(this.f38956w)) * 31) + this.f38958y) * 31) + this.f38925A) * 31) + this.f38926B) * 31) + this.f38927C) * 31) + this.f38928D) * 31) + this.f38929E) * 31) + this.f38930F) * 31) + this.f38932H) * 31) + this.f38933I) * 31) + this.f38934J;
        }
        return this.f38935K;
    }

    /* JADX INFO: renamed from: i */
    public Bundle m31847i(boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putString(f38892M, this.f38936b);
        bundle.putString(f38893N, this.f38937c);
        bundle.putString(f38894O, this.f38938d);
        bundle.putInt(f38895P, this.f38939f);
        bundle.putInt(f38896Q, this.f38940g);
        bundle.putInt(f38897R, this.f38941h);
        bundle.putInt(f38898S, this.f38942i);
        bundle.putString(f38899T, this.f38944k);
        if (!z2) {
            bundle.putParcelable(f38900U, this.f38945l);
        }
        bundle.putString(f38901V, this.f38946m);
        bundle.putString(f38902W, this.f38947n);
        bundle.putInt(f38903X, this.f38948o);
        for (int i3 = 0; i3 < this.f38949p.size(); i3++) {
            bundle.putByteArray(m31841h(i3), (byte[]) this.f38949p.get(i3));
        }
        bundle.putParcelable(f38905Z, this.f38950q);
        bundle.putLong(f38906a0, this.f38951r);
        bundle.putInt(f38907b0, this.f38952s);
        bundle.putInt(f38908c0, this.f38953t);
        bundle.putFloat(f38909d0, this.f38954u);
        bundle.putInt(f38910e0, this.f38955v);
        bundle.putFloat(f38911f0, this.f38956w);
        bundle.putByteArray(f38912g0, this.f38957x);
        bundle.putInt(f38913h0, this.f38958y);
        ColorInfo colorInfo = this.f38959z;
        if (colorInfo != null) {
            bundle.putBundle(f38914i0, colorInfo.toBundle());
        }
        bundle.putInt(f38915j0, this.f38925A);
        bundle.putInt(f38916k0, this.f38926B);
        bundle.putInt(f38917l0, this.f38927C);
        bundle.putInt(f38918m0, this.f38928D);
        bundle.putInt(f38919n0, this.f38929E);
        bundle.putInt(f38920o0, this.f38930F);
        bundle.putInt(f38922q0, this.f38932H);
        bundle.putInt(f38923r0, this.f38933I);
        bundle.putInt(f38921p0, this.f38934J);
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public Format m31848k(Format format) {
        String str;
        if (this == format) {
            return this;
        }
        int iM32123k = MimeTypes.m32123k(this.f38947n);
        String str2 = format.f38936b;
        String str3 = format.f38937c;
        if (str3 == null) {
            str3 = this.f38937c;
        }
        String str4 = this.f38938d;
        if ((iM32123k == 3 || iM32123k == 1) && (str = format.f38938d) != null) {
            str4 = str;
        }
        int i3 = this.f38941h;
        if (i3 == -1) {
            i3 = format.f38941h;
        }
        int i4 = this.f38942i;
        if (i4 == -1) {
            i4 = format.f38942i;
        }
        String str5 = this.f38944k;
        if (str5 == null) {
            String strM32947M = Util.m32947M(format.f38944k, iM32123k);
            if (Util.m32983c1(strM32947M).length == 1) {
                str5 = strM32947M;
            }
        }
        Metadata metadata = this.f38945l;
        Metadata metadataM32104b = metadata == null ? format.f38945l : metadata.m32104b(format.f38945l);
        float f3 = this.f38954u;
        if (f3 == -1.0f && iM32123k == 2) {
            f3 = format.f38954u;
        }
        return m31843b().m31897W(str2).m31899Y(str3).m31900Z(str4).m31911k0(this.f38939f | format.f38939f).m31907g0(this.f38940g | format.f38940g).m31884J(i3).m31904d0(i4).m31886L(str5).m31902b0(metadataM32104b).m31891Q(DrmInitData.m31815d(format.f38950q, this.f38950q)).m31894T(f3).m31882H();
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        return m31847i(false);
    }

    public String toString() {
        return "Format(" + this.f38936b + ", " + this.f38937c + ", " + this.f38946m + ", " + this.f38947n + ", " + this.f38944k + ", " + this.f38943j + ", " + this.f38938d + ", [" + this.f38952s + ", " + this.f38953t + ", " + this.f38954u + ", " + this.f38959z + "], [" + this.f38925A + ", " + this.f38926B + "])";
    }
}
