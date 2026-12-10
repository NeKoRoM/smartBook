package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pm */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23716Pm {
    /* JADX INFO: renamed from: a */
    public static final C23644Mm m144482a(Throwable th, C23788T c23788t, List list, String str, Boolean bool) {
        ArrayList arrayList = null;
        C23402Cm c23402CmM144084a = th != null ? AbstractC23427Dm.m144084a(th, 1, 0) : null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C23450Ek((StackTraceElement) it.next()));
            }
        }
        return new C23644Mm(c23402CmM144084a, c23788t, arrayList, null, null, null, str, bool);
    }
}
