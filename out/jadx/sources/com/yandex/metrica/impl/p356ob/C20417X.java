package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X */
/* JADX INFO: loaded from: classes3.dex */
public class C20417X extends AbstractC20245Q1 {

    /* JADX INFO: renamed from: a */
    private final C19978F9 f146695a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$a */
    /* JADX INFO: loaded from: classes.dex */
    class a extends SparseArray<AbstractC20245Q1.a> {
        a() {
            put(47, new c(C20417X.this.f146695a));
            put(66, new d(C20417X.this, C20417X.this.f146695a));
            put(89, new b(C20417X.this.f146695a));
            put(99, new e(C20417X.this.f146695a));
            put(105, new f(C20417X.this.f146695a));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$b */
    /* JADX INFO: loaded from: classes5.dex */
    static class b implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C19978F9 f146697a;

        b(C19978F9 c19978f9) {
            this.f146697a = c19978f9;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        private C20659g1 m131581a(@Nullable String str) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            return new C20659g1(str, zIsEmpty ? EnumC20605e1.UNKNOWN : EnumC20605e1.OK, zIsEmpty ? "no identifier saved in previous version" : null);
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            String strM130282k = this.f146697a.m130282k(null);
            String strM130286m = this.f146697a.m130286m(null);
            String strM130284l = this.f146697a.m130284l(null);
            String strM130267f = this.f146697a.m130267f((String) null);
            String strM130270g = this.f146697a.m130270g((String) null);
            String strM130277i = this.f146697a.m130277i((String) null);
            this.f146697a.m130262e(m131581a(strM130282k));
            this.f146697a.m130275i(m131581a(strM130286m));
            this.f146697a.m130259d(m131581a(strM130284l));
            this.f146697a.m130246a(m131581a(strM130267f));
            this.f146697a.m130252b(m131581a(strM130270g));
            this.f146697a.m130273h(m131581a(strM130277i));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$c */
    /* JADX INFO: loaded from: classes8.dex */
    static class c implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private C19978F9 f146698a;

        public c(C19978F9 c19978f9) {
            this.f146698a = c19978f9;
        }

        /* JADX INFO: renamed from: a */
        private boolean m131582a(String str, String str2) {
            return !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2);
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            C20996se c20996se = new C20996se(context);
            if (C20345U2.m131424b(c20996se.m132925g())) {
                return;
            }
            if (this.f146698a.m130286m(null) == null || this.f146698a.m130282k(null) == null) {
                String strM132922e = c20996se.m132922e(null);
                if (m131582a(strM132922e, this.f146698a.m130282k(null))) {
                    this.f146698a.m130295r(strM132922e);
                }
                String strM132924f = c20996se.m132924f(null);
                if (m131582a(strM132924f, this.f146698a.m130286m(null))) {
                    this.f146698a.m130297s(strM132924f);
                }
                String strM132919b = c20996se.m132919b(null);
                if (m131582a(strM132919b, this.f146698a.m130267f((String) null))) {
                    this.f146698a.m130287n(strM132919b);
                }
                String strM132920c = c20996se.m132920c(null);
                if (m131582a(strM132920c, this.f146698a.m130270g((String) null))) {
                    this.f146698a.m130289o(strM132920c);
                }
                String strM132921d = c20996se.m132921d(null);
                if (m131582a(strM132921d, this.f146698a.m130277i((String) null))) {
                    this.f146698a.m130292p(strM132921d);
                }
                long jM132918a = c20996se.m132918a(-1L);
                long jM130258d = this.f146698a.m130258d(-1L);
                if (jM132918a != -1 && jM130258d == -1) {
                    this.f146698a.m130272h(jM132918a);
                }
                this.f146698a.m130433c();
                c20996se.m132923f().m132884b();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$d */
    /* JADX INFO: loaded from: classes6.dex */
    private class d implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C19978F9 f146699a;

        public d(C20417X c20417x, C19978F9 c19978f9) {
            this.f146699a = c19978f9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f146699a.m130436e(new C21158ye("COOKIE_BROWSERS", null).m133433a());
            this.f146699a.m130436e(new C21158ye("BIND_ID_URL", null).m133433a());
            C20368V0.m131468a(context, "b_meta.dat");
            C20368V0.m131468a(context, "browsers.dat");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$e */
    /* JADX INFO: loaded from: classes13.dex */
    static class e implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C19978F9 f146700a;

        e(@NonNull C19978F9 c19978f9) {
            this.f146700a = c19978f9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f146700a.m130436e(new C21158ye("DEVICE_ID_POSSIBLE", null).m133433a()).m130433c();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X$f */
    /* JADX INFO: loaded from: classes14.dex */
    static class f implements AbstractC20245Q1.a {

        /* JADX INFO: renamed from: a */
        private final C19978F9 f146701a;

        f(@NonNull C19978F9 c19978f9) {
            this.f146701a = c19978f9;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1.a
        /* JADX INFO: renamed from: a */
        public void mo130330a(Context context) {
            this.f146701a.m130436e(new C21158ye("STARTUP_REQUEST_TIME", null).m133433a()).m130433c();
        }
    }

    public C20417X(@NonNull Context context) {
        this(new C19978F9(C20254Qa.m130989a(context).m131002d()));
    }

    @VisibleForTesting
    C20417X(C19978F9 c19978f9) {
        this.f146695a = c19978f9;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    protected int mo130327a(C21050ue c21050ue) {
        return (int) this.f146695a.m130251b(-1L);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    SparseArray<AbstractC20245Q1.a> mo130328a() {
        return new a();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20245Q1
    /* JADX INFO: renamed from: a */
    protected void mo130329a(C21050ue c21050ue, int i3) {
        this.f146695a.m130261e(i3);
        c21050ue.m133114g().m132884b();
    }
}
