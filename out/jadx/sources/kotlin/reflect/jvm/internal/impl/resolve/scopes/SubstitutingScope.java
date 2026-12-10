package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SubstitutingScope implements MemberScope {

    /* JADX INFO: renamed from: b */
    private final MemberScope f179357b;

    /* JADX INFO: renamed from: c */
    private final Lazy f179358c;

    /* JADX INFO: renamed from: d */
    private final TypeSubstitutor f179359d;

    /* JADX INFO: renamed from: e */
    private Map f179360e;

    /* JADX INFO: renamed from: f */
    private final Lazy f179361f;

    public SubstitutingScope(MemberScope workerScope, final TypeSubstitutor givenSubstitutor) {
        Intrinsics.m151744j(workerScope, "workerScope");
        Intrinsics.m151744j(givenSubstitutor, "givenSubstitutor");
        this.f179357b = workerScope;
        this.f179358c = LazyKt.m150666b(new Function0<TypeSubstitutor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope$substitutor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TypeSubstitutor invoke() {
                return givenSubstitutor.m157376j().m157353c();
            }
        });
        TypeSubstitution typeSubstitutionM157376j = givenSubstitutor.m157376j();
        Intrinsics.m151743i(typeSubstitutionM157376j, "givenSubstitutor.substitution");
        this.f179359d = CapturedTypeConstructorKt.m156553f(typeSubstitutionM157376j, false, 1, null).m157353c();
        this.f179361f = LazyKt.m150666b(new Function0<Collection<? extends DeclarationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope$_allDescriptors$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                SubstitutingScope substitutingScope = this.f179362g;
                return substitutingScope.m156721k(ResolutionScope.DefaultImpls.m156711a(substitutingScope.f179357b, null, null, 3, null));
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private final Collection m156720j() {
        return (Collection) this.f179361f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final Collection m156721k(Collection collection) {
        if (this.f179359d.m157377k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM157701g = CollectionsKt.m157701g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM157701g.add(m156722l((DeclarationDescriptor) it.next()));
        }
        return linkedHashSetM157701g;
    }

    /* JADX INFO: renamed from: l */
    private final DeclarationDescriptor m156722l(DeclarationDescriptor declarationDescriptor) {
        if (this.f179359d.m157377k()) {
            return declarationDescriptor;
        }
        if (this.f179360e == null) {
            this.f179360e = new HashMap();
        }
        Map map = this.f179360e;
        Intrinsics.m151741g(map);
        Object objMo152680c = map.get(declarationDescriptor);
        if (objMo152680c == null) {
            if (!(declarationDescriptor instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + declarationDescriptor).toString());
            }
            objMo152680c = ((Substitutable) declarationDescriptor).mo152680c(this.f179359d);
            if (objMo152680c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + declarationDescriptor + " substitution fails");
            }
            map.put(declarationDescriptor, objMo152680c);
        }
        DeclarationDescriptor declarationDescriptor2 = (DeclarationDescriptor) objMo152680c;
        Intrinsics.m151742h(declarationDescriptor2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return declarationDescriptor2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        return this.f179357b.mo152942a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return m156721k(this.f179357b.mo152943b(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return m156721k(this.f179357b.mo152944c(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        return this.f179357b.mo152945d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return this.f179357b.mo152946e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        ClassifierDescriptor classifierDescriptorMo153651f = this.f179357b.mo153651f(name, location);
        if (classifierDescriptorMo153651f != null) {
            return (ClassifierDescriptor) m156722l(classifierDescriptorMo153651f);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return m156720j();
    }
}
