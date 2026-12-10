package com.applovin.impl;

import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.e9 */
/* JADX INFO: loaded from: classes10.dex */
public final class C4318e9 implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: H */
    private static final C4318e9 f54126H = new b().m47549a();

    /* JADX INFO: renamed from: I */
    public static final InterfaceC4781o2.a f54127I = new InterfaceC4781o2.a() { // from class: com.applovin.impl.cv
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4318e9.m47501a(bundle);
        }
    };

    /* JADX INFO: renamed from: A */
    public final int f54128A;

    /* JADX INFO: renamed from: B */
    public final int f54129B;

    /* JADX INFO: renamed from: C */
    public final int f54130C;

    /* JADX INFO: renamed from: D */
    public final int f54131D;

    /* JADX INFO: renamed from: E */
    public final int f54132E;

    /* JADX INFO: renamed from: F */
    public final int f54133F;

    /* JADX INFO: renamed from: G */
    private int f54134G;

    /* JADX INFO: renamed from: a */
    public final String f54135a;

    /* JADX INFO: renamed from: b */
    public final String f54136b;

    /* JADX INFO: renamed from: c */
    public final String f54137c;

    /* JADX INFO: renamed from: d */
    public final int f54138d;

    /* JADX INFO: renamed from: f */
    public final int f54139f;

    /* JADX INFO: renamed from: g */
    public final int f54140g;

    /* JADX INFO: renamed from: h */
    public final int f54141h;

    /* JADX INFO: renamed from: i */
    public final int f54142i;

    /* JADX INFO: renamed from: j */
    public final String f54143j;

    /* JADX INFO: renamed from: k */
    public final C4175af f54144k;

    /* JADX INFO: renamed from: l */
    public final String f54145l;

    /* JADX INFO: renamed from: m */
    public final String f54146m;

    /* JADX INFO: renamed from: n */
    public final int f54147n;

    /* JADX INFO: renamed from: o */
    public final List f54148o;

    /* JADX INFO: renamed from: p */
    public final C5269x6 f54149p;

    /* JADX INFO: renamed from: q */
    public final long f54150q;

    /* JADX INFO: renamed from: r */
    public final int f54151r;

    /* JADX INFO: renamed from: s */
    public final int f54152s;

    /* JADX INFO: renamed from: t */
    public final float f54153t;

    /* JADX INFO: renamed from: u */
    public final int f54154u;

    /* JADX INFO: renamed from: v */
    public final float f54155v;

    /* JADX INFO: renamed from: w */
    public final byte[] f54156w;

    /* JADX INFO: renamed from: x */
    public final int f54157x;

    /* JADX INFO: renamed from: y */
    public final C4899r3 f54158y;

    /* JADX INFO: renamed from: z */
    public final int f54159z;

    /* JADX INFO: renamed from: com.applovin.impl.e9$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b {

        /* JADX INFO: renamed from: A */
        private int f54160A;

        /* JADX INFO: renamed from: B */
        private int f54161B;

        /* JADX INFO: renamed from: C */
        private int f54162C;

        /* JADX INFO: renamed from: D */
        private int f54163D;

        /* JADX INFO: renamed from: a */
        private String f54164a;

        /* JADX INFO: renamed from: b */
        private String f54165b;

        /* JADX INFO: renamed from: c */
        private String f54166c;

        /* JADX INFO: renamed from: d */
        private int f54167d;

        /* JADX INFO: renamed from: e */
        private int f54168e;

        /* JADX INFO: renamed from: f */
        private int f54169f;

        /* JADX INFO: renamed from: g */
        private int f54170g;

        /* JADX INFO: renamed from: h */
        private String f54171h;

        /* JADX INFO: renamed from: i */
        private C4175af f54172i;

        /* JADX INFO: renamed from: j */
        private String f54173j;

        /* JADX INFO: renamed from: k */
        private String f54174k;

        /* JADX INFO: renamed from: l */
        private int f54175l;

        /* JADX INFO: renamed from: m */
        private List f54176m;

        /* JADX INFO: renamed from: n */
        private C5269x6 f54177n;

        /* JADX INFO: renamed from: o */
        private long f54178o;

        /* JADX INFO: renamed from: p */
        private int f54179p;

        /* JADX INFO: renamed from: q */
        private int f54180q;

        /* JADX INFO: renamed from: r */
        private float f54181r;

        /* JADX INFO: renamed from: s */
        private int f54182s;

        /* JADX INFO: renamed from: t */
        private float f54183t;

        /* JADX INFO: renamed from: u */
        private byte[] f54184u;

        /* JADX INFO: renamed from: v */
        private int f54185v;

        /* JADX INFO: renamed from: w */
        private C4899r3 f54186w;

        /* JADX INFO: renamed from: x */
        private int f54187x;

        /* JADX INFO: renamed from: y */
        private int f54188y;

        /* JADX INFO: renamed from: z */
        private int f54189z;

        public b() {
            this.f54169f = -1;
            this.f54170g = -1;
            this.f54175l = -1;
            this.f54178o = Long.MAX_VALUE;
            this.f54179p = -1;
            this.f54180q = -1;
            this.f54181r = -1.0f;
            this.f54183t = 1.0f;
            this.f54185v = -1;
            this.f54187x = -1;
            this.f54188y = -1;
            this.f54189z = -1;
            this.f54162C = -1;
            this.f54163D = 0;
        }

        private b(C4318e9 c4318e9) {
            this.f54164a = c4318e9.f54135a;
            this.f54165b = c4318e9.f54136b;
            this.f54166c = c4318e9.f54137c;
            this.f54167d = c4318e9.f54138d;
            this.f54168e = c4318e9.f54139f;
            this.f54169f = c4318e9.f54140g;
            this.f54170g = c4318e9.f54141h;
            this.f54171h = c4318e9.f54143j;
            this.f54172i = c4318e9.f54144k;
            this.f54173j = c4318e9.f54145l;
            this.f54174k = c4318e9.f54146m;
            this.f54175l = c4318e9.f54147n;
            this.f54176m = c4318e9.f54148o;
            this.f54177n = c4318e9.f54149p;
            this.f54178o = c4318e9.f54150q;
            this.f54179p = c4318e9.f54151r;
            this.f54180q = c4318e9.f54152s;
            this.f54181r = c4318e9.f54153t;
            this.f54182s = c4318e9.f54154u;
            this.f54183t = c4318e9.f54155v;
            this.f54184u = c4318e9.f54156w;
            this.f54185v = c4318e9.f54157x;
            this.f54186w = c4318e9.f54158y;
            this.f54187x = c4318e9.f54159z;
            this.f54188y = c4318e9.f54128A;
            this.f54189z = c4318e9.f54129B;
            this.f54160A = c4318e9.f54130C;
            this.f54161B = c4318e9.f54131D;
            this.f54162C = c4318e9.f54132E;
            this.f54163D = c4318e9.f54133F;
        }

        /* JADX INFO: renamed from: a */
        public b m47540a(float f3) {
            this.f54181r = f3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47541a(int i3) {
            this.f54162C = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47542a(long j3) {
            this.f54178o = j3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47543a(C4175af c4175af) {
            this.f54172i = c4175af;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47544a(C4899r3 c4899r3) {
            this.f54186w = c4899r3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47545a(C5269x6 c5269x6) {
            this.f54177n = c5269x6;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47546a(String str) {
            this.f54171h = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47547a(List list) {
            this.f54176m = list;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m47548a(byte[] bArr) {
            this.f54184u = bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4318e9 m47549a() {
            return new C4318e9(this);
        }

        /* JADX INFO: renamed from: b */
        public b m47550b(float f3) {
            this.f54183t = f3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m47551b(int i3) {
            this.f54169f = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m47552b(String str) {
            this.f54173j = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m47553c(int i3) {
            this.f54187x = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m47554c(String str) {
            this.f54164a = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m47555d(int i3) {
            this.f54163D = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m47556d(String str) {
            this.f54165b = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m47557e(int i3) {
            this.f54160A = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m47558e(String str) {
            this.f54166c = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m47559f(int i3) {
            this.f54161B = i3;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m47560f(String str) {
            this.f54174k = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m47561g(int i3) {
            this.f54180q = i3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m47562h(int i3) {
            this.f54164a = Integer.toString(i3);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m47563i(int i3) {
            this.f54175l = i3;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m47564j(int i3) {
            this.f54189z = i3;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m47565k(int i3) {
            this.f54170g = i3;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m47566l(int i3) {
            this.f54168e = i3;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m47567m(int i3) {
            this.f54182s = i3;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m47568n(int i3) {
            this.f54188y = i3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m47569o(int i3) {
            this.f54167d = i3;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m47570p(int i3) {
            this.f54185v = i3;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m47571q(int i3) {
            this.f54179p = i3;
            return this;
        }
    }

    private C4318e9(b bVar) {
        this.f54135a = bVar.f54164a;
        this.f54136b = bVar.f54165b;
        this.f54137c = AbstractC5288xp.m53991f(bVar.f54166c);
        this.f54138d = bVar.f54167d;
        this.f54139f = bVar.f54168e;
        int i3 = bVar.f54169f;
        this.f54140g = i3;
        int i4 = bVar.f54170g;
        this.f54141h = i4;
        this.f54142i = i4 != -1 ? i4 : i3;
        this.f54143j = bVar.f54171h;
        this.f54144k = bVar.f54172i;
        this.f54145l = bVar.f54173j;
        this.f54146m = bVar.f54174k;
        this.f54147n = bVar.f54175l;
        this.f54148o = bVar.f54176m == null ? Collections.emptyList() : bVar.f54176m;
        C5269x6 c5269x6 = bVar.f54177n;
        this.f54149p = c5269x6;
        this.f54150q = bVar.f54178o;
        this.f54151r = bVar.f54179p;
        this.f54152s = bVar.f54180q;
        this.f54153t = bVar.f54181r;
        this.f54154u = bVar.f54182s == -1 ? 0 : bVar.f54182s;
        this.f54155v = bVar.f54183t == -1.0f ? 1.0f : bVar.f54183t;
        this.f54156w = bVar.f54184u;
        this.f54157x = bVar.f54185v;
        this.f54158y = bVar.f54186w;
        this.f54159z = bVar.f54187x;
        this.f54128A = bVar.f54188y;
        this.f54129B = bVar.f54189z;
        this.f54130C = bVar.f54160A == -1 ? 0 : bVar.f54160A;
        this.f54131D = bVar.f54161B != -1 ? bVar.f54161B : 0;
        this.f54132E = bVar.f54162C;
        if (bVar.f54163D != 0 || c5269x6 == null) {
            this.f54133F = bVar.f54163D;
        } else {
            this.f54133F = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C4318e9 m47501a(Bundle bundle) {
        b bVar = new b();
        AbstractC4818p2.m50631a(bundle);
        int i3 = 0;
        String string = bundle.getString(m47504b(0));
        C4318e9 c4318e9 = f54126H;
        bVar.m47554c((String) m47502a(string, c4318e9.f54135a)).m47556d((String) m47502a(bundle.getString(m47504b(1)), c4318e9.f54136b)).m47558e((String) m47502a(bundle.getString(m47504b(2)), c4318e9.f54137c)).m47569o(bundle.getInt(m47504b(3), c4318e9.f54138d)).m47566l(bundle.getInt(m47504b(4), c4318e9.f54139f)).m47551b(bundle.getInt(m47504b(5), c4318e9.f54140g)).m47565k(bundle.getInt(m47504b(6), c4318e9.f54141h)).m47546a((String) m47502a(bundle.getString(m47504b(7)), c4318e9.f54143j)).m47543a((C4175af) m47502a((C4175af) bundle.getParcelable(m47504b(8)), c4318e9.f54144k)).m47552b((String) m47502a(bundle.getString(m47504b(9)), c4318e9.f54145l)).m47560f((String) m47502a(bundle.getString(m47504b(10)), c4318e9.f54146m)).m47563i(bundle.getInt(m47504b(11), c4318e9.f54147n));
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(m47505c(i3));
            if (byteArray == null) {
                b bVarM47545a = bVar.m47547a(arrayList).m47545a((C5269x6) bundle.getParcelable(m47504b(13)));
                String strM47504b = m47504b(14);
                C4318e9 c4318e10 = f54126H;
                bVarM47545a.m47542a(bundle.getLong(strM47504b, c4318e10.f54150q)).m47571q(bundle.getInt(m47504b(15), c4318e10.f54151r)).m47561g(bundle.getInt(m47504b(16), c4318e10.f54152s)).m47540a(bundle.getFloat(m47504b(17), c4318e10.f54153t)).m47567m(bundle.getInt(m47504b(18), c4318e10.f54154u)).m47550b(bundle.getFloat(m47504b(19), c4318e10.f54155v)).m47548a(bundle.getByteArray(m47504b(20))).m47570p(bundle.getInt(m47504b(21), c4318e10.f54157x)).m47544a((C4899r3) AbstractC4818p2.m50629a(C4899r3.f57659g, bundle.getBundle(m47504b(22)))).m47553c(bundle.getInt(m47504b(23), c4318e10.f54159z)).m47568n(bundle.getInt(m47504b(24), c4318e10.f54128A)).m47564j(bundle.getInt(m47504b(25), c4318e10.f54129B)).m47557e(bundle.getInt(m47504b(26), c4318e10.f54130C)).m47559f(bundle.getInt(m47504b(27), c4318e10.f54131D)).m47541a(bundle.getInt(m47504b(28), c4318e10.f54132E)).m47555d(bundle.getInt(m47504b(29), c4318e10.f54133F));
                return bVar.m47549a();
            }
            arrayList.add(byteArray);
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m47502a(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: renamed from: b */
    private static String m47504b(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: c */
    private static String m47505c(int i3) {
        return m47504b(12) + "_" + Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public b m47506a() {
        return new b();
    }

    /* JADX INFO: renamed from: a */
    public C4318e9 m47507a(int i3) {
        return m47506a().m47555d(i3).m47549a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m47508a(C4318e9 c4318e9) {
        if (this.f54148o.size() != c4318e9.f54148o.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f54148o.size(); i3++) {
            if (!Arrays.equals((byte[]) this.f54148o.get(i3), (byte[]) c4318e9.f54148o.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m47509b() {
        int i3;
        int i4 = this.f54151r;
        if (i4 == -1 || (i3 = this.f54152s) == -1) {
            return -1;
        }
        return i4 * i3;
    }

    public boolean equals(Object obj) {
        int i3;
        if (this == obj) {
            return true;
        }
        if (obj == null || C4318e9.class != obj.getClass()) {
            return false;
        }
        C4318e9 c4318e9 = (C4318e9) obj;
        int i4 = this.f54134G;
        return (i4 == 0 || (i3 = c4318e9.f54134G) == 0 || i4 == i3) && this.f54138d == c4318e9.f54138d && this.f54139f == c4318e9.f54139f && this.f54140g == c4318e9.f54140g && this.f54141h == c4318e9.f54141h && this.f54147n == c4318e9.f54147n && this.f54150q == c4318e9.f54150q && this.f54151r == c4318e9.f54151r && this.f54152s == c4318e9.f54152s && this.f54154u == c4318e9.f54154u && this.f54157x == c4318e9.f54157x && this.f54159z == c4318e9.f54159z && this.f54128A == c4318e9.f54128A && this.f54129B == c4318e9.f54129B && this.f54130C == c4318e9.f54130C && this.f54131D == c4318e9.f54131D && this.f54132E == c4318e9.f54132E && this.f54133F == c4318e9.f54133F && Float.compare(this.f54153t, c4318e9.f54153t) == 0 && Float.compare(this.f54155v, c4318e9.f54155v) == 0 && AbstractC5288xp.m53949a((Object) this.f54135a, (Object) c4318e9.f54135a) && AbstractC5288xp.m53949a((Object) this.f54136b, (Object) c4318e9.f54136b) && AbstractC5288xp.m53949a((Object) this.f54143j, (Object) c4318e9.f54143j) && AbstractC5288xp.m53949a((Object) this.f54145l, (Object) c4318e9.f54145l) && AbstractC5288xp.m53949a((Object) this.f54146m, (Object) c4318e9.f54146m) && AbstractC5288xp.m53949a((Object) this.f54137c, (Object) c4318e9.f54137c) && Arrays.equals(this.f54156w, c4318e9.f54156w) && AbstractC5288xp.m53949a(this.f54144k, c4318e9.f54144k) && AbstractC5288xp.m53949a(this.f54158y, c4318e9.f54158y) && AbstractC5288xp.m53949a(this.f54149p, c4318e9.f54149p) && m47508a(c4318e9);
    }

    public int hashCode() {
        if (this.f54134G == 0) {
            String str = this.f54135a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.f54136b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f54137c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f54138d) * 31) + this.f54139f) * 31) + this.f54140g) * 31) + this.f54141h) * 31;
            String str4 = this.f54143j;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            C4175af c4175af = this.f54144k;
            int iHashCode5 = (iHashCode4 + (c4175af == null ? 0 : c4175af.hashCode())) * 31;
            String str5 = this.f54145l;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f54146m;
            this.f54134G = ((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f54147n) * 31) + ((int) this.f54150q)) * 31) + this.f54151r) * 31) + this.f54152s) * 31) + Float.floatToIntBits(this.f54153t)) * 31) + this.f54154u) * 31) + Float.floatToIntBits(this.f54155v)) * 31) + this.f54157x) * 31) + this.f54159z) * 31) + this.f54128A) * 31) + this.f54129B) * 31) + this.f54130C) * 31) + this.f54131D) * 31) + this.f54132E) * 31) + this.f54133F;
        }
        return this.f54134G;
    }

    public String toString() {
        return "Format(" + this.f54135a + ", " + this.f54136b + ", " + this.f54145l + ", " + this.f54146m + ", " + this.f54143j + ", " + this.f54142i + ", " + this.f54137c + ", [" + this.f54151r + ", " + this.f54152s + ", " + this.f54153t + "], [" + this.f54159z + ", " + this.f54128A + "])";
    }
}
