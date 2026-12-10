package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.offline.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class rr0 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC21614fk.a<rr0> f157881h;

    /* JADX INFO: renamed from: b */
    public final String f157882b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C22401g f157883c;

    /* JADX INFO: renamed from: d */
    public final C22399e f157884d;

    /* JADX INFO: renamed from: e */
    public final ur0 f157885e;

    /* JADX INFO: renamed from: f */
    public final C22397c f157886f;

    /* JADX INFO: renamed from: g */
    public final C22402h f157887g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C22395a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f157888a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private Uri f157889b;

        /* JADX INFO: renamed from: f */
        @Nullable
        private String f157893f;

        /* JADX INFO: renamed from: c */
        private C22396b.a f157890c = new C22396b.a();

        /* JADX INFO: renamed from: d */
        private C22398d.a f157891d = new C22398d.a();

        /* JADX INFO: renamed from: e */
        private List<StreamKey> f157892e = Collections.emptyList();

        /* JADX INFO: renamed from: g */
        private yf0<C22404j> f157894g = yf0.m143224h();

        /* JADX INFO: renamed from: h */
        private C22399e.a f157895h = new C22399e.a();

        /* JADX INFO: renamed from: i */
        private C22402h f157896i = C22402h.f157938d;

        /* JADX INFO: renamed from: a */
        public final C22395a m140447a(@Nullable Uri uri) {
            this.f157889b = uri;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C22395a m140448a(@Nullable String str) {
            this.f157893f = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C22395a m140449a(@Nullable List<StreamKey> list) {
            this.f157892e = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final rr0 m140450a() {
            C22401g c22401g;
            this.f157891d.getClass();
            Uri uri = this.f157889b;
            if (uri != null) {
                c22401g = new C22401g(uri, null, null, this.f157892e, this.f157893f, this.f157894g, null);
            } else {
                c22401g = null;
            }
            String str = this.f157888a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            C22396b.a aVar = this.f157890c;
            aVar.getClass();
            return new rr0(str2, new C22397c(aVar), c22401g, this.f157895h.m140469a(), ur0.f159494H, this.f157896i);
        }

        /* JADX INFO: renamed from: b */
        public final C22395a m140451b(String str) {
            str.getClass();
            this.f157888a = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class C22396b implements InterfaceC21614fk {

        /* JADX INFO: renamed from: g */
        public static final InterfaceC21614fk.a<C22397c> f157897g = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ms2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return rr0.C22396b.m140452a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        @IntRange
        public final long f157898b;

        /* JADX INFO: renamed from: c */
        public final long f157899c;

        /* JADX INFO: renamed from: d */
        public final boolean f157900d;

        /* JADX INFO: renamed from: e */
        public final boolean f157901e;

        /* JADX INFO: renamed from: f */
        public final boolean f157902f;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$b$a */
        /* JADX INFO: loaded from: classes14.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f157903a;

            /* JADX INFO: renamed from: b */
            private long f157904b = Long.MIN_VALUE;

            /* JADX INFO: renamed from: c */
            private boolean f157905c;

            /* JADX INFO: renamed from: d */
            private boolean f157906d;

            /* JADX INFO: renamed from: e */
            private boolean f157907e;
        }

        private C22396b(a aVar) {
            this.f157898b = aVar.f157903a;
            this.f157899c = aVar.f157904b;
            this.f157900d = aVar.f157905c;
            this.f157901e = aVar.f157906d;
            this.f157902f = aVar.f157907e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C22397c m140452a(Bundle bundle) {
            a aVar = new a();
            long j3 = bundle.getLong(Integer.toString(0, 36), 0L);
            if (j3 < 0) {
                throw new IllegalArgumentException();
            }
            aVar.f157903a = j3;
            long j4 = bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE);
            if (j4 != Long.MIN_VALUE && j4 < 0) {
                throw new IllegalArgumentException();
            }
            aVar.f157904b = j4;
            aVar.f157905c = bundle.getBoolean(Integer.toString(2, 36), false);
            aVar.f157906d = bundle.getBoolean(Integer.toString(3, 36), false);
            aVar.f157907e = bundle.getBoolean(Integer.toString(4, 36), false);
            return new C22397c(aVar);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22396b)) {
                return false;
            }
            C22396b c22396b = (C22396b) obj;
            return this.f157898b == c22396b.f157898b && this.f157899c == c22396b.f157899c && this.f157900d == c22396b.f157900d && this.f157901e == c22396b.f157901e && this.f157902f == c22396b.f157902f;
        }

        public final int hashCode() {
            long j3 = this.f157898b;
            int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
            long j4 = this.f157899c;
            return ((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f157900d ? 1 : 0)) * 31) + (this.f157901e ? 1 : 0)) * 31) + (this.f157902f ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$c */
    /* JADX INFO: loaded from: classes12.dex */
    @Deprecated
    public static final class C22397c extends C22396b {

        /* JADX INFO: renamed from: h */
        public static final C22397c f157908h = new C22397c(new C22396b.a());

        private C22397c(C22396b.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C22398d {

        /* JADX INFO: renamed from: a */
        public final UUID f157909a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final Uri f157910b;

        /* JADX INFO: renamed from: c */
        public final zf0<String, String> f157911c;

        /* JADX INFO: renamed from: d */
        public final boolean f157912d;

        /* JADX INFO: renamed from: e */
        public final boolean f157913e;

        /* JADX INFO: renamed from: f */
        public final boolean f157914f;

        /* JADX INFO: renamed from: g */
        public final yf0<Integer> f157915g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private final byte[] f157916h;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$d$a */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private zf0<String, String> f157917a;

            /* JADX INFO: renamed from: b */
            private yf0<Integer> f157918b;

            @Deprecated
            private a() {
                this.f157917a = zf0.m143544g();
                this.f157918b = yf0.m143224h();
            }
        }

        private C22398d(a aVar) {
            aVar.getClass();
            this.f157909a = (UUID) C21988le.m138527a((Object) null);
            this.f157910b = null;
            this.f157911c = aVar.f157917a;
            this.f157912d = false;
            this.f157914f = false;
            this.f157913e = false;
            this.f157915g = aVar.f157918b;
            this.f157916h = null;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final byte[] m140464a() {
            byte[] bArr = this.f157916h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22398d)) {
                return false;
            }
            C22398d c22398d = (C22398d) obj;
            return this.f157909a.equals(c22398d.f157909a) && u12.m141302a(this.f157910b, c22398d.f157910b) && u12.m141302a(this.f157911c, c22398d.f157911c) && this.f157912d == c22398d.f157912d && this.f157914f == c22398d.f157914f && this.f157913e == c22398d.f157913e && this.f157915g.equals(c22398d.f157915g) && Arrays.equals(this.f157916h, c22398d.f157916h);
        }

        public final int hashCode() {
            int iHashCode = this.f157909a.hashCode() * 31;
            Uri uri = this.f157910b;
            return Arrays.hashCode(this.f157916h) + ((this.f157915g.hashCode() + ((((((((this.f157911c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f157912d ? 1 : 0)) * 31) + (this.f157914f ? 1 : 0)) * 31) + (this.f157913e ? 1 : 0)) * 31)) * 31);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22399e implements InterfaceC21614fk {

        /* JADX INFO: renamed from: g */
        public static final C22399e f157919g = new C22399e(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f);

        /* JADX INFO: renamed from: h */
        public static final InterfaceC21614fk.a<C22399e> f157920h = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ns2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return rr0.C22399e.m140467a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f157921b;

        /* JADX INFO: renamed from: c */
        public final long f157922c;

        /* JADX INFO: renamed from: d */
        public final long f157923d;

        /* JADX INFO: renamed from: e */
        public final float f157924e;

        /* JADX INFO: renamed from: f */
        public final float f157925f;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$e$a */
        /* JADX INFO: loaded from: classes10.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f157926a = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: b */
            private long f157927b = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: c */
            private long f157928c = C16907C.TIME_UNSET;

            /* JADX INFO: renamed from: d */
            private float f157929d = -3.4028235E38f;

            /* JADX INFO: renamed from: e */
            private float f157930e = -3.4028235E38f;

            /* JADX INFO: renamed from: a */
            public final C22399e m140469a() {
                return new C22399e(this.f157926a, this.f157927b, this.f157928c, this.f157929d, this.f157930e);
            }
        }

        @Deprecated
        public C22399e(long j3, long j4, long j5, float f3, float f4) {
            this.f157921b = j3;
            this.f157922c = j4;
            this.f157923d = j5;
            this.f157924e = f3;
            this.f157925f = f4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C22399e m140467a(Bundle bundle) {
            return new C22399e(bundle.getLong(Integer.toString(0, 36), C16907C.TIME_UNSET), bundle.getLong(Integer.toString(1, 36), C16907C.TIME_UNSET), bundle.getLong(Integer.toString(2, 36), C16907C.TIME_UNSET), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22399e)) {
                return false;
            }
            C22399e c22399e = (C22399e) obj;
            return this.f157921b == c22399e.f157921b && this.f157922c == c22399e.f157922c && this.f157923d == c22399e.f157923d && this.f157924e == c22399e.f157924e && this.f157925f == c22399e.f157925f;
        }

        public final int hashCode() {
            long j3 = this.f157921b;
            long j4 = this.f157922c;
            int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f157923d;
            int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            float f3 = this.f157924e;
            int iFloatToIntBits = (i4 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f157925f;
            return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$f */
    /* JADX INFO: loaded from: classes3.dex */
    public static class C22400f {

        /* JADX INFO: renamed from: a */
        public final Uri f157931a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final String f157932b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public final C22398d f157933c;

        /* JADX INFO: renamed from: d */
        public final List<StreamKey> f157934d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final String f157935e;

        /* JADX INFO: renamed from: f */
        public final yf0<C22404j> f157936f;

        /* JADX INFO: renamed from: g */
        @Nullable
        public final Object f157937g;

        /* JADX WARN: Multi-variable type inference failed */
        private C22400f(Uri uri, @Nullable String str, @Nullable C22398d c22398d, List list, @Nullable String str2, yf0 yf0Var, @Nullable Object obj) {
            this.f157931a = uri;
            this.f157932b = str;
            this.f157933c = c22398d;
            this.f157934d = list;
            this.f157935e = str2;
            this.f157936f = yf0Var;
            yf0.C22831a c22831aM143223g = yf0.m143223g();
            for (int i3 = 0; i3 < yf0Var.size(); i3++) {
                c22831aM143223g.m142412b(((C22404j) yf0Var.get(i3)).m140478a().m140480a());
            }
            c22831aM143223g.m143227a();
            this.f157937g = obj;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22400f)) {
                return false;
            }
            C22400f c22400f = (C22400f) obj;
            return this.f157931a.equals(c22400f.f157931a) && u12.m141302a(this.f157932b, c22400f.f157932b) && u12.m141302a(this.f157933c, c22400f.f157933c) && u12.m141302a((Object) null, (Object) null) && this.f157934d.equals(c22400f.f157934d) && u12.m141302a(this.f157935e, c22400f.f157935e) && this.f157936f.equals(c22400f.f157936f) && u12.m141302a(this.f157937g, c22400f.f157937g);
        }

        public final int hashCode() {
            int iHashCode = this.f157931a.hashCode() * 31;
            String str = this.f157932b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            C22398d c22398d = this.f157933c;
            int iHashCode3 = (this.f157934d.hashCode() + ((iHashCode2 + (c22398d == null ? 0 : c22398d.hashCode())) * 961)) * 31;
            String str2 = this.f157935e;
            int iHashCode4 = (this.f157936f.hashCode() + ((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            Object obj = this.f157937g;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$g */
    @Deprecated
    public static final class C22401g extends C22400f {
        private C22401g(Uri uri, @Nullable String str, @Nullable C22398d c22398d, List list, @Nullable String str2, yf0 yf0Var, @Nullable Object obj) {
            super(uri, str, c22398d, list, str2, yf0Var, obj);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$h */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22402h implements InterfaceC21614fk {

        /* JADX INFO: renamed from: d */
        public static final C22402h f157938d = new C22402h(new a());

        /* JADX INFO: renamed from: e */
        public static final InterfaceC21614fk.a<C22402h> f157939e = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.os2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return rr0.C22402h.m140470a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        @Nullable
        public final Uri f157940b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public final String f157941c;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$h$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            @Nullable
            private Uri f157942a;

            /* JADX INFO: renamed from: b */
            @Nullable
            private String f157943b;

            /* JADX INFO: renamed from: c */
            @Nullable
            private Bundle f157944c;
        }

        private C22402h(a aVar) {
            this.f157940b = aVar.f157942a;
            this.f157941c = aVar.f157943b;
            Bundle unused = aVar.f157944c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C22402h m140470a(Bundle bundle) {
            a aVar = new a();
            aVar.f157942a = (Uri) bundle.getParcelable(Integer.toString(0, 36));
            aVar.f157943b = bundle.getString(Integer.toString(1, 36));
            aVar.f157944c = bundle.getBundle(Integer.toString(2, 36));
            return new C22402h(aVar);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22402h)) {
                return false;
            }
            C22402h c22402h = (C22402h) obj;
            return u12.m141302a(this.f157940b, c22402h.f157940b) && u12.m141302a(this.f157941c, c22402h.f157941c);
        }

        public final int hashCode() {
            Uri uri = this.f157940b;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f157941c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$i */
    /* JADX INFO: loaded from: classes7.dex */
    @Deprecated
    public static final class C22403i extends C22404j {
        private C22403i(C22404j.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$j */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C22404j {

        /* JADX INFO: renamed from: a */
        public final Uri f157945a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final String f157946b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public final String f157947c;

        /* JADX INFO: renamed from: d */
        public final int f157948d;

        /* JADX INFO: renamed from: e */
        public final int f157949e;

        /* JADX INFO: renamed from: f */
        @Nullable
        public final String f157950f;

        /* JADX INFO: renamed from: g */
        @Nullable
        public final String f157951g;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rr0$j$a */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private Uri f157952a;

            /* JADX INFO: renamed from: b */
            @Nullable
            private String f157953b;

            /* JADX INFO: renamed from: c */
            @Nullable
            private String f157954c;

            /* JADX INFO: renamed from: d */
            private int f157955d;

            /* JADX INFO: renamed from: e */
            private int f157956e;

            /* JADX INFO: renamed from: f */
            @Nullable
            private String f157957f;

            /* JADX INFO: renamed from: g */
            @Nullable
            private String f157958g;

            private a(C22404j c22404j) {
                this.f157952a = c22404j.f157945a;
                this.f157953b = c22404j.f157946b;
                this.f157954c = c22404j.f157947c;
                this.f157955d = c22404j.f157948d;
                this.f157956e = c22404j.f157949e;
                this.f157957f = c22404j.f157950f;
                this.f157958g = c22404j.f157951g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public C22403i m140480a() {
                return new C22403i(this);
            }
        }

        private C22404j(a aVar) {
            this.f157945a = aVar.f157952a;
            this.f157946b = aVar.f157953b;
            this.f157947c = aVar.f157954c;
            this.f157948d = aVar.f157955d;
            this.f157949e = aVar.f157956e;
            this.f157950f = aVar.f157957f;
            this.f157951g = aVar.f157958g;
        }

        /* JADX INFO: renamed from: a */
        public final a m140478a() {
            return new a();
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22404j)) {
                return false;
            }
            C22404j c22404j = (C22404j) obj;
            return this.f157945a.equals(c22404j.f157945a) && u12.m141302a(this.f157946b, c22404j.f157946b) && u12.m141302a(this.f157947c, c22404j.f157947c) && this.f157948d == c22404j.f157948d && this.f157949e == c22404j.f157949e && u12.m141302a(this.f157950f, c22404j.f157950f) && u12.m141302a(this.f157951g, c22404j.f157951g);
        }

        public final int hashCode() {
            int iHashCode = this.f157945a.hashCode() * 31;
            String str = this.f157946b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f157947c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f157948d) * 31) + this.f157949e) * 31;
            String str3 = this.f157950f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f157951g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        new C22398d.a();
        Collections.emptyList();
        yf0.m143224h();
        C22399e.a aVar = new C22399e.a();
        C22402h c22402h = C22402h.f157938d;
        aVar.m140469a();
        ur0 ur0Var = ur0.f159494H;
        f157881h = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ls2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return rr0.m140444a(bundle);
            }
        };
    }

    private rr0(String str, C22397c c22397c, @Nullable C22401g c22401g, C22399e c22399e, ur0 ur0Var, C22402h c22402h) {
        this.f157882b = str;
        this.f157883c = c22401g;
        this.f157884d = c22399e;
        this.f157885e = ur0Var;
        this.f157886f = c22397c;
        this.f157887g = c22402h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static rr0 m140444a(Bundle bundle) {
        String string = bundle.getString(Integer.toString(0, 36), "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(Integer.toString(1, 36));
        C22399e c22399e = bundle2 == null ? C22399e.f157919g : (C22399e) C22399e.f157920h.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(Integer.toString(2, 36));
        ur0 ur0Var = bundle3 == null ? ur0.f159494H : (ur0) ur0.f159495I.fromBundle(bundle3);
        Bundle bundle4 = bundle.getBundle(Integer.toString(3, 36));
        C22397c c22397c = bundle4 == null ? C22397c.f157908h : (C22397c) C22396b.f157897g.fromBundle(bundle4);
        Bundle bundle5 = bundle.getBundle(Integer.toString(4, 36));
        return new rr0(string, c22397c, null, c22399e, ur0Var, bundle5 == null ? C22402h.f157938d : (C22402h) C22402h.f157939e.fromBundle(bundle5));
    }

    /* JADX INFO: renamed from: a */
    public static rr0 m140445a(String str) {
        C22401g c22401g;
        C22396b.a aVar = new C22396b.a();
        new C22398d.a();
        List listEmptyList = Collections.emptyList();
        yf0 yf0VarM143224h = yf0.m143224h();
        C22402h c22402h = C22402h.f157938d;
        Uri uri = str == null ? null : Uri.parse(str);
        if (uri != null) {
            c22401g = new C22401g(uri, null, null, listEmptyList, null, yf0VarM143224h, null);
        } else {
            c22401g = null;
        }
        return new rr0("", new C22397c(aVar), c22401g, new C22399e(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, -3.4028235E38f, -3.4028235E38f), ur0.f159494H, c22402h);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr0)) {
            return false;
        }
        rr0 rr0Var = (rr0) obj;
        return u12.m141302a(this.f157882b, rr0Var.f157882b) && this.f157886f.equals(rr0Var.f157886f) && u12.m141302a(this.f157883c, rr0Var.f157883c) && u12.m141302a(this.f157884d, rr0Var.f157884d) && u12.m141302a(this.f157885e, rr0Var.f157885e) && u12.m141302a(this.f157887g, rr0Var.f157887g);
    }

    public final int hashCode() {
        int iHashCode = this.f157882b.hashCode() * 31;
        C22401g c22401g = this.f157883c;
        return this.f157887g.hashCode() + ((this.f157885e.hashCode() + ((this.f157886f.hashCode() + ((this.f157884d.hashCode() + ((iHashCode + (c22401g != null ? c22401g.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
