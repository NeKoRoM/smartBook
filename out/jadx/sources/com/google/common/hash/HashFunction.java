package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@ElementTypesAreNonnullByDefault
public interface HashFunction {
    /* JADX INFO: renamed from: a */
    HashCode mo81400a(Object obj, Funnel funnel);

    /* JADX INFO: renamed from: b */
    int mo81420b();

    /* JADX INFO: renamed from: c */
    Hasher mo81394c();
}
