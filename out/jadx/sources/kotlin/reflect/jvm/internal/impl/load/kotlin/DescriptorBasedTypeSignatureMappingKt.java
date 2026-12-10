package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DescriptorBasedTypeSignatureMappingKt {
    /* JADX INFO: renamed from: a */
    public static final String m154113a(ClassDescriptor klass, TypeMappingConfiguration typeMappingConfiguration) {
        Intrinsics.m151744j(klass, "klass");
        Intrinsics.m151744j(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo154221d = typeMappingConfiguration.mo154221d(klass);
        if (strMo154221d != null) {
            return strMo154221d;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = klass.mo152520b();
        Intrinsics.m151743i(declarationDescriptorMo152520b, "klass.containingDeclaration");
        String strM155668d = SpecialNames.m155672b(klass.getName()).m155668d();
        Intrinsics.m151743i(strM155668d, "safeIdentifier(klass.name).identifier");
        if (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) {
            FqName fqNameMo152790d = ((PackageFragmentDescriptor) declarationDescriptorMo152520b).mo152790d();
            if (fqNameMo152790d.m155633d()) {
                return strM155668d;
            }
            StringBuilder sb = new StringBuilder();
            String strM155631b = fqNameMo152790d.m155631b();
            Intrinsics.m151743i(strM155631b, "fqName.asString()");
            sb.append(StringsKt.m157962I(strM155631b, '.', '/', false, 4, null));
            sb.append('/');
            sb.append(strM155668d);
            return sb.toString();
        }
        ClassDescriptor classDescriptor = declarationDescriptorMo152520b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo152520b : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + declarationDescriptorMo152520b + " for " + klass);
        }
        String strMo154219b = typeMappingConfiguration.mo154219b(classDescriptor);
        if (strMo154219b == null) {
            strMo154219b = m154113a(classDescriptor, typeMappingConfiguration);
        }
        return strMo154219b + '$' + strM155668d;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m154114b(ClassDescriptor classDescriptor, TypeMappingConfiguration typeMappingConfiguration, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typeMappingConfiguration = TypeMappingConfigurationImpl.f177934a;
        }
        return m154113a(classDescriptor, typeMappingConfiguration);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m154115c(CallableDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.m151741g(returnType);
        if (KotlinBuiltIns.m152379C0(returnType)) {
            KotlinType returnType2 = descriptor.getReturnType();
            Intrinsics.m151741g(returnType2);
            if (!TypeUtils.m157397l(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m154116d(KotlinType kotlinType, JvmTypeFactory factory, TypeMappingMode mode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 writeGenericType) {
        Object objMo154178f;
        KotlinType kotlinType2;
        Object objM154116d;
        Intrinsics.m151744j(kotlinType, "kotlinType");
        Intrinsics.m151744j(factory, "factory");
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.m151744j(writeGenericType, "writeGenericType");
        KotlinType kotlinTypeMo154220c = typeMappingConfiguration.mo154220c(kotlinType);
        if (kotlinTypeMo154220c != null) {
            return m154116d(kotlinTypeMo154220c, factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (FunctionTypesKt.m152372q(kotlinType)) {
            return m154116d(SuspendFunctionTypesKt.m152490a(kotlinType), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        SimpleClassicTypeSystemContext simpleClassicTypeSystemContext = SimpleClassicTypeSystemContext.f179937a;
        Object objM154233b = TypeSignatureMappingKt.m154233b(simpleClassicTypeSystemContext, kotlinType, factory, mode);
        if (objM154233b != null) {
            Object objM154232a = TypeSignatureMappingKt.m154232a(factory, objM154233b, mode.m154228d());
            writeGenericType.invoke(kotlinType, objM154232a, mode);
            return objM154232a;
        }
        TypeConstructor typeConstructorMo156539J0 = kotlinType.mo156539J0();
        if (typeConstructorMo156539J0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo156539J0;
            KotlinType kotlinTypeM157211h = intersectionTypeConstructor.m157211h();
            if (kotlinTypeM157211h == null) {
                kotlinTypeM157211h = typeMappingConfiguration.mo154223f(intersectionTypeConstructor.mo152897i());
            }
            return m154116d(TypeUtilsKt.m157624y(kotlinTypeM157211h), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructorMo156539J0.mo152538d();
        if (classifierDescriptorMo152538d == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.m157578m(classifierDescriptorMo152538d)) {
            Object objMo154178f2 = factory.mo154178f("error/NonExistentClass");
            typeMappingConfiguration.mo154222e(kotlinType, (ClassDescriptor) classifierDescriptorMo152538d);
            if (jvmDescriptorTypeWriter != null) {
                jvmDescriptorTypeWriter.m154145c(objMo154178f2);
            }
            return objMo154178f2;
        }
        boolean z2 = classifierDescriptorMo152538d instanceof ClassDescriptor;
        if (z2 && KotlinBuiltIns.m152390c0(kotlinType)) {
            if (kotlinType.mo156537H0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = (TypeProjection) kotlinType.mo156537H0().get(0);
            KotlinType type = typeProjection.getType();
            Intrinsics.m151743i(type, "memberProjection.type");
            if (typeProjection.mo157264c() == Variance.IN_VARIANCE) {
                objM154116d = factory.mo154178f("java/lang/Object");
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.m154144b();
                    jvmDescriptorTypeWriter.m154145c(objM154116d);
                    jvmDescriptorTypeWriter.m154143a();
                }
            } else {
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.m154144b();
                }
                Variance varianceMo157264c = typeProjection.mo157264c();
                Intrinsics.m151743i(varianceMo157264c, "memberProjection.projectionKind");
                objM154116d = m154116d(type, factory, mode.m154230f(varianceMo157264c, true), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                if (jvmDescriptorTypeWriter != null) {
                    jvmDescriptorTypeWriter.m154143a();
                }
            }
            return factory.mo154173a('[' + factory.mo154177e(objM154116d));
        }
        if (!z2) {
            if (!(classifierDescriptorMo152538d instanceof TypeParameterDescriptor)) {
                if ((classifierDescriptorMo152538d instanceof TypeAliasDescriptor) && mode.m154226b()) {
                    return m154116d(((TypeAliasDescriptor) classifierDescriptorMo152538d).mo152822Y(), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                }
                throw new UnsupportedOperationException("Unknown type " + kotlinType);
            }
            KotlinType kotlinTypeM157609j = TypeUtilsKt.m157609j((TypeParameterDescriptor) classifierDescriptorMo152538d);
            if (kotlinType.mo153952K0()) {
                kotlinTypeM157609j = TypeUtilsKt.m157622w(kotlinTypeM157609j);
            }
            Object objM154116d2 = m154116d(kotlinTypeM157609j, factory, mode, typeMappingConfiguration, null, FunctionsKt.m157716b());
            if (jvmDescriptorTypeWriter != null) {
                Name name = classifierDescriptorMo152538d.getName();
                Intrinsics.m151743i(name, "descriptor.getName()");
                jvmDescriptorTypeWriter.m154147e(name, objM154116d2);
            }
            return objM154116d2;
        }
        if (InlineClassesUtilsKt.m156380b(classifierDescriptorMo152538d) && !mode.m154227c() && (kotlinType2 = (KotlinType) ExpandedTypeUtilsKt.m157192a(simpleClassicTypeSystemContext, kotlinType)) != null) {
            return m154116d(kotlinType2, factory, mode.m154231g(), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (mode.m154229e() && KotlinBuiltIns.m152401l0((ClassDescriptor) classifierDescriptorMo152538d)) {
            objMo154178f = factory.mo154174b();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo152538d;
            ClassDescriptor classDescriptorMo152665a = classDescriptor.mo152665a();
            Intrinsics.m151743i(classDescriptorMo152665a, "descriptor.original");
            Object objMo154218a = typeMappingConfiguration.mo154218a(classDescriptorMo152665a);
            if (objMo154218a == null) {
                if (classDescriptor.getKind() == ClassKind.ENUM_ENTRY) {
                    DeclarationDescriptor declarationDescriptorMo152520b = classDescriptor.mo152520b();
                    Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) declarationDescriptorMo152520b;
                }
                ClassDescriptor classDescriptorMo152665a2 = classDescriptor.mo152665a();
                Intrinsics.m151743i(classDescriptorMo152665a2, "enumClassIfEnumEntry.original");
                objMo154178f = factory.mo154178f(m154113a(classDescriptorMo152665a2, typeMappingConfiguration));
            } else {
                objMo154178f = objMo154218a;
            }
        }
        writeGenericType.invoke(kotlinType, objMo154178f, mode);
        return objMo154178f;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m154117e(KotlinType kotlinType, JvmTypeFactory jvmTypeFactory, TypeMappingMode typeMappingMode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 function3, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            function3 = FunctionsKt.m157716b();
        }
        return m154116d(kotlinType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
    }
}
