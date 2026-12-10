package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ad */
/* JADX INFO: loaded from: classes3.dex */
class C19857Ad implements InterfaceC20860nd {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f144803a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C20262Qi f144804b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private volatile C20355Uc f144805c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19877B8 f144806d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C19852A8 f144807e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20216Om f144808f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20207Od f144809g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C21089w f144810h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C21089w.c f144811i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final InterfaceExecutorC21005sn f144812j;

    /* JADX INFO: renamed from: k */
    private boolean f144813k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ad$a */
    class a implements C21089w.c {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C21089w.c
        @AnyThread
        /* JADX INFO: renamed from: a */
        public void mo130036a() {
            C19857Ad.this.f144813k = true;
            C19857Ad.this.m130032b();
        }
    }

    public C19857Ad(@NonNull Context context, @NonNull C20262Qi c20262Qi, @Nullable C20355Uc c20355Uc, @NonNull C19877B8 c19877b8, @NonNull C19852A8 c19852a8, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(context, c20262Qi, c20355Uc, c19877b8, c19852a8, interfaceExecutorC21005sn, new C20191Nm(), new C20207Od(), C20219P0.m130902i().m130903a());
    }

    @VisibleForTesting
    C19857Ad(@NonNull Context context, @NonNull C20262Qi c20262Qi, @Nullable C20355Uc c20355Uc, @NonNull C19877B8 c19877b8, @NonNull C19852A8 c19852a8, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20207Od c20207Od, @NonNull C21089w c21089w) {
        this.f144813k = false;
        this.f144803a = context;
        this.f144805c = c20355Uc;
        this.f144804b = c20262Qi;
        this.f144806d = c19877b8;
        this.f144807e = c19852a8;
        this.f144812j = interfaceExecutorC21005sn;
        this.f144808f = interfaceC20216Om;
        this.f144809g = c20207Od;
        this.f144810h = c21089w;
        this.f144811i = new a();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    private boolean m130031a(AbstractC20963r8 abstractC20963r8) {
        if (this.f144805c != null) {
            C20355Uc c20355Uc = this.f144805c;
            if (c20355Uc != null) {
                if (abstractC20963r8.m132875c() < c20355Uc.f146399c) {
                }
                return true;
            }
            C20355Uc c20355Uc2 = this.f144805c;
            if (c20355Uc2 != null) {
                if (this.f144808f.mo130849a() - abstractC20963r8.m132873b() > c20355Uc2.f146401e) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    /* JADX INFO: renamed from: b */
    public void m130032b() {
        C20269R1 c20269r1M130915l = C20219P0.m130902i().m130915l();
        C20355Uc c20355Uc = this.f144805c;
        if (c20355Uc == null || c20269r1M130915l == null) {
            return;
        }
        c20269r1M130915l.m131141b(this.f144809g.m130874a(this.f144803a, this.f144804b, c20355Uc, this));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20860nd
    @AnyThread
    /* JADX INFO: renamed from: a */
    public void mo130033a() {
        boolean zM130031a = m130031a(this.f144806d);
        boolean zM130031a2 = m130031a(this.f144807e);
        if (zM130031a || zM130031a2) {
            if (this.f144813k) {
                m130032b();
            } else {
                this.f144810h.m133299a(C21089w.f149096c, this.f144812j, this.f144811i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130034a(@NonNull C20262Qi c20262Qi) {
        this.f144804b = c20262Qi;
    }

    /* JADX INFO: renamed from: a */
    public void m130035a(@Nullable C20355Uc c20355Uc) {
        this.f144805c = c20355Uc;
    }
}
