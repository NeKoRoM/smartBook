package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.google.api.Service;
import com.google.common.base.Objects;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class MediaMetadata implements Bundleable {

    /* JADX INFO: renamed from: K */
    public static final MediaMetadata f73800K = new Builder().m67784H();

    /* JADX INFO: renamed from: L */
    private static final String f73801L = Util.m74051q0(0);

    /* JADX INFO: renamed from: M */
    private static final String f73802M = Util.m74051q0(1);

    /* JADX INFO: renamed from: N */
    private static final String f73803N = Util.m74051q0(2);

    /* JADX INFO: renamed from: O */
    private static final String f73804O = Util.m74051q0(3);

    /* JADX INFO: renamed from: P */
    private static final String f73805P = Util.m74051q0(4);

    /* JADX INFO: renamed from: Q */
    private static final String f73806Q = Util.m74051q0(5);

    /* JADX INFO: renamed from: R */
    private static final String f73807R = Util.m74051q0(6);

    /* JADX INFO: renamed from: S */
    private static final String f73808S = Util.m74051q0(8);

    /* JADX INFO: renamed from: T */
    private static final String f73809T = Util.m74051q0(9);

    /* JADX INFO: renamed from: U */
    private static final String f73810U = Util.m74051q0(10);

    /* JADX INFO: renamed from: V */
    private static final String f73811V = Util.m74051q0(11);

    /* JADX INFO: renamed from: W */
    private static final String f73812W = Util.m74051q0(12);

    /* JADX INFO: renamed from: X */
    private static final String f73813X = Util.m74051q0(13);

    /* JADX INFO: renamed from: Y */
    private static final String f73814Y = Util.m74051q0(14);

    /* JADX INFO: renamed from: Z */
    private static final String f73815Z = Util.m74051q0(15);

    /* JADX INFO: renamed from: a0 */
    private static final String f73816a0 = Util.m74051q0(16);

    /* JADX INFO: renamed from: b0 */
    private static final String f73817b0 = Util.m74051q0(17);

    /* JADX INFO: renamed from: c0 */
    private static final String f73818c0 = Util.m74051q0(18);

    /* JADX INFO: renamed from: d0 */
    private static final String f73819d0 = Util.m74051q0(19);

    /* JADX INFO: renamed from: e0 */
    private static final String f73820e0 = Util.m74051q0(20);

    /* JADX INFO: renamed from: f0 */
    private static final String f73821f0 = Util.m74051q0(21);

    /* JADX INFO: renamed from: g0 */
    private static final String f73822g0 = Util.m74051q0(22);

    /* JADX INFO: renamed from: h0 */
    private static final String f73823h0 = Util.m74051q0(23);

    /* JADX INFO: renamed from: i0 */
    private static final String f73824i0 = Util.m74051q0(24);

    /* JADX INFO: renamed from: j0 */
    private static final String f73825j0 = Util.m74051q0(25);

    /* JADX INFO: renamed from: k0 */
    private static final String f73826k0 = Util.m74051q0(26);

    /* JADX INFO: renamed from: l0 */
    private static final String f73827l0 = Util.m74051q0(27);

    /* JADX INFO: renamed from: m0 */
    private static final String f73828m0 = Util.m74051q0(28);

    /* JADX INFO: renamed from: n0 */
    private static final String f73829n0 = Util.m74051q0(29);

    /* JADX INFO: renamed from: o0 */
    private static final String f73830o0 = Util.m74051q0(30);

    /* JADX INFO: renamed from: p0 */
    private static final String f73831p0 = Util.m74051q0(31);

    /* JADX INFO: renamed from: q0 */
    private static final String f73832q0 = Util.m74051q0(32);

    /* JADX INFO: renamed from: r0 */
    private static final String f73833r0 = Util.m74051q0(1000);

    /* JADX INFO: renamed from: s0 */
    public static final Bundleable.Creator f73834s0 = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.u0
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return MediaMetadata.m67747c(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final CharSequence f73835A;

    /* JADX INFO: renamed from: B */
    public final CharSequence f73836B;

    /* JADX INFO: renamed from: C */
    public final CharSequence f73837C;

    /* JADX INFO: renamed from: D */
    public final Integer f73838D;

    /* JADX INFO: renamed from: E */
    public final Integer f73839E;

    /* JADX INFO: renamed from: F */
    public final CharSequence f73840F;

    /* JADX INFO: renamed from: G */
    public final CharSequence f73841G;

    /* JADX INFO: renamed from: H */
    public final CharSequence f73842H;

    /* JADX INFO: renamed from: I */
    public final Integer f73843I;

    /* JADX INFO: renamed from: J */
    public final Bundle f73844J;

    /* JADX INFO: renamed from: b */
    public final CharSequence f73845b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f73846c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f73847d;

    /* JADX INFO: renamed from: f */
    public final CharSequence f73848f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f73849g;

    /* JADX INFO: renamed from: h */
    public final CharSequence f73850h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f73851i;

    /* JADX INFO: renamed from: j */
    public final Rating f73852j;

    /* JADX INFO: renamed from: k */
    public final Rating f73853k;

    /* JADX INFO: renamed from: l */
    public final byte[] f73854l;

    /* JADX INFO: renamed from: m */
    public final Integer f73855m;

    /* JADX INFO: renamed from: n */
    public final Uri f73856n;

    /* JADX INFO: renamed from: o */
    public final Integer f73857o;

    /* JADX INFO: renamed from: p */
    public final Integer f73858p;

    /* JADX INFO: renamed from: q */
    public final Integer f73859q;

    /* JADX INFO: renamed from: r */
    public final Boolean f73860r;

    /* JADX INFO: renamed from: s */
    public final Boolean f73861s;

    /* JADX INFO: renamed from: t */
    public final Integer f73862t;

    /* JADX INFO: renamed from: u */
    public final Integer f73863u;

    /* JADX INFO: renamed from: v */
    public final Integer f73864v;

    /* JADX INFO: renamed from: w */
    public final Integer f73865w;

    /* JADX INFO: renamed from: x */
    public final Integer f73866x;

    /* JADX INFO: renamed from: y */
    public final Integer f73867y;

    /* JADX INFO: renamed from: z */
    public final Integer f73868z;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        private Integer f73869A;

        /* JADX INFO: renamed from: B */
        private Integer f73870B;

        /* JADX INFO: renamed from: C */
        private CharSequence f73871C;

        /* JADX INFO: renamed from: D */
        private CharSequence f73872D;

        /* JADX INFO: renamed from: E */
        private CharSequence f73873E;

        /* JADX INFO: renamed from: F */
        private Integer f73874F;

        /* JADX INFO: renamed from: G */
        private Bundle f73875G;

        /* JADX INFO: renamed from: a */
        private CharSequence f73876a;

        /* JADX INFO: renamed from: b */
        private CharSequence f73877b;

        /* JADX INFO: renamed from: c */
        private CharSequence f73878c;

        /* JADX INFO: renamed from: d */
        private CharSequence f73879d;

        /* JADX INFO: renamed from: e */
        private CharSequence f73880e;

        /* JADX INFO: renamed from: f */
        private CharSequence f73881f;

        /* JADX INFO: renamed from: g */
        private CharSequence f73882g;

        /* JADX INFO: renamed from: h */
        private Rating f73883h;

        /* JADX INFO: renamed from: i */
        private Rating f73884i;

        /* JADX INFO: renamed from: j */
        private byte[] f73885j;

        /* JADX INFO: renamed from: k */
        private Integer f73886k;

        /* JADX INFO: renamed from: l */
        private Uri f73887l;

        /* JADX INFO: renamed from: m */
        private Integer f73888m;

        /* JADX INFO: renamed from: n */
        private Integer f73889n;

        /* JADX INFO: renamed from: o */
        private Integer f73890o;

        /* JADX INFO: renamed from: p */
        private Boolean f73891p;

        /* JADX INFO: renamed from: q */
        private Boolean f73892q;

        /* JADX INFO: renamed from: r */
        private Integer f73893r;

        /* JADX INFO: renamed from: s */
        private Integer f73894s;

        /* JADX INFO: renamed from: t */
        private Integer f73895t;

        /* JADX INFO: renamed from: u */
        private Integer f73896u;

        /* JADX INFO: renamed from: v */
        private Integer f73897v;

        /* JADX INFO: renamed from: w */
        private Integer f73898w;

        /* JADX INFO: renamed from: x */
        private CharSequence f73899x;

        /* JADX INFO: renamed from: y */
        private CharSequence f73900y;

        /* JADX INFO: renamed from: z */
        private CharSequence f73901z;

        public Builder() {
        }

        private Builder(MediaMetadata mediaMetadata) {
            this.f73876a = mediaMetadata.f73845b;
            this.f73877b = mediaMetadata.f73846c;
            this.f73878c = mediaMetadata.f73847d;
            this.f73879d = mediaMetadata.f73848f;
            this.f73880e = mediaMetadata.f73849g;
            this.f73881f = mediaMetadata.f73850h;
            this.f73882g = mediaMetadata.f73851i;
            this.f73883h = mediaMetadata.f73852j;
            this.f73884i = mediaMetadata.f73853k;
            this.f73885j = mediaMetadata.f73854l;
            this.f73886k = mediaMetadata.f73855m;
            this.f73887l = mediaMetadata.f73856n;
            this.f73888m = mediaMetadata.f73857o;
            this.f73889n = mediaMetadata.f73858p;
            this.f73890o = mediaMetadata.f73859q;
            this.f73891p = mediaMetadata.f73860r;
            this.f73892q = mediaMetadata.f73861s;
            this.f73893r = mediaMetadata.f73863u;
            this.f73894s = mediaMetadata.f73864v;
            this.f73895t = mediaMetadata.f73865w;
            this.f73896u = mediaMetadata.f73866x;
            this.f73897v = mediaMetadata.f73867y;
            this.f73898w = mediaMetadata.f73868z;
            this.f73899x = mediaMetadata.f73835A;
            this.f73900y = mediaMetadata.f73836B;
            this.f73901z = mediaMetadata.f73837C;
            this.f73869A = mediaMetadata.f73838D;
            this.f73870B = mediaMetadata.f73839E;
            this.f73871C = mediaMetadata.f73840F;
            this.f73872D = mediaMetadata.f73841G;
            this.f73873E = mediaMetadata.f73842H;
            this.f73874F = mediaMetadata.f73843I;
            this.f73875G = mediaMetadata.f73844J;
        }

        /* JADX INFO: renamed from: H */
        public MediaMetadata m67784H() {
            return new MediaMetadata(this);
        }

        /* JADX INFO: renamed from: I */
        public Builder m67785I(byte[] bArr, int i3) {
            if (this.f73885j == null || Util.m74015c(Integer.valueOf(i3), 3) || !Util.m74015c(this.f73886k, 3)) {
                this.f73885j = (byte[]) bArr.clone();
                this.f73886k = Integer.valueOf(i3);
            }
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder m67786J(MediaMetadata mediaMetadata) {
            if (mediaMetadata == null) {
                return this;
            }
            CharSequence charSequence = mediaMetadata.f73845b;
            if (charSequence != null) {
                m67815m0(charSequence);
            }
            CharSequence charSequence2 = mediaMetadata.f73846c;
            if (charSequence2 != null) {
                m67791O(charSequence2);
            }
            CharSequence charSequence3 = mediaMetadata.f73847d;
            if (charSequence3 != null) {
                m67790N(charSequence3);
            }
            CharSequence charSequence4 = mediaMetadata.f73848f;
            if (charSequence4 != null) {
                m67789M(charSequence4);
            }
            CharSequence charSequence5 = mediaMetadata.f73849g;
            if (charSequence5 != null) {
                m67799W(charSequence5);
            }
            CharSequence charSequence6 = mediaMetadata.f73850h;
            if (charSequence6 != null) {
                m67814l0(charSequence6);
            }
            CharSequence charSequence7 = mediaMetadata.f73851i;
            if (charSequence7 != null) {
                m67797U(charSequence7);
            }
            Rating rating = mediaMetadata.f73852j;
            if (rating != null) {
                m67819q0(rating);
            }
            Rating rating2 = mediaMetadata.f73853k;
            if (rating2 != null) {
                m67806d0(rating2);
            }
            byte[] bArr = mediaMetadata.f73854l;
            if (bArr != null) {
                m67792P(bArr, mediaMetadata.f73855m);
            }
            Uri uri = mediaMetadata.f73856n;
            if (uri != null) {
                m67793Q(uri);
            }
            Integer num = mediaMetadata.f73857o;
            if (num != null) {
                m67818p0(num);
            }
            Integer num2 = mediaMetadata.f73858p;
            if (num2 != null) {
                m67817o0(num2);
            }
            Integer num3 = mediaMetadata.f73859q;
            if (num3 != null) {
                m67801Y(num3);
            }
            Boolean bool = mediaMetadata.f73860r;
            if (bool != null) {
                m67803a0(bool);
            }
            Boolean bool2 = mediaMetadata.f73861s;
            if (bool2 != null) {
                m67804b0(bool2);
            }
            Integer num4 = mediaMetadata.f73862t;
            if (num4 != null) {
                m67809g0(num4);
            }
            Integer num5 = mediaMetadata.f73863u;
            if (num5 != null) {
                m67809g0(num5);
            }
            Integer num6 = mediaMetadata.f73864v;
            if (num6 != null) {
                m67808f0(num6);
            }
            Integer num7 = mediaMetadata.f73865w;
            if (num7 != null) {
                m67807e0(num7);
            }
            Integer num8 = mediaMetadata.f73866x;
            if (num8 != null) {
                m67812j0(num8);
            }
            Integer num9 = mediaMetadata.f73867y;
            if (num9 != null) {
                m67811i0(num9);
            }
            Integer num10 = mediaMetadata.f73868z;
            if (num10 != null) {
                m67810h0(num10);
            }
            CharSequence charSequence8 = mediaMetadata.f73835A;
            if (charSequence8 != null) {
                m67820r0(charSequence8);
            }
            CharSequence charSequence9 = mediaMetadata.f73836B;
            if (charSequence9 != null) {
                m67795S(charSequence9);
            }
            CharSequence charSequence10 = mediaMetadata.f73837C;
            if (charSequence10 != null) {
                m67796T(charSequence10);
            }
            Integer num11 = mediaMetadata.f73838D;
            if (num11 != null) {
                m67798V(num11);
            }
            Integer num12 = mediaMetadata.f73839E;
            if (num12 != null) {
                m67816n0(num12);
            }
            CharSequence charSequence11 = mediaMetadata.f73840F;
            if (charSequence11 != null) {
                m67802Z(charSequence11);
            }
            CharSequence charSequence12 = mediaMetadata.f73841G;
            if (charSequence12 != null) {
                m67794R(charSequence12);
            }
            CharSequence charSequence13 = mediaMetadata.f73842H;
            if (charSequence13 != null) {
                m67813k0(charSequence13);
            }
            Integer num13 = mediaMetadata.f73843I;
            if (num13 != null) {
                m67805c0(num13);
            }
            Bundle bundle = mediaMetadata.f73844J;
            if (bundle != null) {
                m67800X(bundle);
            }
            return this;
        }

        /* JADX INFO: renamed from: K */
        public Builder m67787K(Metadata metadata) {
            for (int i3 = 0; i3 < metadata.m70272e(); i3++) {
                metadata.m70271d(i3).mo69028p(this);
            }
            return this;
        }

        /* JADX INFO: renamed from: L */
        public Builder m67788L(List list) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                Metadata metadata = (Metadata) list.get(i3);
                for (int i4 = 0; i4 < metadata.m70272e(); i4++) {
                    metadata.m70271d(i4).mo69028p(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: M */
        public Builder m67789M(CharSequence charSequence) {
            this.f73879d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public Builder m67790N(CharSequence charSequence) {
            this.f73878c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public Builder m67791O(CharSequence charSequence) {
            this.f73877b = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public Builder m67792P(byte[] bArr, Integer num) {
            this.f73885j = bArr == null ? null : (byte[]) bArr.clone();
            this.f73886k = num;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public Builder m67793Q(Uri uri) {
            this.f73887l = uri;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public Builder m67794R(CharSequence charSequence) {
            this.f73872D = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public Builder m67795S(CharSequence charSequence) {
            this.f73900y = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public Builder m67796T(CharSequence charSequence) {
            this.f73901z = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public Builder m67797U(CharSequence charSequence) {
            this.f73882g = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public Builder m67798V(Integer num) {
            this.f73869A = num;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public Builder m67799W(CharSequence charSequence) {
            this.f73880e = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public Builder m67800X(Bundle bundle) {
            this.f73875G = bundle;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public Builder m67801Y(Integer num) {
            this.f73890o = num;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public Builder m67802Z(CharSequence charSequence) {
            this.f73871C = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public Builder m67803a0(Boolean bool) {
            this.f73891p = bool;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public Builder m67804b0(Boolean bool) {
            this.f73892q = bool;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public Builder m67805c0(Integer num) {
            this.f73874F = num;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public Builder m67806d0(Rating rating) {
            this.f73884i = rating;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public Builder m67807e0(Integer num) {
            this.f73895t = num;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public Builder m67808f0(Integer num) {
            this.f73894s = num;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public Builder m67809g0(Integer num) {
            this.f73893r = num;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public Builder m67810h0(Integer num) {
            this.f73898w = num;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public Builder m67811i0(Integer num) {
            this.f73897v = num;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public Builder m67812j0(Integer num) {
            this.f73896u = num;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public Builder m67813k0(CharSequence charSequence) {
            this.f73873E = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public Builder m67814l0(CharSequence charSequence) {
            this.f73881f = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: m0 */
        public Builder m67815m0(CharSequence charSequence) {
            this.f73876a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public Builder m67816n0(Integer num) {
            this.f73870B = num;
            return this;
        }

        /* JADX INFO: renamed from: o0 */
        public Builder m67817o0(Integer num) {
            this.f73889n = num;
            return this;
        }

        /* JADX INFO: renamed from: p0 */
        public Builder m67818p0(Integer num) {
            this.f73888m = num;
            return this;
        }

        /* JADX INFO: renamed from: q0 */
        public Builder m67819q0(Rating rating) {
            this.f73883h = rating;
            return this;
        }

        /* JADX INFO: renamed from: r0 */
        public Builder m67820r0(CharSequence charSequence) {
            this.f73899x = charSequence;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PictureType {
    }

    private MediaMetadata(Builder builder) {
        Boolean boolValueOf = builder.f73891p;
        Integer numValueOf = builder.f73890o;
        Integer numValueOf2 = builder.f73874F;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? m67748d(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z2 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z2);
            if (z2 && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(m67749e(numValueOf.intValue()));
            }
        }
        this.f73845b = builder.f73876a;
        this.f73846c = builder.f73877b;
        this.f73847d = builder.f73878c;
        this.f73848f = builder.f73879d;
        this.f73849g = builder.f73880e;
        this.f73850h = builder.f73881f;
        this.f73851i = builder.f73882g;
        this.f73852j = builder.f73883h;
        this.f73853k = builder.f73884i;
        this.f73854l = builder.f73885j;
        this.f73855m = builder.f73886k;
        this.f73856n = builder.f73887l;
        this.f73857o = builder.f73888m;
        this.f73858p = builder.f73889n;
        this.f73859q = numValueOf;
        this.f73860r = boolValueOf;
        this.f73861s = builder.f73892q;
        this.f73862t = builder.f73893r;
        this.f73863u = builder.f73893r;
        this.f73864v = builder.f73894s;
        this.f73865w = builder.f73895t;
        this.f73866x = builder.f73896u;
        this.f73867y = builder.f73897v;
        this.f73868z = builder.f73898w;
        this.f73835A = builder.f73899x;
        this.f73836B = builder.f73900y;
        this.f73837C = builder.f73901z;
        this.f73838D = builder.f73869A;
        this.f73839E = builder.f73870B;
        this.f73840F = builder.f73871C;
        this.f73841G = builder.f73872D;
        this.f73842H = builder.f73873E;
        this.f73843I = numValueOf2;
        this.f73844J = builder.f73875G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static MediaMetadata m67747c(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        Builder builder = new Builder();
        Builder builderM67797U = builder.m67815m0(bundle.getCharSequence(f73801L)).m67791O(bundle.getCharSequence(f73802M)).m67790N(bundle.getCharSequence(f73803N)).m67789M(bundle.getCharSequence(f73804O)).m67799W(bundle.getCharSequence(f73805P)).m67814l0(bundle.getCharSequence(f73806Q)).m67797U(bundle.getCharSequence(f73807R));
        byte[] byteArray = bundle.getByteArray(f73810U);
        String str = f73829n0;
        builderM67797U.m67792P(byteArray, bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null).m67793Q((Uri) bundle.getParcelable(f73811V)).m67820r0(bundle.getCharSequence(f73822g0)).m67795S(bundle.getCharSequence(f73823h0)).m67796T(bundle.getCharSequence(f73824i0)).m67802Z(bundle.getCharSequence(f73827l0)).m67794R(bundle.getCharSequence(f73828m0)).m67813k0(bundle.getCharSequence(f73830o0)).m67800X(bundle.getBundle(f73833r0));
        String str2 = f73808S;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            builder.m67819q0((Rating) Rating.f74080c.fromBundle(bundle3));
        }
        String str3 = f73809T;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            builder.m67806d0((Rating) Rating.f74080c.fromBundle(bundle2));
        }
        String str4 = f73812W;
        if (bundle.containsKey(str4)) {
            builder.m67818p0(Integer.valueOf(bundle.getInt(str4)));
        }
        String str5 = f73813X;
        if (bundle.containsKey(str5)) {
            builder.m67817o0(Integer.valueOf(bundle.getInt(str5)));
        }
        String str6 = f73814Y;
        if (bundle.containsKey(str6)) {
            builder.m67801Y(Integer.valueOf(bundle.getInt(str6)));
        }
        String str7 = f73832q0;
        if (bundle.containsKey(str7)) {
            builder.m67803a0(Boolean.valueOf(bundle.getBoolean(str7)));
        }
        String str8 = f73815Z;
        if (bundle.containsKey(str8)) {
            builder.m67804b0(Boolean.valueOf(bundle.getBoolean(str8)));
        }
        String str9 = f73816a0;
        if (bundle.containsKey(str9)) {
            builder.m67809g0(Integer.valueOf(bundle.getInt(str9)));
        }
        String str10 = f73817b0;
        if (bundle.containsKey(str10)) {
            builder.m67808f0(Integer.valueOf(bundle.getInt(str10)));
        }
        String str11 = f73818c0;
        if (bundle.containsKey(str11)) {
            builder.m67807e0(Integer.valueOf(bundle.getInt(str11)));
        }
        String str12 = f73819d0;
        if (bundle.containsKey(str12)) {
            builder.m67812j0(Integer.valueOf(bundle.getInt(str12)));
        }
        String str13 = f73820e0;
        if (bundle.containsKey(str13)) {
            builder.m67811i0(Integer.valueOf(bundle.getInt(str13)));
        }
        String str14 = f73821f0;
        if (bundle.containsKey(str14)) {
            builder.m67810h0(Integer.valueOf(bundle.getInt(str14)));
        }
        String str15 = f73825j0;
        if (bundle.containsKey(str15)) {
            builder.m67798V(Integer.valueOf(bundle.getInt(str15)));
        }
        String str16 = f73826k0;
        if (bundle.containsKey(str16)) {
            builder.m67816n0(Integer.valueOf(bundle.getInt(str16)));
        }
        String str17 = f73831p0;
        if (bundle.containsKey(str17)) {
            builder.m67805c0(Integer.valueOf(bundle.getInt(str17)));
        }
        return builder.m67784H();
    }

    /* JADX INFO: renamed from: d */
    private static int m67748d(int i3) {
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
                return 1;
            case 20:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            default:
                return 0;
            case 21:
                return 2;
            case 22:
                return 3;
            case 23:
                return 4;
            case 24:
                return 5;
            case 25:
                return 6;
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m67749e(int i3) {
        switch (i3) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    /* JADX INFO: renamed from: b */
    public Builder m67750b() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaMetadata.class != obj.getClass()) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        return Util.m74015c(this.f73845b, mediaMetadata.f73845b) && Util.m74015c(this.f73846c, mediaMetadata.f73846c) && Util.m74015c(this.f73847d, mediaMetadata.f73847d) && Util.m74015c(this.f73848f, mediaMetadata.f73848f) && Util.m74015c(this.f73849g, mediaMetadata.f73849g) && Util.m74015c(this.f73850h, mediaMetadata.f73850h) && Util.m74015c(this.f73851i, mediaMetadata.f73851i) && Util.m74015c(this.f73852j, mediaMetadata.f73852j) && Util.m74015c(this.f73853k, mediaMetadata.f73853k) && Arrays.equals(this.f73854l, mediaMetadata.f73854l) && Util.m74015c(this.f73855m, mediaMetadata.f73855m) && Util.m74015c(this.f73856n, mediaMetadata.f73856n) && Util.m74015c(this.f73857o, mediaMetadata.f73857o) && Util.m74015c(this.f73858p, mediaMetadata.f73858p) && Util.m74015c(this.f73859q, mediaMetadata.f73859q) && Util.m74015c(this.f73860r, mediaMetadata.f73860r) && Util.m74015c(this.f73861s, mediaMetadata.f73861s) && Util.m74015c(this.f73863u, mediaMetadata.f73863u) && Util.m74015c(this.f73864v, mediaMetadata.f73864v) && Util.m74015c(this.f73865w, mediaMetadata.f73865w) && Util.m74015c(this.f73866x, mediaMetadata.f73866x) && Util.m74015c(this.f73867y, mediaMetadata.f73867y) && Util.m74015c(this.f73868z, mediaMetadata.f73868z) && Util.m74015c(this.f73835A, mediaMetadata.f73835A) && Util.m74015c(this.f73836B, mediaMetadata.f73836B) && Util.m74015c(this.f73837C, mediaMetadata.f73837C) && Util.m74015c(this.f73838D, mediaMetadata.f73838D) && Util.m74015c(this.f73839E, mediaMetadata.f73839E) && Util.m74015c(this.f73840F, mediaMetadata.f73840F) && Util.m74015c(this.f73841G, mediaMetadata.f73841G) && Util.m74015c(this.f73842H, mediaMetadata.f73842H) && Util.m74015c(this.f73843I, mediaMetadata.f73843I);
    }

    public int hashCode() {
        return Objects.m79273b(this.f73845b, this.f73846c, this.f73847d, this.f73848f, this.f73849g, this.f73850h, this.f73851i, this.f73852j, this.f73853k, Integer.valueOf(Arrays.hashCode(this.f73854l)), this.f73855m, this.f73856n, this.f73857o, this.f73858p, this.f73859q, this.f73860r, this.f73861s, this.f73863u, this.f73864v, this.f73865w, this.f73866x, this.f73867y, this.f73868z, this.f73835A, this.f73836B, this.f73837C, this.f73838D, this.f73839E, this.f73840F, this.f73841G, this.f73842H, this.f73843I);
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f73845b;
        if (charSequence != null) {
            bundle.putCharSequence(f73801L, charSequence);
        }
        CharSequence charSequence2 = this.f73846c;
        if (charSequence2 != null) {
            bundle.putCharSequence(f73802M, charSequence2);
        }
        CharSequence charSequence3 = this.f73847d;
        if (charSequence3 != null) {
            bundle.putCharSequence(f73803N, charSequence3);
        }
        CharSequence charSequence4 = this.f73848f;
        if (charSequence4 != null) {
            bundle.putCharSequence(f73804O, charSequence4);
        }
        CharSequence charSequence5 = this.f73849g;
        if (charSequence5 != null) {
            bundle.putCharSequence(f73805P, charSequence5);
        }
        CharSequence charSequence6 = this.f73850h;
        if (charSequence6 != null) {
            bundle.putCharSequence(f73806Q, charSequence6);
        }
        CharSequence charSequence7 = this.f73851i;
        if (charSequence7 != null) {
            bundle.putCharSequence(f73807R, charSequence7);
        }
        byte[] bArr = this.f73854l;
        if (bArr != null) {
            bundle.putByteArray(f73810U, bArr);
        }
        Uri uri = this.f73856n;
        if (uri != null) {
            bundle.putParcelable(f73811V, uri);
        }
        CharSequence charSequence8 = this.f73835A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f73822g0, charSequence8);
        }
        CharSequence charSequence9 = this.f73836B;
        if (charSequence9 != null) {
            bundle.putCharSequence(f73823h0, charSequence9);
        }
        CharSequence charSequence10 = this.f73837C;
        if (charSequence10 != null) {
            bundle.putCharSequence(f73824i0, charSequence10);
        }
        CharSequence charSequence11 = this.f73840F;
        if (charSequence11 != null) {
            bundle.putCharSequence(f73827l0, charSequence11);
        }
        CharSequence charSequence12 = this.f73841G;
        if (charSequence12 != null) {
            bundle.putCharSequence(f73828m0, charSequence12);
        }
        CharSequence charSequence13 = this.f73842H;
        if (charSequence13 != null) {
            bundle.putCharSequence(f73830o0, charSequence13);
        }
        Rating rating = this.f73852j;
        if (rating != null) {
            bundle.putBundle(f73808S, rating.toBundle());
        }
        Rating rating2 = this.f73853k;
        if (rating2 != null) {
            bundle.putBundle(f73809T, rating2.toBundle());
        }
        Integer num = this.f73857o;
        if (num != null) {
            bundle.putInt(f73812W, num.intValue());
        }
        Integer num2 = this.f73858p;
        if (num2 != null) {
            bundle.putInt(f73813X, num2.intValue());
        }
        Integer num3 = this.f73859q;
        if (num3 != null) {
            bundle.putInt(f73814Y, num3.intValue());
        }
        Boolean bool = this.f73860r;
        if (bool != null) {
            bundle.putBoolean(f73832q0, bool.booleanValue());
        }
        Boolean bool2 = this.f73861s;
        if (bool2 != null) {
            bundle.putBoolean(f73815Z, bool2.booleanValue());
        }
        Integer num4 = this.f73863u;
        if (num4 != null) {
            bundle.putInt(f73816a0, num4.intValue());
        }
        Integer num5 = this.f73864v;
        if (num5 != null) {
            bundle.putInt(f73817b0, num5.intValue());
        }
        Integer num6 = this.f73865w;
        if (num6 != null) {
            bundle.putInt(f73818c0, num6.intValue());
        }
        Integer num7 = this.f73866x;
        if (num7 != null) {
            bundle.putInt(f73819d0, num7.intValue());
        }
        Integer num8 = this.f73867y;
        if (num8 != null) {
            bundle.putInt(f73820e0, num8.intValue());
        }
        Integer num9 = this.f73868z;
        if (num9 != null) {
            bundle.putInt(f73821f0, num9.intValue());
        }
        Integer num10 = this.f73838D;
        if (num10 != null) {
            bundle.putInt(f73825j0, num10.intValue());
        }
        Integer num11 = this.f73839E;
        if (num11 != null) {
            bundle.putInt(f73826k0, num11.intValue());
        }
        Integer num12 = this.f73855m;
        if (num12 != null) {
            bundle.putInt(f73829n0, num12.intValue());
        }
        Integer num13 = this.f73843I;
        if (num13 != null) {
            bundle.putInt(f73831p0, num13.intValue());
        }
        Bundle bundle2 = this.f73844J;
        if (bundle2 != null) {
            bundle.putBundle(f73833r0, bundle2);
        }
        return bundle;
    }
}
