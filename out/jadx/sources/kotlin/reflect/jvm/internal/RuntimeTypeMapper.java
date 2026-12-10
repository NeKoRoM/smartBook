package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/String;", "possiblySubstitutedFunction", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "f", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "Ljava/lang/Class;", "klass", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "c", "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RuntimeTypeMapper {

    /* JADX INFO: renamed from: a */
    public static final RuntimeTypeMapper f176357a = new RuntimeTypeMapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ClassId JAVA_LANG_VOID;

    static {
        ClassId classIdM155619m = ClassId.m155619m(new FqName("java.lang.Void"));
        Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(\"java.lang.Void\"))");
        JAVA_LANG_VOID = classIdM155619m;
    }

    private RuntimeTypeMapper() {
    }

    /* JADX INFO: renamed from: a */
    private final PrimitiveType m152268a(Class cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.m156663b(cls.getSimpleName()).m156667g();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m152269b(FunctionDescriptor descriptor) {
        if (DescriptorFactory.m156337p(descriptor) || DescriptorFactory.m156338q(descriptor)) {
            return true;
        }
        return Intrinsics.m151739e(descriptor.getName(), CloneableClassScope.f176638e.m152563a()) && descriptor.mo152669h().isEmpty();
    }

    /* JADX INFO: renamed from: d */
    private final JvmFunctionSignature.KotlinFunction m152270d(FunctionDescriptor descriptor) {
        return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(m152271e(descriptor), MethodSignatureMappingKt.m154200c(descriptor, false, false, 1, null)));
    }

    /* JADX INFO: renamed from: e */
    private final String m152271e(CallableMemberDescriptor descriptor) {
        String strM153476b = SpecialBuiltinMembers.m153476b(descriptor);
        if (strM153476b != null) {
            return strM153476b;
        }
        if (descriptor instanceof PropertyGetterDescriptor) {
            String strM155666b = DescriptorUtilsKt.m156630s(descriptor).getName().m155666b();
            Intrinsics.m151743i(strM155666b, "descriptor.propertyIfAccessor.name.asString()");
            return JvmAbi.m153439b(strM155666b);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            String strM155666b2 = DescriptorUtilsKt.m156630s(descriptor).getName().m155666b();
            Intrinsics.m151743i(strM155666b2, "descriptor.propertyIfAccessor.name.asString()");
            return JvmAbi.m153442e(strM155666b2);
        }
        String strM155666b3 = descriptor.getName().m155666b();
        Intrinsics.m151743i(strM155666b3, "descriptor.name.asString()");
        return strM155666b3;
    }

    /* JADX INFO: renamed from: c */
    public final ClassId m152272c(Class klass) {
        Intrinsics.m151744j(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.m151743i(componentType, "klass.componentType");
            PrimitiveType primitiveTypeM152268a = m152268a(componentType);
            if (primitiveTypeM152268a != null) {
                return new ClassId(StandardNames.f176493v, primitiveTypeM152268a.m152466c());
            }
            ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176551i.m155652l());
            Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.array.toSafe())");
            return classIdM155619m;
        }
        if (Intrinsics.m151739e(klass, Void.TYPE)) {
            return JAVA_LANG_VOID;
        }
        PrimitiveType primitiveTypeM152268a2 = m152268a(klass);
        if (primitiveTypeM152268a2 != null) {
            return new ClassId(StandardNames.f176493v, primitiveTypeM152268a2.m152468e());
        }
        ClassId classIdM153214a = ReflectClassUtilKt.m153214a(klass);
        if (!classIdM153214a.m155627k()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
            FqName fqNameM155620b = classIdM153214a.m155620b();
            Intrinsics.m151743i(fqNameM155620b, "classId.asSingleFqName()");
            ClassId classIdM152579m = javaToKotlinClassMap.m152579m(fqNameM155620b);
            if (classIdM152579m != null) {
                return classIdM152579m;
            }
        }
        return classIdM153214a;
    }

    /* JADX INFO: renamed from: f */
    public final JvmPropertySignature m152273f(PropertyDescriptor possiblyOverriddenProperty) {
        Intrinsics.m151744j(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        PropertyDescriptor propertyDescriptorMo152665a = ((PropertyDescriptor) DescriptorUtils.m156351L(possiblyOverriddenProperty)).mo152665a();
        Intrinsics.m151743i(propertyDescriptorMo152665a, "unwrapFakeOverride(possi…rriddenProperty).original");
        if (propertyDescriptorMo152665a instanceof DeserializedPropertyDescriptor) {
            DeserializedPropertyDescriptor deserializedPropertyDescriptor = (DeserializedPropertyDescriptor) propertyDescriptorMo152665a;
            ProtoBuf.Property propertyM157035c1 = deserializedPropertyDescriptor.mo156905J();
            GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f178629d;
            Intrinsics.m151743i(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m155394a(propertyM157035c1, propertySignature);
            if (jvmPropertySignature != null) {
                return new JvmPropertySignature.KotlinProperty(propertyDescriptorMo152665a, propertyM157035c1, jvmPropertySignature, deserializedPropertyDescriptor.mo156906Z(), deserializedPropertyDescriptor.mo156911z());
            }
        } else if (propertyDescriptorMo152665a instanceof JavaPropertyDescriptor) {
            SourceElement sourceElementMo152521f = ((JavaPropertyDescriptor) propertyDescriptorMo152665a).mo152521f();
            JavaSourceElement javaSourceElement = sourceElementMo152521f instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo152521f : null;
            JavaElement javaElementMo153189c = javaSourceElement != null ? javaSourceElement.mo153189c() : null;
            if (javaElementMo153189c instanceof ReflectJavaField) {
                return new JvmPropertySignature.JavaField(((ReflectJavaField) javaElementMo153189c).mo153280Q());
            }
            if (javaElementMo153189c instanceof ReflectJavaMethod) {
                Method methodMo153280Q = ((ReflectJavaMethod) javaElementMo153189c).mo153280Q();
                PropertySetterDescriptor setter = propertyDescriptorMo152665a.getSetter();
                SourceElement sourceElementMo152521f2 = setter != null ? setter.mo152521f() : null;
                JavaSourceElement javaSourceElement2 = sourceElementMo152521f2 instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo152521f2 : null;
                JavaElement javaElementMo153189c2 = javaSourceElement2 != null ? javaSourceElement2.mo153189c() : null;
                ReflectJavaMethod reflectJavaMethod = javaElementMo153189c2 instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementMo153189c2 : null;
                return new JvmPropertySignature.JavaMethodProperty(methodMo153280Q, reflectJavaMethod != null ? reflectJavaMethod.mo153280Q() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + propertyDescriptorMo152665a + " (source = " + javaElementMo153189c + ')');
        }
        PropertyGetterDescriptor getter = propertyDescriptorMo152665a.getGetter();
        Intrinsics.m151741g(getter);
        JvmFunctionSignature.KotlinFunction kotlinFunctionM152270d = m152270d(getter);
        PropertySetterDescriptor setter2 = propertyDescriptorMo152665a.getSetter();
        return new JvmPropertySignature.MappedKotlinProperty(kotlinFunctionM152270d, setter2 != null ? m152270d(setter2) : null);
    }

    /* JADX INFO: renamed from: g */
    public final JvmFunctionSignature m152274g(FunctionDescriptor possiblySubstitutedFunction) {
        Method methodMo153280Q;
        JvmMemberSignature.Method methodM155612b;
        JvmMemberSignature.Method methodM155614e;
        Intrinsics.m151744j(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        FunctionDescriptor functionDescriptorMo152665a = ((FunctionDescriptor) DescriptorUtils.m156351L(possiblySubstitutedFunction)).mo152665a();
        Intrinsics.m151743i(functionDescriptorMo152665a, "unwrapFakeOverride(possi…titutedFunction).original");
        if (functionDescriptorMo152665a instanceof DeserializedCallableMemberDescriptor) {
            DeserializedCallableMemberDescriptor deserializedCallableMemberDescriptor = (DeserializedCallableMemberDescriptor) functionDescriptorMo152665a;
            MessageLite messageLiteMo156905J = deserializedCallableMemberDescriptor.mo156905J();
            if ((messageLiteMo156905J instanceof ProtoBuf.Function) && (methodM155614e = JvmProtoBufUtil.f178743a.m155614e((ProtoBuf.Function) messageLiteMo156905J, deserializedCallableMemberDescriptor.mo156906Z(), deserializedCallableMemberDescriptor.mo156911z())) != null) {
                return new JvmFunctionSignature.KotlinFunction(methodM155614e);
            }
            if (!(messageLiteMo156905J instanceof ProtoBuf.Constructor) || (methodM155612b = JvmProtoBufUtil.f178743a.m155612b((ProtoBuf.Constructor) messageLiteMo156905J, deserializedCallableMemberDescriptor.mo156906Z(), deserializedCallableMemberDescriptor.mo156911z())) == null) {
                return m152270d(functionDescriptorMo152665a);
            }
            DeclarationDescriptor declarationDescriptorMo152520b = possiblySubstitutedFunction.mo152520b();
            Intrinsics.m151743i(declarationDescriptorMo152520b, "possiblySubstitutedFunction.containingDeclaration");
            return InlineClassesUtilsKt.m156380b(declarationDescriptorMo152520b) ? new JvmFunctionSignature.KotlinFunction(methodM155612b) : new JvmFunctionSignature.KotlinConstructor(methodM155612b);
        }
        if (functionDescriptorMo152665a instanceof JavaMethodDescriptor) {
            SourceElement sourceElementMo152521f = ((JavaMethodDescriptor) functionDescriptorMo152665a).mo152521f();
            JavaSourceElement javaSourceElement = sourceElementMo152521f instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo152521f : null;
            JavaElement javaElementMo153189c = javaSourceElement != null ? javaSourceElement.mo153189c() : null;
            ReflectJavaMethod reflectJavaMethod = javaElementMo153189c instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementMo153189c : null;
            if (reflectJavaMethod != null && (methodMo153280Q = reflectJavaMethod.mo153280Q()) != null) {
                return new JvmFunctionSignature.JavaMethod(methodMo153280Q);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + functionDescriptorMo152665a);
        }
        if (!(functionDescriptorMo152665a instanceof JavaClassConstructorDescriptor)) {
            if (m152269b(functionDescriptorMo152665a)) {
                return m152270d(functionDescriptorMo152665a);
            }
            throw new KotlinReflectionInternalError("Unknown origin of " + functionDescriptorMo152665a + " (" + functionDescriptorMo152665a.getClass() + ')');
        }
        SourceElement sourceElementMo152521f2 = ((JavaClassConstructorDescriptor) functionDescriptorMo152665a).mo152521f();
        JavaSourceElement javaSourceElement2 = sourceElementMo152521f2 instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo152521f2 : null;
        JavaElement javaElementMo153189c2 = javaSourceElement2 != null ? javaSourceElement2.mo153189c() : null;
        if (javaElementMo153189c2 instanceof ReflectJavaConstructor) {
            return new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor) javaElementMo153189c2).mo153280Q());
        }
        if (javaElementMo153189c2 instanceof ReflectJavaClass) {
            ReflectJavaClass reflectJavaClass = (ReflectJavaClass) javaElementMo153189c2;
            if (reflectJavaClass.mo153262o()) {
                return new JvmFunctionSignature.FakeJavaAnnotationConstructor(reflectJavaClass.mo153233a());
            }
        }
        throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + functionDescriptorMo152665a + " (" + javaElementMo153189c2 + ')');
    }
}
