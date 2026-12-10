package androidx.work.impl.model;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.model.c */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3691c {
    /* JADX INFO: renamed from: a */
    public static void m42431a(WorkTagDao workTagDao, String id, Set tags) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(tags, "tags");
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            workTagDao.mo42413c(new WorkTag((String) it.next(), id));
        }
    }
}
