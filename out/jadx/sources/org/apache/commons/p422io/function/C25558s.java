package org.apache.commons.p422io.function;

import java.io.IOException;
import java.util.function.BiFunction;
import org.apache.commons.p422io.IOIndexedException;

/* JADX INFO: renamed from: org.apache.commons.io.function.s */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class C25558s implements BiFunction {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return new IOIndexedException(((Integer) obj).intValue(), (IOException) obj2);
    }
}
