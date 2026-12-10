package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Qj */
/* JADX INFO: loaded from: classes12.dex */
public final class C23737Qj {

    /* JADX INFO: renamed from: a */
    public final String f163763a;

    /* JADX INFO: renamed from: b */
    public final C23617Lj f163764b;

    /* JADX INFO: renamed from: c */
    public final C23713Pj f163765c;

    /* JADX INFO: renamed from: d */
    public final IBinaryDataHelper f163766d;

    public C23737Qj(Context context, C23937Z4 c23937z4) {
        c23937z4.m144805a();
        this.f163763a = "session_extras";
        this.f163764b = new C23617Lj();
        this.f163765c = new C23713Pj();
        this.f163766d = C23939Z6.m144815a(context).m144816a(c23937z4);
    }

    /* JADX INFO: renamed from: a */
    public final Map m144497a() {
        try {
            byte[] bArr = this.f163766d.get(this.f163763a);
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    return this.f163764b.toModel(this.f163765c.toState(bArr));
                }
            }
        } catch (Throwable unused) {
        }
        C23617Lj c23617Lj = this.f163764b;
        this.f163765c.getClass();
        return c23617Lj.toModel(new C23665Nj());
    }
}
