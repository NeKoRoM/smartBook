package com.applovin.impl;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.common.base.Objects;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.qh */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC4876qh {

    /* JADX INFO: renamed from: com.applovin.impl.qh$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: b */
        public static final b f57560b = new a().m50867a();

        /* JADX INFO: renamed from: c */
        public static final InterfaceC4781o2.a f57561c = new InterfaceC4781o2.a() { // from class: com.applovin.impl.t10
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return InterfaceC4876qh.b.m50859a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        private final C4128a9 f57562a;

        /* JADX INFO: renamed from: com.applovin.impl.qh$b$a */
        /* JADX INFO: loaded from: classes.dex */
        public static final class a {

            /* JADX INFO: renamed from: b */
            private static final int[] f57563b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28};

            /* JADX INFO: renamed from: a */
            private final C4128a9.b f57564a = new C4128a9.b();

            /* JADX INFO: renamed from: a */
            public a m50863a(int i3) {
                this.f57564a.m45827a(i3);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m50864a(int i3, boolean z2) {
                this.f57564a.m45828a(i3, z2);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m50865a(b bVar) {
                this.f57564a.m45829a(bVar.f57562a);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m50866a(int... iArr) {
                this.f57564a.m45830a(iArr);
                return this;
            }

            /* JADX INFO: renamed from: a */
            public b m50867a() {
                return new b(this.f57564a.m45831a());
            }
        }

        private b(C4128a9 c4128a9) {
            this.f57562a = c4128a9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static b m50859a(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(m50861b(0));
            if (integerArrayList == null) {
                return f57560b;
            }
            a aVar = new a();
            for (int i3 = 0; i3 < integerArrayList.size(); i3++) {
                aVar.m50863a(integerArrayList.get(i3).intValue());
            }
            return aVar.m50867a();
        }

        /* JADX INFO: renamed from: b */
        private static String m50861b(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public boolean m50862a(int i3) {
            return this.f57562a.m45824a(i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f57562a.equals(((b) obj).f57562a);
            }
            return false;
        }

        public int hashCode() {
            return this.f57562a.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.qh$c */
    /* JADX INFO: loaded from: classes.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo45524a(int i3);

        /* JADX INFO: renamed from: a */
        void mo45527a(AbstractC4370fo abstractC4370fo, int i3);

        /* JADX INFO: renamed from: a */
        void mo45528a(C4759nh c4759nh);

        /* JADX INFO: renamed from: a */
        void mo45529a(C4833ph c4833ph);

        /* JADX INFO: renamed from: a */
        void mo45530a(C4840po c4840po, C5139to c5139to);

        /* JADX INFO: renamed from: a */
        void mo45532a(b bVar);

        /* JADX INFO: renamed from: a */
        void mo45533a(f fVar, f fVar2, int i3);

        /* JADX INFO: renamed from: a */
        void mo45534a(InterfaceC4876qh interfaceC4876qh, d dVar);

        /* JADX INFO: renamed from: a */
        void mo45535a(C4946sd c4946sd, int i3);

        /* JADX INFO: renamed from: a */
        void mo45536a(C5165ud c5165ud);

        /* JADX INFO: renamed from: a */
        void mo45540a(boolean z2, int i3);

        /* JADX INFO: renamed from: b */
        void mo45541b();

        /* JADX INFO: renamed from: b */
        void mo45542b(int i3);

        /* JADX INFO: renamed from: b */
        void mo45544b(C4759nh c4759nh);

        /* JADX INFO: renamed from: b */
        void mo45545b(boolean z2);

        /* JADX INFO: renamed from: b */
        void mo45546b(boolean z2, int i3);

        /* JADX INFO: renamed from: c */
        void mo45548c(int i3);

        /* JADX INFO: renamed from: c */
        void mo45549c(boolean z2);

        /* JADX INFO: renamed from: d */
        void mo45551d(boolean z2);

        /* JADX INFO: renamed from: e */
        void mo45552e(int i3);

        /* JADX INFO: renamed from: e */
        void mo45553e(boolean z2);
    }

    /* JADX INFO: renamed from: com.applovin.impl.qh$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final C4128a9 f57565a;

        public d(C4128a9 c4128a9) {
            this.f57565a = c4128a9;
        }

        /* JADX INFO: renamed from: a */
        public boolean m50868a(int i3) {
            return this.f57565a.m45824a(i3);
        }

        /* JADX INFO: renamed from: a */
        public boolean m50869a(int... iArr) {
            return this.f57565a.m45825a(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                return this.f57565a.equals(((d) obj).f57565a);
            }
            return false;
        }

        public int hashCode() {
            return this.f57565a.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.qh$e */
    /* JADX INFO: loaded from: classes8.dex */
    public interface e extends c {
        /* JADX INFO: renamed from: a */
        void mo45521a();

        /* JADX INFO: renamed from: a */
        void mo45522a(float f3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45524a(int i3);

        /* JADX INFO: renamed from: a */
        void mo45525a(int i3, int i4);

        /* JADX INFO: renamed from: a */
        void mo45526a(C4175af c4175af);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45527a(AbstractC4370fo abstractC4370fo, int i3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45528a(C4759nh c4759nh);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45529a(C4833ph c4833ph);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45530a(C4840po c4840po, C5139to c5139to);

        /* JADX INFO: renamed from: a */
        void mo45531a(C4865q6 c4865q6);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45532a(b bVar);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45533a(f fVar, f fVar2, int i3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45534a(InterfaceC4876qh interfaceC4876qh, d dVar);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45535a(C4946sd c4946sd, int i3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45536a(C5165ud c5165ud);

        /* JADX INFO: renamed from: a */
        void mo45537a(C5289xq c5289xq);

        /* JADX INFO: renamed from: a */
        void mo45538a(List list);

        /* JADX INFO: renamed from: a */
        void mo45539a(boolean z2);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        void mo45540a(boolean z2, int i3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        void mo45542b(int i3);

        /* JADX INFO: renamed from: b */
        void mo45543b(int i3, boolean z2);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        void mo45544b(C4759nh c4759nh);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        void mo45545b(boolean z2);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        void mo45548c(int i3);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        void mo45549c(boolean z2);

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: d */
        void mo45551d(boolean z2);
    }

    /* JADX INFO: renamed from: com.applovin.impl.qh$f */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class f implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: k */
        public static final InterfaceC4781o2.a f57566k = new InterfaceC4781o2.a() { // from class: com.applovin.impl.w10
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return InterfaceC4876qh.f.m50870a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final Object f57567a;

        /* JADX INFO: renamed from: b */
        public final int f57568b;

        /* JADX INFO: renamed from: c */
        public final C4946sd f57569c;

        /* JADX INFO: renamed from: d */
        public final Object f57570d;

        /* JADX INFO: renamed from: f */
        public final int f57571f;

        /* JADX INFO: renamed from: g */
        public final long f57572g;

        /* JADX INFO: renamed from: h */
        public final long f57573h;

        /* JADX INFO: renamed from: i */
        public final int f57574i;

        /* JADX INFO: renamed from: j */
        public final int f57575j;

        public f(Object obj, int i3, C4946sd c4946sd, Object obj2, int i4, long j3, long j4, int i5, int i6) {
            this.f57567a = obj;
            this.f57568b = i3;
            this.f57569c = c4946sd;
            this.f57570d = obj2;
            this.f57571f = i4;
            this.f57572g = j3;
            this.f57573h = j4;
            this.f57574i = i5;
            this.f57575j = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static f m50870a(Bundle bundle) {
            return new f(null, bundle.getInt(m50871a(0), -1), (C4946sd) AbstractC4818p2.m50629a(C4946sd.f57999h, bundle.getBundle(m50871a(1))), null, bundle.getInt(m50871a(2), -1), bundle.getLong(m50871a(3), C16907C.TIME_UNSET), bundle.getLong(m50871a(4), C16907C.TIME_UNSET), bundle.getInt(m50871a(5), -1), bundle.getInt(m50871a(6), -1));
        }

        /* JADX INFO: renamed from: a */
        private static String m50871a(int i3) {
            return Integer.toString(i3, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f57568b == fVar.f57568b && this.f57571f == fVar.f57571f && this.f57572g == fVar.f57572g && this.f57573h == fVar.f57573h && this.f57574i == fVar.f57574i && this.f57575j == fVar.f57575j && Objects.equal(this.f57567a, fVar.f57567a) && Objects.equal(this.f57570d, fVar.f57570d) && Objects.equal(this.f57569c, fVar.f57569c);
        }

        public int hashCode() {
            return Objects.hashCode(this.f57567a, Integer.valueOf(this.f57568b), this.f57569c, this.f57570d, Integer.valueOf(this.f57571f), Integer.valueOf(this.f57568b), Long.valueOf(this.f57572g), Long.valueOf(this.f57573h), Integer.valueOf(this.f57574i), Integer.valueOf(this.f57575j));
        }
    }

    /* JADX INFO: renamed from: A */
    C5139to mo46464A();

    /* JADX INFO: renamed from: B */
    void mo47042B();

    /* JADX INFO: renamed from: C */
    C5165ud mo46465C();

    /* JADX INFO: renamed from: D */
    void mo47043D();

    /* JADX INFO: renamed from: E */
    int mo46466E();

    /* JADX INFO: renamed from: F */
    long mo46467F();

    /* JADX INFO: renamed from: a */
    C4833ph mo46472a();

    /* JADX INFO: renamed from: a */
    void mo46474a(int i3);

    /* JADX INFO: renamed from: a */
    void mo46475a(int i3, long j3);

    /* JADX INFO: renamed from: a */
    void mo47055a(long j3);

    /* JADX INFO: renamed from: a */
    void mo46476a(SurfaceView surfaceView);

    /* JADX INFO: renamed from: a */
    void mo46477a(TextureView textureView);

    /* JADX INFO: renamed from: a */
    void mo46482a(e eVar);

    /* JADX INFO: renamed from: a */
    void mo46485a(boolean z2);

    /* JADX INFO: renamed from: b */
    void mo46488b();

    /* JADX INFO: renamed from: b */
    void mo46489b(SurfaceView surfaceView);

    /* JADX INFO: renamed from: b */
    void mo46490b(TextureView textureView);

    /* JADX INFO: renamed from: b */
    void mo46491b(e eVar);

    /* JADX INFO: renamed from: b */
    void mo46492b(boolean z2);

    /* JADX INFO: renamed from: b */
    boolean mo47056b(int i3);

    /* JADX INFO: renamed from: c */
    C4759nh mo46493c();

    /* JADX INFO: renamed from: d */
    boolean mo46495d();

    /* JADX INFO: renamed from: e */
    long mo46496e();

    /* JADX INFO: renamed from: f */
    int mo46498f();

    /* JADX INFO: renamed from: g */
    long mo46499g();

    long getCurrentPosition();

    long getDuration();

    /* JADX INFO: renamed from: h */
    long mo46500h();

    /* JADX INFO: renamed from: i */
    b mo46501i();

    boolean isPlaying();

    /* JADX INFO: renamed from: j */
    int mo46502j();

    /* JADX INFO: renamed from: k */
    C4840po mo46503k();

    /* JADX INFO: renamed from: l */
    boolean mo46504l();

    /* JADX INFO: renamed from: m */
    int mo46505m();

    /* JADX INFO: renamed from: n */
    AbstractC4370fo mo46506n();

    /* JADX INFO: renamed from: o */
    int mo46507o();

    /* JADX INFO: renamed from: p */
    Looper mo46508p();

    /* JADX INFO: renamed from: q */
    long mo46509q();

    /* JADX INFO: renamed from: r */
    boolean mo46510r();

    /* JADX INFO: renamed from: s */
    long mo46511s();

    /* JADX INFO: renamed from: t */
    int mo46512t();

    /* JADX INFO: renamed from: u */
    void mo47058u();

    /* JADX INFO: renamed from: v */
    int mo46513v();

    /* JADX INFO: renamed from: w */
    void mo47059w();

    /* JADX INFO: renamed from: x */
    List mo46514x();

    /* JADX INFO: renamed from: y */
    boolean mo47060y();

    /* JADX INFO: renamed from: z */
    C5289xq mo46515z();
}
