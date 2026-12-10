package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.Bundleable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
public final class Cue implements Bundleable {

    /* JADX INFO: renamed from: b */
    public final CharSequence f39788b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f39789c;

    /* JADX INFO: renamed from: d */
    public final Layout.Alignment f39790d;

    /* JADX INFO: renamed from: f */
    public final Bitmap f39791f;

    /* JADX INFO: renamed from: g */
    public final float f39792g;

    /* JADX INFO: renamed from: h */
    public final int f39793h;

    /* JADX INFO: renamed from: i */
    public final int f39794i;

    /* JADX INFO: renamed from: j */
    public final float f39795j;

    /* JADX INFO: renamed from: k */
    public final int f39796k;

    /* JADX INFO: renamed from: l */
    public final float f39797l;

    /* JADX INFO: renamed from: m */
    public final float f39798m;

    /* JADX INFO: renamed from: n */
    public final boolean f39799n;

    /* JADX INFO: renamed from: o */
    public final int f39800o;

    /* JADX INFO: renamed from: p */
    public final int f39801p;

    /* JADX INFO: renamed from: q */
    public final float f39802q;

    /* JADX INFO: renamed from: r */
    public final int f39803r;

    /* JADX INFO: renamed from: s */
    public final float f39804s;

    /* JADX INFO: renamed from: t */
    public static final Cue f39781t = new Builder().m32631o("").m32617a();

    /* JADX INFO: renamed from: u */
    private static final String f39782u = Util.m33029t0(0);

    /* JADX INFO: renamed from: v */
    private static final String f39783v = Util.m33029t0(1);

    /* JADX INFO: renamed from: w */
    private static final String f39784w = Util.m33029t0(2);

    /* JADX INFO: renamed from: x */
    private static final String f39785x = Util.m33029t0(3);

    /* JADX INFO: renamed from: y */
    private static final String f39786y = Util.m33029t0(4);

    /* JADX INFO: renamed from: z */
    private static final String f39787z = Util.m33029t0(5);

    /* JADX INFO: renamed from: A */
    private static final String f39769A = Util.m33029t0(6);

    /* JADX INFO: renamed from: B */
    private static final String f39770B = Util.m33029t0(7);

    /* JADX INFO: renamed from: C */
    private static final String f39771C = Util.m33029t0(8);

    /* JADX INFO: renamed from: D */
    private static final String f39772D = Util.m33029t0(9);

    /* JADX INFO: renamed from: E */
    private static final String f39773E = Util.m33029t0(10);

    /* JADX INFO: renamed from: F */
    private static final String f39774F = Util.m33029t0(11);

    /* JADX INFO: renamed from: G */
    private static final String f39775G = Util.m33029t0(12);

    /* JADX INFO: renamed from: H */
    private static final String f39776H = Util.m33029t0(13);

    /* JADX INFO: renamed from: I */
    private static final String f39777I = Util.m33029t0(14);

    /* JADX INFO: renamed from: J */
    private static final String f39778J = Util.m33029t0(15);

    /* JADX INFO: renamed from: K */
    private static final String f39779K = Util.m33029t0(16);

