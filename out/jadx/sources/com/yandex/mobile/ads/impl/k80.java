package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.monetization.ads.exo.drm.DrmInitData;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class k80 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: H */
    private static final k80 f154435H = new k80(new C21912a());

    /* JADX INFO: renamed from: I */
    public static final InterfaceC21614fk.a<k80> f154436I = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.km2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return k80.m137952a(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final int f154437A;

    /* JADX INFO: renamed from: B */
    public final int f154438B;

    /* JADX INFO: renamed from: C */
    public final int f154439C;

    /* JADX INFO: renamed from: D */
    public final int f154440D;

    /* JADX INFO: renamed from: E */
    public final int f154441E;

    /* JADX INFO: renamed from: F */
    public final int f154442F;

    /* JADX INFO: renamed from: G */
    private int f154443G;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f154444b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f154445c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f154446d;

    /* JADX INFO: renamed from: e */
    public final int f154447e;

    /* JADX INFO: renamed from: f */
    public final int f154448f;

    /* JADX INFO: renamed from: g */
    public final int f154449g;

    /* JADX INFO: renamed from: h */
    public final int f154450h;

    /* JADX INFO: renamed from: i */
    public final int f154451i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final String f154452j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final Metadata f154453k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final String f154454l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final String f154455m;

    /* JADX INFO: renamed from: n */
    public final int f154456n;

    /* JADX INFO: renamed from: o */
    public final List<byte[]> f154457o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public final DrmInitData f154458p;

    /* JADX INFO: renamed from: q */
    public final long f154459q;

    /* JADX INFO: renamed from: r */
    public final int f154460r;

    /* JADX INFO: renamed from: s */
    public final int f154461s;

    /* JADX INFO: renamed from: t */
    public final float f154462t;

    /* JADX INFO: renamed from: u */
    public final int f154463u;

    /* JADX INFO: renamed from: v */
    public final float f154464v;

    /* JADX INFO: renamed from: w */
    @Nullable
    public final byte[] f154465w;

    /* JADX INFO: renamed from: x */
    public final int f154466x;

    /* JADX INFO: renamed from: y */
    @Nullable
    public final C21744ho f154467y;

    /* JADX INFO: renamed from: z */
    public final int f154468z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k80$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21912a {

        /* JADX INFO: renamed from: A */
        private int f154469A;

        /* JADX INFO: renamed from: B */
        private int f154470B;

        /* JADX INFO: renamed from: C */
        private int f154471C;

        /* JADX INFO: renamed from: D */
        private int f154472D;

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f154473a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f154474b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f154475c;

        /* JADX INFO: renamed from: d */
        private int f154476d;

        /* JADX INFO: renamed from: e */
        private int f154477e;

        /* JADX INFO: renamed from: f */
        private int f154478f;

        /* JADX INFO: renamed from: g */
        private int f154479g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f154480h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private Metadata f154481i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private String f154482j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private String f154483k;

        /* JADX INFO: renamed from: l */
        private int f154484l;

        /* JADX INFO: renamed from: m */
        @Nullable
        private List<byte[]> f154485m;

        /* JADX INFO: renamed from: n */
        @Nullable
        private DrmInitData f154486n;

        /* JADX INFO: renamed from: o */
        private long f154487o;

        /* JADX INFO: renamed from: p */
        private int f154488p;

        /* JADX INFO: renamed from: q */
        private int f154489q;

        /* JADX INFO: renamed from: r */
        private float f154490r;

        /* JADX INFO: renamed from: s */
        private int f154491s;

        /* JADX INFO: renamed from: t */
        private float f154492t;

        /* JADX INFO: renamed from: u */
        @Nullable
        private byte[] f154493u;

        /* JADX INFO: renamed from: v */
        private int f154494v;

        /* JADX INFO: renamed from: w */
        @Nullable
        private C21744ho f154495w;

        /* JADX INFO: renamed from: x */
        private int f154496x;

        /* JADX INFO: renamed from: y */
        private int f154497y;

        /* JADX INFO: renamed from: z */
        private int f154498z;

        public C21912a() {
            this.f154478f = -1;
            this.f154479g = -1;
            this.f154484l = -1;
            this.f154487o = Long.MAX_VALUE;
            this.f154488p = -1;
            this.f154489q = -1;
            this.f154490r = -1.0f;
            this.f154492t = 1.0f;
            this.f154494v = -1;
            this.f154496x = -1;
            this.f154497y = -1;
            this.f154498z = -1;
            this.f154471C = -1;
            this.f154472D = 0;
        }

        private C21912a(k80 k80Var) {
            this.f154473a = k80Var.f154444b;
            this.f154474b = k80Var.f154445c;
            this.f154475c = k80Var.f154446d;
            this.f154476d = k80Var.f154447e;
            this.f154477e = k80Var.f154448f;
            this.f154478f = k80Var.f154449g;
            this.f154479g = k80Var.f154450h;
            this.f154480h = k80Var.f154452j;
            this.f154481i = k80Var.f154453k;
            this.f154482j = k80Var.f154454l;
            this.f154483k = k80Var.f154455m;
            this.f154484l = k80Var.f154456n;
            this.f154485m = k80Var.f154457o;
            this.f154486n = k80Var.f154458p;
            this.f154487o = k80Var.f154459q;
            this.f154488p = k80Var.f154460r;
            this.f154489q = k80Var.f154461s;
            this.f154490r = k80Var.f154462t;
            this.f154491s = k80Var.f154463u;
            this.f154492t = k80Var.f154464v;
            this.f154493u = k80Var.f154465w;
            this.f154494v = k80Var.f154466x;
            this.f154495w = k80Var.f154467y;
            this.f154496x = k80Var.f154468z;
            this.f154497y = k80Var.f154437A;
            this.f154498z = k80Var.f154438B;
            this.f154469A = k80Var.f154439C;
            this.f154470B = k80Var.f154440D;
            this.f154471C = k80Var.f154441E;
            this.f154472D = k80Var.f154442F;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138018a(int i3) {
            this.f154471C = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138019a(long j3) {
            this.f154487o = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138020a(@Nullable DrmInitData drmInitData) {
            this.f154486n = drmInitData;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138021a(@Nullable Metadata metadata) {
            this.f154481i = metadata;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138022a(@Nullable C21744ho c21744ho) {
            this.f154495w = c21744ho;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138023a(@Nullable String str) {
            this.f154480h = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138024a(@Nullable List<byte[]> list) {
            this.f154485m = list;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C21912a m138025a(@Nullable byte[] bArr) {
            this.f154493u = bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final k80 m138026a() {
            return new k80(this);
        }

        /* JADX INFO: renamed from: a */
        public final void m138027a(float f3) {
            this.f154490r = f3;
        }

        /* JADX INFO: renamed from: b */
        public final C21912a m138028b() {
            this.f154482j = "image/jpeg";
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C21912a m138029b(float f3) {
            this.f154492t = f3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C21912a m138030b(int i3) {
            this.f154478f = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C21912a m138031b(@Nullable String str) {
            this.f154473a = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final C21912a m138032c(int i3) {
            this.f154496x = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final C21912a m138033c(@Nullable String str) {
            this.f154474b = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final C21912a m138034d(int i3) {
            this.f154469A = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final C21912a m138035d(@Nullable String str) {
            this.f154475c = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final C21912a m138036e(int i3) {
            this.f154470B = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final C21912a m138037e(@Nullable String str) {
            this.f154483k = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final C21912a m138038f(int i3) {
            this.f154489q = i3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C21912a m138039g(int i3) {
            this.f154473a = Integer.toString(i3);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final C21912a m138040h(int i3) {
            this.f154484l = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final C21912a m138041i(int i3) {
            this.f154498z = i3;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final C21912a m138042j(int i3) {
            this.f154479g = i3;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final C21912a m138043k(int i3) {
            this.f154491s = i3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final C21912a m138044l(int i3) {
            this.f154497y = i3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final C21912a m138045m(int i3) {
            this.f154476d = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final C21912a m138046n(int i3) {
            this.f154494v = i3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public final C21912a m138047o(int i3) {
            this.f154488p = i3;
            return this;
        }
    }

    private k80(C21912a c21912a) {
        this.f154444b = c21912a.f154473a;
        this.f154445c = c21912a.f154474b;
        this.f154446d = u12.m141323e(c21912a.f154475c);
        this.f154447e = c21912a.f154476d;
        this.f154448f = c21912a.f154477e;
        int i3 = c21912a.f154478f;
        this.f154449g = i3;
        int i4 = c21912a.f154479g;
        this.f154450h = i4;
        this.f154451i = i4 != -1 ? i4 : i3;
        this.f154452j = c21912a.f154480h;
        this.f154453k = c21912a.f154481i;
        this.f154454l = c21912a.f154482j;
        this.f154455m = c21912a.f154483k;
        this.f154456n = c21912a.f154484l;
        List<byte[]> list = c21912a.f154485m;
        this.f154457o = list == null ? Collections.emptyList() : list;
        DrmInitData drmInitData = c21912a.f154486n;
        this.f154458p = drmInitData;
        this.f154459q = c21912a.f154487o;
        this.f154460r = c21912a.f154488p;
        this.f154461s = c21912a.f154489q;
        this.f154462t = c21912a.f154490r;
        int i5 = c21912a.f154491s;
        this.f154463u = i5 == -1 ? 0 : i5;
        float f3 = c21912a.f154492t;
        this.f154464v = f3 == -1.0f ? 1.0f : f3;
        this.f154465w = c21912a.f154493u;
        this.f154466x = c21912a.f154494v;
        this.f154467y = c21912a.f154495w;
        this.f154468z = c21912a.f154496x;
        this.f154437A = c21912a.f154497y;
        this.f154438B = c21912a.f154498z;
        int i6 = c21912a.f154469A;
        this.f154439C = i6 == -1 ? 0 : i6;
        int i7 = c21912a.f154470B;
        this.f154440D = i7 != -1 ? i7 : 0;
        this.f154441E = c21912a.f154471C;
        int i8 = c21912a.f154472D;
        if (i8 != 0 || drmInitData == null) {
            this.f154442F = i8;
        } else {
            this.f154442F = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static k80 m137952a(Bundle bundle) {
        C21912a c21912a = new C21912a();
        if (bundle != null) {
            ClassLoader classLoader = C21677gk.class.getClassLoader();
            int i3 = u12.f159069a;
            bundle.setClassLoader(classLoader);
        }
        int i4 = 0;
        String string = bundle.getString(Integer.toString(0, 36));
        k80 k80Var = f154435H;
        String str = k80Var.f154444b;
        if (string == null) {
            string = str;
        }
        c21912a.f154473a = string;
        String string2 = bundle.getString(Integer.toString(1, 36));
        String str2 = k80Var.f154445c;
        if (string2 == null) {
            string2 = str2;
        }
        c21912a.f154474b = string2;
        String string3 = bundle.getString(Integer.toString(2, 36));
        String str3 = k80Var.f154446d;
        if (string3 == null) {
            string3 = str3;
        }
        c21912a.f154475c = string3;
        c21912a.f154476d = bundle.getInt(Integer.toString(3, 36), k80Var.f154447e);
        c21912a.f154477e = bundle.getInt(Integer.toString(4, 36), k80Var.f154448f);
        c21912a.f154478f = bundle.getInt(Integer.toString(5, 36), k80Var.f154449g);
        c21912a.f154479g = bundle.getInt(Integer.toString(6, 36), k80Var.f154450h);
        String string4 = bundle.getString(Integer.toString(7, 36));
        String str4 = k80Var.f154452j;
        if (string4 == null) {
            string4 = str4;
        }
        c21912a.f154480h = string4;
        Metadata metadata = (Metadata) bundle.getParcelable(Integer.toString(8, 36));
        Metadata metadata2 = k80Var.f154453k;
        if (metadata == null) {
            metadata = metadata2;
        }
        c21912a.f154481i = metadata;
        String string5 = bundle.getString(Integer.toString(9, 36));
        String str5 = k80Var.f154454l;
        if (string5 == null) {
            string5 = str5;
        }
        c21912a.f154482j = string5;
        String string6 = bundle.getString(Integer.toString(10, 36));
        String str6 = k80Var.f154455m;
        if (string6 == null) {
            string6 = str6;
        }
        c21912a.f154483k = string6;
        c21912a.f154484l = bundle.getInt(Integer.toString(11, 36), k80Var.f154456n);
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(Integer.toString(12, 36) + "_" + Integer.toString(i4, 36));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i4++;
        }
        c21912a.f154485m = arrayList;
        c21912a.f154486n = (DrmInitData) bundle.getParcelable(Integer.toString(13, 36));
        String string7 = Integer.toString(14, 36);
        k80 k80Var2 = f154435H;
        c21912a.f154487o = bundle.getLong(string7, k80Var2.f154459q);
        c21912a.f154488p = bundle.getInt(Integer.toString(15, 36), k80Var2.f154460r);
        c21912a.f154489q = bundle.getInt(Integer.toString(16, 36), k80Var2.f154461s);
        c21912a.f154490r = bundle.getFloat(Integer.toString(17, 36), k80Var2.f154462t);
        c21912a.f154491s = bundle.getInt(Integer.toString(18, 36), k80Var2.f154463u);
        c21912a.f154492t = bundle.getFloat(Integer.toString(19, 36), k80Var2.f154464v);
        c21912a.f154493u = bundle.getByteArray(Integer.toString(20, 36));
        c21912a.f154494v = bundle.getInt(Integer.toString(21, 36), k80Var2.f154466x);
        Bundle bundle2 = bundle.getBundle(Integer.toString(22, 36));
        if (bundle2 != null) {
            c21912a.f154495w = (C21744ho) C21744ho.f153268g.fromBundle(bundle2);
        }
        c21912a.f154496x = bundle.getInt(Integer.toString(23, 36), k80Var2.f154468z);
        c21912a.f154497y = bundle.getInt(Integer.toString(24, 36), k80Var2.f154437A);
        c21912a.f154498z = bundle.getInt(Integer.toString(25, 36), k80Var2.f154438B);
        c21912a.f154469A = bundle.getInt(Integer.toString(26, 36), k80Var2.f154439C);
        c21912a.f154470B = bundle.getInt(Integer.toString(27, 36), k80Var2.f154440D);
        c21912a.f154471C = bundle.getInt(Integer.toString(28, 36), k80Var2.f154441E);
        c21912a.f154472D = bundle.getInt(Integer.toString(29, 36), k80Var2.f154442F);
        return new k80(c21912a);
    }

    /* JADX INFO: renamed from: a */
    public final C21912a m137954a() {
        return new C21912a();
    }

    /* JADX INFO: renamed from: a */
    public final k80 m137955a(int i3) {
        C21912a c21912a = new C21912a();
        c21912a.f154472D = i3;
        return new k80(c21912a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137956a(k80 k80Var) {
        if (this.f154457o.size() != k80Var.f154457o.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f154457o.size(); i3++) {
            if (!Arrays.equals(this.f154457o.get(i3), k80Var.f154457o.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final int m137957b() {
        int i3;
        int i4 = this.f154460r;
        if (i4 == -1 || (i3 = this.f154461s) == -1) {
            return -1;
        }
        return i4 * i3;
    }

    public final boolean equals(@Nullable Object obj) {
        int i3;
        if (this == obj) {
            return true;
        }
        if (obj == null || k80.class != obj.getClass()) {
            return false;
        }
        k80 k80Var = (k80) obj;
        int i4 = this.f154443G;
        return (i4 == 0 || (i3 = k80Var.f154443G) == 0 || i4 == i3) && this.f154447e == k80Var.f154447e && this.f154448f == k80Var.f154448f && this.f154449g == k80Var.f154449g && this.f154450h == k80Var.f154450h && this.f154456n == k80Var.f154456n && this.f154459q == k80Var.f154459q && this.f154460r == k80Var.f154460r && this.f154461s == k80Var.f154461s && this.f154463u == k80Var.f154463u && this.f154466x == k80Var.f154466x && this.f154468z == k80Var.f154468z && this.f154437A == k80Var.f154437A && this.f154438B == k80Var.f154438B && this.f154439C == k80Var.f154439C && this.f154440D == k80Var.f154440D && this.f154441E == k80Var.f154441E && this.f154442F == k80Var.f154442F && Float.compare(this.f154462t, k80Var.f154462t) == 0 && Float.compare(this.f154464v, k80Var.f154464v) == 0 && u12.m141302a(this.f154444b, k80Var.f154444b) && u12.m141302a(this.f154445c, k80Var.f154445c) && u12.m141302a(this.f154452j, k80Var.f154452j) && u12.m141302a(this.f154454l, k80Var.f154454l) && u12.m141302a(this.f154455m, k80Var.f154455m) && u12.m141302a(this.f154446d, k80Var.f154446d) && Arrays.equals(this.f154465w, k80Var.f154465w) && u12.m141302a(this.f154453k, k80Var.f154453k) && u12.m141302a(this.f154467y, k80Var.f154467y) && u12.m141302a(this.f154458p, k80Var.f154458p) && m137956a(k80Var);
    }

    public final int hashCode() {
        if (this.f154443G == 0) {
            String str = this.f154444b;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f154445c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f154446d;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f154447e) * 31) + this.f154448f) * 31) + this.f154449g) * 31) + this.f154450h) * 31;
            String str4 = this.f154452j;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f154453k;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.f154454l;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f154455m;
            this.f154443G = ((((((((((((((((Float.floatToIntBits(this.f154464v) + ((((Float.floatToIntBits(this.f154462t) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f154456n) * 31) + ((int) this.f154459q)) * 31) + this.f154460r) * 31) + this.f154461s) * 31)) * 31) + this.f154463u) * 31)) * 31) + this.f154466x) * 31) + this.f154468z) * 31) + this.f154437A) * 31) + this.f154438B) * 31) + this.f154439C) * 31) + this.f154440D) * 31) + this.f154441E) * 31) + this.f154442F;
        }
        return this.f154443G;
    }

    public final String toString() {
        return "Format(" + this.f154444b + ", " + this.f154445c + ", " + this.f154454l + ", " + this.f154455m + ", " + this.f154452j + ", " + this.f154451i + ", " + this.f154446d + ", [" + this.f154460r + ", " + this.f154461s + ", " + this.f154462t + "], [" + this.f154468z + ", " + this.f154437A + "])";
    }
}
