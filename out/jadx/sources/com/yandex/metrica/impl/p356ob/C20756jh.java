package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh */
/* JADX INFO: loaded from: classes5.dex */
public class C20756jh extends C20675gh {

    /* JADX INFO: renamed from: A */
    private String f147690A;

    /* JADX INFO: renamed from: B */
    private List<String> f147691B;

    /* JADX INFO: renamed from: C */
    private int f147692C;

    /* JADX INFO: renamed from: D */
    private long f147693D;

    /* JADX INFO: renamed from: E */
    private long f147694E;

    /* JADX INFO: renamed from: F */
    private boolean f147695F;

    /* JADX INFO: renamed from: G */
    private long f147696G;

    /* JADX INFO: renamed from: H */
    @Nullable
    private List<String> f147697H;

    /* JADX INFO: renamed from: o */
    private boolean f147698o;

    /* JADX INFO: renamed from: p */
    private Location f147699p;

    /* JADX INFO: renamed from: q */
    private boolean f147700q;

    /* JADX INFO: renamed from: r */
    private int f147701r;

    /* JADX INFO: renamed from: s */
    private int f147702s;

    /* JADX INFO: renamed from: t */
    private int f147703t;

    /* JADX INFO: renamed from: u */
    private Boolean f147704u;

    /* JADX INFO: renamed from: v */
    private e f147705v;

    /* JADX INFO: renamed from: w */
    @NonNull
    private final d f147706w;

    /* JADX INFO: renamed from: x */
    private String f147707x;

    /* JADX INFO: renamed from: y */
    private boolean f147708y;

