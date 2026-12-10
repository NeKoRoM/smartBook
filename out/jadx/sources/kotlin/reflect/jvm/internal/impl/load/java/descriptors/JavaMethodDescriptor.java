package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.OperatorChecks;

/* JADX INFO: loaded from: classes6.dex */
public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: I */
    public static final CallableDescriptor.UserDataKey f177489I = new CallableDescriptor.UserDataKey<ValueParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor.1
    };

    /* JADX INFO: renamed from: J */
    public static final CallableDescriptor.UserDataKey f177490J = new CallableDescriptor.UserDataKey<Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor.2
    };

    /* JADX INFO: renamed from: G */
    private ParameterNamesStatus f177491G;

    /* JADX INFO: renamed from: H */
    private final boolean f177492H;

    /* JADX INFO: loaded from: classes9.dex */
    private enum ParameterNamesStatus {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* JADX INFO: renamed from: b */
        public final boolean f177498b;

        /* JADX INFO: renamed from: c */
        public final boolean f177499c;

        ParameterNamesStatus(boolean z2, boolean z3) {
            this.f177498b = z2;
            this.f177499c = z3;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m153569a(int i3) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        /* JADX INFO: renamed from: b */
        public static ParameterNamesStatus m153570b(boolean z2, boolean z3) {
            ParameterNamesStatus parameterNamesStatus;
            if (z2) {
                parameterNamesStatus = z3 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                parameterNamesStatus = z3 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (parameterNamesStatus == null) {
                m153569a(0);
            }
            return parameterNamesStatus;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JavaMethodDescriptor(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations annotations, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, boolean z2) {
        super(declarationDescriptor, simpleFunctionDescriptor, annotations, name, kind, sourceElement);
        if (declarationDescriptor == null) {
            m153564S(0);
        }
        if (annotations == null) {
            m153564S(1);
        }
        if (name == null) {
            m153564S(2);
        }
        if (kind == null) {
            m153564S(3);
        }
        if (sourceElement == null) {
            m153564S(4);
        }
        this.f177491G = null;
        this.f177492H = z2;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153564S(int i3) {
        String str = (i3 == 13 || i3 == 18 || i3 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 13 || i3 == 18 || i3 == 21) ? 2 : 3];
        switch (i3) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i3 == 13) {
            objArr[1] = MobileAdsBridgeBase.initializeMethodName;
        } else if (i3 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i3 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 13 && i3 != 18 && i3 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: l1 */
    public static JavaMethodDescriptor m153565l1(DeclarationDescriptor declarationDescriptor, Annotations annotations, Name name, SourceElement sourceElement, boolean z2) {
        if (declarationDescriptor == null) {
            m153564S(5);
        }
        if (annotations == null) {
            m153564S(6);
        }
        if (name == null) {
            m153564S(7);
        }
        if (sourceElement == null) {
            m153564S(8);
        }
        return new JavaMethodDescriptor(declarationDescriptor, null, annotations, name, CallableMemberDescriptor.Kind.DECLARATION, sourceElement, z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public boolean mo152963M0() {
        return this.f177491G.f177498b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl
    /* JADX INFO: renamed from: k1 */
    public SimpleFunctionDescriptorImpl mo153119k1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list, List list2, List list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility, Map map) {
        if (list == null) {
            m153564S(9);
        }
        if (list2 == null) {
            m153564S(10);
        }
        if (list3 == null) {
            m153564S(11);
        }
        if (descriptorVisibility == null) {
            m153564S(12);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo153119k1 = super.mo153119k1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType, modality, descriptorVisibility, map);
        m152974b1(OperatorChecks.f180141a.m157651a(simpleFunctionDescriptorImplMo153119k1).m157661a());
        if (simpleFunctionDescriptorImplMo153119k1 == null) {
            m153564S(13);
        }
        return simpleFunctionDescriptorImplMo153119k1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo152557H0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m153564S(14);
        }
        if (kind == null) {
            m153564S(15);
        }
        if (annotations == null) {
            m153564S(16);
        }
        if (sourceElement == null) {
            m153564S(17);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name == null) {
            name = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(declarationDescriptor, simpleFunctionDescriptor, annotations, name, kind, sourceElement, this.f177492H);
        javaMethodDescriptor.m153568o1(mo152963M0(), mo152670n0());
        return javaMethodDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: n0 */
    public boolean mo152670n0() {
        return this.f177491G.f177499c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo153558j0(KotlinType kotlinType, List list, KotlinType kotlinType2, Pair pair) {
        if (list == null) {
            m153564S(19);
        }
        if (kotlinType2 == null) {
            m153564S(20);
        }
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) mo152741l().mo152756n(UtilKt.m153573a(list, mo152669h(), this)).mo152750h(kotlinType2).mo152744b(kotlinType == null ? null : DescriptorFactory.m156330i(this, kotlinType, Annotations.f176841A8.m152862b())).mo152755m().mo152749g().build();
        if (pair != null) {
            javaMethodDescriptor.m152966Q0((CallableDescriptor.UserDataKey) pair.m150681e(), pair.m150682f());
        }
        if (javaMethodDescriptor == null) {
            m153564S(21);
        }
        return javaMethodDescriptor;
    }

    /* JADX INFO: renamed from: o1 */
    public void m153568o1(boolean z2, boolean z3) {
        this.f177491G = ParameterNamesStatus.m153570b(z2, z3);
    }
}
