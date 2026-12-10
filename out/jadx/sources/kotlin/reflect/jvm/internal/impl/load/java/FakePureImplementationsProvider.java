package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class FakePureImplementationsProvider {

    /* JADX INFO: renamed from: a */
    public static final FakePureImplementationsProvider f177316a;

    /* JADX INFO: renamed from: b */
    private static final Map f177317b;

    /* JADX INFO: renamed from: c */
    private static final Map f177318c;

    static {
        FakePureImplementationsProvider fakePureImplementationsProvider = new FakePureImplementationsProvider();
        f177316a = fakePureImplementationsProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f177317b = linkedHashMap;
        StandardClassIds standardClassIds = StandardClassIds.f178817a;
        fakePureImplementationsProvider.m153388c(standardClassIds.m155685l(), fakePureImplementationsProvider.m153387a("java.util.ArrayList", "java.util.LinkedList"));
        fakePureImplementationsProvider.m153388c(standardClassIds.m155687n(), fakePureImplementationsProvider.m153387a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        fakePureImplementationsProvider.m153388c(standardClassIds.m155686m(), fakePureImplementationsProvider.m153387a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        ClassId classIdM155619m = ClassId.m155619m(new FqName("java.util.function.Function"));
        Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(\"java.util.function.Function\"))");
        fakePureImplementationsProvider.m153388c(classIdM155619m, fakePureImplementationsProvider.m153387a("java.util.function.UnaryOperator"));
        ClassId classIdM155619m2 = ClassId.m155619m(new FqName("java.util.function.BiFunction"));
        Intrinsics.m151743i(classIdM155619m2, "topLevel(FqName(\"java.util.function.BiFunction\"))");
        fakePureImplementationsProvider.m153388c(classIdM155619m2, fakePureImplementationsProvider.m153387a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(TuplesKt.m150704a(((ClassId) entry.getKey()).m155620b(), ((ClassId) entry.getValue()).m155620b()));
        }
        f177318c = MapsKt.m151221z(arrayList);
    }

    private FakePureImplementationsProvider() {
    }

    /* JADX INFO: renamed from: a */
    private final List m153387a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ClassId.m155619m(new FqName(str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final void m153388c(ClassId classId, List list) {
        Map map = f177317b;
        for (Object obj : list) {
            map.put(obj, classId);
        }
    }

    /* JADX INFO: renamed from: b */
    public final FqName m153389b(FqName classFqName) {
        Intrinsics.m151744j(classFqName, "classFqName");
        return (FqName) f177318c.get(classFqName);
    }
}
