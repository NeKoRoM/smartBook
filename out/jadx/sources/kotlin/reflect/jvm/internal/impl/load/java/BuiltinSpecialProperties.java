package kotlin.reflect.jvm.internal.impl.load.java;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class BuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final BuiltinSpecialProperties f177306a = new BuiltinSpecialProperties();

    /* JADX INFO: renamed from: b */
    private static final Map f177307b;

    /* JADX INFO: renamed from: c */
    private static final Map f177308c;

    /* JADX INFO: renamed from: d */
    private static final Set f177309d;

    /* JADX INFO: renamed from: e */
    private static final Set f177310e;

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.FqNames.f176571s;
        Pair pairM150704a = TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153373d(fqNameUnsafe, "name"), Name.m155663g("name"));
        Pair pairM150704a2 = TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153373d(fqNameUnsafe, MediationMetaData.KEY_ORDINAL), Name.m155663g(MediationMetaData.KEY_ORDINAL));
        Pair pairM150704a3 = TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153372c(StandardNames.FqNames.f176530V, "size"), Name.m155663g("size"));
        FqName fqName = StandardNames.FqNames.f176534Z;
        Map mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153372c(fqName, "size"), Name.m155663g("size")), TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153373d(StandardNames.FqNames.f176547g, "length"), Name.m155663g("length")), TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153372c(fqName, "keys"), Name.m155663g("keySet")), TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153372c(fqName, "values"), Name.m155663g("values")), TuplesKt.m150704a(BuiltinSpecialPropertiesKt.m153372c(fqName, "entries"), Name.m155663g("entrySet")));
        f177307b = mapO;
        Set<Map.Entry> setEntrySet = mapO.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.m151055y(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((FqName) entry.getKey()).m155636g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            Name name = (Name) pair.m150682f();
            Object arrayList2 = linkedHashMap.get(name);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name, arrayList2);
            }
            ((List) arrayList2).add((Name) pair.m150681e());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.m151130l0((Iterable) entry2.getValue()));
        }
        f177308c = linkedHashMap2;
        Set setKeySet = f177307b.keySet();
        f177309d = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((FqName) it.next()).m155636g());
        }
        f177310e = CollectionsKt.m151147t1(arrayList3);
    }

    private BuiltinSpecialProperties() {
    }

    /* JADX INFO: renamed from: a */
    public final Map m153366a() {
        return f177307b;
    }

    /* JADX INFO: renamed from: b */
    public final List m153367b(Name name1) {
        Intrinsics.m151744j(name1, "name1");
        List list = (List) f177308c.get(name1);
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: c */
    public final Set m153368c() {
        return f177309d;
    }

    /* JADX INFO: renamed from: d */
    public final Set m153369d() {
        return f177310e;
    }
}
