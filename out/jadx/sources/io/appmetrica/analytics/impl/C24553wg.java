package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wg */
/* JADX INFO: loaded from: classes13.dex */
public final class C24553wg extends AbstractC24188ig {
    public C24553wg(@NotNull C24123g5 c24123g5) {
        super(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NotNull C23794T5 c23794t5) {
        C23497Gj c23497GjM145153b;
        C23880Wj c23880Wj;
        C24181i9 c24181i9 = this.f165063a.f164851o;
        C23832Uj c23832Uj = c24181i9.f165040c;
        if (c23832Uj.f163929h == 0) {
            c23497GjM145153b = c23832Uj.f163926e.m145153b();
            if (c23497GjM145153b != null && c23497GjM145153b.m144203a(c23794t5.f163866i) && (c23497GjM145153b = c23832Uj.f163927f.m145153b()) != null && c23497GjM145153b.m144203a(c23794t5.f163866i)) {
                c23497GjM145153b = null;
            }
        } else {
            c23497GjM145153b = c23832Uj.f163928g;
        }
        if (c23497GjM145153b != null) {
            c23880Wj = new C23880Wj();
            c23880Wj.f164086a = c23497GjM145153b.f163289d;
            long andIncrement = c23497GjM145153b.f163291f.getAndIncrement();
            C23904Xj c23904Xj = c23497GjM145153b.f163287b;
            c23904Xj.m144737a(C23904Xj.f164154g, Long.valueOf(c23497GjM145153b.f163291f.get()));
            c23904Xj.m144739b();
            c23880Wj.f164087b = andIncrement;
            c23880Wj.f164088c = TimeUnit.MILLISECONDS.toSeconds(c23497GjM145153b.f163295j);
            c23880Wj.f164089d = c23497GjM145153b.f163288c.f163464a;
        } else {
            long j3 = c23794t5.f163867j;
            long jM144630a = c23832Uj.f163923b.m144630a();
            C23604L6 c23604l6 = c23832Uj.f163922a.f164842f;
            EnumC23928Yj enumC23928Yj = EnumC23928Yj.BACKGROUND;
            c23604l6.m144337a(jM144630a, enumC23928Yj, j3);
            C23880Wj c23880Wj2 = new C23880Wj();
            c23880Wj2.f164086a = jM144630a;
            c23880Wj2.f164089d = enumC23928Yj;
            c23880Wj2.f164087b = 0L;
            c23880Wj2.f164088c = 0L;
            c23880Wj = c23880Wj2;
        }
        c24181i9.m145325a(c23794t5, c23880Wj);
        return true;
    }
}
