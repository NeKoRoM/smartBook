package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ss */
/* JADX INFO: loaded from: classes10.dex */
public final class C22460ss implements InterfaceC21614fk {

    /* JADX INFO: renamed from: s */
    public static final C22460ss f158448s;

    /* JADX INFO: renamed from: t */
    public static final InterfaceC21614fk.a<C22460ss> f158449t;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final CharSequence f158450b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Layout.Alignment f158451c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Layout.Alignment f158452d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Bitmap f158453e;

    /* JADX INFO: renamed from: f */
    public final float f158454f;

    /* JADX INFO: renamed from: g */
    public final int f158455g;

    /* JADX INFO: renamed from: h */
    public final int f158456h;

    /* JADX INFO: renamed from: i */
    public final float f158457i;

    /* JADX INFO: renamed from: j */
    public final int f158458j;

    /* JADX INFO: renamed from: k */
    public final float f158459k;

    /* JADX INFO: renamed from: l */
    public final float f158460l;

    /* JADX INFO: renamed from: m */
    public final boolean f158461m;

    /* JADX INFO: renamed from: n */
    public final int f158462n;

    /* JADX INFO: renamed from: o */
    public final int f158463o;

    /* JADX INFO: renamed from: p */
    public final float f158464p;

    /* JADX INFO: renamed from: q */
    public final int f158465q;

    /* JADX INFO: renamed from: r */
    public final float f158466r;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ss$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private CharSequence f158467a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private Bitmap f158468b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Layout.Alignment f158469c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Layout.Alignment f158470d;

        /* JADX INFO: renamed from: e */
        private float f158471e;

        /* JADX INFO: renamed from: f */
        private int f158472f;

        /* JADX INFO: renamed from: g */
        private int f158473g;

        /* JADX INFO: renamed from: h */
        private float f158474h;

        /* JADX INFO: renamed from: i */
        private int f158475i;

        /* JADX INFO: renamed from: j */
        private int f158476j;

        /* JADX INFO: renamed from: k */
        private float f158477k;

        /* JADX INFO: renamed from: l */
        private float f158478l;

        /* JADX INFO: renamed from: m */
        private float f158479m;

        /* JADX INFO: renamed from: n */
        private boolean f158480n;

        /* JADX INFO: renamed from: o */
        @ColorInt
        private int f158481o;

        /* JADX INFO: renamed from: p */
        private int f158482p;

        /* JADX INFO: renamed from: q */
        private float f158483q;

        public a() {
            this.f158467a = null;
            this.f158468b = null;
            this.f158469c = null;
            this.f158470d = null;
            this.f158471e = -3.4028235E38f;
            this.f158472f = Integer.MIN_VALUE;
            this.f158473g = Integer.MIN_VALUE;
            this.f158474h = -3.4028235E38f;
            this.f158475i = Integer.MIN_VALUE;
            this.f158476j = Integer.MIN_VALUE;
            this.f158477k = -3.4028235E38f;
            this.f158478l = -3.4028235E38f;
            this.f158479m = -3.4028235E38f;
            this.f158480n = false;
            this.f158481o = -16777216;
            this.f158482p = Integer.MIN_VALUE;
        }

        private a(C22460ss c22460ss) {
            this.f158467a = c22460ss.f158450b;
            this.f158468b = c22460ss.f158453e;
            this.f158469c = c22460ss.f158451c;
            this.f158470d = c22460ss.f158452d;
            this.f158471e = c22460ss.f158454f;
            this.f158472f = c22460ss.f158455g;
            this.f158473g = c22460ss.f158456h;
            this.f158474h = c22460ss.f158457i;
            this.f158475i = c22460ss.f158458j;
            this.f158476j = c22460ss.f158463o;
            this.f158477k = c22460ss.f158464p;
            this.f158478l = c22460ss.f158459k;
            this.f158479m = c22460ss.f158460l;
            this.f158480n = c22460ss.f158461m;
            this.f158481o = c22460ss.f158462n;
            this.f158482p = c22460ss.f158465q;
            this.f158483q = c22460ss.f158466r;
        }

