package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f177314a;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f177314a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: a */
    public ExternalOverridabilityCondition.Contract mo153384a() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    /* JADX INFO: renamed from: b */
    public ExternalOverridabilityCondition.Result mo153385b(CallableDescriptor superDescriptor, CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(superDescriptor, "superDescriptor");
        Intrinsics.m151744j(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics.m151743i(typeParameters, "subDescriptor.typeParameters");
            if (typeParameters.isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfoM156424w = OverridingUtil.m156424w(superDescriptor, subDescriptor);
                if ((overrideCompatibilityInfoM156424w != null ? overrideCompatibilityInfoM156424w.m156443c() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List listMo152669h = javaMethodDescriptor.mo152669h();
                Intrinsics.m151743i(listMo152669h, "subDescriptor.valueParameters");
                Sequence sequenceD = SequencesKt.m157796D(CollectionsKt.m151120g0(listMo152669h), new Function1<ValueParameterDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition$isOverridable$signatureTypes$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final KotlinType invoke(ValueParameterDescriptor valueParameterDescriptor) {
                        return valueParameterDescriptor.getType();
                    }
                });
                KotlinType returnType = javaMethodDescriptor.getReturnType();
                Intrinsics.m151741g(returnType);
                Sequence sequenceI = SequencesKt.m157801I(sequenceD, returnType);
                ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = javaMethodDescriptor.mo152668e0();
                for (KotlinType kotlinType : SequencesKt.m157800H(sequenceI, CollectionsKt.m151046r(receiverParameterDescriptorMo152668e0 != null ? receiverParameterDescriptorMo152668e0.getType() : null))) {
                    if (!kotlinType.mo156537H0().isEmpty() && !(kotlinType.mo157219M0() instanceof RawTypeImpl)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                }
                CallableDescriptor callableDescriptorBuild = (CallableDescriptor) superDescriptor.mo152680c(new RawSubstitution(null, 1, null).m157353c());
                if (callableDescriptorBuild == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if (callableDescriptorBuild instanceof SimpleFunctionDescriptor) {
                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptorBuild;
                    List typeParameters2 = simpleFunctionDescriptor.getTypeParameters();
                    Intrinsics.m151743i(typeParameters2, "erasedSuper.typeParameters");
                    if (!typeParameters2.isEmpty()) {
                        callableDescriptorBuild = simpleFunctionDescriptor.mo152741l().mo152753k(CollectionsKt.m151042n()).build();
                        Intrinsics.m151741g(callableDescriptorBuild);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result resultM156443c = OverridingUtil.f179198f.m156430F(callableDescriptorBuild, subDescriptor, false).m156443c();
                Intrinsics.m151743i(resultM156443c, "DEFAULT.isOverridableByW…Descriptor, false).result");
                return WhenMappings.f177314a[resultM156443c.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
