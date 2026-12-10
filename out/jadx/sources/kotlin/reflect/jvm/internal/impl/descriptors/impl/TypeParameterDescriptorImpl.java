package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.google.api.Service;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes2.dex */
public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {

    /* JADX INFO: renamed from: m */
    private final Function1 f177149m;

    /* JADX INFO: renamed from: n */
    private final List f177150n;

    /* JADX INFO: renamed from: o */
    private boolean f177151o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TypeParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z2, Variance variance, Name name, int i3, SourceElement sourceElement, Function1 function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, annotations, name, variance, z2, i3, sourceElement, supertypeLoopChecker);
        if (declarationDescriptor == null) {
            m153140S(19);
        }
        if (annotations == null) {
            m153140S(20);
        }
        if (variance == null) {
            m153140S(21);
        }
        if (name == null) {
            m153140S(22);
        }
        if (sourceElement == null) {
            m153140S(23);
        }
        if (supertypeLoopChecker == null) {
            m153140S(24);
        }
        if (storageManager == null) {
            m153140S(25);
        }
        this.f177150n = new ArrayList(1);
        this.f177151o = false;
        this.f177149m = function1;
    }

    /* JADX INFO: renamed from: J0 */
    private void m153133J0() {
        if (this.f177151o) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m153139Q0());
    }

    /* JADX INFO: renamed from: K0 */
    private void m153134K0() {
        if (this.f177151o) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m153139Q0());
        }
    }

    /* JADX INFO: renamed from: L0 */
    public static TypeParameterDescriptorImpl m153135L0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z2, Variance variance, Name name, int i3, SourceElement sourceElement, Function1 function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m153140S(12);
        }
        if (annotations == null) {
            m153140S(13);
        }
        if (variance == null) {
            m153140S(14);
        }
        if (name == null) {
            m153140S(15);
        }
        if (sourceElement == null) {
            m153140S(16);
        }
        if (supertypeLoopChecker == null) {
            m153140S(17);
        }
        if (storageManager == null) {
            m153140S(18);
        }
        return new TypeParameterDescriptorImpl(declarationDescriptor, annotations, z2, variance, name, i3, sourceElement, function1, supertypeLoopChecker, storageManager);
    }

    /* JADX INFO: renamed from: M0 */
    public static TypeParameterDescriptorImpl m153136M0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z2, Variance variance, Name name, int i3, SourceElement sourceElement, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m153140S(6);
        }
        if (annotations == null) {
            m153140S(7);
        }
        if (variance == null) {
            m153140S(8);
        }
        if (name == null) {
            m153140S(9);
        }
        if (sourceElement == null) {
            m153140S(10);
        }
        if (storageManager == null) {
            m153140S(11);
        }
        return m153135L0(declarationDescriptor, annotations, z2, variance, name, i3, sourceElement, null, SupertypeLoopChecker.EMPTY.f176802a, storageManager);
    }

    /* JADX INFO: renamed from: N0 */
    public static TypeParameterDescriptor m153137N0(DeclarationDescriptor declarationDescriptor, Annotations annotations, boolean z2, Variance variance, Name name, int i3, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m153140S(0);
        }
        if (annotations == null) {
            m153140S(1);
        }
        if (variance == null) {
            m153140S(2);
        }
        if (name == null) {
            m153140S(3);
        }
        if (storageManager == null) {
            m153140S(4);
        }
        TypeParameterDescriptorImpl typeParameterDescriptorImplM153136M0 = m153136M0(declarationDescriptor, annotations, z2, variance, name, i3, SourceElement.f176800a, storageManager);
        typeParameterDescriptorImplM153136M0.m153141I0(DescriptorUtilsKt.m156621j(declarationDescriptor).m152457y());
        typeParameterDescriptorImplM153136M0.m153143R0();
        return typeParameterDescriptorImplM153136M0;
    }

    /* JADX INFO: renamed from: O0 */
    private void m153138O0(KotlinType kotlinType) {
        if (KotlinTypeKt.m157237a(kotlinType)) {
            return;
        }
        this.f177150n.add(kotlinType);
    }

    /* JADX INFO: renamed from: Q0 */
    private String m153139Q0() {
        return getName() + " declared in " + DescriptorUtils.m156365m(mo152520b());
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153140S(int i3) {
        String str = (i3 == 5 || i3 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 5 || i3 == 28) ? 2 : 3];
        switch (i3) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i3 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i3 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i3) {
            case 5:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 5 && i3 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: G0 */
    protected void mo152901G0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m153140S(27);
        }
        Function1 function1 = this.f177149m;
        if (function1 == null) {
            return;
        }
        function1.invoke(kotlinType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    protected List mo152902H0() {
        m153133J0();
        List list = this.f177150n;
        if (list == null) {
            m153140S(28);
        }
        return list;
    }

    /* JADX INFO: renamed from: I0 */
    public void m153141I0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m153140S(26);
        }
        m153134K0();
        m153138O0(kotlinType);
    }

    /* JADX INFO: renamed from: P0 */
    public boolean m153142P0() {
        return this.f177151o;
    }

    /* JADX INFO: renamed from: R0 */
    public void m153143R0() {
        m153134K0();
        this.f177151o = true;
    }
}
