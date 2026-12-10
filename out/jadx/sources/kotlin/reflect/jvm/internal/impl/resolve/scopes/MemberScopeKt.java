package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MemberScopeKt {
    /* JADX INFO: renamed from: a */
    public static final Set m156710a(Iterable iterable) {
        Intrinsics.m151744j(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setMo152946e = ((MemberScope) it.next()).mo152946e();
            if (setMo152946e == null) {
                return null;
            }
            CollectionsKt.m151060E(hashSet, setMo152946e);
        }
        return hashSet;
    }
}
