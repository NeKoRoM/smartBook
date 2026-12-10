package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class LazyJavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ KProperty[] f177569i = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a */
    private final LazyJavaResolverContext f177570a;

    /* JADX INFO: renamed from: b */
    private final JavaAnnotation f177571b;

    /* JADX INFO: renamed from: c */
    private final NullableLazyValue f177572c;

    /* JADX INFO: renamed from: d */
    private final NotNullLazyValue f177573d;

    /* JADX INFO: renamed from: e */
    private final JavaSourceElement f177574e;

    /* JADX INFO: renamed from: f */
    private final NotNullLazyValue f177575f;

    /* JADX INFO: renamed from: g */
    private final boolean f177576g;

    /* JADX INFO: renamed from: h */
    private final boolean f177577h;

    public LazyJavaAnnotationDescriptor(LazyJavaResolverContext c3, JavaAnnotation javaAnnotation, boolean z2) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(javaAnnotation, "javaAnnotation");
        this.f177570a = c3;
        this.f177571b = javaAnnotation;
        this.f177572c = c3.m153626e().mo157060g(new Function0<FqName>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$fqName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FqName invoke() {
                ClassId classIdMo153227e = this.f177579g.f177571b.mo153227e();
                if (classIdMo153227e != null) {
                    return classIdMo153227e.m155620b();
                }
                return null;
            }
        });
        this.f177573d = c3.m153626e().mo157058e(new Function0<SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$type$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke() {
                FqName fqNameMo152850d = this.f177580g.mo152850d();
                if (fqNameMo152850d == null) {
                    return ErrorUtils.m157577d(ErrorTypeKind.f180006H0, this.f177580g.f177571b.toString());
                }
                ClassDescriptor classDescriptorM152587f = JavaToKotlinClassMapper.m152587f(JavaToKotlinClassMapper.f176662a, fqNameMo152850d, this.f177580g.f177570a.m153625d().mo152775o(), null, 4, null);
                if (classDescriptorM152587f == null) {
                    JavaClass javaClassMo153224H = this.f177580g.f177571b.mo153224H();
                    classDescriptorM152587f = javaClassMo153224H != null ? this.f177580g.f177570a.m153622a().m153599n().mo153635a(javaClassMo153224H) : null;
                    if (classDescriptorM152587f == null) {
                        classDescriptorM152587f = this.f177580g.m153659h(fqNameMo152850d);
                    }
                }
                return classDescriptorM152587f.mo152678r();
            }
        });
        this.f177574e = c3.m153622a().m153605t().mo153188a(javaAnnotation);
        this.f177575f = c3.m153626e().mo157058e(new Function0<Map<Name, ? extends ConstantValue<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor$allValueArguments$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                Collection<JavaAnnotationArgument> collectionMo153229k = this.f177578g.f177571b.mo153229k();
                LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor = this.f177578g;
                ArrayList arrayList = new ArrayList();
                for (JavaAnnotationArgument javaAnnotationArgument : collectionMo153229k) {
                    Name name = javaAnnotationArgument.getName();
                    if (name == null) {
                        name = JvmAnnotationNames.f177364c;
                    }
                    ConstantValue constantValueM153660m = lazyJavaAnnotationDescriptor.m153660m(javaAnnotationArgument);
                    Pair pairM150704a = constantValueM153660m != null ? TuplesKt.m150704a(name, constantValueM153660m) : null;
                    if (pairM150704a != null) {
                        arrayList.add(pairM150704a);
                    }
                }
                return MapsKt.m151221z(arrayList);
            }
        });
        this.f177576g = javaAnnotation.mo153228j();
        this.f177577h = javaAnnotation.mo153230y() || z2;
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotation javaAnnotation, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotation, (i3 & 4) != 0 ? false : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final ClassDescriptor m153659h(FqName fqName) {
        ModuleDescriptor moduleDescriptorM153625d = this.f177570a.m153625d();
        ClassId classIdM155619m = ClassId.m155619m(fqName);
        Intrinsics.m151743i(classIdM155619m, "topLevel(fqName)");
        return FindClassInModuleKt.m152735c(moduleDescriptorM153625d, classIdM155619m, this.f177570a.m153622a().m153587b().m154134d().m156800q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final ConstantValue m153660m(JavaAnnotationArgument javaAnnotationArgument) {
        if (javaAnnotationArgument instanceof JavaLiteralAnnotationArgument) {
            return ConstantValueFactory.m156568d(ConstantValueFactory.f179238a, ((JavaLiteralAnnotationArgument) javaAnnotationArgument).getValue(), null, 2, null);
        }
        if (javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument) {
            JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument) javaAnnotationArgument;
            return m153663p(javaEnumValueAnnotationArgument.mo153283d(), javaEnumValueAnnotationArgument.mo153284e());
        }
        if (!(javaAnnotationArgument instanceof JavaArrayAnnotationArgument)) {
            if (javaAnnotationArgument instanceof JavaAnnotationAsAnnotationArgument) {
                return m153661n(((JavaAnnotationAsAnnotationArgument) javaAnnotationArgument).mo153232a());
            }
            if (javaAnnotationArgument instanceof JavaClassObjectAnnotationArgument) {
                return m153664q(((JavaClassObjectAnnotationArgument) javaAnnotationArgument).mo153274c());
            }
            return null;
        }
        JavaArrayAnnotationArgument javaArrayAnnotationArgument = (JavaArrayAnnotationArgument) javaAnnotationArgument;
        Name name = javaArrayAnnotationArgument.getName();
        if (name == null) {
            name = JvmAnnotationNames.f177364c;
        }
        Intrinsics.m151743i(name, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
        return m153662o(name, javaArrayAnnotationArgument.mo153237b());
    }

    /* JADX INFO: renamed from: n */
    private final ConstantValue m153661n(JavaAnnotation javaAnnotation) {
        return new AnnotationValue(new LazyJavaAnnotationDescriptor(this.f177570a, javaAnnotation, false, 4, null));
    }

    /* JADX INFO: renamed from: o */
    private final ConstantValue m153662o(Name name, List list) {
        KotlinType kotlinTypeM152446l;
        SimpleType type = getType();
        Intrinsics.m151743i(type, "type");
        if (KotlinTypeKt.m157237a(type)) {
            return null;
        }
        ClassDescriptor classDescriptorM156620i = DescriptorUtilsKt.m156620i(this);
        Intrinsics.m151741g(classDescriptorM156620i);
        ValueParameterDescriptor valueParameterDescriptorM153516b = DescriptorResolverUtils.m153516b(name, classDescriptorM156620i);
        if (valueParameterDescriptorM153516b == null || (kotlinTypeM152446l = valueParameterDescriptorM153516b.getType()) == null) {
            kotlinTypeM152446l = this.f177570a.m153622a().m153598m().mo152775o().m152446l(Variance.INVARIANT, ErrorUtils.m157577d(ErrorTypeKind.f180004G0, new String[0]));
        }
        Intrinsics.m151743i(kotlinTypeM152446l, "DescriptorResolverUtils.…GUMENT)\n                )");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ConstantValue constantValueM153660m = m153660m((JavaAnnotationArgument) it.next());
            if (constantValueM153660m == null) {
                constantValueM153660m = new NullValue();
            }
            arrayList.add(constantValueM153660m);
        }
        return ConstantValueFactory.f179238a.m156569b(arrayList, kotlinTypeM152446l);
    }

    /* JADX INFO: renamed from: p */
    private final ConstantValue m153663p(ClassId classId, Name name) {
        if (classId == null || name == null) {
            return null;
        }
        return new EnumValue(classId, name);
    }

    /* JADX INFO: renamed from: q */
    private final ConstantValue m153664q(JavaType javaType) {
        return KClassValue.f179259b.m156596a(this.f177570a.m153628g().m153865o(javaType, JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map mo152849a() {
        return (Map) StorageKt.m157096a(this.f177575f, this, f177569i[2]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo152850d() {
        return (FqName) StorageKt.m157097b(this.f177572c, this, f177569i[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public JavaSourceElement mo152851f() {
        return this.f177574e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: j */
    public boolean mo153526j() {
        return this.f177576g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        return (SimpleType) StorageKt.m157096a(this.f177573d, this, f177569i[1]);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m153667l() {
        return this.f177577h;
    }

    public String toString() {
        return DescriptorRenderer.m156046s(DescriptorRenderer.f179053g, this, null, 2, null);
    }
}
