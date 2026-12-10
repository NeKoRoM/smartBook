package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.sd */
/* JADX INFO: loaded from: classes14.dex */
public final class C4946sd implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: g */
    public static final C4946sd f57998g = new c().m51508a();

    /* JADX INFO: renamed from: h */
    public static final InterfaceC4781o2.a f57999h = new InterfaceC4781o2.a() { // from class: com.applovin.impl.p50
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4946sd.m51501a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final String f58000a;

    /* JADX INFO: renamed from: b */
    public final g f58001b;

    /* JADX INFO: renamed from: c */
    public final f f58002c;

    /* JADX INFO: renamed from: d */
    public final C5165ud f58003d;

    /* JADX INFO: renamed from: f */
    public final d f58004f;

    /* JADX INFO: renamed from: com.applovin.impl.sd$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.applovin.impl.sd$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private String f58005a;

        /* JADX INFO: renamed from: b */
        private Uri f58006b;

        /* JADX INFO: renamed from: c */
        private String f58007c;

        /* JADX INFO: renamed from: d */
        private long f58008d;

        /* JADX INFO: renamed from: e */
        private long f58009e;

        /* JADX INFO: renamed from: f */
        private boolean f58010f;

        /* JADX INFO: renamed from: g */
        private boolean f58011g;

        /* JADX INFO: renamed from: h */
        private boolean f58012h;

        /* JADX INFO: renamed from: i */
        private e.a f58013i;

        /* JADX INFO: renamed from: j */
        private List f58014j;

        /* JADX INFO: renamed from: k */
        private String f58015k;

        /* JADX INFO: renamed from: l */
        private List f58016l;

        /* JADX INFO: renamed from: m */
        private Object f58017m;

        /* JADX INFO: renamed from: n */
        private C5165ud f58018n;

        /* JADX INFO: renamed from: o */
        private f.a f58019o;

        public c() {
            this.f58009e = Long.MIN_VALUE;
            this.f58013i = new e.a();
            this.f58014j = Collections.emptyList();
            this.f58016l = Collections.emptyList();
            this.f58019o = new f.a();
        }

        private c(C4946sd c4946sd) {
            this();
            d dVar = c4946sd.f58004f;
            this.f58009e = dVar.f58022b;
            this.f58010f = dVar.f58023c;
            this.f58011g = dVar.f58024d;
            this.f58008d = dVar.f58021a;
            this.f58012h = dVar.f58025f;
            this.f58005a = c4946sd.f58000a;
            this.f58018n = c4946sd.f58003d;
            this.f58019o = c4946sd.f58002c.m51528a();
            g gVar = c4946sd.f58001b;
            if (gVar != null) {
                this.f58015k = gVar.f58058e;
                this.f58007c = gVar.f58055b;
                this.f58006b = gVar.f58054a;
                this.f58014j = gVar.f58057d;
                this.f58016l = gVar.f58059f;
                this.f58017m = gVar.f58060g;
                e eVar = gVar.f58056c;
                this.f58013i = eVar != null ? eVar.m51514a() : new e.a();
            }
        }

        /* JADX INFO: renamed from: a */
        public c m51505a(Uri uri) {
            this.f58006b = uri;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public c m51506a(Object obj) {
            this.f58017m = obj;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public c m51507a(String str) {
            this.f58015k = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4946sd m51508a() {
            g gVar;
            AbstractC4198b1.m46369b(this.f58013i.f58035b == null || this.f58013i.f58034a != null);
            Uri uri = this.f58006b;
            if (uri != null) {
                gVar = new g(uri, this.f58007c, this.f58013i.f58034a != null ? this.f58013i.m51524a() : null, null, this.f58014j, this.f58015k, this.f58016l, this.f58017m);
            } else {
                gVar = null;
            }
            String str = this.f58005a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            d dVar = new d(this.f58008d, this.f58009e, this.f58010f, this.f58011g, this.f58012h);
            f fVarM51534a = this.f58019o.m51534a();
            C5165ud c5165ud = this.f58018n;
            if (c5165ud == null) {
                c5165ud = C5165ud.f59501H;
            }
            return new C4946sd(str2, dVar, gVar, fVarM51534a, c5165ud);
        }

        /* JADX INFO: renamed from: b */
        public c m51509b(String str) {
            this.f58005a = (String) AbstractC4198b1.m46363a((Object) str);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sd$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: g */
        public static final InterfaceC4781o2.a f58020g = new InterfaceC4781o2.a() { // from class: com.applovin.impl.q50
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return C4946sd.d.m51510a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f58021a;

        /* JADX INFO: renamed from: b */
        public final long f58022b;

        /* JADX INFO: renamed from: c */
        public final boolean f58023c;

        /* JADX INFO: renamed from: d */
        public final boolean f58024d;

        /* JADX INFO: renamed from: f */
        public final boolean f58025f;

        private d(long j3, long j4, boolean z2, boolean z3, boolean z4) {
            this.f58021a = j3;
            this.f58022b = j4;
            this.f58023c = z2;
            this.f58024d = z3;
            this.f58025f = z4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ d m51510a(Bundle bundle) {
            return new d(bundle.getLong(m51511a(0), 0L), bundle.getLong(m51511a(1), Long.MIN_VALUE), bundle.getBoolean(m51511a(2), false), bundle.getBoolean(m51511a(3), false), bundle.getBoolean(m51511a(4), false));
        }

        /* JADX INFO: renamed from: a */
        private static String m51511a(int i3) {
            return Integer.toString(i3, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f58021a == dVar.f58021a && this.f58022b == dVar.f58022b && this.f58023c == dVar.f58023c && this.f58024d == dVar.f58024d && this.f58025f == dVar.f58025f;
        }

        public int hashCode() {
            long j3 = this.f58021a;
            int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
            long j4 = this.f58022b;
            return ((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f58023c ? 1 : 0)) * 31) + (this.f58024d ? 1 : 0)) * 31) + (this.f58025f ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sd$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final UUID f58026a;

        /* JADX INFO: renamed from: b */
        public final Uri f58027b;

        /* JADX INFO: renamed from: c */
        public final AbstractC4357fb f58028c;

        /* JADX INFO: renamed from: d */
        public final boolean f58029d;

        /* JADX INFO: renamed from: e */
        public final boolean f58030e;

        /* JADX INFO: renamed from: f */
        public final boolean f58031f;

        /* JADX INFO: renamed from: g */
        public final AbstractC4283db f58032g;

        /* JADX INFO: renamed from: h */
        private final byte[] f58033h;

        /* JADX INFO: renamed from: com.applovin.impl.sd$e$a */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private UUID f58034a;

            /* JADX INFO: renamed from: b */
            private Uri f58035b;

            /* JADX INFO: renamed from: c */
            private AbstractC4357fb f58036c;

            /* JADX INFO: renamed from: d */
            private boolean f58037d;

            /* JADX INFO: renamed from: e */
            private boolean f58038e;

            /* JADX INFO: renamed from: f */
            private boolean f58039f;

            /* JADX INFO: renamed from: g */
            private AbstractC4283db f58040g;

            /* JADX INFO: renamed from: h */
            private byte[] f58041h;

            private a() {
                this.f58036c = AbstractC4357fb.m47805h();
                this.f58040g = AbstractC4283db.m47271h();
            }

            private a(e eVar) {
                this.f58034a = eVar.f58026a;
                this.f58035b = eVar.f58027b;
                this.f58036c = eVar.f58028c;
                this.f58037d = eVar.f58029d;
                this.f58038e = eVar.f58030e;
                this.f58039f = eVar.f58031f;
                this.f58040g = eVar.f58032g;
                this.f58041h = eVar.f58033h;
            }

            /* JADX INFO: renamed from: a */
            public e m51524a() {
                return new e(this);
            }
        }

        private e(a aVar) {
            AbstractC4198b1.m46369b((aVar.f58039f && aVar.f58035b == null) ? false : true);
            this.f58026a = (UUID) AbstractC4198b1.m46363a(aVar.f58034a);
            this.f58027b = aVar.f58035b;
            this.f58028c = aVar.f58036c;
            this.f58029d = aVar.f58037d;
            this.f58031f = aVar.f58039f;
            this.f58030e = aVar.f58038e;
            this.f58032g = aVar.f58040g;
            this.f58033h = aVar.f58041h != null ? Arrays.copyOf(aVar.f58041h, aVar.f58041h.length) : null;
        }

        /* JADX INFO: renamed from: a */
        public a m51514a() {
            return new a();
        }

        /* JADX INFO: renamed from: b */
        public byte[] m51515b() {
            byte[] bArr = this.f58033h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f58026a.equals(eVar.f58026a) && AbstractC5288xp.m53949a(this.f58027b, eVar.f58027b) && AbstractC5288xp.m53949a(this.f58028c, eVar.f58028c) && this.f58029d == eVar.f58029d && this.f58031f == eVar.f58031f && this.f58030e == eVar.f58030e && this.f58032g.equals(eVar.f58032g) && Arrays.equals(this.f58033h, eVar.f58033h);
        }

        public int hashCode() {
            int iHashCode = this.f58026a.hashCode() * 31;
            Uri uri = this.f58027b;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f58028c.hashCode()) * 31) + (this.f58029d ? 1 : 0)) * 31) + (this.f58031f ? 1 : 0)) * 31) + (this.f58030e ? 1 : 0)) * 31) + this.f58032g.hashCode()) * 31) + Arrays.hashCode(this.f58033h);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sd$f */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class f implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: g */
        public static final f f58042g = new a().m51534a();

        /* JADX INFO: renamed from: h */
        public static final InterfaceC4781o2.a f58043h = new InterfaceC4781o2.a() { // from class: com.applovin.impl.r50
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return C4946sd.f.m51525a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f58044a;

        /* JADX INFO: renamed from: b */
        public final long f58045b;

        /* JADX INFO: renamed from: c */
        public final long f58046c;

        /* JADX INFO: renamed from: d */
        public final float f58047d;

        /* JADX INFO: renamed from: f */
        public final float f58048f;

        /* JADX INFO: renamed from: com.applovin.impl.sd$f$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private long f58049a;

            /* JADX INFO: renamed from: b */
            private long f58050b;

            /* JADX INFO: renamed from: c */
            private long f58051c;

            /* JADX INFO: renamed from: d */
            private float f58052d;

            /* JADX INFO: renamed from: e */
            private float f58053e;

            public a() {
                this.f58049a = C16907C.TIME_UNSET;
                this.f58050b = C16907C.TIME_UNSET;
                this.f58051c = C16907C.TIME_UNSET;
                this.f58052d = -3.4028235E38f;
                this.f58053e = -3.4028235E38f;
            }

            private a(f fVar) {
                this.f58049a = fVar.f58044a;
                this.f58050b = fVar.f58045b;
                this.f58051c = fVar.f58046c;
                this.f58052d = fVar.f58047d;
                this.f58053e = fVar.f58048f;
            }

            /* JADX INFO: renamed from: a */
            public f m51534a() {
                return new f(this);
            }
        }

        public f(long j3, long j4, long j5, float f3, float f4) {
            this.f58044a = j3;
            this.f58045b = j4;
            this.f58046c = j5;
            this.f58047d = f3;
            this.f58048f = f4;
        }

        private f(a aVar) {
            this(aVar.f58049a, aVar.f58050b, aVar.f58051c, aVar.f58052d, aVar.f58053e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ f m51525a(Bundle bundle) {
            return new f(bundle.getLong(m51526a(0), C16907C.TIME_UNSET), bundle.getLong(m51526a(1), C16907C.TIME_UNSET), bundle.getLong(m51526a(2), C16907C.TIME_UNSET), bundle.getFloat(m51526a(3), -3.4028235E38f), bundle.getFloat(m51526a(4), -3.4028235E38f));
        }

        /* JADX INFO: renamed from: a */
        private static String m51526a(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public a m51528a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f58044a == fVar.f58044a && this.f58045b == fVar.f58045b && this.f58046c == fVar.f58046c && this.f58047d == fVar.f58047d && this.f58048f == fVar.f58048f;
        }

        public int hashCode() {
            long j3 = this.f58044a;
            long j4 = this.f58045b;
            int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f58046c;
            int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            float f3 = this.f58047d;
            int iFloatToIntBits = (i4 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f58048f;
            return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sd$g */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final Uri f58054a;

        /* JADX INFO: renamed from: b */
        public final String f58055b;

        /* JADX INFO: renamed from: c */
        public final e f58056c;

        /* JADX INFO: renamed from: d */
        public final List f58057d;

        /* JADX INFO: renamed from: e */
        public final String f58058e;

        /* JADX INFO: renamed from: f */
        public final List f58059f;

        /* JADX INFO: renamed from: g */
        public final Object f58060g;

        private g(Uri uri, String str, e eVar, b bVar, List list, String str2, List list2, Object obj) {
            this.f58054a = uri;
            this.f58055b = str;
            this.f58056c = eVar;
            this.f58057d = list;
            this.f58058e = str2;
            this.f58059f = list2;
            this.f58060g = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f58054a.equals(gVar.f58054a) && AbstractC5288xp.m53949a((Object) this.f58055b, (Object) gVar.f58055b) && AbstractC5288xp.m53949a(this.f58056c, gVar.f58056c) && AbstractC5288xp.m53949a((Object) null, (Object) null) && this.f58057d.equals(gVar.f58057d) && AbstractC5288xp.m53949a((Object) this.f58058e, (Object) gVar.f58058e) && this.f58059f.equals(gVar.f58059f) && AbstractC5288xp.m53949a(this.f58060g, gVar.f58060g);
        }

        public int hashCode() {
            int iHashCode = this.f58054a.hashCode() * 31;
            String str = this.f58055b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            e eVar = this.f58056c;
            int iHashCode3 = (((iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 961) + this.f58057d.hashCode()) * 31;
            String str2 = this.f58058e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f58059f.hashCode()) * 31;
            Object obj = this.f58060g;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    private C4946sd(String str, d dVar, g gVar, f fVar, C5165ud c5165ud) {
        this.f58000a = str;
        this.f58001b = gVar;
        this.f58002c = fVar;
        this.f58003d = c5165ud;
        this.f58004f = dVar;
    }

    /* JADX INFO: renamed from: a */
    public static C4946sd m51500a(Uri uri) {
        return new c().m51505a(uri).m51508a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C4946sd m51501a(Bundle bundle) {
        d dVar;
        String str = (String) AbstractC4198b1.m46363a((Object) bundle.getString(m51502a(0), ""));
        Bundle bundle2 = bundle.getBundle(m51502a(1));
        f fVar = bundle2 == null ? f.f58042g : (f) f.f58043h.mo46319a(bundle2);
        Bundle bundle3 = bundle.getBundle(m51502a(2));
        C5165ud c5165ud = bundle3 == null ? C5165ud.f59501H : (C5165ud) C5165ud.f59502I.mo46319a(bundle3);
        Bundle bundle4 = bundle.getBundle(m51502a(3));
        if (bundle4 == null) {
            dVar = new d(0L, Long.MIN_VALUE, false, false, false);
        } else {
            dVar = (d) d.f58020g.mo46319a(bundle4);
        }
        return new C4946sd(str, dVar, null, fVar, c5165ud);
    }

    /* JADX INFO: renamed from: a */
    private static String m51502a(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public c m51504a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4946sd)) {
            return false;
        }
        C4946sd c4946sd = (C4946sd) obj;
        return AbstractC5288xp.m53949a((Object) this.f58000a, (Object) c4946sd.f58000a) && this.f58004f.equals(c4946sd.f58004f) && AbstractC5288xp.m53949a(this.f58001b, c4946sd.f58001b) && AbstractC5288xp.m53949a(this.f58002c, c4946sd.f58002c) && AbstractC5288xp.m53949a(this.f58003d, c4946sd.f58003d);
    }

    public int hashCode() {
        int iHashCode = this.f58000a.hashCode() * 31;
        g gVar = this.f58001b;
        return ((((((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31) + this.f58002c.hashCode()) * 31) + this.f58004f.hashCode()) * 31) + this.f58003d.hashCode();
    }
}
