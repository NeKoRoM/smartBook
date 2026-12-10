package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes13.dex */
public final class DescriptorEquivalenceForOverrides {

    /* JADX INFO: renamed from: a */
    public static final DescriptorEquivalenceForOverrides f179174a = new DescriptorEquivalenceForOverrides();

    private DescriptorEquivalenceForOverrides() {
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m156307c(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z2, boolean z3, boolean z4, KotlinTypeRefiner kotlinTypeRefiner, int i3, Object obj) {
        return descriptorEquivalenceForOverrides.m156314b(callableDescriptor, callableDescriptor2, z2, (i3 & 8) != 0 ? true : z3, (i3 & 16) != 0 ? false : z4, kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m156308d(boolean z2, final CallableDescriptor a3, final CallableDescriptor b3, TypeConstructor c3, TypeConstructor c4) {
        Intrinsics.m151744j(a3, "$a");
        Intrinsics.m151744j(b3, "$b");
        Intrinsics.m151744j(c3, "c1");
        Intrinsics.m151744j(c4, "c2");
        if (Intrinsics.m151739e(c3, c4)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = c3.mo152538d();
        ClassifierDescriptor classifierDescriptorMo152538d2 = c4.mo152538d();
        if ((classifierDescriptorMo152538d instanceof TypeParameterDescriptor) && (classifierDescriptorMo152538d2 instanceof TypeParameterDescriptor)) {
            return f179174a.m156317i((TypeParameterDescriptor) classifierDescriptorMo152538d, (TypeParameterDescriptor) classifierDescriptorMo152538d2, z2, new Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
                    return Boolean.valueOf(Intrinsics.m151739e(declarationDescriptor, a3) && Intrinsics.m151739e(declarationDescriptor2, b3));
                }
            });
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m156309e(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        return Intrinsics.m151739e(classDescriptor.mo152527m(), classDescriptor2.mo152527m());
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m156310g(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z3 = true;
        }
        return descriptorEquivalenceForOverrides.m156315f(declarationDescriptor, declarationDescriptor2, z2, z3);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m156311j(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides, TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, boolean z2, Function2 function2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function2 = new Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areTypeParametersEquivalent$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
                    return Boolean.FALSE;
                }
            };
        }
        return descriptorEquivalenceForOverrides.m156317i(typeParameterDescriptor, typeParameterDescriptor2, z2, function2);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m156312k(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, Function2 function2, boolean z2) {
        DeclarationDescriptor declarationDescriptorMo152520b = declarationDescriptor.mo152520b();
        DeclarationDescriptor declarationDescriptorMo152520b2 = declarationDescriptor2.mo152520b();
        return ((declarationDescriptorMo152520b instanceof CallableMemberDescriptor) || (declarationDescriptorMo152520b2 instanceof CallableMemberDescriptor)) ? ((Boolean) function2.invoke(declarationDescriptorMo152520b, declarationDescriptorMo152520b2)).booleanValue() : m156310g(this, declarationDescriptorMo152520b, declarationDescriptorMo152520b2, z2, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    private final SourceElement m156313l(CallableDescriptor callableDescriptor) {
        while (callableDescriptor instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) callableDescriptor;
            if (callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection overriddenDescriptors = callableMemberDescriptor.mo152667e();
            Intrinsics.m151743i(overriddenDescriptors, "overriddenDescriptors");
            callableDescriptor = (CallableMemberDescriptor) CollectionsKt.m151112Z0(overriddenDescriptors);
            if (callableDescriptor == null) {
                return null;
            }
        }
        return callableDescriptor.mo152521f();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m156314b(final CallableDescriptor a3, final CallableDescriptor b3, final boolean z2, boolean z3, boolean z4, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics.m151739e(a3, b3)) {
            return true;
        }
        if (!Intrinsics.m151739e(a3.getName(), b3.getName())) {
            return false;
        }
        if (z3 && (a3 instanceof MemberDescriptor) && (b3 instanceof MemberDescriptor) && ((MemberDescriptor) a3).mo152531q0() != ((MemberDescriptor) b3).mo152531q0()) {
            return false;
        }
        if ((Intrinsics.m151739e(a3.mo152520b(), b3.mo152520b()) && (!z2 || !Intrinsics.m151739e(m156313l(a3), m156313l(b3)))) || DescriptorUtils.m156344E(a3) || DescriptorUtils.m156344E(b3) || !m156312k(a3, b3, new Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
                return Boolean.FALSE;
            }
        }, z2)) {
            return false;
        }
        OverridingUtil overridingUtilM156411i = OverridingUtil.m156411i(kotlinTypeRefiner, new KotlinTypeChecker.TypeConstructorEquality(z2, a3, b3) { // from class: kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides$$Lambda$0

            /* JADX INFO: renamed from: a */
            private final boolean f179175a;

            /* JADX INFO: renamed from: b */
            private final CallableDescriptor f179176b;

            /* JADX INFO: renamed from: c */
            private final CallableDescriptor f179177c;

            {
                this.f179175a = z2;
                this.f179176b = a3;
                this.f179177c = b3;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality
            /* JADX INFO: renamed from: a */
            public boolean mo156318a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
                return DescriptorEquivalenceForOverrides.m156308d(this.f179175a, this.f179176b, this.f179177c, typeConstructor, typeConstructor2);
            }
        });
        Intrinsics.m151743i(overridingUtilM156411i, "create(kotlinTypeRefiner…= a && y == b }\n        }");
        OverridingUtil.OverrideCompatibilityInfo.Result resultM156443c = overridingUtilM156411i.m156429E(a3, b3, null, !z4).m156443c();
        OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        return resultM156443c == result && overridingUtilM156411i.m156429E(b3, a3, null, z4 ^ true).m156443c() == result;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m156315f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2, boolean z2, boolean z3) {
        if ((declarationDescriptor instanceof ClassDescriptor) && (declarationDescriptor2 instanceof ClassDescriptor)) {
            return m156309e((ClassDescriptor) declarationDescriptor, (ClassDescriptor) declarationDescriptor2);
        }
        if ((declarationDescriptor instanceof TypeParameterDescriptor) && (declarationDescriptor2 instanceof TypeParameterDescriptor)) {
            return m156311j(this, (TypeParameterDescriptor) declarationDescriptor, (TypeParameterDescriptor) declarationDescriptor2, z2, null, 8, null);
        }
        if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            return m156307c(this, (CallableDescriptor) declarationDescriptor, (CallableDescriptor) declarationDescriptor2, z2, z3, false, KotlinTypeRefiner.Default.f179911a, 16, null);
        }
        return ((declarationDescriptor instanceof PackageFragmentDescriptor) && (declarationDescriptor2 instanceof PackageFragmentDescriptor)) ? Intrinsics.m151739e(((PackageFragmentDescriptor) declarationDescriptor).mo152790d(), ((PackageFragmentDescriptor) declarationDescriptor2).mo152790d()) : Intrinsics.m151739e(declarationDescriptor, declarationDescriptor2);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m156316h(TypeParameterDescriptor a3, TypeParameterDescriptor b3, boolean z2) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return m156311j(this, a3, b3, z2, null, 8, null);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m156317i(TypeParameterDescriptor a3, TypeParameterDescriptor b3, boolean z2, Function2 equivalentCallables) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        Intrinsics.m151744j(equivalentCallables, "equivalentCallables");
        if (Intrinsics.m151739e(a3, b3)) {
            return true;
        }
        return !Intrinsics.m151739e(a3.mo152520b(), b3.mo152520b()) && m156312k(a3, b3, equivalentCallables, z2) && a3.getIndex() == b3.getIndex();
    }
}