    /* JADX INFO: renamed from: z */
    private boolean f147709z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends C20594dh.a<C20421X3.a, a> {

        /* JADX INFO: renamed from: d */
        @Nullable
        public final String f147710d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final Location f147711e;

        /* JADX INFO: renamed from: f */
        public final boolean f147712f;

        /* JADX INFO: renamed from: g */
        public final boolean f147713g;

        /* JADX INFO: renamed from: h */
        public final int f147714h;

        /* JADX INFO: renamed from: i */
        public final int f147715i;

        /* JADX INFO: renamed from: j */
        public final int f147716j;

        /* JADX INFO: renamed from: k */
        public final boolean f147717k;

        /* JADX INFO: renamed from: l */
        public final boolean f147718l;

        /* JADX INFO: renamed from: m */
        @Nullable
        public final Map<String, String> f147719m;

        /* JADX INFO: renamed from: n */
        public final int f147720n;

        public a(@NonNull C20421X3.a aVar) {
            this(aVar.f146709a, aVar.f146710b, aVar.f146711c, aVar.f146712d, aVar.f146713e, aVar.f146714f, aVar.f146715g, aVar.f146716h, aVar.f146717i, aVar.f146718j, aVar.f146719k, aVar.f146720l, aVar.f146721m, aVar.f146722n);
        }

        a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Location location, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Map<String, String> map, @Nullable Integer num4) {
            super(str, str2, str3);
            this.f147710d = str4;
            Boolean bool5 = Boolean.FALSE;
            this.f147712f = ((Boolean) C21166ym.m133468a(bool, bool5)).booleanValue();
            this.f147711e = location;
            this.f147713g = ((Boolean) C21166ym.m133468a(bool2, bool5)).booleanValue();
            this.f147714h = Math.max(10, ((Integer) C21166ym.m133468a((int) num, 10)).intValue());
            this.f147715i = ((Integer) C21166ym.m133468a((int) num2, 7)).intValue();
            this.f147716j = ((Integer) C21166ym.m133468a((int) num3, 90)).intValue();
            this.f147717k = ((Boolean) C21166ym.m133468a(bool3, bool5)).booleanValue();
            this.f147718l = ((Boolean) C21166ym.m133468a(bool4, Boolean.TRUE)).booleanValue();
            this.f147719m = map;
            this.f147720n = ((Integer) C21166ym.m133468a((int) num4, 1000)).intValue();
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        @NonNull
        /* JADX INFO: renamed from: a */
        public Object mo131587a(@NonNull Object obj) {
            C20421X3.a aVar = (C20421X3.a) obj;
            String str = aVar.f146709a;
            String str2 = this.f147228a;
            if (str != null) {
                str2 = str;
            }
            String str3 = aVar.f146710b;
            String str4 = this.f147229b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = aVar.f146711c;
            String str6 = this.f147230c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = aVar.f146712d;
            String str8 = this.f147710d;
            if (str7 != null) {
                str8 = str7;
            }
            Boolean bool = aVar.f146713e;
            Boolean boolValueOf = Boolean.valueOf(this.f147712f);
            if (bool != null) {
                boolValueOf = bool;
            }
            Location location = aVar.f146714f;
            Location location2 = this.f147711e;
            if (location != null) {
                location2 = location;
            }
            Boolean bool2 = aVar.f146715g;
            Boolean boolValueOf2 = Boolean.valueOf(this.f147713g);
            if (bool2 != null) {
                boolValueOf2 = bool2;
            }
            Integer num = aVar.f146716h;
            Integer numValueOf = Integer.valueOf(this.f147714h);
            if (num != null) {
                numValueOf = num;
            }
            Integer num2 = aVar.f146717i;
            Integer numValueOf2 = Integer.valueOf(this.f147715i);
            if (num2 != null) {
                numValueOf2 = num2;
            }
            Integer num3 = aVar.f146718j;
            Integer numValueOf3 = Integer.valueOf(this.f147716j);
            if (num3 != null) {
                numValueOf3 = num3;
            }
            Boolean bool3 = aVar.f146719k;
            Boolean boolValueOf3 = Boolean.valueOf(this.f147717k);
            if (bool3 != null) {
                boolValueOf3 = bool3;
            }
            Boolean bool4 = aVar.f146720l;
            Boolean boolValueOf4 = Boolean.valueOf(this.f147718l);
            if (bool4 != null) {
                boolValueOf4 = bool4;
            }
            Map<String, String> map = aVar.f146721m;
            Map<String, String> map2 = this.f147719m;
            if (map != null) {
                map2 = map;
            }
            Integer num4 = aVar.f146722n;
            return new a(str2, str4, str6, str8, boolValueOf, location2, boolValueOf2, numValueOf, numValueOf2, numValueOf3, boolValueOf3, boolValueOf4, map2, num4 == null ? Integer.valueOf(this.f147720n) : num4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:123:0x01a3, code lost:
        
            if (r2.getExtras() == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x01a5, code lost:
        
            r9 = r2.getExtras().equals(r9.getExtras());
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x01b6, code lost:
        
            if (r9.getExtras() != null) goto L128;
         */
        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo131588b(@NonNull Object obj) {
            boolean zEquals;
            Map<String, String> map;
            String str;
            C20421X3.a aVar = (C20421X3.a) obj;
            String str2 = aVar.f146709a;
            if (str2 != null && !str2.equals(this.f147228a)) {
                return false;
            }
            String str3 = aVar.f146710b;
            if (str3 != null && !str3.equals(this.f147229b)) {
                return false;
            }
            String str4 = aVar.f146711c;
            if (str4 != null && !str4.equals(this.f147230c)) {
                return false;
            }
            Boolean bool = aVar.f146713e;
            if (bool != null && this.f147712f != bool.booleanValue()) {
                return false;
            }
            Boolean bool2 = aVar.f146715g;
            if (bool2 != null && this.f147713g != bool2.booleanValue()) {
                return false;
            }
            Integer num = aVar.f146716h;
            if (num != null && this.f147714h != num.intValue()) {
                return false;
            }
            Integer num2 = aVar.f146717i;
            if (num2 != null && this.f147715i != num2.intValue()) {
                return false;
            }
            Integer num3 = aVar.f146718j;
            if (num3 != null && this.f147716j != num3.intValue()) {
                return false;
            }
            Boolean bool3 = aVar.f146719k;
            if (bool3 != null && this.f147717k != bool3.booleanValue()) {
                return false;
            }
            Boolean bool4 = aVar.f146720l;
            if (bool4 != null && this.f147718l != bool4.booleanValue()) {
                return false;
            }
            String str5 = aVar.f146712d;
            if (str5 != null && ((str = this.f147710d) == null || !str.equals(str5))) {
                return false;
            }
            Map<String, String> map2 = aVar.f146721m;
            if (map2 != null && ((map = this.f147719m) == null || !map.equals(map2))) {
                return false;
            }
            Integer num4 = aVar.f146722n;
            if (num4 != null && this.f147720n != num4.intValue()) {
                return false;
            }
            Location location = aVar.f146714f;
            if (location != null) {
                Location location2 = this.f147711e;
                if (location2 == location) {
                    zEquals = true;
                } else if (location2 != null && location2.getTime() == location.getTime() && ((!C20345U2.m131417a(17) || location2.getElapsedRealtimeNanos() == location.getElapsedRealtimeNanos()) && Double.compare(location.getLatitude(), location2.getLatitude()) == 0 && Double.compare(location.getLongitude(), location2.getLongitude()) == 0 && Double.compare(location.getAltitude(), location2.getAltitude()) == 0 && Float.compare(location.getSpeed(), location2.getSpeed()) == 0 && Float.compare(location.getBearing(), location2.getBearing()) == 0 && Float.compare(location.getAccuracy(), location2.getAccuracy()) == 0 && (!C20345U2.m131417a(26) || (Float.compare(location.getVerticalAccuracyMeters(), location2.getVerticalAccuracyMeters()) == 0 && Float.compare(location.getSpeedAccuracyMetersPerSecond(), location2.getSpeedAccuracyMetersPerSecond()) == 0 && Float.compare(location.getBearingAccuracyDegrees(), location2.getBearingAccuracyDegrees()) == 0)))) {
                    if (location2.getProvider() != null) {
                    }
                    zEquals = false;
                } else {
                    zEquals = false;
                }
                if (!zEquals) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static abstract class b implements e {

        /* JADX INFO: renamed from: a */
        @NonNull
        protected final C20146M2 f147721a;

        public b(@NonNull C20146M2 c20146m2) {
            this.f147721a = c20146m2;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20756jh.e
        /* JADX INFO: renamed from: a */
        public boolean mo132351a(@Nullable Boolean bool) {
            Boolean bool2 = Boolean.TRUE;
            if (bool == null) {
                bool = bool2;
            }
            return bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static class c extends C20675gh.a<C20756jh, a> {

        /* JADX INFO: renamed from: d */
        @NonNull
        private final C20635f4 f147722d;

        /* JADX INFO: renamed from: e */
        @NonNull
        private final e f147723e;

        /* JADX INFO: renamed from: f */
        @NonNull
        private final C20973ri f147724f;

        public c(@NonNull C20635f4 c20635f4, @NonNull e eVar) {
            this(c20635f4, eVar, new C20973ri());
        }

        @VisibleForTesting
        c(@NonNull C20635f4 c20635f4, @NonNull e eVar, @NonNull C20973ri c20973ri) {
            super(c20635f4.m132090g(), c20635f4.m132088e().m131879b());
            this.f147722d = c20635f4;
            this.f147723e = eVar;
            this.f147724f = c20973ri;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20594dh.b
        @NonNull
        /* JADX INFO: renamed from: a */
        protected C20594dh mo131595a() {
            return new C20756jh(this.f147722d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.p356ob.C20594dh.d
        @NonNull
        /* JADX INFO: renamed from: a */
        public C20594dh mo130959a(@NonNull Object obj) {
            C20594dh.c cVar = (C20594dh.c) obj;
            C20756jh c20756jhM132187a = m132187a(cVar);
            C20756jh.m132314a(c20756jhM132187a, ((a) cVar.f147234b).f147710d);
            c20756jhM132187a.m132334a(this.f147722d.m132105w().m130464c());
            c20756jhM132187a.m132338a(this.f147722d.m132087d().m130899a());
            c20756jhM132187a.m132348d(((a) cVar.f147234b).f147712f);
            c20756jhM132187a.m132336a(((a) cVar.f147234b).f147711e);
            c20756jhM132187a.m132346c(((a) cVar.f147234b).f147713g);
            c20756jhM132187a.m132347d(((a) cVar.f147234b).f147714h);
            c20756jhM132187a.m132344c(((a) cVar.f147234b).f147715i);
            c20756jhM132187a.m132340b(((a) cVar.f147234b).f147716j);
            a aVar = (a) cVar.f147234b;
            boolean z2 = aVar.f147717k;
            c20756jhM132187a.m132337a(Boolean.valueOf(aVar.f147718l), this.f147723e);
            c20756jhM132187a.m132335a(((a) cVar.f147234b).f147720n);
            C20262Qi c20262Qi = cVar.f147233a;
            a aVar2 = (a) cVar.f147234b;
            c20756jhM132187a.m132342b(c20262Qi.m131074z().contains(aVar2.f147710d) ? c20262Qi.m131026A() : c20262Qi.m131033H());
            c20756jhM132187a.m132349e(c20262Qi.m131054f().f148668c);
            if (c20262Qi.m131031F() != null) {
                c20756jhM132187a.m132341b(c20262Qi.m131031F().f144827a);
                c20756jhM132187a.m132345c(c20262Qi.m131031F().f144828b);
            }
            c20756jhM132187a.m132343b(c20262Qi.m131054f().f148669d);
            c20756jhM132187a.m132350h(c20262Qi.m131063o());
            c20756jhM132187a.m132339a(this.f147724f.m132890a(aVar2.f147719m, c20262Qi, C20219P0.m130902i().m130909e()));
            return c20756jhM132187a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$d */
    /* JADX INFO: loaded from: classes3.dex */
    public interface d {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$e */
    /* JADX INFO: loaded from: classes10.dex */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo132351a(@Nullable Boolean bool);
    }

    @VisibleForTesting
    C20756jh(@NonNull d dVar) {
        this.f147706w = dVar;
    }

    /* JADX INFO: renamed from: a */
    static void m132314a(C20756jh c20756jh, String str) {
        c20756jh.f147707x = str;
    }

    /* JADX INFO: renamed from: C */
    public String m132315C() {
        return this.f147707x;
    }

    /* JADX INFO: renamed from: D */
    public int m132316D() {
        return this.f147692C;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public List<String> m132317E() {
        return this.f147697H;
    }

    @NonNull
    /* JADX INFO: renamed from: F */
    public String m132318F() {
        String str = this.f147690A;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: G */
    public boolean m132319G() {
        return this.f147705v.mo132351a(this.f147704u);
    }

    /* JADX INFO: renamed from: H */
    public int m132320H() {
        return this.f147702s;
    }

    /* JADX INFO: renamed from: I */
    public Location m132321I() {
        return this.f147699p;
    }

    /* JADX INFO: renamed from: J */
    public int m132322J() {
        return this.f147703t;
    }

    /* JADX INFO: renamed from: K */
    public long m132323K() {
        return this.f147696G;
    }

    /* JADX INFO: renamed from: L */
    public long m132324L() {
        return this.f147693D;
    }

    /* JADX INFO: renamed from: M */
    public long m132325M() {
        return this.f147694E;
    }

    /* JADX INFO: renamed from: N */
    public List<String> m132326N() {
        return this.f147691B;
    }

    /* JADX INFO: renamed from: O */
    public int m132327O() {
        return this.f147701r;
    }

    /* JADX INFO: renamed from: P */
    public boolean m132328P() {
        return this.f147709z;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m132329Q() {
        return this.f147700q;
    }

    /* JADX INFO: renamed from: R */
    public boolean m132330R() {
        return this.f147698o;
    }

    /* JADX INFO: renamed from: S */
    public boolean m132331S() {
        return this.f147708y;
    }

    /* JADX INFO: renamed from: T */
    public boolean m132332T() {
        return m131981y() && !C20345U2.m131423b(this.f147691B) && this.f147695F;
    }

    /* JADX INFO: renamed from: U */
    public boolean m132333U() {
        return ((C20635f4) this.f147706w).m132080E();
    }

    /* JADX INFO: renamed from: a */
    public void m132334a(int i3) {
        this.f147692C = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m132335a(long j3) {
        this.f147696G = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m132336a(Location location) {
        this.f147699p = location;
    }

    /* JADX INFO: renamed from: a */
    public void m132337a(@Nullable Boolean bool, @NonNull e eVar) {
        this.f147704u = bool;
        this.f147705v = eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m132338a(@NonNull List<String> list) {
        this.f147697H = list;
    }

    /* JADX INFO: renamed from: a */
    public void m132339a(boolean z2) {
        this.f147695F = z2;
    }

    /* JADX INFO: renamed from: b */
    public void m132340b(int i3) {
        this.f147702s = i3;
    }

    /* JADX INFO: renamed from: b */
    public void m132341b(long j3) {
        this.f147693D = j3;
    }

    /* JADX INFO: renamed from: b */
    public void m132342b(List<String> list) {
        this.f147691B = list;
    }

    /* JADX INFO: renamed from: b */
    public void m132343b(boolean z2) {
        this.f147709z = z2;
    }

    /* JADX INFO: renamed from: c */
    public void m132344c(int i3) {
        this.f147703t = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m132345c(long j3) {
        this.f147694E = j3;
    }

    /* JADX INFO: renamed from: c */
    public void m132346c(boolean z2) {
        this.f147700q = z2;
    }

    /* JADX INFO: renamed from: d */
    public void m132347d(int i3) {
        this.f147701r = i3;
    }

    /* JADX INFO: renamed from: d */
    public void m132348d(boolean z2) {
        this.f147698o = z2;
    }

    /* JADX INFO: renamed from: e */
    public void m132349e(boolean z2) {
        this.f147708y = z2;
    }

    /* JADX INFO: renamed from: h */
    void m132350h(String str) {
        this.f147690A = str;
    }
}
