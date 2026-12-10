package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Funnel<T> extends Serializable {
    /* JADX INFO: renamed from: l */
    void mo81438l(Object obj, PrimitiveSink primitiveSink);
}
