package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R!\u0010+\u001a\b\u0012\u0004\u0012\u00020'0&8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u00103¨\u00066"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "callable", "", "index", "Lkotlin/reflect/KParameter$Kind;", "kind", "Lkotlin/Function0;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "computeDescriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/jvm/internal/KCallableImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "c", "I", "getIndex", "Lkotlin/reflect/KParameter$Kind;", "getKind", "()Lkotlin/reflect/KParameter$Kind;", "f", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "g", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", "name", "Lkotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "type", "m", "()Z", "isOptional", "isVararg", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KParameterImpl implements KParameter {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ KProperty[] f176284h = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KCallableImpl callable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final KParameter.Kind kind;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal descriptor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal annotations;

    public KParameterImpl(KCallableImpl callable, int i3, KParameter.Kind kind, Function0 computeDescriptor) {
        Intrinsics.m151744j(callable, "callable");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i3;
        this.kind = kind;
        this.descriptor = ReflectProperties.m152251d(computeDescriptor);
        this.annotations = ReflectProperties.m152251d(new Function0<List<? extends Annotation>>() { // from class: kotlin.reflect.jvm.internal.KParameterImpl$annotations$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return UtilKt.m152283e(this.f176290g.m152200e());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final ParameterDescriptor m152200e() {
        Object objM152255c = this.descriptor.m152255c(this, f176284h[0]);
        Intrinsics.m151743i(objM152255c, "<get-descriptor>(...)");
        return (ParameterDescriptor) objM152255c;
    }

    @Override // kotlin.reflect.KParameter
    /* JADX INFO: renamed from: b */
    public boolean mo151934b() {
        ParameterDescriptor parameterDescriptorM152200e = m152200e();
        return (parameterDescriptorM152200e instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) parameterDescriptorM152200e).mo152837z0() != null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final KCallableImpl getCallable() {
        return this.callable;
    }

    public boolean equals(Object other) {
        if (other instanceof KParameterImpl) {
            KParameterImpl kParameterImpl = (KParameterImpl) other;
            if (Intrinsics.m151739e(this.callable, kParameterImpl.callable) && getIndex() == kParameterImpl.getIndex()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        Object objM152255c = this.annotations.m152255c(this, f176284h[1]);
        Intrinsics.m151743i(objM152255c, "<get-annotations>(...)");
        return (List) objM152255c;
    }

    @Override // kotlin.reflect.KParameter
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.reflect.KParameter
    public KParameter.Kind getKind() {
        return this.kind;
    }

    @Override // kotlin.reflect.KParameter
    public String getName() {
        ParameterDescriptor parameterDescriptorM152200e = m152200e();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM152200e instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM152200e : null;
        if (valueParameterDescriptor == null || valueParameterDescriptor.mo152520b().mo152670n0()) {
            return null;
        }
        Name name = valueParameterDescriptor.getName();
        Intrinsics.m151743i(name, "valueParameter.name");
        if (name.m155669h()) {
            return null;
        }
        return name.m155666b();
    }

    @Override // kotlin.reflect.KParameter
    public KType getType() {
        KotlinType type = m152200e().getType();
        Intrinsics.m151743i(type, "descriptor.type");
        return new KTypeImpl(type, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KParameterImpl$type$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Type invoke() {
                ParameterDescriptor parameterDescriptorM152200e = this.f176291g.m152200e();
                if (!(parameterDescriptorM152200e instanceof ReceiverParameterDescriptor) || !Intrinsics.m151739e(UtilKt.m152287i(this.f176291g.getCallable().mo152221b0()), parameterDescriptorM152200e) || this.f176291g.getCallable().mo152221b0().getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    return (Type) this.f176291g.getCallable().mo152074V().getParameterTypes().get(this.f176291g.getIndex());
                }
                DeclarationDescriptor declarationDescriptorMo152520b = this.f176291g.getCallable().mo152221b0().mo152520b();
                Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class clsM152294p = UtilKt.m152294p((ClassDescriptor) declarationDescriptorMo152520b);
                if (clsM152294p != null) {
                    return clsM152294p;
                }
                throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + parameterDescriptorM152200e);
            }
        });
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + getIndex();
    }

    @Override // kotlin.reflect.KParameter
    /* JADX INFO: renamed from: m */
    public boolean mo151935m() {
        ParameterDescriptor parameterDescriptorM152200e = m152200e();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM152200e instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM152200e : null;
        if (valueParameterDescriptor != null) {
            return DescriptorUtilsKt.m156614c(valueParameterDescriptor);
        }
        return false;
    }

    public String toString() {
        return ReflectionObjectRenderer.f176352a.m152263f(this);
    }
}
