package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import java.util.Comparator;

/* JADX INFO: renamed from: com.applovin.impl.vg */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5205vg implements Comparator {
    protected AbstractC5205vg() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5205vg m53166a() {
        return C5352zf.f60902a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5205vg m53167a(Comparator comparator) {
        return comparator instanceof AbstractC5205vg ? (AbstractC5205vg) comparator : new C5266x3(comparator);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4283db m53168a(Iterable iterable) {
        return AbstractC4283db.m47265a((Comparator) this, iterable);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC5205vg m53169a(Function function) {
        return new C4898r2(function, this);
    }

    /* JADX INFO: renamed from: b */
    AbstractC5205vg m53170b() {
        return m53169a(AbstractC5164uc.m52910a());
    }

    /* JADX INFO: renamed from: c */
    public AbstractC5205vg mo53171c() {
        return new C5318yi(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