        /* JADX INFO: renamed from: a */
        public final a m140847a(float f3) {
            this.f158479m = f3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m140848a(int i3) {
            this.f158473g = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m140849a(int i3, float f3) {
            this.f158471e = f3;
            this.f158472f = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m140850a(Bitmap bitmap) {
            this.f158468b = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m140851a(CharSequence charSequence) {
            this.f158467a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C22460ss m140852a() {
            return new C22460ss(this.f158467a, this.f158469c, this.f158470d, this.f158468b, this.f158471e, this.f158472f, this.f158473g, this.f158474h, this.f158475i, this.f158476j, this.f158477k, this.f158478l, this.f158479m, this.f158480n, this.f158481o, this.f158482p, this.f158483q);
        }

        /* JADX INFO: renamed from: a */
        public final void m140853a(@Nullable Layout.Alignment alignment) {
            this.f158470d = alignment;
        }

        @Pure
        /* JADX INFO: renamed from: b */
        public final int m140854b() {
            return this.f158473g;
        }

        /* JADX INFO: renamed from: b */
        public final a m140855b(float f3) {
            this.f158474h = f3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m140856b(int i3) {
            this.f158475i = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m140857b(@Nullable Layout.Alignment alignment) {
            this.f158469c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final void m140858b(int i3, float f3) {
            this.f158477k = f3;
            this.f158476j = i3;
        }

        @Pure
        /* JADX INFO: renamed from: c */
        public final int m140859c() {
            return this.f158475i;
        }

        /* JADX INFO: renamed from: c */
        public final a m140860c(int i3) {
            this.f158482p = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final void m140861c(float f3) {
            this.f158483q = f3;
        }

        /* JADX INFO: renamed from: d */
        public final a m140862d(float f3) {
            this.f158478l = f3;
            return this;
        }

        @Nullable
        @Pure
        /* JADX INFO: renamed from: d */
        public final CharSequence m140863d() {
            return this.f158467a;
        }

        /* JADX INFO: renamed from: d */
        public final void m140864d(@ColorInt int i3) {
            this.f158481o = i3;
            this.f158480n = true;
        }
    }

    static {
        a aVar = new a();
        aVar.f158467a = "";
        f158448s = aVar.m140852a();
        f158449t = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.xs2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C22460ss.m140827a(bundle);
            }
        };
    }

    private C22460ss(@Nullable CharSequence charSequence, @Nullable Layout.Alignment alignment, @Nullable Layout.Alignment alignment2, @Nullable Bitmap bitmap, float f3, int i3, int i4, float f4, int i5, int i6, float f5, float f6, float f7, boolean z2, int i7, int i8, float f8) {
        if (charSequence == null) {
            C21988le.m138527a(bitmap);
        } else {
            C21988le.m138531a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f158450b = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f158450b = charSequence.toString();
        } else {
            this.f158450b = null;
        }
        this.f158451c = alignment;
        this.f158452d = alignment2;
        this.f158453e = bitmap;
        this.f158454f = f3;
        this.f158455g = i3;
        this.f158456h = i4;
        this.f158457i = f4;
        this.f158458j = i5;
        this.f158459k = f6;
        this.f158460l = f7;
        this.f158461m = z2;
        this.f158462n = i7;
        this.f158463o = i6;
        this.f158464p = f5;
        this.f158465q = i8;
        this.f158466r = f8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C22460ss m140827a(Bundle bundle) {
        a aVar = new a();
        CharSequence charSequence = bundle.getCharSequence(Integer.toString(0, 36));
        if (charSequence != null) {
            aVar.f158467a = charSequence;
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Integer.toString(1, 36));
        if (alignment != null) {
            aVar.f158469c = alignment;
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(Integer.toString(2, 36));
        if (alignment2 != null) {
            aVar.f158470d = alignment2;
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(Integer.toString(3, 36));
        if (bitmap != null) {
            aVar.f158468b = bitmap;
        }
        if (bundle.containsKey(Integer.toString(4, 36)) && bundle.containsKey(Integer.toString(5, 36))) {
            float f3 = bundle.getFloat(Integer.toString(4, 36));
            int i3 = bundle.getInt(Integer.toString(5, 36));
            aVar.f158471e = f3;
            aVar.f158472f = i3;
        }
        if (bundle.containsKey(Integer.toString(6, 36))) {
            aVar.f158473g = bundle.getInt(Integer.toString(6, 36));
        }
        if (bundle.containsKey(Integer.toString(7, 36))) {
            aVar.f158474h = bundle.getFloat(Integer.toString(7, 36));
        }
        if (bundle.containsKey(Integer.toString(8, 36))) {
            aVar.f158475i = bundle.getInt(Integer.toString(8, 36));
        }
        if (bundle.containsKey(Integer.toString(10, 36)) && bundle.containsKey(Integer.toString(9, 36))) {
            float f4 = bundle.getFloat(Integer.toString(10, 36));
            int i4 = bundle.getInt(Integer.toString(9, 36));
            aVar.f158477k = f4;
            aVar.f158476j = i4;
        }
        if (bundle.containsKey(Integer.toString(11, 36))) {
            aVar.f158478l = bundle.getFloat(Integer.toString(11, 36));
        }
        if (bundle.containsKey(Integer.toString(12, 36))) {
            aVar.f158479m = bundle.getFloat(Integer.toString(12, 36));
        }
        if (bundle.containsKey(Integer.toString(13, 36))) {
            aVar.f158481o = bundle.getInt(Integer.toString(13, 36));
            aVar.f158480n = true;
        }
        if (!bundle.getBoolean(Integer.toString(14, 36), false)) {
            aVar.f158480n = false;
        }
        if (bundle.containsKey(Integer.toString(15, 36))) {
            aVar.f158482p = bundle.getInt(Integer.toString(15, 36));
        }
        if (bundle.containsKey(Integer.toString(16, 36))) {
            aVar.f158483q = bundle.getFloat(Integer.toString(16, 36));
        }
        return aVar.m140852a();
    }

    /* JADX INFO: renamed from: a */
    public final a m140829a() {
        return new a();
    }

    public final boolean equals(@Nullable Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || C22460ss.class != obj.getClass()) {
            return false;
        }
        C22460ss c22460ss = (C22460ss) obj;
        return TextUtils.equals(this.f158450b, c22460ss.f158450b) && this.f158451c == c22460ss.f158451c && this.f158452d == c22460ss.f158452d && ((bitmap = this.f158453e) != null ? !((bitmap2 = c22460ss.f158453e) == null || !bitmap.sameAs(bitmap2)) : c22460ss.f158453e == null) && this.f158454f == c22460ss.f158454f && this.f158455g == c22460ss.f158455g && this.f158456h == c22460ss.f158456h && this.f158457i == c22460ss.f158457i && this.f158458j == c22460ss.f158458j && this.f158459k == c22460ss.f158459k && this.f158460l == c22460ss.f158460l && this.f158461m == c22460ss.f158461m && this.f158462n == c22460ss.f158462n && this.f158463o == c22460ss.f158463o && this.f158464p == c22460ss.f158464p && this.f158465q == c22460ss.f158465q && this.f158466r == c22460ss.f158466r;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f158450b, this.f158451c, this.f158452d, this.f158453e, Float.valueOf(this.f158454f), Integer.valueOf(this.f158455g), Integer.valueOf(this.f158456h), Float.valueOf(this.f158457i), Integer.valueOf(this.f158458j), Float.valueOf(this.f158459k), Float.valueOf(this.f158460l), Boolean.valueOf(this.f158461m), Integer.valueOf(this.f158462n), Integer.valueOf(this.f158463o), Float.valueOf(this.f158464p), Integer.valueOf(this.f158465q), Float.valueOf(this.f158466r)});
    }
}
