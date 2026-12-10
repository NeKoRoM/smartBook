package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {

    /* JADX INFO: renamed from: a */
    private final JavaClass f177555a;

    /* JADX INFO: renamed from: b */
    private final Function1 f177556b;

    /* JADX INFO: renamed from: c */
    private final Function1 f177557c;

    /* JADX INFO: renamed from: d */
    private final Map f177558d;

    /* JADX INFO: renamed from: e */
    private final Map f177559e;

    /* JADX INFO: renamed from: f */
    private final Map f177560f;

    public ClassDeclaredMemberIndex(JavaClass jClass, Function1 memberFilter) {
        Intrinsics.m151744j(jClass, "jClass");
        Intrinsics.m151744j(memberFilter, "memberFilter");
        this.f177555a = jClass;
        this.f177556b = memberFilter;
        Function1<JavaMethod, Boolean> function1 = new Function1<JavaMethod, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex$methodFilter$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(JavaMethod m2) {
                Intrinsics.m151744j(m2, "m");
                return Boolean.valueOf(((Boolean) this.f177561g.f177556b.invoke(m2)).booleanValue() && !JavaLoadingKt.m153893c(m2));
            }
        };
        this.f177557c = function1;
        Sequence sequenceR = SequencesKt.m157815r(CollectionsKt.m151120g0(jClass.mo153264u()), function1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceR) {
            Name name = ((JavaMethod) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f177558d = linkedHashMap;
        Sequence sequenceR2 = SequencesKt.m157815r(CollectionsKt.m151120g0(this.f177555a.getFields()), this.f177556b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequenceR2) {
            linkedHashMap2.put(((JavaField) obj2).getName(), obj2);
        }
        this.f177559e = linkedHashMap2;
        Collection collectionMo153245D = this.f177555a.mo153245D();
        Function1 function2 = this.f177556b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo153245D) {
            if (((Boolean) function2.invoke(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((JavaRecordComponent) obj4).getName(), obj4);
        }
        this.f177560f = linkedHashMap3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: a */
    public Set mo153639a() {
        Sequence sequenceR = SequencesKt.m157815r(CollectionsKt.m151120g0(this.f177555a.mo153264u()), this.f177557c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator f180295a = sequenceR.getF180295a();
        while (f180295a.hasNext()) {
            linkedHashSet.add(((JavaMethod) f180295a.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: b */
    public Set mo153640b() {
        return this.f177560f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: c */
    public JavaField mo153641c(Name name) {
        Intrinsics.m151744j(name, "name");
        return (JavaField) this.f177559e.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: d */
    public Set mo153642d() {
        Sequence sequenceR = SequencesKt.m157815r(CollectionsKt.m151120g0(this.f177555a.getFields()), this.f177556b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator f180295a = sequenceR.getF180295a();
        while (f180295a.hasNext()) {
            linkedHashSet.add(((JavaField) f180295a.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: e */
    public Collection mo153643e(Name name) {
        Intrinsics.m151744j(name, "name");
        List listN = (List) this.f177558d.get(name);
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        return listN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* JADX INFO: renamed from: f */
    public JavaRecordComponent mo153644f(Name name) {
        Intrinsics.m151744j(name, "name");
        return (JavaRecordComponent) this.f177560f.get(name);
    }
}
