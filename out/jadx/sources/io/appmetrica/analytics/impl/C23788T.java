package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T */
/* JADX INFO: loaded from: classes11.dex */
public final class C23788T {

    /* JADX INFO: renamed from: a */
    public final C24455sm f163849a;

    /* JADX INFO: renamed from: b */
    public final List f163850b;

    /* JADX INFO: renamed from: c */
    public final String f163851c;

    public C23788T(C24455sm c24455sm, ArrayList arrayList, String str) {
        this.f163849a = c24455sm;
        this.f163850b = arrayList == null ? Collections.emptyList() : CollectionUtils.unmodifiableListCopy(arrayList);
        this.f163851c = str;
    }
}
