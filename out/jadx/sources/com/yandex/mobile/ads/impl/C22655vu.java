package com.yandex.mobile.ads.impl;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vu */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C22655vu<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return ComparisonsKt.m151394d(((C21502du) t2).m135568e(), ((C21502du) t3).m135568e());
    }
}
