package kotlin.reflect.full;

import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* JADX INFO: loaded from: classes12.dex */
class KClasses$$Lambda$1 implements DFS.Neighbors {

    /* JADX INFO: renamed from: a */
    private final KProperty1 f176122a;

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    /* JADX INFO: renamed from: a */
    public Iterable mo151978a(Object obj) {
        return KClasses.m151977m(this.f176122a, (KClass) obj);
    }
}
