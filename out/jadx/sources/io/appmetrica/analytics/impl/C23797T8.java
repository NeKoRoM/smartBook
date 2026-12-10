package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23797T8 extends AbstractC23821U8 {

    /* JADX INFO: renamed from: a */
    public final List f163874a;

    public C23797T8(List<Object> list) {
        this.f163874a = CollectionUtils.unmodifiableListCopy(list);
    }

    /* JADX INFO: renamed from: a */
    public final List<Object> m144621a() {
        return this.f163874a;
    }
}
