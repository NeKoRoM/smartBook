package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    private final JavaClass f177689n;

    /* JADX INFO: renamed from: o */
    private final JavaClassDescriptor f177690o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(LazyJavaResolverContext c3, JavaClass jClass, JavaClassDescriptor ownerDescriptor) {
        super(c3);
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(jClass, "jClass");
        Intrinsics.m151744j(ownerDescriptor, "ownerDescriptor");
        this.f177689n = jClass;
        this.f177690o = ownerDescriptor;
    }

    /* JADX INFO: renamed from: O */
    private final Set m153821O(final ClassDescriptor classDescriptor, final Set set, final Function1 function1) {
        DFS.m157703b(CollectionsKt.m151033e(classDescriptor), new DFS.Neighbors() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$$Lambda$0
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            /* JADX INFO: renamed from: a */
            public Iterable mo151978a(Object obj) {
                return LazyJavaStaticClassScope.m153822P((ClassDescriptor) obj);
            }
        }, new DFS.AbstractNodeHandler<ClassDescriptor, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ Object mo152646a() {
                m153832e();
                return Unit.f175455a;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo151979b(ClassDescriptor current) {
                Intrinsics.m151744j(current, "current");
                if (current == classDescriptor) {
                    return true;
                }
                MemberScope memberScopeMo152532r0 = current.mo152532r0();
                Intrinsics.m151743i(memberScopeMo152532r0, "current.staticScope");
                if (!(memberScopeMo152532r0 instanceof LazyJavaStaticScope)) {
                    return true;
                }
                set.addAll((Collection) function1.invoke(memberScopeMo152532r0));
                return false;
            }

            /* JADX INFO: renamed from: e */
            public void m153832e() {
            }
        });
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Iterable m153822P(ClassDescriptor classDescriptor) {
        Collection collectionMo152897i = classDescriptor.mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "it.typeConstructor.supertypes");
        return SequencesKt.m157811n(SequencesKt.m157798F(CollectionsKt.m151120g0(collectionMo152897i), new Function1<KotlinType, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(KotlinType kotlinType) {
                ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
                if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
                    return (ClassDescriptor) classifierDescriptorMo152538d;
                }
                return null;
            }
        }));
    }

    /* JADX INFO: renamed from: R */
    private final PropertyDescriptor m153823R(PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor.getKind().m152673a()) {
            return propertyDescriptor;
        }
        Collection collectionMo152667e = propertyDescriptor.mo152667e();
        Intrinsics.m151743i(collectionMo152667e, "this.overriddenDescriptors");
        Collection<PropertyDescriptor> collection = collectionMo152667e;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        for (PropertyDescriptor it : collection) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(m153823R(it));
        }
        return (PropertyDescriptor) CollectionsKt.m151111Y0(CollectionsKt.m151130l0(arrayList));
    }

    /* JADX INFO: renamed from: S */
    private final Set m153824S(Name name, ClassDescriptor classDescriptor) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM153574b = UtilKt.m153574b(classDescriptor);
        return lazyJavaStaticClassScopeM153574b == null ? SetsKt.m151242e() : CollectionsKt.m151147t1(lazyJavaStaticClassScopeM153574b.mo152943b(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo153740p() {
        return new ClassDeclaredMemberIndex(this.f177689n, new Function1<JavaMember, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computeMemberIndex$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(JavaMember it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it.mo153260l());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public JavaClassDescriptor mo153731C() {
        return this.f177690o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: l */
    protected Set mo153737l(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: n */
    protected Set mo153738n(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Set setS1 = CollectionsKt.m151145s1(((DeclaredMemberIndex) m153799y().invoke()).mo153639a());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM153574b = UtilKt.m153574b(mo153731C());
        Set setMo152942a = lazyJavaStaticClassScopeM153574b != null ? lazyJavaStaticClassScopeM153574b.mo152942a() : null;
        if (setMo152942a == null) {
            setMo152942a = SetsKt.m151242e();
        }
        setS1.addAll(setMo152942a);
        if (this.f177689n.mo153248I()) {
            setS1.addAll(CollectionsKt.m151045q(StandardNames.f176477f, StandardNames.f176475d));
        }
        setS1.addAll(m153798w().m153622a().m153608w().mo156643d(m153798w(), mo153731C()));
        return setS1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: o */
    protected void mo153739o(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
        m153798w().m153622a().m153608w().mo156644e(m153798w(), mo153731C(), name, result);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: r */
    protected void mo153741r(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
        Collection collectionM153519e = DescriptorResolverUtils.m153519e(name, m153824S(name, mo153731C()), result, mo153731C(), m153798w().m153622a().m153588c(), m153798w().m153622a().m153596k().mo157521b());
        Intrinsics.m151743i(collectionM153519e, "resolveOverridesForStati…rridingUtil\n            )");
        result.addAll(collectionM153519e);
        if (this.f177689n.mo153248I()) {
            if (Intrinsics.m151739e(name, StandardNames.f176477f)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM156328g = DescriptorFactory.m156328g(mo153731C());
                Intrinsics.m151743i(simpleFunctionDescriptorM156328g, "createEnumValueOfMethod(ownerDescriptor)");
                result.add(simpleFunctionDescriptorM156328g);
            } else if (Intrinsics.m151739e(name, StandardNames.f176475d)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM156329h = DescriptorFactory.m156329h(mo153731C());
                Intrinsics.m151743i(simpleFunctionDescriptorM156329h, "createEnumValuesMethod(ownerDescriptor)");
                result.add(simpleFunctionDescriptorM156329h);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticScope, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: s */
    protected void mo153742s(final Name name, Collection result) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(result, "result");
        Set setM153821O = m153821O(mo153731C(), new LinkedHashSet(), new Function1<MemberScope, Collection<? extends PropertyDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computeNonDeclaredProperties$propertiesFromSupertypes$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(MemberScope it) {
                Intrinsics.m151744j(it, "it");
                return it.mo152944c(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            }
        });
        if (result.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM153821O) {
                PropertyDescriptor propertyDescriptorM153823R = m153823R((PropertyDescriptor) obj);
                Object arrayList = linkedHashMap.get(propertyDescriptorM153823R);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(propertyDescriptorM153823R, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM153519e = DescriptorResolverUtils.m153519e(name, (Collection) ((Map.Entry) it.next()).getValue(), result, mo153731C(), m153798w().m153622a().m153588c(), m153798w().m153622a().m153596k().mo157521b());
                Intrinsics.m151743i(collectionM153519e, "resolveOverridesForStati…ingUtil\n                )");
                CollectionsKt.m151060E(arrayList2, collectionM153519e);
            }
            result.addAll(arrayList2);
        } else {
            Collection collectionM153519e2 = DescriptorResolverUtils.m153519e(name, setM153821O, result, mo153731C(), m153798w().m153622a().m153588c(), m153798w().m153622a().m153596k().mo157521b());
            Intrinsics.m151743i(collectionM153519e2, "resolveOverridesForStati…ingUtil\n                )");
            result.addAll(collectionM153519e2);
        }
        if (this.f177689n.mo153248I() && Intrinsics.m151739e(name, StandardNames.f176476e)) {
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(result, DescriptorFactory.m156327f(mo153731C()));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: t */
    protected Set mo153743t(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Set setS1 = CollectionsKt.m151145s1(((DeclaredMemberIndex) m153799y().invoke()).mo153642d());
        m153821O(mo153731C(), setS1, new Function1<MemberScope, Collection<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$computePropertyNames$1$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(MemberScope it) {
                Intrinsics.m151744j(it, "it");
                return it.mo152945d();
            }
        });
        if (this.f177689n.mo153248I()) {
            setS1.add(StandardNames.f176476e);
        }
        return setS1;
    }
}