    /* JADX INFO: renamed from: L */
    public static final Bundleable.Creator f39780L = new Bundleable.Creator() { // from class: androidx.media3.common.text.a
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Cue.m32615c(bundle);
        }
    };

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @UnstableApi
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private CharSequence f39805a;

        /* JADX INFO: renamed from: b */
        private Bitmap f39806b;

        /* JADX INFO: renamed from: c */
        private Layout.Alignment f39807c;

        /* JADX INFO: renamed from: d */
        private Layout.Alignment f39808d;

        /* JADX INFO: renamed from: e */
        private float f39809e;

        /* JADX INFO: renamed from: f */
        private int f39810f;

        /* JADX INFO: renamed from: g */
        private int f39811g;

        /* JADX INFO: renamed from: h */
        private float f39812h;

        /* JADX INFO: renamed from: i */
        private int f39813i;

        /* JADX INFO: renamed from: j */
        private int f39814j;

        /* JADX INFO: renamed from: k */
        private float f39815k;

        /* JADX INFO: renamed from: l */
        private float f39816l;

        /* JADX INFO: renamed from: m */
        private float f39817m;

        /* JADX INFO: renamed from: n */
        private boolean f39818n;

        /* JADX INFO: renamed from: o */
        private int f39819o;

        /* JADX INFO: renamed from: p */
        private int f39820p;

        /* JADX INFO: renamed from: q */
        private float f39821q;

        public Builder() {
            this.f39805a = null;
            this.f39806b = null;
            this.f39807c = null;
            this.f39808d = null;
            this.f39809e = -3.4028235E38f;
            this.f39810f = Integer.MIN_VALUE;
            this.f39811g = Integer.MIN_VALUE;
            this.f39812h = -3.4028235E38f;
            this.f39813i = Integer.MIN_VALUE;
            this.f39814j = Integer.MIN_VALUE;
            this.f39815k = -3.4028235E38f;
            this.f39816l = -3.4028235E38f;
            this.f39817m = -3.4028235E38f;
            this.f39818n = false;
            this.f39819o = -16777216;
            this.f39820p = Integer.MIN_VALUE;
        }

        private Builder(Cue cue) {
            this.f39805a = cue.f39788b;
            this.f39806b = cue.f39791f;
            this.f39807c = cue.f39789c;
            this.f39808d = cue.f39790d;
            this.f39809e = cue.f39792g;
            this.f39810f = cue.f39793h;
            this.f39811g = cue.f39794i;
            this.f39812h = cue.f39795j;
            this.f39813i = cue.f39796k;
            this.f39814j = cue.f39801p;
            this.f39815k = cue.f39802q;
            this.f39816l = cue.f39797l;
            this.f39817m = cue.f39798m;
            this.f39818n = cue.f39799n;
            this.f39819o = cue.f39800o;
            this.f39820p = cue.f39803r;
            this.f39821q = cue.f39804s;
        }

        /* JADX INFO: renamed from: a */
        public Cue m32617a() {
            return new Cue(this.f39805a, this.f39807c, this.f39808d, this.f39806b, this.f39809e, this.f39810f, this.f39811g, this.f39812h, this.f39813i, this.f39814j, this.f39815k, this.f39816l, this.f39817m, this.f39818n, this.f39819o, this.f39820p, this.f39821q);
        }

        /* JADX INFO: renamed from: b */
        public Builder m32618b() {
            this.f39818n = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m32619c() {
            return this.f39811g;
        }

        /* JADX INFO: renamed from: d */
        public int m32620d() {
            return this.f39813i;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m32621e() {
            return this.f39805a;
        }

        /* JADX INFO: renamed from: f */
        public Builder m32622f(Bitmap bitmap) {
            this.f39806b = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m32623g(float f3) {
            this.f39817m = f3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m32624h(float f3, int i3) {
            this.f39809e = f3;
            this.f39810f = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m32625i(int i3) {
            this.f39811g = i3;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m32626j(Layout.Alignment alignment) {
            this.f39808d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m32627k(float f3) {
            this.f39812h = f3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m32628l(int i3) {
            this.f39813i = i3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m32629m(float f3) {
            this.f39821q = f3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m32630n(float f3) {
            this.f39816l = f3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m32631o(CharSequence charSequence) {
            this.f39805a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m32632p(Layout.Alignment alignment) {
            this.f39807c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m32633q(float f3, int i3) {
            this.f39815k = f3;
            this.f39814j = i3;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m32634r(int i3) {
            this.f39820p = i3;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m32635s(int i3) {
            this.f39819o = i3;
            this.f39818n = true;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalType {
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f3, int i3, int i4, float f4, int i5, int i6, float f5, float f6, float f7, boolean z2, int i7, int i8, float f8) {
        if (charSequence == null) {
            Assertions.m32644e(bitmap);
        } else {
            Assertions.m32640a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f39788b = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f39788b = charSequence.toString();
        } else {
            this.f39788b = null;
        }
        this.f39789c = alignment;
        this.f39790d = alignment2;
        this.f39791f = bitmap;
        this.f39792g = f3;
        this.f39793h = i3;
        this.f39794i = i4;
        this.f39795j = f4;
        this.f39796k = i5;
        this.f39797l = f6;
        this.f39798m = f7;
        this.f39799n = z2;
        this.f39800o = i7;
        this.f39801p = i6;
        this.f39802q = f5;
        this.f39803r = i8;
        this.f39804s = f8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Cue m32615c(Bundle bundle) {
        Builder builder = new Builder();
        CharSequence charSequence = bundle.getCharSequence(f39782u);
        if (charSequence != null) {
            builder.m32631o(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f39783v);
        if (alignment != null) {
            builder.m32632p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f39784w);
        if (alignment2 != null) {
            builder.m32626j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f39785x);
        if (bitmap != null) {
            builder.m32622f(bitmap);
        }
        String str = f39786y;
        if (bundle.containsKey(str)) {
            String str2 = f39787z;
            if (bundle.containsKey(str2)) {
                builder.m32624h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f39769A;
        if (bundle.containsKey(str3)) {
            builder.m32625i(bundle.getInt(str3));
        }
        String str4 = f39770B;
        if (bundle.containsKey(str4)) {
            builder.m32627k(bundle.getFloat(str4));
        }
        String str5 = f39771C;
        if (bundle.containsKey(str5)) {
            builder.m32628l(bundle.getInt(str5));
        }
        String str6 = f39773E;
        if (bundle.containsKey(str6)) {
            String str7 = f39772D;
            if (bundle.containsKey(str7)) {
                builder.m32633q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f39774F;
        if (bundle.containsKey(str8)) {
            builder.m32630n(bundle.getFloat(str8));
        }
        String str9 = f39775G;
        if (bundle.containsKey(str9)) {
            builder.m32623g(bundle.getFloat(str9));
        }
        String str10 = f39776H;
        if (bundle.containsKey(str10)) {
            builder.m32635s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f39777I, false)) {
            builder.m32618b();
        }
        String str11 = f39778J;
        if (bundle.containsKey(str11)) {
            builder.m32634r(bundle.getInt(str11));
        }
        String str12 = f39779K;
        if (bundle.containsKey(str12)) {
            builder.m32629m(bundle.getFloat(str12));
        }
        return builder.m32617a();
    }

    /* JADX INFO: renamed from: b */
    public Builder m32616b() {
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
        return TextUtils.equals(this.f39788b, cue.f39788b) && this.f39789c == cue.f39789c && this.f39790d == cue.f39790d && ((bitmap = this.f39791f) != null ? !((bitmap2 = cue.f39791f) == null || !bitmap.sameAs(bitmap2)) : cue.f39791f == null) && this.f39792g == cue.f39792g && this.f39793h == cue.f39793h && this.f39794i == cue.f39794i && this.f39795j == cue.f39795j && this.f39796k == cue.f39796k && this.f39797l == cue.f39797l && this.f39798m == cue.f39798m && this.f39799n == cue.f39799n && this.f39800o == cue.f39800o && this.f39801p == cue.f39801p && this.f39802q == cue.f39802q && this.f39803r == cue.f39803r && this.f39804s == cue.f39804s;
    }

    public int hashCode() {
        return Objects.m79273b(this.f39788b, this.f39789c, this.f39790d, this.f39791f, Float.valueOf(this.f39792g), Integer.valueOf(this.f39793h), Integer.valueOf(this.f39794i), Float.valueOf(this.f39795j), Integer.valueOf(this.f39796k), Float.valueOf(this.f39797l), Float.valueOf(this.f39798m), Boolean.valueOf(this.f39799n), Integer.valueOf(this.f39800o), Integer.valueOf(this.f39801p), Float.valueOf(this.f39802q), Integer.valueOf(this.f39803r), Float.valueOf(this.f39804s));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f39788b;
        if (charSequence != null) {
            bundle.putCharSequence(f39782u, charSequence);
        }
        bundle.putSerializable(f39783v, this.f39789c);
        bundle.putSerializable(f39784w, this.f39790d);
        Bitmap bitmap = this.f39791f;
        if (bitmap != null) {
            bundle.putParcelable(f39785x, bitmap);
        }
        bundle.putFloat(f39786y, this.f39792g);
        bundle.putInt(f39787z, this.f39793h);
        bundle.putInt(f39769A, this.f39794i);
        bundle.putFloat(f39770B, this.f39795j);
        bundle.putInt(f39771C, this.f39796k);
        bundle.putInt(f39772D, this.f39801p);
        bundle.putFloat(f39773E, this.f39802q);
        bundle.putFloat(f39774F, this.f39797l);
        bundle.putFloat(f39775G, this.f39798m);
        bundle.putBoolean(f39777I, this.f39799n);
        bundle.putInt(f39776H, this.f39800o);
        bundle.putInt(f39778J, this.f39803r);
        bundle.putFloat(f39779K, this.f39804s);
        return bundle;
    }
}
