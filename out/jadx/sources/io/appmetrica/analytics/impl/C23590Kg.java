package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Kg */
/* JADX INFO: loaded from: classes4.dex */
public final class C23590Kg extends AbstractC24188ig {
    public C23590Kg(C24123g5 c24123g5) {
        super(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        this.f165063a.f164853q.m145614b();
        C23832Uj c23832Uj = this.f165063a.f164847k;
        synchronized (c23832Uj) {
            try {
                C23497Gj c23497GjM144643b = c23832Uj.m144643b(c23794t5);
                if (c23497GjM144643b.f163292g) {
                    c23497GjM144643b.f163292g = false;
                    C23904Xj c23904Xj = c23497GjM144643b.f163287b;
                    c23904Xj.m144737a(C23904Xj.f164156i, Boolean.FALSE);
                    c23904Xj.m144739b();
                }
                if (c23832Uj.f163929h != 1) {
                    c23832Uj.m144642a(c23832Uj.f163928g, c23794t5);
                }
                c23832Uj.f163929h = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }
}
