package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReflectionTypes {

    /* JADX INFO: renamed from: a */
    private final NotFoundClasses f176457a;

    /* JADX INFO: renamed from: b */
    private final Lazy f176458b;

    /* JADX INFO: renamed from: c */
    private final ClassLookup f176459c;

    /* JADX INFO: renamed from: d */
    private final ClassLookup f176460d;

    /* JADX INFO: renamed from: e */
    private final ClassLookup f176461e;

    /* JADX INFO: renamed from: f */
    private final ClassLookup f176462f;

    /* JADX INFO: renamed from: g */
    private final ClassLookup f176463g;

    /* JADX INFO: renamed from: h */
    private final ClassLookup f176464h;

    /* JADX INFO: renamed from: i */
    private final ClassLookup f176465i;

    /* JADX INFO: renamed from: j */
    private final ClassLookup f176466j;

    /* JADX INFO: renamed from: l */
    static final /* synthetic */ KProperty[] f176456l = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* JADX INFO: renamed from: k */
    public static final Companion f176455k = new Companion(null);

    private static final class ClassLookup {

        /* JADX INFO: renamed from: a */
        private final int f176467a;

        public ClassLookup(int i3) {
            this.f176467a = i3;
        }

        /* JADX INFO: renamed from: a */
        public final ClassDescriptor m152475a(ReflectionTypes types, KProperty property) {
            Intrinsics.m151744j(types, "types");
            Intrinsics.m151744j(property, "property");
            return types.m152472b(CapitalizeDecapitalizeKt.m157687a(property.getName()), this.f176467a);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType m152476a(ModuleDescriptor module) {
            Intrinsics.m151744j(module, "module");
            ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(module, StandardNames.FqNames.f176574t0);
            if (classDescriptorM152733a == null) {
                return null;
            }
            TypeAttributes typeAttributesM157306h = TypeAttributes.f179844c.m157306h();
            List parameters = classDescriptorM152733a.mo152527m().getParameters();
            Intrinsics.m151743i(parameters, "kPropertyClass.typeConstructor.parameters");
            Object objY0 = CollectionsKt.m151111Y0(parameters);
            Intrinsics.m151743i(objY0, "kPropertyClass.typeConstructor.parameters.single()");
            return KotlinTypeFactory.m157226g(typeAttributesM157306h, classDescriptorM152733a, CollectionsKt.m151033e(new StarProjectionImpl((TypeParameterDescriptor) objY0)));
        }
    }

    public ReflectionTypes(final ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        this.f176457a = notFoundClasses;
        this.f176458b = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$kotlinReflectScope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MemberScope invoke() {
                return module.mo152772L(StandardNames.f176490s).mo152803q();
            }
        });
        this.f176459c = new ClassLookup(1);
        this.f176460d = new ClassLookup(1);
        this.f176461e = new ClassLookup(1);
        this.f176462f = new ClassLookup(2);
        this.f176463g = new ClassLookup(3);
        this.f176464h = new ClassLookup(1);
        this.f176465i = new ClassLookup(2);
        this.f176466j = new ClassLookup(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m152472b(String str, int i3) {
        Name nameM155663g = Name.m155663g(str);
        Intrinsics.m151743i(nameM155663g, "identifier(className)");
        ClassifierDescriptor classifierDescriptorMo153651f = m152473d().mo153651f(nameM155663g, NoLookupLocation.FROM_REFLECTION);
        ClassDescriptor classDescriptor = classifierDescriptorMo153651f instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f : null;
        return classDescriptor == null ? this.f176457a.m152782d(new ClassId(StandardNames.f176490s, nameM155663g), CollectionsKt.m151033e(Integer.valueOf(i3))) : classDescriptor;
    }

    /* JADX INFO: renamed from: d */
    private final MemberScope m152473d() {
        return (MemberScope) this.f176458b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m152474c() {
        return this.f176459c.m152475a(this, f176456l[0]);
    }
}
