package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CompanionObjectMapping {

    /* JADX INFO: renamed from: a */
    public static final CompanionObjectMapping f176419a = new CompanionObjectMapping();

    /* JADX INFO: renamed from: b */
    private static final Set f176420b;

    static {
        Set set = PrimitiveType.f176439h;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(StandardNames.m152480c((PrimitiveType) it.next()));
        }
        FqName fqNameM155652l = StandardNames.FqNames.f176549h.m155652l();
        Intrinsics.m151743i(fqNameM155652l, "string.toSafe()");
        List listU0 = CollectionsKt.m151107U0(arrayList, fqNameM155652l);
        FqName fqNameM155652l2 = StandardNames.FqNames.f176553j.m155652l();
        Intrinsics.m151743i(fqNameM155652l2, "_boolean.toSafe()");
        List listU1 = CollectionsKt.m151107U0(listU0, fqNameM155652l2);
        FqName fqNameM155652l3 = StandardNames.FqNames.f176571s.m155652l();
        Intrinsics.m151743i(fqNameM155652l3, "_enum.toSafe()");
        List listU2 = CollectionsKt.m151107U0(listU1, fqNameM155652l3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listU2.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(ClassId.m155619m((FqName) it2.next()));
        }
        f176420b = linkedHashSet;
    }

    private CompanionObjectMapping() {
    }

    /* JADX INFO: renamed from: a */
    public final Set m152351a() {
        return f176420b;
    }

    /* JADX INFO: renamed from: b */
    public final Set m152352b() {
        return f176420b;
    }
}
