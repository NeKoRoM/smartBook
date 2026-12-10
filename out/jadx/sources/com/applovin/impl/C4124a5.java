package com.applovin.impl;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: renamed from: com.applovin.impl.a5 */
/* JADX INFO: loaded from: classes13.dex */
public final class C4124a5 implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: s */
    public static final C4124a5 f52824s = new b().m45780a("").m45781a();

    /* JADX INFO: renamed from: t */
    public static final InterfaceC4781o2.a f52825t = new InterfaceC4781o2.a() { // from class: com.applovin.impl.js
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4124a5.m45771a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final CharSequence f52826a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f52827b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f52828c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f52829d;

    /* JADX INFO: renamed from: f */
    public final float f52830f;

    /* JADX INFO: renamed from: g */
    public final int f52831g;

    /* JADX INFO: renamed from: h */
    public final int f52832h;

    /* JADX INFO: renamed from: i */
    public final float f52833i;

    /* JADX INFO: renamed from: j */
    public final int f52834j;

    /* JADX INFO: renamed from: k */
    public final float f52835k;

    /* JADX INFO: renamed from: l */
    public final float f52836l;

    /* JADX INFO: renamed from: m */
    public final boolean f52837m;

    /* JADX INFO: renamed from: n */
    public final int f52838n;

    /* JADX INFO: renamed from: o */
    public final int f52839o;

    /* JADX INFO: renamed from: p */
    public final float f52840p;

    /* JADX INFO: renamed from: q */
    public final int f52841q;

    /* JADX INFO: renamed from: r */
    public final float f52842r;

    /* JADX INFO: renamed from: com.applovin.impl.a5$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private CharSequence f52843a;

        /* JADX INFO: renamed from: b */
        private Bitmap f52844b;

        /* JADX INFO: renamed from: c */
        private Layout.Alignment f52845c;

        /* JADX INFO: renamed from: d */
        private Layout.Alignment f52846d;

        /* JADX INFO: renamed from: e */
        private float f52847e;

        /* JADX INFO: renamed from: f */
        private int f52848f;

        /* JADX INFO: renamed from: g */
        private int f52849g;

        /* JADX INFO: renamed from: h */
        private float f52850h;

        /* JADX INFO: renamed from: i */
        private int f52851i;

        /* JADX INFO: renamed from: j */
        private int f52852j;

        /* JADX INFO: renamed from: k */
        private float f52853k;

        /* JADX INFO: renamed from: l */
        private float f52854l;

        /* JADX INFO: renamed from: m */
        private float f52855m;

        /* JADX INFO: renamed from: n */
        private boolean f52856n;

        /* JADX INFO: renamed from: o */
        private int f52857o;

        /* JADX INFO: renamed from: p */
        private int f52858p;

        /* JADX INFO: renamed from: q */
        private float f52859q;

        public b() {
            this.f52843a = null;
            this.f52844b = null;
            this.f52845c = null;
            this.f52846d = null;
            this.f52847e = -3.4028235E38f;
            this.f52848f = Integer.MIN_VALUE;
            this.f52849g = Integer.MIN_VALUE;
            this.f52850h = -3.4028235E38f;
            this.f52851i = Integer.MIN_VALUE;
            this.f52852j = Integer.MIN_VALUE;
            this.f52853k = -3.4028235E38f;
            this.f52854l = -3.4028235E38f;
            this.f52855m = -3.4028235E38f;
            this.f52856n = false;
            this.f52857o = -16777216;
            this.f52858p = Integer.MIN_VALUE;
        }

        private b(C4124a5 c4124a5) {
            this.f52843a = c4124a5.f52826a;
            this.f52844b = c4124a5.f52829d;
            this.f52845c = c4124a5.f52827b;
            this.f52846d = c4124a5.f52828c;
            this.f52847e = c4124a5.f52830f;
            this.f52848f = c4124a5.f52831g;
            this.f52849g = c4124a5.f52832h;
            this.f52850h = c4124a5.f52833i;
            this.f52851i = c4124a5.f52834j;
            this.f52852j = c4124a5.f52839o;
            this.f52853k = c4124a5.f52840p;
            this.f52854l = c4124a5.f52835k;
            this.f52855m = c4124a5.f52836l;
            this.f52856n = c4124a5.f52837m;
            this.f52857o = c4124a5.f52838n;
            this.f52858p = c4124a5.f52841q;
            this.f52859q = c4124a5.f52842r;
        }

        /* JADX INFO: renamed from: a */
        public b m45775a(float f3) {
            this.f52855m = f3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45776a(float f3, int i3) {
            this.f52847e = f3;
            this.f52848f = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45777a(int i3) {
            this.f52849g = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45778a(Bitmap bitmap) {
            this.f52844b = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45779a(Layout.Alignment alignment) {
            this.f52846d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m45780a(CharSequence charSequence) {
            this.f52843a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4124a5 m45781a() {
            return new C4124a5(this.f52843a, this.f52845c, this.f52846d, this.f52844b, this.f52847e, this.f52848f, this.f52849g, this.f52850h, this.f52851i, this.f52852j, this.f52853k, this.f52854l, this.f52855m, this.f52856n, this.f52857o, this.f52858p, this.f52859q);
        }

        /* JADX INFO: renamed from: b */
        public b m45782b() {
            this.f52856n = false;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m45783b(float f3) {
            this.f52850h = f3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m45784b(float f3, int i3) {
            this.f52853k = f3;
            this.f52852j = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m45785b(int i3) {
            this.f52851i = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m45786b(Layout.Alignment alignment) {
            this.f52845c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m45787c() {
            return this.f52849g;
        }

        /* JADX INFO: renamed from: c */
        public b m45788c(float f3) {
            this.f52859q = f3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m45789c(int i3) {
            this.f52858p = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public int m45790d() {
            return this.f52851i;
        }

        /* JADX INFO: renamed from: d */
        public b m45791d(float f3) {
            this.f52854l = f3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m45792d(int i3) {
            this.f52857o = i3;
            this.f52856n = true;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m45793e() {
            return this.f52843a;
        }
    }

    private C4124a5(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f3, int i3, int i4, float f4, int i5, int i6, float f5, float f6, float f7, boolean z2, int i7, int i8, float f8) {
        if (charSequence == null) {
            AbstractC4198b1.m46363a(bitmap);
        } else {
            AbstractC4198b1.m46366a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f52826a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f52826a = charSequence.toString();
        } else {
            this.f52826a = null;
        }
        this.f52827b = alignment;
        this.f52828c = alignment2;
        this.f52829d = bitmap;
        this.f52830f = f3;
        this.f52831g = i3;
        this.f52832h = i4;
        this.f52833i = f4;
        this.f52834j = i5;
        this.f52835k = f6;
        this.f52836l = f7;
        this.f52837m = z2;
        this.f52838n = i7;
        this.f52839o = i6;
        this.f52840p = f5;
        this.f52841q = i8;
        this.f52842r = f8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C4124a5 m45771a(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(m45772a(0));
        if (charSequence != null) {
            bVar.m45780a(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m45772a(1));
        if (alignment != null) {
            bVar.m45786b(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(m45772a(2));
        if (alignment2 != null) {
            bVar.m45779a(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(m45772a(3));
        if (bitmap != null) {
            bVar.m45778a(bitmap);
        }
        if (bundle.containsKey(m45772a(4)) && bundle.containsKey(m45772a(5))) {
            bVar.m45776a(bundle.getFloat(m45772a(4)), bundle.getInt(m45772a(5)));
        }
        if (bundle.containsKey(m45772a(6))) {
            bVar.m45777a(bundle.getInt(m45772a(6)));
        }
        if (bundle.containsKey(m45772a(7))) {
            bVar.m45783b(bundle.getFloat(m45772a(7)));
        }
        if (bundle.containsKey(m45772a(8))) {
            bVar.m45785b(bundle.getInt(m45772a(8)));
        }
        if (bundle.containsKey(m45772a(10)) && bundle.containsKey(m45772a(9))) {
            bVar.m45784b(bundle.getFloat(m45772a(10)), bundle.getInt(m45772a(9)));
        }
        if (bundle.containsKey(m45772a(11))) {
            bVar.m45791d(bundle.getFloat(m45772a(11)));
        }
        if (bundle.containsKey(m45772a(12))) {
            bVar.m45775a(bundle.getFloat(m45772a(12)));
        }
        if (bundle.containsKey(m45772a(13))) {
            bVar.m45792d(bundle.getInt(m45772a(13)));
        }
        if (!bundle.getBoolean(m45772a(14), false)) {
            bVar.m45782b();
        }
        if (bundle.containsKey(m45772a(15))) {
            bVar.m45789c(bundle.getInt(m45772a(15)));
        }
        if (bundle.containsKey(m45772a(16))) {
            bVar.m45788c(bundle.getFloat(m45772a(16)));
        }
        return bVar.m45781a();
    }

    /* JADX INFO: renamed from: a */
    private static String m45772a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public b m45774a() {
        return new b();
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || C4124a5.class != obj.getClass()) {
            return false;
        }
        C4124a5 c4124a5 = (C4124a5) obj;
        return TextUtils.equals(this.f52826a, c4124a5.f52826a) && this.f52827b == c4124a5.f52827b && this.f52828c == c4124a5.f52828c && ((bitmap = this.f52829d) != null ? !((bitmap2 = c4124a5.f52829d) == null || !bitmap.sameAs(bitmap2)) : c4124a5.f52829d == null) && this.f52830f == c4124a5.f52830f && this.f52831g == c4124a5.f52831g && this.f52832h == c4124a5.f52832h && this.f52833i == c4124a5.f52833i && this.f52834j == c4124a5.f52834j && this.f52835k == c4124a5.f52835k && this.f52836l == c4124a5.f52836l && this.f52837m == c4124a5.f52837m && this.f52838n == c4124a5.f52838n && this.f52839o == c4124a5.f52839o && this.f52840p == c4124a5.f52840p && this.f52841q == c4124a5.f52841q && this.f52842r == c4124a5.f52842r;
    }

    public int hashCode() {
        return Objects.hashCode(this.f52826a, this.f52827b, this.f52828c, this.f52829d, Float.valueOf(this.f52830f), Integer.valueOf(this.f52831g), Integer.valueOf(this.f52832h), Float.valueOf(this.f52833i), Integer.valueOf(this.f52834j), Float.valueOf(this.f52835k), Float.valueOf(this.f52836l), Boolean.valueOf(this.f52837m), Integer.valueOf(this.f52838n), Integer.valueOf(this.f52839o), Float.valueOf(this.f52840p), Integer.valueOf(this.f52841q), Float.valueOf(this.f52842r));
    }
}
