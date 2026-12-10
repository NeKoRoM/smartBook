package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {

    /* JADX INFO: renamed from: A */
    public static final Companion f177581A = new Companion(null);

    /* JADX INFO: renamed from: B */
    private static final Set f177582B = SetsKt.m151246i("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* JADX INFO: renamed from: k */
    private final LazyJavaResolverContext f177583k;

    /* JADX INFO: renamed from: l */
    private final JavaClass f177584l;

    /* JADX INFO: renamed from: m */
    private final ClassDescriptor f177585m;

    /* JADX INFO: renamed from: n */
    private final LazyJavaResolverContext f177586n;

    /* JADX INFO: renamed from: o */
    private final Lazy f177587o;

    /* JADX INFO: renamed from: p */
    private final ClassKind f177588p;

    /* JADX INFO: renamed from: q */
    private final Modality f177589q;

    /* JADX INFO: renamed from: r */
    private final Visibility f177590r;

    /* JADX INFO: renamed from: s */
    private final boolean f177591s;

    /* JADX INFO: renamed from: t */
    private final LazyJavaClassTypeConstructor f177592t;

    /* JADX INFO: renamed from: u */
    private final LazyJavaClassMemberScope f177593u;

    /* JADX INFO: renamed from: v */
    private final ScopesHolderForClass f177594v;

    /* JADX INFO: renamed from: w */
    private final InnerClassesScopeWrapper f177595w;

    /* JADX INFO: renamed from: x */
    private final LazyJavaStaticClassScope f177596x;

    /* JADX INFO: renamed from: y */
    private final Annotations f177597y;

    /* JADX INFO: renamed from: z */
    private final NotNullLazyValue f177598z;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    private final class LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        private final NotNullLazyValue f177599d;

        public LazyJavaClassTypeConstructor() {
            super(LazyJavaClassDescriptor.this.f177586n.m153626e());
            this.f177599d = LazyJavaClassDescriptor.this.f177586n.m153626e().mo157058e(new Function0<List<? extends TypeParameterDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$parameters$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return TypeParameterUtilsKt.m152828d(lazyJavaClassDescriptor);
                }
            });
        }

        /* JADX INFO: renamed from: x */
        private final KotlinType m153681x() {
            FqName fqNameM153389b;
            ArrayList arrayList;
            FqName fqNameM153682y = m153682y();
            if (fqNameM153682y == null || fqNameM153682y.m155633d() || !fqNameM153682y.m155638i(StandardNames.f176492u)) {
                fqNameM153682y = null;
            }
            if (fqNameM153682y == null) {
                fqNameM153389b = FakePureImplementationsProvider.f177316a.m153389b(DescriptorUtilsKt.m156623l(LazyJavaClassDescriptor.this));
                if (fqNameM153389b == null) {
                    return null;
                }
            } else {
                fqNameM153389b = fqNameM153682y;
            }
            ClassDescriptor classDescriptorM156633v = DescriptorUtilsKt.m156633v(LazyJavaClassDescriptor.this.f177586n.m153625d(), fqNameM153389b, NoLookupLocation.FROM_JAVA_LOADER);
            if (classDescriptorM156633v == null) {
                return null;
            }
            int size = classDescriptorM156633v.mo152527m().getParameters().size();
            List parameters = LazyJavaClassDescriptor.this.mo152527m().getParameters();
            Intrinsics.m151743i(parameters, "getTypeConstructor().parameters");
            int size2 = parameters.size();
            if (size2 == size) {
                List list = parameters;
                arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) it.next()).mo152678r()));
                }
            } else {
                if (size2 != 1 || size <= 1 || fqNameM153682y != null) {
                    return null;
                }
                TypeProjectionImpl typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, ((TypeParameterDescriptor) CollectionsKt.m151111Y0(parameters)).mo152678r());
                IntRange intRange = new IntRange(1, size);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRange, 10));
                Iterator<Integer> it2 = intRange.iterator();
                while (it2.hasNext()) {
                    ((IntIterator) it2).mo2657a();
                    arrayList2.add(typeProjectionImpl);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.m157226g(TypeAttributes.f179844c.m157306h(), classDescriptorM156633v, arrayList);
        }

        /* JADX INFO: renamed from: y */
        private final FqName m153682y() {
            String str;
            Annotations annotations = LazyJavaClassDescriptor.this.getAnnotations();
            FqName PURELY_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.f177378q;
            Intrinsics.m151743i(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            AnnotationDescriptor annotationDescriptorMo152860c = annotations.mo152860c(PURELY_IMPLEMENTS_ANNOTATION);
            if (annotationDescriptorMo152860c == null) {
                return null;
            }
            Object objZ0 = CollectionsKt.m151112Z0(annotationDescriptorMo152860c.mo152849a().values());
            StringValue stringValue = objZ0 instanceof StringValue ? (StringValue) objZ0 : null;
            if (stringValue == null || (str = (String) stringValue.mo156566b()) == null || !FqNamesUtilKt.m155658e(str)) {
                return null;
            }
            return new FqName(str);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo152539e() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return (List) this.f177599d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        protected Collection mo152540l() {
            Collection collectionMo153259i = LazyJavaClassDescriptor.this.m153676L0().mo153259i();
            ArrayList arrayList = new ArrayList(collectionMo153259i.size());
            ArrayList<JavaType> arrayList2 = new ArrayList(0);
            KotlinType kotlinTypeM153681x = m153681x();
            Iterator it = collectionMo153259i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JavaClassifierType javaClassifierType = (JavaClassifierType) it.next();
                KotlinType kotlinTypeM154008h = LazyJavaClassDescriptor.this.f177586n.m153622a().m153603r().m154008h(LazyJavaClassDescriptor.this.f177586n.m153628g().m153865o(javaClassifierType, JavaTypeAttributesKt.m153848b(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f177586n);
                if (kotlinTypeM154008h.mo156539J0().mo152538d() instanceof NotFoundClasses.MockClassDescriptor) {
                    arrayList2.add(javaClassifierType);
                }
                if (!Intrinsics.m151739e(kotlinTypeM154008h.mo156539J0(), kotlinTypeM153681x != null ? kotlinTypeM153681x.mo156539J0() : null) && !KotlinBuiltIns.m152388b0(kotlinTypeM154008h)) {
                    arrayList.add(kotlinTypeM154008h);
                }
            }
            ClassDescriptor classDescriptor = LazyJavaClassDescriptor.this.f177585m;
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, classDescriptor != null ? MappingUtilKt.m152662a(classDescriptor, LazyJavaClassDescriptor.this).m157353c().m157380p(classDescriptor.mo152678r(), Variance.INVARIANT) : null);
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, kotlinTypeM153681x);
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM153588c = LazyJavaClassDescriptor.this.f177586n.m153622a().m153588c();
                ClassDescriptor classDescriptorMo152538d = mo152538d();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
                for (JavaType javaType : arrayList2) {
                    Intrinsics.m151742h(javaType, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((JavaClassifierType) javaType).mo153278x());
                }
                errorReporterM153588c.mo153183b(classDescriptorMo152538d, arrayList3);
            }
            return !arrayList.isEmpty() ? CollectionsKt.m151137o1(arrayList) : CollectionsKt.m151033e(LazyJavaClassDescriptor.this.f177586n.m153625d().mo152775o().m152443i());
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: q */
        protected SupertypeLoopChecker mo152541q() {
            return LazyJavaClassDescriptor.this.f177586n.m153622a().m153607v();
        }

        public String toString() {
            String strM155666b = LazyJavaClassDescriptor.this.getName().m155666b();
            Intrinsics.m151743i(strM155666b, "name.asString()");
            return strM155666b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: w */
        public ClassDescriptor mo152538d() {
            return LazyJavaClassDescriptor.this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(LazyJavaResolverContext outerContext, DeclarationDescriptor containingDeclaration, JavaClass jClass, ClassDescriptor classDescriptor) {
        Modality modalityM152769a;
        super(outerContext.m153626e(), containingDeclaration, jClass.getName(), outerContext.m153622a().m153605t().mo153188a(jClass), false);
        Intrinsics.m151744j(outerContext, "outerContext");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(jClass, "jClass");
        this.f177583k = outerContext;
        this.f177584l = jClass;
        this.f177585m = classDescriptor;
        LazyJavaResolverContext lazyJavaResolverContextM153578d = ContextKt.m153578d(outerContext, this, jClass, 0, 4, null);
        this.f177586n = lazyJavaResolverContextM153578d;
        lazyJavaResolverContextM153578d.m153622a().m153593h().mo153542c(jClass, this);
        jClass.mo153244A();
        this.f177587o = LazyKt.m150666b(new Function0<List<? extends JavaAnnotation>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$moduleAnnotations$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                ClassId classIdM156622k = DescriptorUtilsKt.m156622k(this.f177603g);
                if (classIdM156622k != null) {
                    return this.f177603g.m153678N0().m153622a().m153591f().mo153412a(classIdM156622k);
                }
                return null;
            }
        });
        this.f177588p = jClass.mo153262o() ? ClassKind.ANNOTATION_CLASS : jClass.mo153250M() ? ClassKind.INTERFACE : jClass.mo153248I() ? ClassKind.ENUM_CLASS : ClassKind.CLASS;
        if (jClass.mo153262o() || jClass.mo153248I()) {
            modalityM152769a = Modality.FINAL;
        } else {
            modalityM152769a = Modality.f176765b.m152769a(jClass.mo153249J(), jClass.mo153249J() || jClass.isAbstract() || jClass.mo153250M(), !jClass.isFinal());
        }
        this.f177589q = modalityM152769a;
        this.f177590r = jClass.getVisibility();
        this.f177591s = (jClass.mo153261m() == null || jClass.mo153260l()) ? false : true;
        this.f177592t = new LazyJavaClassTypeConstructor();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(lazyJavaResolverContextM153578d, this, jClass, classDescriptor != null, null, 16, null);
        this.f177593u = lazyJavaClassMemberScope;
        this.f177594v = ScopesHolderForClass.f176791e.m152816a(this, lazyJavaResolverContextM153578d.m153626e(), lazyJavaResolverContextM153578d.m153622a().m153596k().mo157522c(), new Function1<KotlinTypeRefiner, LazyJavaClassMemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$scopeHolder$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LazyJavaClassMemberScope invoke(KotlinTypeRefiner it) {
                Intrinsics.m151744j(it, "it");
                LazyJavaResolverContext lazyJavaResolverContext = this.f177604g.f177586n;
                LazyJavaClassDescriptor lazyJavaClassDescriptor = this.f177604g;
                return new LazyJavaClassMemberScope(lazyJavaResolverContext, lazyJavaClassDescriptor, lazyJavaClassDescriptor.m153676L0(), this.f177604g.f177585m != null, this.f177604g.f177593u);
            }
        });
        this.f177595w = new InnerClassesScopeWrapper(lazyJavaClassMemberScope);
        this.f177596x = new LazyJavaStaticClassScope(lazyJavaResolverContextM153578d, jClass, this);
        this.f177597y = LazyJavaAnnotationsKt.m153617a(lazyJavaResolverContextM153578d, jClass);
        this.f177598z = lazyJavaResolverContextM153578d.m153626e().mo157058e(new Function0<List<? extends TypeParameterDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$declaredParameters$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List<JavaTypeParameter> typeParameters = this.f177602g.m153676L0().getTypeParameters();
                LazyJavaClassDescriptor lazyJavaClassDescriptor = this.f177602g;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(typeParameters, 10));
                for (JavaTypeParameter javaTypeParameter : typeParameters) {
                    TypeParameterDescriptor typeParameterDescriptorMo153633a = lazyJavaClassDescriptor.f177586n.m153627f().mo153633a(javaTypeParameter);
                    if (typeParameterDescriptorMo153633a == null) {
                        throw new AssertionError("Parameter " + javaTypeParameter + " surely belongs to class " + lazyJavaClassDescriptor.m153676L0() + ", so it must be resolved");
                    }
                    arrayList.add(typeParameterDescriptorMo153633a);
                }
                return arrayList;
            }
        });
    }

    public /* synthetic */ LazyJavaClassDescriptor(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaClass javaClass, ClassDescriptor classDescriptor, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, declarationDescriptor, javaClass, (i3 & 8) != 0 ? null : classDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F */
    public MemberScope mo152681F() {
        return this.f177595w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public boolean mo152510F0() {
        return false;
    }

    /* JADX INFO: renamed from: J0 */
    public final LazyJavaClassDescriptor m153674J0(JavaResolverCache javaResolverCache, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(javaResolverCache, "javaResolverCache");
        LazyJavaResolverContext lazyJavaResolverContext = this.f177586n;
        LazyJavaResolverContext lazyJavaResolverContextM153583i = ContextKt.m153583i(lazyJavaResolverContext, lazyJavaResolverContext.m153622a().m153609x(javaResolverCache));
        DeclarationDescriptor containingDeclaration = mo152520b();
        Intrinsics.m151743i(containingDeclaration, "containingDeclaration");
        return new LazyJavaClassDescriptor(lazyJavaResolverContextM153583i, containingDeclaration, this.f177584l, classDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public List mo152523g() {
        return (List) this.f177593u.m153744x0().invoke();
    }

    /* JADX INFO: renamed from: L0 */
    public final JavaClass m153676L0() {
        return this.f177584l;
    }

    /* JADX INFO: renamed from: M0 */
    public final List m153677M0() {
        return (List) this.f177587o.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    public final LazyJavaResolverContext m153678N0() {
        return this.f177583k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo152682G() {
        MemberScope memberScopeMo152682G = super.mo152682G();
        Intrinsics.m151742h(memberScopeMo152682G, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScopeMo152682G;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo152530o0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f177594v.m152815c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: f0 */
    public ValueClassRepresentation mo152522f0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f177597y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return this.f177588p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        if (!Intrinsics.m151739e(this.f177590r, DescriptorVisibilities.f176742a) || this.f177584l.mo153261m() != null) {
            return UtilsKt.m153514d(this.f177590r);
        }
        DescriptorVisibility descriptorVisibility = JavaDescriptorVisibilities.f177326a;
        Intrinsics.m151743i(descriptorVisibility, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: i */
    public Modality mo152525i() {
        return this.f177589q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: k0 */
    public boolean mo152526k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        return this.f177592t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: m0 */
    public boolean mo152528m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: n */
    public Collection mo152529n() {
        if (this.f177589q != Modality.SEALED) {
            return CollectionsKt.m151042n();
        }
        JavaTypeAttributes javaTypeAttributesM153848b = JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null);
        Collection collectionMo153265v = this.f177584l.mo153265v();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionMo153265v.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo152538d = this.f177586n.m153628g().m153865o((JavaClassifierType) it.next(), javaTypeAttributesM153848b).mo156539J0().mo152538d();
            ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
            if (classDescriptor != null) {
                arrayList.add(classDescriptor);
            }
        }
        return CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$getSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(DescriptorUtilsKt.m156623l((ClassDescriptor) obj).m155631b(), DescriptorUtilsKt.m156623l((ClassDescriptor) obj2).m155631b());
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: r0 */
    public MemberScope mo152532r0() {
        return this.f177596x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: s */
    public List mo152533s() {
        return (List) this.f177598z.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public ClassDescriptor mo152534s0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: t */
    public boolean mo152535t() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.m156624m(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: w */
    public boolean mo152536w() {
        return this.f177591s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: y */
    public ClassConstructorDescriptor mo152537y() {
        return null;
    }
}
