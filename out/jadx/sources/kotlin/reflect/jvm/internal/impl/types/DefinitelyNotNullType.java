package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

/* JADX INFO: loaded from: classes9.dex */
public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeParameter, DefinitelyNotNullTypeMarker {

    /* JADX INFO: renamed from: f */
    public static final Companion f179770f = new Companion(null);

    /* JADX INFO: renamed from: c */
    private final SimpleType f179771c;

    /* JADX INFO: renamed from: d */
    private final boolean f179772d;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final boolean m157175a(UnwrappedType unwrappedType) {
            return (unwrappedType.mo156539J0() instanceof NewTypeVariableConstructor) || (unwrappedType.mo156539J0().mo152538d() instanceof TypeParameterDescriptor) || (unwrappedType instanceof NewCapturedType) || (unwrappedType instanceof StubTypeForBuilderInference);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ DefinitelyNotNullType m157176c(Companion companion, UnwrappedType unwrappedType, boolean z2, boolean z3, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            if ((i3 & 4) != 0) {
                z3 = false;
            }
            return companion.m157178b(unwrappedType, z2, z3);
        }

        /* JADX INFO: renamed from: d */
        private final boolean m157177d(UnwrappedType unwrappedType, boolean z2) {
            if (!m157175a(unwrappedType)) {
                return false;
            }
            if (unwrappedType instanceof StubTypeForBuilderInference) {
                return TypeUtils.m157397l(unwrappedType);
            }
            ClassifierDescriptor classifierDescriptorMo152538d = unwrappedType.mo156539J0().mo152538d();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = classifierDescriptorMo152538d instanceof TypeParameterDescriptorImpl ? (TypeParameterDescriptorImpl) classifierDescriptorMo152538d : null;
            if (typeParameterDescriptorImpl == null || typeParameterDescriptorImpl.m153142P0()) {
                return (z2 && (unwrappedType.mo156539J0().mo152538d() instanceof TypeParameterDescriptor)) ? TypeUtils.m157397l(unwrappedType) : !NullabilityChecker.f179935a.m157528a(unwrappedType);
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final DefinitelyNotNullType m157178b(UnwrappedType type, boolean z2, boolean z3) {
            Intrinsics.m151744j(type, "type");
            if (type instanceof DefinitelyNotNullType) {
                return (DefinitelyNotNullType) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z3 && !m157177d(type, z2)) {
                return null;
            }
            if (type instanceof FlexibleType) {
                FlexibleType flexibleType = (FlexibleType) type;
                Intrinsics.m151739e(flexibleType.m157194R0().mo156539J0(), flexibleType.m157195S0().mo156539J0());
            }
            return new DefinitelyNotNullType(FlexibleTypesKt.m157204c(type).mo153881N0(false), z2, defaultConstructorMarker);
        }
    }

    private DefinitelyNotNullType(SimpleType simpleType, boolean z2) {
        this.f179771c = simpleType;
        this.f179772d = z2;
    }

    public /* synthetic */ DefinitelyNotNullType(SimpleType simpleType, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(simpleType, z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: E0 */
    public boolean mo153951E0() {
        return (mo153955S0().mo156539J0() instanceof NewTypeVariableConstructor) || (mo153955S0().mo156539J0().mo152538d() instanceof TypeParameterDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        return z2 ? mo153955S0().mo153881N0(z2) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new DefinitelyNotNullType(mo153955S0().mo153883P0(newAttributes), this.f179772d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: S0 */
    protected SimpleType mo153955S0() {
        return this.f179771c;
    }

    /* JADX INFO: renamed from: V0 */
    public final SimpleType m157173V0() {
        return this.f179771c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public DefinitelyNotNullType mo153956U0(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        return new DefinitelyNotNullType(delegate, this.f179772d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.CustomTypeParameter
    /* JADX INFO: renamed from: p0 */
    public KotlinType mo153959p0(KotlinType replacement) {
        Intrinsics.m151744j(replacement, "replacement");
        return SpecialTypesKt.m157255e(replacement.mo157219M0(), this.f179772d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
    public String toString() {
        return mo153955S0() + " & Any";
    }
}
