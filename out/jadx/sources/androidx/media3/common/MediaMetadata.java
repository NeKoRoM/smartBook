package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Util;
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

/* JADX INFO: loaded from: classes7.dex */
public final class MediaMetadata implements Bundleable {

    /* JADX INFO: renamed from: K */
    public static final MediaMetadata f39171K = new Builder().m32066H();

    /* JADX INFO: renamed from: L */
    private static final String f39172L = Util.m33029t0(0);

    /* JADX INFO: renamed from: M */
    private static final String f39173M = Util.m33029t0(1);

    /* JADX INFO: renamed from: N */
    private static final String f39174N = Util.m33029t0(2);

    /* JADX INFO: renamed from: O */
    private static final String f39175O = Util.m33029t0(3);

    /* JADX INFO: renamed from: P */
    private static final String f39176P = Util.m33029t0(4);

    /* JADX INFO: renamed from: Q */
    private static final String f39177Q = Util.m33029t0(5);

    /* JADX INFO: renamed from: R */
    private static final String f39178R = Util.m33029t0(6);

    /* JADX INFO: renamed from: S */
    private static final String f39179S = Util.m33029t0(8);

    /* JADX INFO: renamed from: T */
    private static final String f39180T = Util.m33029t0(9);

    /* JADX INFO: renamed from: U */
    private static final String f39181U = Util.m33029t0(10);

    /* JADX INFO: renamed from: V */
    private static final String f39182V = Util.m33029t0(11);

    /* JADX INFO: renamed from: W */
    private static final String f39183W = Util.m33029t0(12);

    /* JADX INFO: renamed from: X */
    private static final String f39184X = Util.m33029t0(13);

    /* JADX INFO: renamed from: Y */
    private static final String f39185Y = Util.m33029t0(14);

    /* JADX INFO: renamed from: Z */
    private static final String f39186Z = Util.m33029t0(15);

    /* JADX INFO: renamed from: a0 */
    private static final String f39187a0 = Util.m33029t0(16);

    /* JADX INFO: renamed from: b0 */
    private static final String f39188b0 = Util.m33029t0(17);

    /* JADX INFO: renamed from: c0 */
    private static final String f39189c0 = Util.m33029t0(18);

    /* JADX INFO: renamed from: d0 */
    private static final String f39190d0 = Util.m33029t0(19);

    /* JADX INFO: renamed from: e0 */
    private static final String f39191e0 = Util.m33029t0(20);

    /* JADX INFO: renamed from: f0 */
    private static final String f39192f0 = Util.m33029t0(21);

    /* JADX INFO: renamed from: g0 */
    private static final String f39193g0 = Util.m33029t0(22);

    /* JADX INFO: renamed from: h0 */
    private static final String f39194h0 = Util.m33029t0(23);

    /* JADX INFO: renamed from: i0 */
    private static final String f39195i0 = Util.m33029t0(24);

    /* JADX INFO: renamed from: j0 */
    private static final String f39196j0 = Util.m33029t0(25);

    /* JADX INFO: renamed from: k0 */
    private static final String f39197k0 = Util.m33029t0(26);

    /* JADX INFO: renamed from: l0 */
    private static final String f39198l0 = Util.m33029t0(27);

    /* JADX INFO: renamed from: m0 */
    private static final String f39199m0 = Util.m33029t0(28);

    /* JADX INFO: renamed from: n0 */
    private static final String f39200n0 = Util.m33029t0(29);

    /* JADX INFO: renamed from: o0 */
    private static final String f39201o0 = Util.m33029t0(30);

    /* JADX INFO: renamed from: p0 */
    private static final String f39202p0 = Util.m33029t0(31);

    /* JADX INFO: renamed from: q0 */
    private static final String f39203q0 = Util.m33029t0(32);

    /* JADX INFO: renamed from: r0 */
    private static final String f39204r0 = Util.m33029t0(1000);

