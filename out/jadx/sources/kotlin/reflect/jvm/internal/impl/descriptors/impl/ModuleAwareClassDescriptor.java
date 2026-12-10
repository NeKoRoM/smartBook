package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ModuleAwareClassDescriptor implements ClassDescriptor {

    /* JADX INFO: renamed from: b */
    public static final Companion f177060b = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope m153021a(ClassDescriptor classDescriptor, TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope memberScopeMo152878S;
            Intrinsics.m151744j(classDescriptor, "<this>");
            Intrinsics.m151744j(typeSubstitution, "typeSubstitution");
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScopeMo152878S = moduleAwareClassDescriptor.mo152878S(typeSubstitution, kotlinTypeRefiner)) != null) {
                return memberScopeMo152878S;
            }
            MemberScope memberScopeMo152685v0 = classDescriptor.mo152685v0(typeSubstitution);
            Intrinsics.m151743i(memberScopeMo152685v0, "this.getMemberScope(\n   …ubstitution\n            )");
            return memberScopeMo152685v0;
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope m153022b(ClassDescriptor classDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            MemberScope memberScopeMo152530o0;
            Intrinsics.m151744j(classDescriptor, "<this>");
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            ModuleAwareClassDescriptor moduleAwareClassDescriptor = classDescriptor instanceof ModuleAwareClassDescriptor ? (ModuleAwareClassDescriptor) classDescriptor : null;
            if (moduleAwareClassDescriptor != null && (memberScopeMo152530o0 = moduleAwareClassDescriptor.mo152530o0(kotlinTypeRefiner)) != null) {
                return memberScopeMo152530o0;
            }
            MemberScope memberScopeMo152682G = classDescriptor.mo152682G();
            Intrinsics.m151743i(memberScopeMo152682G, "this.unsubstitutedMemberScope");
            return memberScopeMo152682G;
        }
    }

    /* JADX INFO: renamed from: S */
    protected abstract MemberScope mo152878S(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo152665a() {
        return mo152665a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ DeclarationDescriptor mo152665a() {
        return mo152665a();
    }

    /* JADX INFO: renamed from: o0 */
    protected abstract MemberScope mo152530o0(KotlinTypeRefiner kotlinTypeRefiner);
}
