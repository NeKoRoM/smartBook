package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker {

    /* JADX INFO: renamed from: a */
    private KotlinType f179792a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f179793b;

    /* JADX INFO: renamed from: c */
    private final int f179794c;

    public IntersectionTypeConstructor(Collection typesToIntersect) {
        Intrinsics.m151744j(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f179793b = linkedHashSet;
        this.f179794c = linkedHashSet.hashCode();
    }

    private IntersectionTypeConstructor(Collection collection, KotlinType kotlinType) {
        this(collection);
        this.f179792a = kotlinType;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ String m157208k(IntersectionTypeConstructor intersectionTypeConstructor, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function1 = new Function1<KotlinType, String>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(KotlinType it) {
                    Intrinsics.m151744j(it, "it");
                    return it.toString();
                }
            };
        }
        return intersectionTypeConstructor.m157212j(function1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: d */
    public ClassifierDescriptor mo152538d() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo152539e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return Intrinsics.m151739e(this.f179793b, ((IntersectionTypeConstructor) obj).f179793b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final MemberScope m157209f() {
        return TypeIntersectionScope.f179364d.m156726a("member scope for intersection type", this.f179793b);
    }

    /* JADX INFO: renamed from: g */
    public final SimpleType m157210g() {
        return KotlinTypeFactory.m157231l(TypeAttributes.f179844c.m157306h(), this, CollectionsKt.m151042n(), false, m157209f(), new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$createType$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this.f179795g.mo152895a(kotlinTypeRefiner).m157210g();
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType m157211h() {
        return this.f179792a;
    }

    public int hashCode() {
        return this.f179794c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: i */
    public Collection mo152897i() {
        return this.f179793b;
    }

    /* JADX INFO: renamed from: j */
    public final String m157212j(final Function1 getProperTypeRelatedToStringify) {
        Intrinsics.m151744j(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt.m151091E0(CollectionsKt.m151116d1(this.f179793b, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                KotlinType it = (KotlinType) obj;
                Function1 function1 = getProperTypeRelatedToStringify;
                Intrinsics.m151743i(it, "it");
                String string = function1.invoke(it).toString();
                KotlinType it2 = (KotlinType) obj2;
                Function1 function2 = getProperTypeRelatedToStringify;
                Intrinsics.m151743i(it2, "it");
                return ComparisonsKt.m151394d(string, function2.invoke(it2).toString());
            }
        }), " & ", "{", "}", 0, null, new Function1<KotlinType, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(KotlinType it) {
                Function1 function1 = getProperTypeRelatedToStringify;
                Intrinsics.m151743i(it, "it");
                return function1.invoke(it).toString();
            }
        }, 24, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection collectionMo152897i = mo152897i();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo152897i, 10));
        Iterator it = collectionMo152897i.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).mo157098T0(kotlinTypeRefiner));
            z2 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorM157214m = null;
        if (z2) {
            KotlinType kotlinTypeM157211h = m157211h();
            intersectionTypeConstructorM157214m = new IntersectionTypeConstructor(arrayList).m157214m(kotlinTypeM157211h != null ? kotlinTypeM157211h.mo157098T0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorM157214m == null ? this : intersectionTypeConstructorM157214m;
    }

    /* JADX INFO: renamed from: m */
    public final IntersectionTypeConstructor m157214m(KotlinType kotlinType) {
        return new IntersectionTypeConstructor(this.f179793b, kotlinType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152898o() {
        KotlinBuiltIns kotlinBuiltInsMo152898o = ((KotlinType) this.f179793b.iterator().next()).mo156539J0().mo152898o();
        Intrinsics.m151743i(kotlinBuiltInsMo152898o, "intersectedTypes.iterato…xt().constructor.builtIns");
        return kotlinBuiltInsMo152898o;
    }

    public String toString() {
        return m157208k(this, null, 1, null);
    }
}
