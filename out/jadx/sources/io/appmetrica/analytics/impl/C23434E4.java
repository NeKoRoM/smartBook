package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E4 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23434E4 extends AbstractC23458F4 {
    public C23434E4(@NonNull C23543Ih c23543Ih) {
        super(c23543Ih);
    }

    /* JADX INFO: renamed from: a */
    public final void m144087a(@NonNull EnumC23871Wa enumC23871Wa, @NonNull List<AbstractC24188ig> list) {
        if (!AbstractC24442s9.f165697h.contains(enumC23871Wa)) {
            list.add(this.f163219a.f163404s);
        }
        if (AbstractC24442s9.f165691b.contains(enumC23871Wa)) {
            return;
        }
        list.add(this.f163219a.f163388c);
    }
}
