package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.errorprone.annotations.DoNotMock;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Escaper {

    /* JADX INFO: renamed from: a */
    private final Function f87489a = new Function() { // from class: com.google.common.escape.a
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return this.f87499b.mo81226a((String) obj);
        }
    };

    protected Escaper() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo81226a(String str);
}
