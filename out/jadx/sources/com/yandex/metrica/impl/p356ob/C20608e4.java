package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.impl.C23480G2;
import io.appmetrica.analytics.impl.C23904Xj;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4 */
/* JADX INFO: loaded from: classes9.dex */
public class C20608e4 {

    /* JADX INFO: renamed from: a */
    private final C20635f4 f147251a;

    /* JADX INFO: renamed from: b */
    private final C20915pe f147252b;

    /* JADX INFO: renamed from: c */
    private List<j> f147253c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final C20635f4 f147254a;

        public b(@NonNull C20635f4 c20635f4) {
            this.f147254a = c20635f4;
        }

        /* JADX INFO: renamed from: a */
        C20608e4 m132000a(@NonNull C20915pe c20915pe) {
            return new C20608e4(this.f147254a, c20915pe);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$c */
    /* JADX INFO: loaded from: classes12.dex */
    static class c extends j {

        /* JADX INFO: renamed from: b */
        private final C21023te f147255b;

        /* JADX INFO: renamed from: c */
        private final C20003G9 f147256c;

        c(C20635f4 c20635f4) {
            super(c20635f4);
            this.f147255b = new C21023te(c20635f4.m132090g(), c20635f4.m132088e().toString());
            this.f147256c = c20635f4.m132089f();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            C21150y6 c21150y6 = new C21150y6(this.f147256c, C23480G2.f163257g);
            if (!c21150y6.m133428h()) {
                long jM133049c = this.f147255b.m133049c(-1L);
                if (jM133049c != -1) {
                    c21150y6.m133422d(jM133049c);
                }
                long jM133044a = this.f147255b.m133044a(Long.MIN_VALUE);
                if (jM133044a != Long.MIN_VALUE) {
                    c21150y6.m133415a(jM133044a);
                }
                long jM133047b = this.f147255b.m133047b(0L);
                if (jM133047b != 0) {
                    c21150y6.m133420c(jM133047b);
                }
                long jM133050d = this.f147255b.m133050d(0L);
                if (jM133050d != 0) {
                    c21150y6.m133424e(jM133050d);
                }
                c21150y6.m133419b();
            }
            C21150y6 c21150y7 = new C21150y6(this.f147256c, "foreground");
            if (!c21150y7.m133428h()) {
                long jM133054g = this.f147255b.m133054g(-1L);
                if (-1 != jM133054g) {
                    c21150y7.m133422d(jM133054g);
                }
                boolean zBooleanValue = this.f147255b.m133046a(true).booleanValue();
                if (zBooleanValue) {
                    c21150y7.m133416a(zBooleanValue);
                }
                long jM133051e = this.f147255b.m133051e(Long.MIN_VALUE);
                if (jM133051e != Long.MIN_VALUE) {
                    c21150y7.m133415a(jM133051e);
                }
                long jM133052f = this.f147255b.m133052f(0L);
                if (jM133052f != 0) {
                    c21150y7.m133420c(jM133052f);
                }
                long jM133056h = this.f147255b.m133056h(0L);
                if (jM133056h != 0) {
                    c21150y7.m133424e(jM133056h);
                }
                c21150y7.m133419b();
            }
            C19843A.a aVarM133053f = this.f147255b.m133053f();
            if (aVarM133053f != null) {
                this.f147256c.m130339a(aVarM133053f);
            }
            String strM133048b = this.f147255b.m133048b((String) null);
            if (!TextUtils.isEmpty(strM133048b) && TextUtils.isEmpty(this.f147256c.m130358m())) {
                this.f147256c.m130353i(strM133048b);
            }
            long jM133058i = this.f147255b.m133058i(Long.MIN_VALUE);
            if (jM133058i != Long.MIN_VALUE && this.f147256c.m130341b(Long.MIN_VALUE) == Long.MIN_VALUE) {
                this.f147256c.m130342c(jM133058i);
            }
            this.f147255b.m133057h();
            this.f147256c.m130433c();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return this.f147255b.m133055g();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$d */
    /* JADX INFO: loaded from: classes11.dex */
    static class d extends k {
        d(C20635f4 c20635f4, C20915pe c20915pe) {
            super(c20635f4, c20915pe);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            m132004d().m132772a();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return m132003a() instanceof C20878o4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$e */
    /* JADX INFO: loaded from: classes14.dex */
    static class e extends j {

        /* JADX INFO: renamed from: b */
        private final C20942qe f147257b;

        /* JADX INFO: renamed from: c */
        private final C19953E9 f147258c;

        e(C20635f4 c20635f4, C20942qe c20942qe) {
            super(c20635f4);
            this.f147257b = c20942qe;
            this.f147258c = c20635f4.m132098o();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            if ("DONE".equals(this.f147257b.m132804c(null))) {
                this.f147258c.m130217i();
            }
            if ("DONE".equals(this.f147257b.m132806d(null))) {
                this.f147258c.m130218j();
            }
            this.f147257b.m132809h();
            this.f147257b.m132808g();
            this.f147257b.m132810i();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return "DONE".equals(this.f147257b.m132804c(null)) || "DONE".equals(this.f147257b.m132806d(null));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$f */
    /* JADX INFO: loaded from: classes7.dex */
    static class f extends k {
        f(C20635f4 c20635f4, C20915pe c20915pe) {
            super(c20635f4, c20915pe);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            C20915pe c20915peM132004d = m132004d();
            if (m132003a() instanceof C20878o4) {
                c20915peM132004d.m132774b();
            } else {
                c20915peM132004d.m132775c();
            }
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return m132003a().m132098o().m130213f(null) == null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$g */
    /* JADX INFO: loaded from: classes4.dex */
    static class g extends j {

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C20053I9 f147259b;

        @VisibleForTesting
        g(@NonNull C20635f4 c20635f4, @NonNull C20053I9 c20053i9) {
            super(c20635f4);
            this.f147259b = c20053i9;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            if (this.f147259b.m130425a(new C21158ye("REFERRER_HANDLED", null).m133433a(), false)) {
                m132003a().m132089f().m130361p();
            }
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$h */
    /* JADX INFO: loaded from: classes13.dex */
    static class h extends j {

        /* JADX INFO: renamed from: c */
        @Deprecated
        static final C21158ye f147260c = new C21158ye(C23904Xj.f164151d, null);

        /* JADX INFO: renamed from: d */
        @Deprecated
        static final C21158ye f147261d = new C21158ye(C23904Xj.f164153f, null);

        /* JADX INFO: renamed from: e */
        @Deprecated
        static final C21158ye f147262e = new C21158ye(C23904Xj.f164154g, null);

        /* JADX INFO: renamed from: f */
        @Deprecated
        static final C21158ye f147263f = new C21158ye(C23904Xj.f164155h, null);

        /* JADX INFO: renamed from: g */
        @Deprecated
        static final C21158ye f147264g = new C21158ye(C23904Xj.f164156i, null);

        /* JADX INFO: renamed from: h */
        @Deprecated
        static final C21158ye f147265h = new C21158ye("BG_SESSION_ID", null);

        /* JADX INFO: renamed from: i */
        @Deprecated
        static final C21158ye f147266i = new C21158ye("BG_SESSION_SLEEP_START", null);

        /* JADX INFO: renamed from: j */
        @Deprecated
        static final C21158ye f147267j = new C21158ye("BG_SESSION_COUNTER_ID", null);

        /* JADX INFO: renamed from: k */
        @Deprecated
        static final C21158ye f147268k = new C21158ye("BG_SESSION_INIT_TIME", null);

        /* JADX INFO: renamed from: l */
        @Deprecated
        static final C21158ye f147269l = new C21158ye("BG_SESSION_IS_ALIVE_REPORT_NEEDED", null);

        /* JADX INFO: renamed from: b */
        private final C20003G9 f147270b;

        h(C20635f4 c20635f4) {
            super(c20635f4);
            this.f147270b = c20635f4.m132089f();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            C20003G9 c20003g9 = this.f147270b;
            C21158ye c21158ye = f147266i;
            long jM130422a = c20003g9.m130422a(c21158ye.m133433a(), -2147483648L);
            if (jM130422a != -2147483648L) {
                C21150y6 c21150y6 = new C21150y6(this.f147270b, C23480G2.f163257g);
                if (!c21150y6.m133428h()) {
                    if (jM130422a != 0) {
                        c21150y6.m133424e(jM130422a);
                    }
                    long jM130422a2 = this.f147270b.m130422a(f147265h.m133433a(), -1L);
                    if (jM130422a2 != -1) {
                        c21150y6.m133422d(jM130422a2);
                    }
                    boolean zM130425a = this.f147270b.m130425a(f147269l.m133433a(), true);
                    if (zM130425a) {
                        c21150y6.m133416a(zM130425a);
                    }
                    long jM130422a3 = this.f147270b.m130422a(f147268k.m133433a(), Long.MIN_VALUE);
                    if (jM130422a3 != Long.MIN_VALUE) {
                        c21150y6.m133415a(jM130422a3);
                    }
                    long jM130422a4 = this.f147270b.m130422a(f147267j.m133433a(), 0L);
                    if (jM130422a4 != 0) {
                        c21150y6.m133420c(jM130422a4);
                    }
                    c21150y6.m133419b();
                }
            }
            C20003G9 c20003g10 = this.f147270b;
            C21158ye c21158ye2 = f147260c;
            long jM130422a5 = c20003g10.m130422a(c21158ye2.m133433a(), -2147483648L);
            if (jM130422a5 != -2147483648L) {
                C21150y6 c21150y7 = new C21150y6(this.f147270b, "foreground");
                if (!c21150y7.m133428h()) {
                    if (jM130422a5 != 0) {
                        c21150y7.m133424e(jM130422a5);
                    }
                    long jM130422a6 = this.f147270b.m130422a(f147261d.m133433a(), -1L);
                    if (-1 != jM130422a6) {
                        c21150y7.m133422d(jM130422a6);
                    }
                    boolean zM130425a2 = this.f147270b.m130425a(f147264g.m133433a(), true);
                    if (zM130425a2) {
                        c21150y7.m133416a(zM130425a2);
                    }
                    long jM130422a7 = this.f147270b.m130422a(f147263f.m133433a(), Long.MIN_VALUE);
                    if (jM130422a7 != Long.MIN_VALUE) {
                        c21150y7.m133415a(jM130422a7);
                    }
                    long jM130422a8 = this.f147270b.m130422a(f147262e.m133433a(), 0L);
                    if (jM130422a8 != 0) {
                        c21150y7.m133420c(jM130422a8);
                    }
                    c21150y7.m133419b();
                }
            }
            this.f147270b.m130436e(c21158ye2.m133433a());
            this.f147270b.m130436e(f147261d.m133433a());
            this.f147270b.m130436e(f147262e.m133433a());
            this.f147270b.m130436e(f147263f.m133433a());
            this.f147270b.m130436e(f147264g.m133433a());
            this.f147270b.m130436e(f147265h.m133433a());
            this.f147270b.m130436e(c21158ye.m133433a());
            this.f147270b.m130436e(f147267j.m133433a());
            this.f147270b.m130436e(f147268k.m133433a());
            this.f147270b.m130436e(f147269l.m133433a());
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$i */
    /* JADX INFO: loaded from: classes7.dex */
    static class i extends j {

        /* JADX INFO: renamed from: b */
        @NonNull
        private final C19953E9 f147271b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C20003G9 f147272c;

        /* JADX INFO: renamed from: d */
        @NonNull
        private final C20052I8 f147273d;

        /* JADX INFO: renamed from: e */
        @NonNull
        private final String f147274e;

        /* JADX INFO: renamed from: f */
        @NonNull
        private final String f147275f;

        /* JADX INFO: renamed from: g */
        @NonNull
        private final String f147276g;

        /* JADX INFO: renamed from: h */
        @NonNull
        private final String f147277h;

        /* JADX INFO: renamed from: i */
        @NonNull
        private final String f147278i;

        i(C20635f4 c20635f4) {
            super(c20635f4);
            this.f147274e = new C21158ye("LAST_REQUEST_ID").m133433a();
            this.f147275f = new C21158ye("NEXT_EVENT_GLOBAL_NUMBER").m133433a();
            this.f147276g = new C21158ye("CURRENT_SESSION_ID").m133433a();
            this.f147277h = new C21158ye("ATTRIBUTION_ID").m133433a();
            this.f147278i = new C21158ye("OPEN_ID").m133433a();
            this.f147271b = c20635f4.m132098o();
            this.f147272c = c20635f4.m132089f();
            this.f147273d = c20635f4.m132105w();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            JSONObject jSONObject = new JSONObject();
            for (String str : this.f147272c.m130435d()) {
                if (str.startsWith("EVENT_NUMBER_OF_TYPE_")) {
                    try {
                        jSONObject.put(String.valueOf(Integer.parseInt(str.substring(21))), this.f147272c.m130421a(str, 0));
                        this.f147272c.m130436e(str);
                    } catch (Throwable unused) {
                    }
                }
            }
            this.f147273d.m130460a(this.f147271b.m130212e(), this.f147271b.m130214f(), this.f147272c.m130431b(this.f147274e) ? Integer.valueOf(this.f147272c.m130421a(this.f147274e, -1)) : null, this.f147272c.m130431b(this.f147275f) ? Integer.valueOf(this.f147272c.m130421a(this.f147275f, 0)) : null, this.f147272c.m130431b(this.f147276g) ? Long.valueOf(this.f147272c.m130422a(this.f147276g, -1L)) : null, this.f147272c.m130364s(), jSONObject, this.f147272c.m130431b(this.f147278i) ? Integer.valueOf(this.f147272c.m130421a(this.f147278i, 1)) : null, this.f147272c.m130431b(this.f147277h) ? Integer.valueOf(this.f147272c.m130421a(this.f147277h, 1)) : null, this.f147272c.m130354i());
            this.f147271b.m130215g().m130216h().m130433c();
            this.f147272c.m130363r().m130362q().m130436e(this.f147274e).m130436e(this.f147275f).m130436e(this.f147276g).m130436e(this.f147277h).m130436e(this.f147278i).m130433c();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$j */
    /* JADX INFO: loaded from: classes8.dex */
    static abstract class j {

        /* JADX INFO: renamed from: a */
        private final C20635f4 f147279a;

        j(C20635f4 c20635f4) {
            this.f147279a = c20635f4;
        }

        /* JADX INFO: renamed from: a */
        C20635f4 m132003a() {
            return this.f147279a;
        }

        /* JADX INFO: renamed from: b */
        protected abstract void mo132001b();

        /* JADX INFO: renamed from: c */
        protected abstract boolean mo132002c();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$k */
    /* JADX INFO: loaded from: classes10.dex */
    private static abstract class k extends j {

        /* JADX INFO: renamed from: b */
        private C20915pe f147280b;

        k(C20635f4 c20635f4, C20915pe c20915pe) {
            super(c20635f4);
            this.f147280b = c20915pe;
        }

        /* JADX INFO: renamed from: d */
        public C20915pe m132004d() {
            return this.f147280b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$l */
    /* JADX INFO: loaded from: classes8.dex */
    static class l extends j {

        /* JADX INFO: renamed from: b */
        private final C19953E9 f147281b;

        l(C20635f4 c20635f4) {
            super(c20635f4);
            this.f147281b = c20635f4.m132098o();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: b */
        protected void mo132001b() {
            this.f147281b.m130436e(new C21158ye("first_event_description_key", null).m133433a()).m130433c();
        }

        @Override // com.yandex.metrica.impl.p356ob.C20608e4.j
        /* JADX INFO: renamed from: c */
        protected boolean mo132002c() {
            return true;
        }
    }

    private C20608e4(C20635f4 c20635f4, C20915pe c20915pe) {
        this.f147251a = c20635f4;
        this.f147252b = c20915pe;
        m131998b();
    }

    /* JADX INFO: renamed from: b */
    private void m131998b() {
        LinkedList linkedList = new LinkedList();
        this.f147253c = linkedList;
        linkedList.add(new d(this.f147251a, this.f147252b));
        this.f147253c.add(new f(this.f147251a, this.f147252b));
        List<j> list = this.f147253c;
        C20635f4 c20635f4 = this.f147251a;
        list.add(new e(c20635f4, c20635f4.m132097n()));
        this.f147253c.add(new c(this.f147251a));
        this.f147253c.add(new h(this.f147251a));
        List<j> list2 = this.f147253c;
        C20635f4 c20635f5 = this.f147251a;
        list2.add(new g(c20635f5, c20635f5.m132102t()));
        this.f147253c.add(new l(this.f147251a));
        this.f147253c.add(new i(this.f147251a));
    }

    /* JADX INFO: renamed from: a */
    void m131999a() {
        if (C20915pe.f148406b.values().contains(this.f147251a.m132088e().m131878a())) {
            return;
        }
        for (j jVar : this.f147253c) {
            if (jVar.mo132002c()) {
                jVar.mo132001b();
            }
        }
    }
}
