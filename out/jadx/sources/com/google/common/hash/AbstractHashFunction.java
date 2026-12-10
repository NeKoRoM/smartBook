package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class AbstractHashFunction implements HashFunction {
    AbstractHashFunction() {
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: a */
    public HashCode mo81400a(Object obj, Funnel funnel) {
        return mo81394c().mo81399k(obj, funnel).mo81396c();
    }
}
