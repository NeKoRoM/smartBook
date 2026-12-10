package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4 */
/* JADX INFO: loaded from: classes12.dex */
class C20662g4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final b f147425a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final c f147426b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final Context f147427c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20553c4 f147428d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20421X3.a f147429e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final AbstractC20411Wi f147430f;

    /* JADX INFO: renamed from: g */
    @NonNull
    protected final C20262Qi f147431g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20756jh.e f147432h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20816ln f147433i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final InterfaceExecutorC21005sn f147434j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20875o1 f147435k;

    /* JADX INFO: renamed from: l */
    private final int f147436l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$a */
    class a implements C21040u4.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20822m2 f147437a;

        a(C20662g4 c20662g4, C20822m2 c20822m2) {
            this.f147437a = c20822m2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$b */
    static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f147438a;

        b(@Nullable String str) {
            this.f147438a = str;
        }

        /* JADX INFO: renamed from: a */
        C21139xm m132157a() {
            return AbstractC21193zm.m133545a(this.f147438a);
        }

        /* JADX INFO: renamed from: b */
        C20066Im m132158b() {
            return AbstractC21193zm.m133546b(this.f147438a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$c */
    /* JADX INFO: loaded from: classes7.dex */
    static class c {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20553c4 f147439a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20254Qa f147440b;

        c(@NonNull Context context, @NonNull C20553c4 c20553c4) {
            this(c20553c4, C20254Qa.m130989a(context));
        }

        @VisibleForTesting
        c(@NonNull C20553c4 c20553c4, @NonNull C20254Qa c20254Qa) {
            this.f147439a = c20553c4;
            this.f147440b = c20254Qa;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        C20003G9 m132159a() {
            return new C20003G9(this.f147440b.m130999b(this.f147439a));
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        C19953E9 m132160b() {
            return new C19953E9(this.f147440b.m130999b(this.f147439a));
        }
    }

    C20662g4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull AbstractC20411Wi abstractC20411Wi, @NonNull C20262Qi c20262Qi, @NonNull C20756jh.e eVar, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, int i3, @NonNull C20875o1 c20875o1) {
        this(context, c20553c4, aVar, abstractC20411Wi, c20262Qi, eVar, interfaceExecutorC21005sn, new C20816ln(), i3, new b(aVar.f146712d), new c(context, c20553c4), c20875o1);
    }

    @VisibleForTesting
    C20662g4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull AbstractC20411Wi abstractC20411Wi, @NonNull C20262Qi c20262Qi, @NonNull C20756jh.e eVar, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20816ln c20816ln, int i3, @NonNull b bVar, @NonNull c cVar, @NonNull C20875o1 c20875o1) {
        this.f147427c = context;
        this.f147428d = c20553c4;
        this.f147429e = aVar;
        this.f147430f = abstractC20411Wi;
        this.f147431g = c20262Qi;
        this.f147432h = eVar;
        this.f147434j = interfaceExecutorC21005sn;
        this.f147433i = c20816ln;
        this.f147436l = i3;
        this.f147425a = bVar;
        this.f147426b = cVar;
        this.f147435k = c20875o1;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20218P m132141a(@NonNull C20003G9 c20003g9) {
        return new C20218P(this.f147427c, c20003g9);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20304Sb m132142a(@NonNull C21017t8 c21017t8) {
        return new C20304Sb(c21017t8);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20379Vb m132143a(@NonNull List<InterfaceC20329Tb> list, @NonNull InterfaceC20404Wb interfaceC20404Wb) {
        return new C20379Vb(list, interfaceC20404Wb);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20429Xb m132144a(@NonNull C21017t8 c21017t8, @NonNull C21013t4 c21013t4) {
        return new C20429Xb(c21017t8, c21013t4);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20663g5<AbstractC20987s5, C20635f4> m132145a(@NonNull C20635f4 c20635f4, @NonNull C20582d5 c20582d5) {
        return new C20663g5<>(c20582d5, c20635f4);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20664g6 m132146a() {
        return new C20664g6(this.f147427c, this.f147428d, this.f147436l);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C21013t4 m132147a(@NonNull C20635f4 c20635f4) {
        return new C21013t4(new C20756jh.c(c20635f4, this.f147432h), this.f147431g, new C20756jh.a(this.f147429e));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C21040u4 m132148a(@NonNull C20003G9 c20003g9, @NonNull C20052I8 c20052i8, @NonNull C21069v6 c21069v6, @NonNull C21017t8 c21017t8, @NonNull C19843A c19843a, @NonNull C20822m2 c20822m2) {
        return new C21040u4(c20003g9, c20052i8, c21069v6, c21017t8, c19843a, this.f147433i, this.f147436l, new a(this, c20822m2), new C20716i4(c20052i8, new C19903C9(c20052i8)), new C20191Nm());
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C21069v6 m132149a(@NonNull C20635f4 c20635f4, @NonNull C20052I8 c20052i8, @NonNull C21069v6.a aVar) {
        return new C21069v6(c20635f4, new C21042u6(c20052i8), aVar);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    b m132150b() {
        return this.f147425a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    C21017t8 m132151b(@NonNull C20635f4 c20635f4) {
        return new C21017t8(c20635f4, C20254Qa.m130989a(this.f147427c).m131000c(this.f147428d), new C20990s8(c20635f4.mo131556s()));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    C20582d5 m132152c(@NonNull C20635f4 c20635f4) {
        return new C20582d5(c20635f4);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    c m132153c() {
        return this.f147426b;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    C20052I8 m132154d() {
        return C20219P0.m130902i().m130928y().m130647a(this.f147428d.m131878a());
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    C20608e4.b m132155d(@NonNull C20635f4 c20635f4) {
        return new C20608e4.b(c20635f4);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    C20822m2<C20635f4> m132156e(@NonNull C20635f4 c20635f4) {
        C20822m2<C20635f4> c20822m2 = new C20822m2<>(c20635f4, this.f147430f.mo131569a(), this.f147434j);
        this.f147435k.m132691a(c20822m2);
        return c20822m2;
    }
}
