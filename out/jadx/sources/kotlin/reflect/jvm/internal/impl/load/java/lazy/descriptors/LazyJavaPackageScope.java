package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class LazyJavaPackageScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n */
    private final JavaPackage f177640n;

    /* JADX INFO: renamed from: o */
    private final LazyJavaPackageFragment f177641o;

    /* JADX INFO: renamed from: p */
    private final NullableLazyValue f177642p;

    /* JADX INFO: renamed from: q */
    private final MemoizedFunctionToNullable f177643q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    static final class FindClassRequest {

        /* JADX INFO: renamed from: a */
        private final Name f177644a;

        /* JADX INFO: renamed from: b */
        private final JavaClass f177645b;

        public FindClassRequest(Name name, JavaClass javaClass) {
            Intrinsics.m151744j(name, "name");
            this.f177644a = name;
            this.f177645b = javaClass;
        }

        /* JADX INFO: renamed from: a */
        public final JavaClass m153775a() {
            return this.f177645b;
        }

        /* JADX INFO: renamed from: b */
        public final Name m153776b() {
            return this.f177644a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof FindClassRequest) && Intrinsics.m151739e(this.f177644a, ((FindClassRequest) obj).f177644a);
        }

        public int hashCode() {
            return this.f177644a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static abstract class KotlinClassLookupResult {

        /* JADX INFO: loaded from: classes3.dex */
        public static final class Found extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a */
            private final ClassDescriptor f177646a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Found(ClassDescriptor descriptor) {
                super(null);
                Intrinsics.m151744j(descriptor, "descriptor");
                this.f177646a = descriptor;
            }

            /* JADX INFO: renamed from: a */
            public final ClassDescriptor m153777a() {
                return this.f177646a;
            }
        }

        public static final class NotFound extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a */
            public static final NotFound f177647a = new NotFound();

            private NotFound() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        public static final class SyntheticClass extends KotlinClassLookupResult {

            /* JADX INFO: renamed from: a */
            public static final SyntheticClass f177648a = new SyntheticClass();

            private SyntheticClass() {
                super(null);
            }
        }

        private KotlinClassLookupResult() {
        }

        public /* synthetic */ KotlinClassLookupResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(final LazyJavaResolverContext c3, JavaPackage jPackage, LazyJavaPackageFragment ownerDescriptor) {
        super(c3);
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(jPackage, "jPackage");
        Intrinsics.m151744j(ownerDescriptor, "ownerDescriptor");
        this.f177640n = jPackage;
        this.f177641o = ownerDescriptor;
        this.f177642p = c3.m153626e().mo157060g(new Function0<Set<? extends String>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$knownClassNamesInPackage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return c3.m153622a().m153589d().mo153165a(this.mo153731C().mo152790d());
            }
        });
        this.f177643q = c3.m153626e().mo157056c(new Function1<FindClassRequest, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$classes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(LazyJavaPackageScope.FindClassRequest request) {
                Intrinsics.m151744j(request, "request");
                ClassId classId = new ClassId(this.f177649g.mo153731C().mo152790d(), request.m153776b());
                KotlinClassFinder.Result resultMo153177b = request.m153775a() != null ? c3.m153622a().m153595j().mo153177b(request.m153775a(), this.f177649g.m153770R()) : c3.m153622a().m153595j().mo153176a(classId, this.f177649g.m153770R());
                KotlinJvmBinaryClass kotlinJvmBinaryClassM154185a = resultMo153177b != null ? resultMo153177b.m154185a() : null;
                ClassId classIdMo153173e = kotlinJvmBinaryClassM154185a != null ? kotlinJvmBinaryClassM154185a.mo153173e() : null;
                if (classIdMo153173e != null && (classIdMo153173e.m155628l() || classIdMo153173e.m155627k())) {
                    return null;
                }
                LazyJavaPackageScope.KotlinClassLookupResult kotlinClassLookupResultM153771T = this.f177649g.m153771T(kotlinJvmBinaryClassM154185a);
                if (kotlinClassLookupResultM153771T instanceof LazyJavaPackageScope.KotlinClassLookupResult.Found) {
                    return ((LazyJavaPackageScope.KotlinClassLookupResult.Found) kotlinClassLookupResultM153771T).m153777a();
                }
                if (kotlinClassLookupResultM153771T instanceof LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass) {
                    return null;
                }
                if (!(kotlinClassLookupResultM153771T instanceof LazyJavaPackageScope.KotlinClassLookupResult.NotFound)) {
                    throw new NoWhenBranchMatchedException();
                }
                JavaClass javaClassM153775a = request.m153775a();
                if (javaClassM153775a == null) {
                    JavaClassFinder javaClassFinderM153589d = c3.m153622a().m153589d();
                    KotlinClassFinder.Result.ClassFileContent classFileContent = resultMo153177b instanceof KotlinClassFinder.Result.ClassFileContent ? (KotlinClassFinder.Result.ClassFileContent) resultMo153177b : null;
                    javaClassM153775a = javaClassFinderM153589d.mo153166b(new JavaClassFinder.Request(classId, classFileContent != null ? classFileContent.m154186b() : null, null, 4, null));
                }
                JavaClass javaClass = javaClassM153775a;
                if ((javaClass != null ? javaClass.mo153244A() : null) != LightClassOriginKind.BINARY) {
                    FqName fqNameMo153257d = javaClass != null ? javaClass.mo153257d() : null;
                    if (fqNameMo153257d == null || fqNameMo153257d.m155633d() || !Intrinsics.m151739e(fqNameMo153257d.m155634e(), this.f177649g.mo153731C().mo152790d())) {
                        return null;
                    }
                    LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(c3, this.f177649g.mo153731C(), javaClass, null, 8, null);
                    c3.m153622a().m153590e().mo153392a(lazyJavaClassDescriptor);
                    return lazyJavaClassDescriptor;
                }
                throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + javaClass + "\nClassId: " + classId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinderKt.m154188a(c3.m153622a().m153595j(), javaClass, this.f177649g.m153770R()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinderKt.m154189b(c3.m153622a().m153595j(), classId, this.f177649g.m153770R()) + '\n');
            }
        });
    }

    /* JADX INFO: renamed from: O */
    private final ClassDescriptor m153769O(Name name, JavaClass javaClass) {
        if (!SpecialNames.f178770a.m155673a(name)) {
            return null;
        }
        Set set = (Set) this.f177642p.invoke();
        if (javaClass != null || set == null || set.contains(name.m155666b())) {
            return (ClassDescriptor) this.f177643q.invoke(new FindClassRequest(name, javaClass));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final JvmMetadataVersion m153770R() {
        return DeserializationHelpersKt.m157712a(m153798w().m153622a().m153587b().m154134d().m156790g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final KotlinClassLookupResult m153771T(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (kotlinJvmBinaryClass == null) {
            return KotlinClassLookupResult.NotFound.f177647a;
        }
        if (kotlinJvmBinaryClass.mo153170b().m154237c() != KotlinClassHeader.Kind.CLASS) {
            return KotlinClassLookupResult.SyntheticClass.f177648a;
        }
        ClassDescriptor classDescriptorM154136l = m153798w().m153622a().m153587b().m154136l(kotlinJvmBinaryClass);
        return classDescriptorM154136l != null ? new KotlinClassLookupResult.Found(classDescriptorM154136l) : KotlinClassLookupResult.NotFound.f177647a;
    }

    /* JADX INFO: renamed from: P */
    public final ClassDescriptor m153772P(JavaClass javaClass) {
        Intrinsics.m151744j(javaClass, "javaClass");
        return m153769O(javaClass.getName(), javaClass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return m153769O(name, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment mo153731C() {
        return this.f177641o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f179309c;
        if (!kindFilter.m156686a(companion.m156695e() | companion.m156693c())) {
            return CollectionsKt.m151042n();
        }
        Iterable iterable = (Iterable) m153797v().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            DeclarationDescriptor declarationDescriptor = (DeclarationDescriptor) obj;
            if (declarationDescriptor instanceof ClassDescriptor) {
                Name name = ((ClassDescriptor) declarationDescriptor).getName();
                Intrinsics.m151743i(name, "it.name");
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: l */
    protected Set mo153737l(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        if (!kindFilter.m156686a(DescriptorKindFilter.f179309c.m156695e())) {
            return SetsKt.m151242e();
        }
        Set set = (Set) this.f177642p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(Name.m155663g((String) it.next()));
            }
            return hashSet;
        }
        JavaPackage javaPackage = this.f177640n;
        if (function1 == null) {
            function1 = FunctionsKt.m157715a();
        }
        Collection<JavaClass> collectionMo153297K = javaPackage.mo153297K(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JavaClass javaClass : collectionMo153297K) {
            Name name = javaClass.mo153244A() == LightClassOriginKind.SOURCE ? null : javaClass.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: n */
    protected Set mo153738n(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: p */
    protected DeclaredMemberIndex mo153740p() {
        return DeclaredMemberIndex.Empty.f177562a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: r */
    protected void mo153741r(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: t */
    protected Set mo153743t(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        return SetsKt.m151242e();
    }
}
