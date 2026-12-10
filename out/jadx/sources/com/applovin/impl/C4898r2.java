package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: renamed from: com.applovin.impl.r2 */
/* JADX INFO: loaded from: classes11.dex */
final class C4898r2 extends AbstractC5205vg implements Serializable {

    /* JADX INFO: renamed from: a */
    final Function f57655a;

    /* JADX INFO: renamed from: b */
    final AbstractC5205vg f57656b;

    C4898r2(Function function, AbstractC5205vg abstractC5205vg) {
        this.f57655a = (Function) Preconditions.checkNotNull(function);
        this.f57656b = (AbstractC5205vg) Preconditions.checkNotNull(abstractC5205vg);
    }

    @Override // com.applovin.impl.AbstractC5205vg, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f57656b.compare(this.f57655a.apply(obj), this.f57655a.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4898r2)) {
            return false;
        }
        C4898r2 c4898r2 = (C4898r2) obj;
        return this.f57655a.equals(c4898r2.f57655a) && this.f57656b.equals(c4898r2.f57656b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f57655a, this.f57656b);
    }

    public String toString() {
        return this.f57656b + ".onResultOf(" + this.f57655a + ")";
    }
}
