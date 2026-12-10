package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass;
import kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "isGetter", "Lkotlin/reflect/jvm/internal/calls/Caller;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;Z)Lkotlin/reflect/jvm/internal/calls/Caller;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z", "", "f", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KPropertyImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX INFO: renamed from: b */
    public static final Caller m152231b(KPropertyImpl.Accessor accessor, boolean z2) {
        JvmFunctionSignature.KotlinFunction setterSignature;
        Method setterMethod;
        Caller boundInstance;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM155495z;
        Caller boundStatic;
        Method methodM152335f;
        if (KDeclarationContainerImpl.INSTANCE.m152146a().m157911i(accessor.getProperty().getCom.unity3d.ads.metadata.InAppPurchaseMetaData.KEY_SIGNATURE java.lang.String())) {
            return ThrowingCaller.f176410a;
        }
        JvmPropertySignature jvmPropertySignatureM152273f = RuntimeTypeMapper.f176357a.m152273f(accessor.getProperty().mo152221b0());
        if (jvmPropertySignatureM152273f instanceof JvmPropertySignature.KotlinProperty) {
            JvmPropertySignature.KotlinProperty kotlinProperty = (JvmPropertySignature.KotlinProperty) jvmPropertySignatureM152273f;
            JvmProtoBuf.JvmPropertySignature signature = kotlinProperty.getCom.unity3d.ads.metadata.InAppPurchaseMetaData.KEY_SIGNATURE java.lang.String();
            if (z2) {
                if (signature.m155487D()) {
                    jvmMethodSignatureM155495z = signature.m155494y();
                } else {
                    jvmMethodSignatureM155495z = null;
                }
            } else if (signature.m155488E()) {
                jvmMethodSignatureM155495z = signature.m155495z();
            } else {
                jvmMethodSignatureM155495z = null;
            }
            Method methodM152144v = jvmMethodSignatureM155495z != null ? accessor.getProperty().getContainer().m152144v(kotlinProperty.getNameResolver().getString(jvmMethodSignatureM155495z.m155459u()), kotlinProperty.getNameResolver().getString(jvmMethodSignatureM155495z.m155458t())) : null;
            if (methodM152144v != null) {
                if (!Modifier.isStatic(methodM152144v.getModifiers())) {
                    boundStatic = accessor.mo152079a0() ? new CallerImpl.Method.BoundInstance(methodM152144v, m152235f(accessor)) : new CallerImpl.Method.Instance(methodM152144v);
                } else if (m152233d(accessor)) {
                    boundStatic = accessor.mo152079a0() ? new CallerImpl.Method.BoundJvmStaticInObject(methodM152144v) : new CallerImpl.Method.JvmStaticInObject(methodM152144v);
                } else {
                    boundStatic = accessor.mo152079a0() ? new CallerImpl.Method.BoundStatic(methodM152144v, m152235f(accessor)) : new CallerImpl.Method.Static(methodM152144v);
                }
                boundInstance = boundStatic;
            } else if (InlineClassesUtilsKt.m156383e(accessor.getProperty().mo152221b0()) && Intrinsics.m151739e(accessor.getProperty().mo152221b0().getVisibility(), DescriptorVisibilities.f176745d)) {
                Class clsM152337h = InlineClassAwareCallerKt.m152337h(accessor.getProperty().mo152221b0().mo152520b());
                if (clsM152337h == null || (methodM152335f = InlineClassAwareCallerKt.m152335f(clsM152337h, accessor.getProperty().mo152221b0())) == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + accessor.getProperty() + " should have a field");
                }
                boundInstance = accessor.mo152079a0() ? new InternalUnderlyingValOfInlineClass.Bound(methodM152335f, m152235f(accessor)) : new InternalUnderlyingValOfInlineClass.Unbound(methodM152335f);
            } else {
                Field fieldM152219g0 = accessor.getProperty().m152219g0();
                if (fieldM152219g0 == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + accessor.getProperty());
                }
                boundInstance = m152232c(accessor, z2, fieldM152219g0);
            }
        } else if (jvmPropertySignatureM152273f instanceof JvmPropertySignature.JavaField) {
            boundInstance = m152232c(accessor, z2, ((JvmPropertySignature.JavaField) jvmPropertySignatureM152273f).getField());
        } else {
            if (!(jvmPropertySignatureM152273f instanceof JvmPropertySignature.JavaMethodProperty)) {
                if (!(jvmPropertySignatureM152273f instanceof JvmPropertySignature.MappedKotlinProperty)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z2) {
                    setterSignature = ((JvmPropertySignature.MappedKotlinProperty) jvmPropertySignatureM152273f).getGetterSignature();
                } else {
                    setterSignature = ((JvmPropertySignature.MappedKotlinProperty) jvmPropertySignatureM152273f).getSetterSignature();
                    if (setterSignature == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + accessor.getProperty());
                    }
                }
                Method methodM152144v2 = accessor.getProperty().getContainer().m152144v(setterSignature.m152054c(), setterSignature.m152053b());
                if (methodM152144v2 != null) {
                    Modifier.isStatic(methodM152144v2.getModifiers());
                    return accessor.mo152079a0() ? new CallerImpl.Method.BoundInstance(methodM152144v2, m152235f(accessor)) : new CallerImpl.Method.Instance(methodM152144v2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + accessor.getProperty());
            }
            if (z2) {
                setterMethod = ((JvmPropertySignature.JavaMethodProperty) jvmPropertySignatureM152273f).getGetterMethod();
            } else {
                JvmPropertySignature.JavaMethodProperty javaMethodProperty = (JvmPropertySignature.JavaMethodProperty) jvmPropertySignatureM152273f;
                setterMethod = javaMethodProperty.getSetterMethod();
                if (setterMethod == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + javaMethodProperty.getGetterMethod());
                }
            }
            boundInstance = accessor.mo152079a0() ? new CallerImpl.Method.BoundInstance(setterMethod, m152235f(accessor)) : new CallerImpl.Method.Instance(setterMethod);
        }
        return InlineClassAwareCallerKt.m152332c(boundInstance, accessor.mo152221b0(), false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    private static final CallerImpl m152232c(KPropertyImpl.Accessor accessor, boolean z2, Field field) {
        CallerImpl boundInstance;
        if (m152236g(accessor.getProperty().mo152221b0()) || !Modifier.isStatic(field.getModifiers())) {
            if (!z2) {
                boundInstance = accessor.mo152079a0() ? new CallerImpl.FieldSetter.BoundInstance(field, m152234e(accessor), m152235f(accessor)) : new CallerImpl.FieldSetter.Instance(field, m152234e(accessor));
            } else {
                if (!accessor.mo152079a0()) {
                    return new CallerImpl.FieldGetter.Instance(field);
                }
                boundInstance = new CallerImpl.FieldGetter.BoundInstance(field, m152235f(accessor));
            }
        } else if (m152233d(accessor)) {
            if (z2) {
                return accessor.mo152079a0() ? new CallerImpl.FieldGetter.BoundJvmStaticInObject(field) : new CallerImpl.FieldGetter.JvmStaticInObject(field);
            }
            boundInstance = accessor.mo152079a0() ? new CallerImpl.FieldSetter.BoundJvmStaticInObject(field, m152234e(accessor)) : new CallerImpl.FieldSetter.JvmStaticInObject(field, m152234e(accessor));
        } else {
            if (z2) {
                return new CallerImpl.FieldGetter.Static(field);
            }
            boundInstance = new CallerImpl.FieldSetter.Static(field, m152234e(accessor));
        }
        return boundInstance;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m152233d(KPropertyImpl.Accessor accessor) {
        return accessor.getProperty().mo152221b0().getAnnotations().mo152859X1(UtilKt.m152288j());
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m152234e(KPropertyImpl.Accessor accessor) {
        return !TypeUtils.m157397l(accessor.getProperty().mo152221b0().getType());
    }

    /* JADX INFO: renamed from: f */
    public static final Object m152235f(KPropertyImpl.Accessor accessor) {
        Intrinsics.m151744j(accessor, "<this>");
        return accessor.getProperty().m152216c0();
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m152236g(PropertyDescriptor propertyDescriptor) {
        DeclarationDescriptor containingDeclaration = propertyDescriptor.mo152520b();
        Intrinsics.m151743i(containingDeclaration, "containingDeclaration");
        if (!DescriptorUtils.m156376x(containingDeclaration)) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo152520b = containingDeclaration.mo152520b();
        return !(DescriptorUtils.m156342C(declarationDescriptorMo152520b) || DescriptorUtils.m156372t(declarationDescriptorMo152520b)) || ((propertyDescriptor instanceof DeserializedPropertyDescriptor) && JvmProtoBufUtil.m155603f(((DeserializedPropertyDescriptor) propertyDescriptor).mo156905J()));
    }
}
