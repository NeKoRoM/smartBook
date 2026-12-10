package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class Cue implements Bundleable {

    /* JADX INFO: renamed from: b */
    public final CharSequence f78767b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f78768c;

    /* JADX INFO: renamed from: d */
    public final Layout.Alignment f78769d;

    /* JADX INFO: renamed from: f */
    public final Bitmap f78770f;

    /* JADX INFO: renamed from: g */
    public final float f78771g;

    /* JADX INFO: renamed from: h */
    public final int f78772h;

    /* JADX INFO: renamed from: i */
    public final int f78773i;

    /* JADX INFO: renamed from: j */
    public final float f78774j;

    /* JADX INFO: renamed from: k */
    public final int f78775k;

    /* JADX INFO: renamed from: l */
    public final float f78776l;

    /* JADX INFO: renamed from: m */
    public final float f78777m;

    /* JADX INFO: renamed from: n */
    public final boolean f78778n;

    /* JADX INFO: renamed from: o */
    public final int f78779o;

    /* JADX INFO: renamed from: p */
    public final int f78780p;

    /* JADX INFO: renamed from: q */
    public final float f78781q;

    /* JADX INFO: renamed from: r */
    public final int f78782r;

    /* JADX INFO: renamed from: s */
    public final float f78783s;

    /* JADX INFO: renamed from: t */
    public static final Cue f78760t = new Builder().m72223o("").m72209a();

    /* JADX INFO: renamed from: u */
    private static final String f78761u = Util.m74051q0(0);

    /* JADX INFO: renamed from: v */
    private static final String f78762v = Util.m74051q0(1);

    /* JADX INFO: renamed from: w */
    private static final String f78763w = Util.m74051q0(2);

    /* JADX INFO: renamed from: x */
    private static final String f78764x = Util.m74051q0(3);

    /* JADX INFO: renamed from: y */
    private static final String f78765y = Util.m74051q0(4);

    /* JADX INFO: renamed from: z */
    private static final String f78766z = Util.m74051q0(5);

    /* JADX INFO: renamed from: A */
    private static final String f78748A = Util.m74051q0(6);

    /* JADX INFO: renamed from: B */
    private static final String f78749B = Util.m74051q0(7);

    /* JADX INFO: renamed from: C */
    private static final String f78750C = Util.m74051q0(8);

    /* JADX INFO: renamed from: D */
    private static final String f78751D = Util.m74051q0(9);

    /* JADX INFO: renamed from: E */
    private static final String f78752E = Util.m74051q0(10);

    /* JADX INFO: renamed from: F */
    private static final String f78753F = Util.m74051q0(11);

    /* JADX INFO: renamed from: G */
    private static final String f78754G = Util.m74051q0(12);

    /* JADX INFO: renamed from: H */
    private static final String f78755H = Util.m74051q0(13);

    /* JADX INFO: renamed from: I */
    private static final String f78756I = Util.m74051q0(14);

    /* JADX INFO: renamed from: J */
    private static final String f78757J = Util.m74051q0(15);

    /* JADX INFO: renamed from: K */
    private static final String f78758K = Util.m74051q0(16);

    /* JADX INFO: renamed from: L */
    public static final Bundleable.Creator f78759L = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.text.a
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Cue.m72207c(bundle);
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private CharSequence f78784a;

        /* JADX INFO: renamed from: b */
        private Bitmap f78785b;

        /* JADX INFO: renamed from: c */
        private Layout.Alignment f78786c;

        /* JADX INFO: renamed from: d */
        private Layout.Alignment f78787d;

        /* JADX INFO: renamed from: e */
        private float f78788e;

        /* JADX INFO: renamed from: f */
        private int f78789f;

        /* JADX INFO: renamed from: g */
        private int f78790g;

        /* JADX INFO: renamed from: h */
        private float f78791h;

        /* JADX INFO: renamed from: i */
        private int f78792i;

        /* JADX INFO: renamed from: j */
        private int f78793j;

        /* JADX INFO: renamed from: k */
        private float f78794k;

        /* JADX INFO: renamed from: l */
        private float f78795l;

        /* JADX INFO: renamed from: m */
        private float f78796m;

        /* JADX INFO: renamed from: n */
        private boolean f78797n;

        /* JADX INFO: renamed from: o */
        private int f78798o;

        /* JADX INFO: renamed from: p */
        private int f78799p;

        /* JADX INFO: renamed from: q */
        private float f78800q;

        public Builder() {
            this.f78784a = null;
            this.f78785b = null;
            this.f78786c = null;
            this.f78787d = null;
            this.f78788e = -3.4028235E38f;
            this.f78789f = Integer.MIN_VALUE;
            this.f78790g = Integer.MIN_VALUE;
            this.f78791h = -3.4028235E38f;
            this.f78792i = Integer.MIN_VALUE;
            this.f78793j = Integer.MIN_VALUE;
            this.f78794k = -3.4028235E38f;
            this.f78795l = -3.4028235E38f;
            this.f78796m = -3.4028235E38f;
            this.f78797n = false;
            this.f78798o = -16777216;
            this.f78799p = Integer.MIN_VALUE;
        }

        private Builder(Cue cue) {
            this.f78784a = cue.f78767b;
            this.f78785b = cue.f78770f;
            this.f78786c = cue.f78768c;
            this.f78787d = cue.f78769d;
            this.f78788e = cue.f78771g;
            this.f78789f = cue.f78772h;
            this.f78790g = cue.f78773i;
            this.f78791h = cue.f78774j;
            this.f78792i = cue.f78775k;
            this.f78793j = cue.f78780p;
            this.f78794k = cue.f78781q;
            this.f78795l = cue.f78776l;
            this.f78796m = cue.f78777m;
            this.f78797n = cue.f78778n;
            this.f78798o = cue.f78779o;
            this.f78799p = cue.f78782r;
            this.f78800q = cue.f78783s;
        }

        /* JADX INFO: renamed from: a */
        public Cue m72209a() {
            return new Cue(this.f78784a, this.f78786c, this.f78787d, this.f78785b, this.f78788e, this.f78789f, this.f78790g, this.f78791h, this.f78792i, this.f78793j, this.f78794k, this.f78795l, this.f78796m, this.f78797n, this.f78798o, this.f78799p, this.f78800q);
        }

        /* JADX INFO: renamed from: b */
        public Builder m72210b() {
            this.f78797n = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m72211c() {
            return this.f78790g;
        }

        /* JADX INFO: renamed from: d */
        public int m72212d() {
            return this.f78792i;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m72213e() {
            return this.f78784a;
        }

        /* JADX INFO: renamed from: f */
        public Builder m72214f(Bitmap bitmap) {
            this.f78785b = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m72215g(float f3) {
            this.f78796m = f3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m72216h(float f3, int i3) {
            this.f78788e = f3;
            this.f78789f = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m72217i(int i3) {
            this.f78790g = i3;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m72218j(Layout.Alignment alignment) {
            this.f78787d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m72219k(float f3) {
            this.f78791h = f3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m72220l(int i3) {
            this.f78792i = i3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m72221m(float f3) {
            this.f78800q = f3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m72222n(float f3) {
            this.f78795l = f3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m72223o(CharSequence charSequence) {
            this.f78784a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m72224p(Layout.Alignment alignment) {
            this.f78786c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m72225q(float f3, int i3) {
            this.f78794k = f3;
            this.f78793j = i3;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m72226r(int i3) {
            this.f78799p = i3;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m72227s(int i3) {
            this.f78798o = i3;
            this.f78797n = true;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalType {
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f3, int i3, int i4, float f4, int i5, int i6, float f5, float f6, float f7, boolean z2, int i7, int i8, float f8) {
        if (charSequence == null) {
            Assertions.m73586e(bitmap);
        } else {
            Assertions.m73582a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f78767b = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f78767b = charSequence.toString();
        } else {
            this.f78767b = null;
        }
        this.f78768c = alignment;
        this.f78769d = alignment2;
        this.f78770f = bitmap;
        this.f78771g = f3;
        this.f78772h = i3;
        this.f78773i = i4;
        this.f78774j = f4;
        this.f78775k = i5;
        this.f78776l = f6;
        this.f78777m = f7;
        this.f78778n = z2;
        this.f78779o = i7;
        this.f78780p = i6;
        this.f78781q = f5;
        this.f78782r = i8;
        this.f78783s = f8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Cue m72207c(Bundle bundle) {
        Builder builder = new Builder();
        CharSequence charSequence = bundle.getCharSequence(f78761u);
        if (charSequence != null) {
            builder.m72223o(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f78762v);
        if (alignment != null) {
            builder.m72224p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f78763w);
        if (alignment2 != null) {
            builder.m72218j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f78764x);
        if (bitmap != null) {
            builder.m72214f(bitmap);
        }
        String str = f78765y;
        if (bundle.containsKey(str)) {
            String str2 = f78766z;
            if (bundle.containsKey(str2)) {
                builder.m72216h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f78748A;
        if (bundle.containsKey(str3)) {
            builder.m72217i(bundle.getInt(str3));
        }
        String str4 = f78749B;
        if (bundle.containsKey(str4)) {
            builder.m72219k(bundle.getFloat(str4));
        }
        String str5 = f78750C;
        if (bundle.containsKey(str5)) {
            builder.m72220l(bundle.getInt(str5));
        }
        String str6 = f78752E;
        if (bundle.containsKey(str6)) {
            String str7 = f78751D;
            if (bundle.containsKey(str7)) {
                builder.m72225q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f78753F;
        if (bundle.containsKey(str8)) {
            builder.m72222n(bundle.getFloat(str8));
        }
        String str9 = f78754G;
        if (bundle.containsKey(str9)) {
            builder.m72215g(bundle.getFloat(str9));
        }
        String str10 = f78755H;
        if (bundle.containsKey(str10)) {
            builder.m72227s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f78756I, false)) {
            builder.m72210b();
        }
        String str11 = f78757J;
        if (bundle.containsKey(str11)) {
            builder.m72226r(bundle.getInt(str11));
        }
        String str12 = f78758K;
        if (bundle.containsKey(str12)) {
            builder.m72221m(bundle.getFloat(str12));
        }
        return builder.m72209a();
    }

    /* JADX INFO: renamed from: b */
    public Builder m72208b() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || Cue.class != obj.getClass()) {
            return false;
        }
        Cue cue = (Cue) obj;
        return TextUtils.equals(this.f78767b, cue.f78767b) && this.f78768c == cue.f78768c && this.f78769d == cue.f78769d && ((bitmap = this.f78770f) != null ? !((bitmap2 = cue.f78770f) == null || !bitmap.sameAs(bitmap2)) : cue.f78770f == null) && this.f78771g == cue.f78771g && this.f78772h == cue.f78772h && this.f78773i == cue.f78773i && this.f78774j == cue.f78774j && this.f78775k == cue.f78775k && this.f78776l == cue.f78776l && this.f78777m == cue.f78777m && this.f78778n == cue.f78778n && this.f78779o == cue.f78779o && this.f78780p == cue.f78780p && this.f78781q == cue.f78781q && this.f78782r == cue.f78782r && this.f78783s == cue.f78783s;
    }

    public int hashCode() {
        return Objects.m79273b(this.f78767b, this.f78768c, this.f78769d, this.f78770f, Float.valueOf(this.f78771g), Integer.valueOf(this.f78772h), Integer.valueOf(this.f78773i), Float.valueOf(this.f78774j), Integer.valueOf(this.f78775k), Float.valueOf(this.f78776l), Float.valueOf(this.f78777m), Boolean.valueOf(this.f78778n), Integer.valueOf(this.f78779o), Integer.valueOf(this.f78780p), Float.valueOf(this.f78781q), Integer.valueOf(this.f78782r), Float.valueOf(this.f78783s));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(f78761u, this.f78767b);
        bundle.putSerializable(f78762v, this.f78768c);
        bundle.putSerializable(f78763w, this.f78769d);
        bundle.putParcelable(f78764x, this.f78770f);
        bundle.putFloat(f78765y, this.f78771g);
        bundle.putInt(f78766z, this.f78772h);
        bundle.putInt(f78748A, this.f78773i);
        bundle.putFloat(f78749B, this.f78774j);
        bundle.putInt(f78750C, this.f78775k);
        bundle.putInt(f78751D, this.f78780p);
        bundle.putFloat(f78752E, this.f78781q);
        bundle.putFloat(f78753F, this.f78776l);
        bundle.putFloat(f78754G, this.f78777m);
        bundle.putBoolean(f78756I, this.f78778n);
        bundle.putInt(f78755H, this.f78779o);
        bundle.putInt(f78757J, this.f78782r);
        bundle.putFloat(f78758K, this.f78783s);
        return bundle;
    }
}
