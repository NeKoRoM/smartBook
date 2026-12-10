package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class StandardClassIdsKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f178869a;

    /* JADX INFO: renamed from: b */
    private static final FqName f178870b;

    static {
        FqName fqName = new FqName("java.lang");
        f178869a = fqName;
        FqName fqNameM155632c = fqName.m155632c(Name.m155663g("annotation"));
        Intrinsics.m151743i(fqNameM155632c, "JAVA_LANG_PACKAGE.child(…identifier(\"annotation\"))");
        f178870b = fqNameM155632c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final ClassId m155698k(String str) {
        return new ClassId(StandardClassIds.f178817a.m155675b(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final ClassId m155699l(String str) {
        return new ClassId(StandardClassIds.f178817a.m155679f(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final ClassId m155700m(String str) {
        return new ClassId(StandardClassIds.f178817a.m155676c(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final ClassId m155701n(String str) {
        return new ClassId(StandardClassIds.f178817a.m155677d(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final ClassId m155702o(String str) {
        return new ClassId(StandardClassIds.f178817a.m155678e(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Map m155703p(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pairM150704a = TuplesKt.m150704a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final ClassId m155704q(Name name) {
        StandardClassIds standardClassIds = StandardClassIds.f178817a;
        return new ClassId(standardClassIds.m155674a().m155624h(), Name.m155663g(name.m155668d() + standardClassIds.m155674a().m155626j().m155668d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final ClassId m155705r(String str) {
        return new ClassId(StandardClassIds.f178817a.m155680g(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final ClassId m155706s(String str) {
        return new ClassId(StandardClassIds.f178817a.m155681h(), Name.m155663g(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final ClassId m155707t(ClassId classId) {
        return new ClassId(StandardClassIds.f178817a.m155679f(), Name.m155663g('U' + classId.m155626j().m155668d()));
    }
}