    /* JADX INFO: renamed from: s0 */
    public static final Bundleable.Creator f39205s0 = new Bundleable.Creator() { // from class: androidx.media3.common.w
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return MediaMetadata.m32029c(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final CharSequence f39206A;

    /* JADX INFO: renamed from: B */
    public final CharSequence f39207B;

    /* JADX INFO: renamed from: C */
    public final CharSequence f39208C;

    /* JADX INFO: renamed from: D */
    public final Integer f39209D;

    /* JADX INFO: renamed from: E */
    public final Integer f39210E;

    /* JADX INFO: renamed from: F */
    public final CharSequence f39211F;

    /* JADX INFO: renamed from: G */
    public final CharSequence f39212G;

    /* JADX INFO: renamed from: H */
    public final CharSequence f39213H;

    /* JADX INFO: renamed from: I */
    public final Integer f39214I;

    /* JADX INFO: renamed from: J */
    public final Bundle f39215J;

    /* JADX INFO: renamed from: b */
    public final CharSequence f39216b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f39217c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f39218d;

    /* JADX INFO: renamed from: f */
    public final CharSequence f39219f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f39220g;

    /* JADX INFO: renamed from: h */
    public final CharSequence f39221h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f39222i;

    /* JADX INFO: renamed from: j */
    public final Rating f39223j;

    /* JADX INFO: renamed from: k */
    public final Rating f39224k;

    /* JADX INFO: renamed from: l */
    public final byte[] f39225l;

    /* JADX INFO: renamed from: m */
    public final Integer f39226m;

    /* JADX INFO: renamed from: n */
    public final Uri f39227n;

    /* JADX INFO: renamed from: o */
    public final Integer f39228o;

    /* JADX INFO: renamed from: p */
    public final Integer f39229p;

    /* JADX INFO: renamed from: q */
    public final Integer f39230q;

    /* JADX INFO: renamed from: r */
    public final Boolean f39231r;

    /* JADX INFO: renamed from: s */
    public final Boolean f39232s;

    /* JADX INFO: renamed from: t */
    public final Integer f39233t;

    /* JADX INFO: renamed from: u */
    public final Integer f39234u;

    /* JADX INFO: renamed from: v */
    public final Integer f39235v;

    /* JADX INFO: renamed from: w */
    public final Integer f39236w;

    /* JADX INFO: renamed from: x */
    public final Integer f39237x;

    /* JADX INFO: renamed from: y */
    public final Integer f39238y;

    /* JADX INFO: renamed from: z */
    public final Integer f39239z;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: A */
        private Integer f39240A;

        /* JADX INFO: renamed from: B */
        private Integer f39241B;

        /* JADX INFO: renamed from: C */
        private CharSequence f39242C;

        /* JADX INFO: renamed from: D */
        private CharSequence f39243D;

        /* JADX INFO: renamed from: E */
        private CharSequence f39244E;

        /* JADX INFO: renamed from: F */
        private Integer f39245F;

        /* JADX INFO: renamed from: G */
        private Bundle f39246G;

        /* JADX INFO: renamed from: a */
        private CharSequence f39247a;

        /* JADX INFO: renamed from: b */
        private CharSequence f39248b;

        /* JADX INFO: renamed from: c */
        private CharSequence f39249c;

        /* JADX INFO: renamed from: d */
        private CharSequence f39250d;

        /* JADX INFO: renamed from: e */
        private CharSequence f39251e;

        /* JADX INFO: renamed from: f */
        private CharSequence f39252f;

        /* JADX INFO: renamed from: g */
        private CharSequence f39253g;

        /* JADX INFO: renamed from: h */
        private Rating f39254h;

        /* JADX INFO: renamed from: i */
        private Rating f39255i;

        /* JADX INFO: renamed from: j */
        private byte[] f39256j;

        /* JADX INFO: renamed from: k */
        private Integer f39257k;

        /* JADX INFO: renamed from: l */
        private Uri f39258l;

        /* JADX INFO: renamed from: m */
        private Integer f39259m;

        /* JADX INFO: renamed from: n */
        private Integer f39260n;

        /* JADX INFO: renamed from: o */
        private Integer f39261o;

        /* JADX INFO: renamed from: p */
        private Boolean f39262p;

        /* JADX INFO: renamed from: q */
        private Boolean f39263q;

        /* JADX INFO: renamed from: r */
        private Integer f39264r;

        /* JADX INFO: renamed from: s */
        private Integer f39265s;

        /* JADX INFO: renamed from: t */
        private Integer f39266t;

        /* JADX INFO: renamed from: u */
        private Integer f39267u;

        /* JADX INFO: renamed from: v */
        private Integer f39268v;

        /* JADX INFO: renamed from: w */
        private Integer f39269w;

        /* JADX INFO: renamed from: x */
        private CharSequence f39270x;

        /* JADX INFO: renamed from: y */
        private CharSequence f39271y;

        /* JADX INFO: renamed from: z */
        private CharSequence f39272z;

        public Builder() {
        }

        private Builder(MediaMetadata mediaMetadata) {
            this.f39247a = mediaMetadata.f39216b;
            this.f39248b = mediaMetadata.f39217c;
            this.f39249c = mediaMetadata.f39218d;
            this.f39250d = mediaMetadata.f39219f;
            this.f39251e = mediaMetadata.f39220g;
            this.f39252f = mediaMetadata.f39221h;
            this.f39253g = mediaMetadata.f39222i;
            this.f39254h = mediaMetadata.f39223j;
            this.f39255i = mediaMetadata.f39224k;
            this.f39256j = mediaMetadata.f39225l;
            this.f39257k = mediaMetadata.f39226m;
            this.f39258l = mediaMetadata.f39227n;
            this.f39259m = mediaMetadata.f39228o;
            this.f39260n = mediaMetadata.f39229p;
            this.f39261o = mediaMetadata.f39230q;
            this.f39262p = mediaMetadata.f39231r;
            this.f39263q = mediaMetadata.f39232s;
            this.f39264r = mediaMetadata.f39234u;
            this.f39265s = mediaMetadata.f39235v;
            this.f39266t = mediaMetadata.f39236w;
            this.f39267u = mediaMetadata.f39237x;
            this.f39268v = mediaMetadata.f39238y;
            this.f39269w = mediaMetadata.f39239z;
            this.f39270x = mediaMetadata.f39206A;
            this.f39271y = mediaMetadata.f39207B;
            this.f39272z = mediaMetadata.f39208C;
            this.f39240A = mediaMetadata.f39209D;
            this.f39241B = mediaMetadata.f39210E;
            this.f39242C = mediaMetadata.f39211F;
            this.f39243D = mediaMetadata.f39212G;
            this.f39244E = mediaMetadata.f39213H;
            this.f39245F = mediaMetadata.f39214I;
            this.f39246G = mediaMetadata.f39215J;
        }

        /* JADX INFO: renamed from: H */
        public MediaMetadata m32066H() {
            return new MediaMetadata(this);
        }

        /* JADX INFO: renamed from: I */
        public Builder m32067I(byte[] bArr, int i3) {
            if (this.f39256j == null || Util.m32981c(Integer.valueOf(i3), 3) || !Util.m32981c(this.f39257k, 3)) {
                this.f39256j = (byte[]) bArr.clone();
                this.f39257k = Integer.valueOf(i3);
            }
            return this;
        }

        /* JADX INFO: renamed from: J */
        public Builder m32068J(MediaMetadata mediaMetadata) {
            if (mediaMetadata == null) {
                return this;
            }
            CharSequence charSequence = mediaMetadata.f39216b;
            if (charSequence != null) {
                m32097m0(charSequence);
            }
            CharSequence charSequence2 = mediaMetadata.f39217c;
            if (charSequence2 != null) {
                m32073O(charSequence2);
            }
            CharSequence charSequence3 = mediaMetadata.f39218d;
            if (charSequence3 != null) {
                m32072N(charSequence3);
            }
            CharSequence charSequence4 = mediaMetadata.f39219f;
            if (charSequence4 != null) {
                m32071M(charSequence4);
            }
            CharSequence charSequence5 = mediaMetadata.f39220g;
            if (charSequence5 != null) {
                m32081W(charSequence5);
            }
            CharSequence charSequence6 = mediaMetadata.f39221h;
            if (charSequence6 != null) {
                m32096l0(charSequence6);
            }
            CharSequence charSequence7 = mediaMetadata.f39222i;
            if (charSequence7 != null) {
                m32079U(charSequence7);
            }
            Rating rating = mediaMetadata.f39223j;
            if (rating != null) {
                m32101q0(rating);
            }
            Rating rating2 = mediaMetadata.f39224k;
            if (rating2 != null) {
                m32088d0(rating2);
            }
            byte[] bArr = mediaMetadata.f39225l;
            if (bArr != null) {
                m32074P(bArr, mediaMetadata.f39226m);
            }
            Uri uri = mediaMetadata.f39227n;
            if (uri != null) {
                m32075Q(uri);
            }
            Integer num = mediaMetadata.f39228o;
            if (num != null) {
                m32100p0(num);
            }
            Integer num2 = mediaMetadata.f39229p;
            if (num2 != null) {
                m32099o0(num2);
            }
            Integer num3 = mediaMetadata.f39230q;
            if (num3 != null) {
                m32083Y(num3);
            }
            Boolean bool = mediaMetadata.f39231r;
            if (bool != null) {
                m32085a0(bool);
            }
            Boolean bool2 = mediaMetadata.f39232s;
            if (bool2 != null) {
                m32086b0(bool2);
            }
            Integer num4 = mediaMetadata.f39233t;
            if (num4 != null) {
                m32091g0(num4);
            }
            Integer num5 = mediaMetadata.f39234u;
            if (num5 != null) {
                m32091g0(num5);
            }
            Integer num6 = mediaMetadata.f39235v;
            if (num6 != null) {
                m32090f0(num6);
            }
            Integer num7 = mediaMetadata.f39236w;
            if (num7 != null) {
                m32089e0(num7);
            }
            Integer num8 = mediaMetadata.f39237x;
            if (num8 != null) {
                m32094j0(num8);
            }
            Integer num9 = mediaMetadata.f39238y;
            if (num9 != null) {
                m32093i0(num9);
            }
            Integer num10 = mediaMetadata.f39239z;
            if (num10 != null) {
                m32092h0(num10);
            }
            CharSequence charSequence8 = mediaMetadata.f39206A;
            if (charSequence8 != null) {
                m32102r0(charSequence8);
            }
            CharSequence charSequence9 = mediaMetadata.f39207B;
            if (charSequence9 != null) {
                m32077S(charSequence9);
            }
            CharSequence charSequence10 = mediaMetadata.f39208C;
            if (charSequence10 != null) {
                m32078T(charSequence10);
            }
            Integer num11 = mediaMetadata.f39209D;
            if (num11 != null) {
                m32080V(num11);
            }
            Integer num12 = mediaMetadata.f39210E;
            if (num12 != null) {
                m32098n0(num12);
            }
            CharSequence charSequence11 = mediaMetadata.f39211F;
            if (charSequence11 != null) {
                m32084Z(charSequence11);
            }
            CharSequence charSequence12 = mediaMetadata.f39212G;
            if (charSequence12 != null) {
                m32076R(charSequence12);
            }
            CharSequence charSequence13 = mediaMetadata.f39213H;
            if (charSequence13 != null) {
                m32095k0(charSequence13);
            }
            Integer num13 = mediaMetadata.f39214I;
            if (num13 != null) {
                m32087c0(num13);
            }
            Bundle bundle = mediaMetadata.f39215J;
            if (bundle != null) {
                m32082X(bundle);
            }
            return this;
        }

        /* JADX INFO: renamed from: K */
        public Builder m32069K(Metadata metadata) {
            for (int i3 = 0; i3 < metadata.m32107e(); i3++) {
                metadata.m32106d(i3).mo32110K1(this);
            }
            return this;
        }

        /* JADX INFO: renamed from: L */
        public Builder m32070L(List list) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                Metadata metadata = (Metadata) list.get(i3);
                for (int i4 = 0; i4 < metadata.m32107e(); i4++) {
                    metadata.m32106d(i4).mo32110K1(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: M */
        public Builder m32071M(CharSequence charSequence) {
            this.f39250d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: N */
        public Builder m32072N(CharSequence charSequence) {
            this.f39249c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: O */
        public Builder m32073O(CharSequence charSequence) {
            this.f39248b = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public Builder m32074P(byte[] bArr, Integer num) {
            this.f39256j = bArr == null ? null : (byte[]) bArr.clone();
            this.f39257k = num;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public Builder m32075Q(Uri uri) {
            this.f39258l = uri;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public Builder m32076R(CharSequence charSequence) {
            this.f39243D = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public Builder m32077S(CharSequence charSequence) {
            this.f39271y = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public Builder m32078T(CharSequence charSequence) {
            this.f39272z = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public Builder m32079U(CharSequence charSequence) {
            this.f39253g = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public Builder m32080V(Integer num) {
            this.f39240A = num;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public Builder m32081W(CharSequence charSequence) {
            this.f39251e = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: X */
        public Builder m32082X(Bundle bundle) {
            this.f39246G = bundle;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public Builder m32083Y(Integer num) {
            this.f39261o = num;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public Builder m32084Z(CharSequence charSequence) {
            this.f39242C = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public Builder m32085a0(Boolean bool) {
            this.f39262p = bool;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public Builder m32086b0(Boolean bool) {
            this.f39263q = bool;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public Builder m32087c0(Integer num) {
            this.f39245F = num;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public Builder m32088d0(Rating rating) {
            this.f39255i = rating;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public Builder m32089e0(Integer num) {
            this.f39266t = num;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public Builder m32090f0(Integer num) {
            this.f39265s = num;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public Builder m32091g0(Integer num) {
            this.f39264r = num;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public Builder m32092h0(Integer num) {
            this.f39269w = num;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public Builder m32093i0(Integer num) {
            this.f39268v = num;
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public Builder m32094j0(Integer num) {
            this.f39267u = num;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public Builder m32095k0(CharSequence charSequence) {
            this.f39244E = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public Builder m32096l0(CharSequence charSequence) {
            this.f39252f = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: m0 */
        public Builder m32097m0(CharSequence charSequence) {
            this.f39247a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public Builder m32098n0(Integer num) {
            this.f39241B = num;
            return this;
        }

        /* JADX INFO: renamed from: o0 */
        public Builder m32099o0(Integer num) {
            this.f39260n = num;
            return this;
        }

        /* JADX INFO: renamed from: p0 */
        public Builder m32100p0(Integer num) {
            this.f39259m = num;
            return this;
        }

        /* JADX INFO: renamed from: q0 */
        public Builder m32101q0(Rating rating) {
            this.f39254h = rating;
            return this;
        }

        /* JADX INFO: renamed from: r0 */
        public Builder m32102r0(CharSequence charSequence) {
            this.f39270x = charSequence;
            return this;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PictureType {
    }

    private MediaMetadata(Builder builder) {
        Boolean boolValueOf = builder.f39262p;
        Integer numValueOf = builder.f39261o;
        Integer numValueOf2 = builder.f39245F;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? m32030d(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z2 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z2);
            if (z2 && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(m32031e(numValueOf.intValue()));
            }
        }
        this.f39216b = builder.f39247a;
        this.f39217c = builder.f39248b;
        this.f39218d = builder.f39249c;
        this.f39219f = builder.f39250d;
        this.f39220g = builder.f39251e;
        this.f39221h = builder.f39252f;
        this.f39222i = builder.f39253g;
        this.f39223j = builder.f39254h;
        this.f39224k = builder.f39255i;
        this.f39225l = builder.f39256j;
        this.f39226m = builder.f39257k;
        this.f39227n = builder.f39258l;
        this.f39228o = builder.f39259m;
        this.f39229p = builder.f39260n;
        this.f39230q = numValueOf;
        this.f39231r = boolValueOf;
        this.f39232s = builder.f39263q;
        this.f39233t = builder.f39264r;
        this.f39234u = builder.f39264r;
        this.f39235v = builder.f39265s;
        this.f39236w = builder.f39266t;
        this.f39237x = builder.f39267u;
        this.f39238y = builder.f39268v;
        this.f39239z = builder.f39269w;
        this.f39206A = builder.f39270x;
        this.f39207B = builder.f39271y;
        this.f39208C = builder.f39272z;
        this.f39209D = builder.f39240A;
        this.f39210E = builder.f39241B;
        this.f39211F = builder.f39242C;
        this.f39212G = builder.f39243D;
        this.f39213H = builder.f39244E;
        this.f39214I = numValueOf2;
        this.f39215J = builder.f39246G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static MediaMetadata m32029c(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        Builder builder = new Builder();
        Builder builderM32079U = builder.m32097m0(bundle.getCharSequence(f39172L)).m32073O(bundle.getCharSequence(f39173M)).m32072N(bundle.getCharSequence(f39174N)).m32071M(bundle.getCharSequence(f39175O)).m32081W(bundle.getCharSequence(f39176P)).m32096l0(bundle.getCharSequence(f39177Q)).m32079U(bundle.getCharSequence(f39178R));
        byte[] byteArray = bundle.getByteArray(f39181U);
        String str = f39200n0;
        builderM32079U.m32074P(byteArray, bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null).m32075Q((Uri) bundle.getParcelable(f39182V)).m32102r0(bundle.getCharSequence(f39193g0)).m32077S(bundle.getCharSequence(f39194h0)).m32078T(bundle.getCharSequence(f39195i0)).m32084Z(bundle.getCharSequence(f39198l0)).m32076R(bundle.getCharSequence(f39199m0)).m32095k0(bundle.getCharSequence(f39201o0)).m32082X(bundle.getBundle(f39204r0));
        String str2 = f39179S;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            builder.m32101q0((Rating) Rating.f39331c.fromBundle(bundle3));
        }
        String str3 = f39180T;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            builder.m32088d0((Rating) Rating.f39331c.fromBundle(bundle2));
        }
        String str4 = f39183W;
        if (bundle.containsKey(str4)) {
            builder.m32100p0(Integer.valueOf(bundle.getInt(str4)));
        }
        String str5 = f39184X;
        if (bundle.containsKey(str5)) {
            builder.m32099o0(Integer.valueOf(bundle.getInt(str5)));
        }
        String str6 = f39185Y;
        if (bundle.containsKey(str6)) {
            builder.m32083Y(Integer.valueOf(bundle.getInt(str6)));
        }
        String str7 = f39203q0;
        if (bundle.containsKey(str7)) {
            builder.m32085a0(Boolean.valueOf(bundle.getBoolean(str7)));
        }
        String str8 = f39186Z;
        if (bundle.containsKey(str8)) {
            builder.m32086b0(Boolean.valueOf(bundle.getBoolean(str8)));
        }
        String str9 = f39187a0;
        if (bundle.containsKey(str9)) {
            builder.m32091g0(Integer.valueOf(bundle.getInt(str9)));
        }
        String str10 = f39188b0;
        if (bundle.containsKey(str10)) {
            builder.m32090f0(Integer.valueOf(bundle.getInt(str10)));
        }
        String str11 = f39189c0;
        if (bundle.containsKey(str11)) {
            builder.m32089e0(Integer.valueOf(bundle.getInt(str11)));
        }
        String str12 = f39190d0;
        if (bundle.containsKey(str12)) {
            builder.m32094j0(Integer.valueOf(bundle.getInt(str12)));
        }
        String str13 = f39191e0;
        if (bundle.containsKey(str13)) {
            builder.m32093i0(Integer.valueOf(bundle.getInt(str13)));
        }
        String str14 = f39192f0;
        if (bundle.containsKey(str14)) {
            builder.m32092h0(Integer.valueOf(bundle.getInt(str14)));
        }
        String str15 = f39196j0;
        if (bundle.containsKey(str15)) {
            builder.m32080V(Integer.valueOf(bundle.getInt(str15)));
        }
        String str16 = f39197k0;
        if (bundle.containsKey(str16)) {
            builder.m32098n0(Integer.valueOf(bundle.getInt(str16)));
        }
        String str17 = f39202p0;
        if (bundle.containsKey(str17)) {
            builder.m32087c0(Integer.valueOf(bundle.getInt(str17)));
        }
        return builder.m32066H();
    }

    /* JADX INFO: renamed from: d */
    private static int m32030d(int i3) {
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
    private static int m32031e(int i3) {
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
    public Builder m32032b() {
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
        return Util.m32981c(this.f39216b, mediaMetadata.f39216b) && Util.m32981c(this.f39217c, mediaMetadata.f39217c) && Util.m32981c(this.f39218d, mediaMetadata.f39218d) && Util.m32981c(this.f39219f, mediaMetadata.f39219f) && Util.m32981c(this.f39220g, mediaMetadata.f39220g) && Util.m32981c(this.f39221h, mediaMetadata.f39221h) && Util.m32981c(this.f39222i, mediaMetadata.f39222i) && Util.m32981c(this.f39223j, mediaMetadata.f39223j) && Util.m32981c(this.f39224k, mediaMetadata.f39224k) && Arrays.equals(this.f39225l, mediaMetadata.f39225l) && Util.m32981c(this.f39226m, mediaMetadata.f39226m) && Util.m32981c(this.f39227n, mediaMetadata.f39227n) && Util.m32981c(this.f39228o, mediaMetadata.f39228o) && Util.m32981c(this.f39229p, mediaMetadata.f39229p) && Util.m32981c(this.f39230q, mediaMetadata.f39230q) && Util.m32981c(this.f39231r, mediaMetadata.f39231r) && Util.m32981c(this.f39232s, mediaMetadata.f39232s) && Util.m32981c(this.f39234u, mediaMetadata.f39234u) && Util.m32981c(this.f39235v, mediaMetadata.f39235v) && Util.m32981c(this.f39236w, mediaMetadata.f39236w) && Util.m32981c(this.f39237x, mediaMetadata.f39237x) && Util.m32981c(this.f39238y, mediaMetadata.f39238y) && Util.m32981c(this.f39239z, mediaMetadata.f39239z) && Util.m32981c(this.f39206A, mediaMetadata.f39206A) && Util.m32981c(this.f39207B, mediaMetadata.f39207B) && Util.m32981c(this.f39208C, mediaMetadata.f39208C) && Util.m32981c(this.f39209D, mediaMetadata.f39209D) && Util.m32981c(this.f39210E, mediaMetadata.f39210E) && Util.m32981c(this.f39211F, mediaMetadata.f39211F) && Util.m32981c(this.f39212G, mediaMetadata.f39212G) && Util.m32981c(this.f39213H, mediaMetadata.f39213H) && Util.m32981c(this.f39214I, mediaMetadata.f39214I);
    }

    public int hashCode() {
        return Objects.m79273b(this.f39216b, this.f39217c, this.f39218d, this.f39219f, this.f39220g, this.f39221h, this.f39222i, this.f39223j, this.f39224k, Integer.valueOf(Arrays.hashCode(this.f39225l)), this.f39226m, this.f39227n, this.f39228o, this.f39229p, this.f39230q, this.f39231r, this.f39232s, this.f39234u, this.f39235v, this.f39236w, this.f39237x, this.f39238y, this.f39239z, this.f39206A, this.f39207B, this.f39208C, this.f39209D, this.f39210E, this.f39211F, this.f39212G, this.f39213H, this.f39214I);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f39216b;
        if (charSequence != null) {
            bundle.putCharSequence(f39172L, charSequence);
        }
        CharSequence charSequence2 = this.f39217c;
        if (charSequence2 != null) {
            bundle.putCharSequence(f39173M, charSequence2);
        }
        CharSequence charSequence3 = this.f39218d;
        if (charSequence3 != null) {
            bundle.putCharSequence(f39174N, charSequence3);
        }
        CharSequence charSequence4 = this.f39219f;
        if (charSequence4 != null) {
            bundle.putCharSequence(f39175O, charSequence4);
        }
        CharSequence charSequence5 = this.f39220g;
        if (charSequence5 != null) {
            bundle.putCharSequence(f39176P, charSequence5);
        }
        CharSequence charSequence6 = this.f39221h;
        if (charSequence6 != null) {
            bundle.putCharSequence(f39177Q, charSequence6);
        }
        CharSequence charSequence7 = this.f39222i;
        if (charSequence7 != null) {
            bundle.putCharSequence(f39178R, charSequence7);
        }
        byte[] bArr = this.f39225l;
        if (bArr != null) {
            bundle.putByteArray(f39181U, bArr);
        }
        Uri uri = this.f39227n;
        if (uri != null) {
            bundle.putParcelable(f39182V, uri);
        }
        CharSequence charSequence8 = this.f39206A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f39193g0, charSequence8);
        }
        CharSequence charSequence9 = this.f39207B;
        if (charSequence9 != null) {
            bundle.putCharSequence(f39194h0, charSequence9);
        }
        CharSequence charSequence10 = this.f39208C;
        if (charSequence10 != null) {
            bundle.putCharSequence(f39195i0, charSequence10);
        }
        CharSequence charSequence11 = this.f39211F;
        if (charSequence11 != null) {
            bundle.putCharSequence(f39198l0, charSequence11);
        }
        CharSequence charSequence12 = this.f39212G;
        if (charSequence12 != null) {
            bundle.putCharSequence(f39199m0, charSequence12);
        }
        CharSequence charSequence13 = this.f39213H;
        if (charSequence13 != null) {
            bundle.putCharSequence(f39201o0, charSequence13);
        }
        Rating rating = this.f39223j;
        if (rating != null) {
            bundle.putBundle(f39179S, rating.toBundle());
        }
        Rating rating2 = this.f39224k;
        if (rating2 != null) {
            bundle.putBundle(f39180T, rating2.toBundle());
        }
        Integer num = this.f39228o;
        if (num != null) {
            bundle.putInt(f39183W, num.intValue());
        }
        Integer num2 = this.f39229p;
        if (num2 != null) {
            bundle.putInt(f39184X, num2.intValue());
        }
        Integer num3 = this.f39230q;
        if (num3 != null) {
            bundle.putInt(f39185Y, num3.intValue());
        }
        Boolean bool = this.f39231r;
        if (bool != null) {
            bundle.putBoolean(f39203q0, bool.booleanValue());
        }
        Boolean bool2 = this.f39232s;
        if (bool2 != null) {
            bundle.putBoolean(f39186Z, bool2.booleanValue());
        }
        Integer num4 = this.f39234u;
        if (num4 != null) {
            bundle.putInt(f39187a0, num4.intValue());
        }
        Integer num5 = this.f39235v;
        if (num5 != null) {
            bundle.putInt(f39188b0, num5.intValue());
        }
        Integer num6 = this.f39236w;
        if (num6 != null) {
            bundle.putInt(f39189c0, num6.intValue());
        }
        Integer num7 = this.f39237x;
        if (num7 != null) {
            bundle.putInt(f39190d0, num7.intValue());
        }
        Integer num8 = this.f39238y;
        if (num8 != null) {
            bundle.putInt(f39191e0, num8.intValue());
        }
        Integer num9 = this.f39239z;
        if (num9 != null) {
            bundle.putInt(f39192f0, num9.intValue());
        }
        Integer num10 = this.f39209D;
        if (num10 != null) {
            bundle.putInt(f39196j0, num10.intValue());
        }
        Integer num11 = this.f39210E;
        if (num11 != null) {
            bundle.putInt(f39197k0, num11.intValue());
        }
        Integer num12 = this.f39226m;
        if (num12 != null) {
            bundle.putInt(f39200n0, num12.intValue());
        }
        Integer num13 = this.f39214I;
        if (num13 != null) {
            bundle.putInt(f39202p0, num13.intValue());
        }
        Bundle bundle2 = this.f39215J;
        if (bundle2 != null) {
            bundle.putBundle(f39204r0, bundle2);
        }
        return bundle;
    }
}
