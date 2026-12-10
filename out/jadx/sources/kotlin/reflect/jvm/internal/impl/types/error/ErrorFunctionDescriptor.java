package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

/* JADX INFO: loaded from: classes12.dex */
public final class ErrorFunctionDescriptor extends SimpleFunctionDescriptorImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorFunctionDescriptor(ClassDescriptor containingDeclaration) {
        super(containingDeclaration, null, Annotations.f176841A8.m152862b(), Name.m155665j(ErrorEntity.ERROR_FUNCTION.m157558b()), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.f176800a);
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        mo152964N0(null, null, CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), ErrorUtils.m157577d(ErrorTypeKind.f180048m, new String[0]), Modality.OPEN, DescriptorVisibilities.f176746e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: H0 */
    protected FunctionDescriptorImpl mo152557H0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement source) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(source, "source");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: M */
    public Object mo152664M(CallableDescriptor.UserDataKey key) {
        Intrinsics.m151744j(key, "key");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: Q */
    public void mo152671Q(Collection overriddenDescriptors) {
        Intrinsics.m151744j(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SimpleFunctionDescriptor mo152672d0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility visibility, CallableMemberDescriptor.Kind kind, boolean z2) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(modality, "modality");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(kind, "kind");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* JADX INFO: renamed from: l */
    public FunctionDescriptor.CopyBuilder mo152741l() {
        return new FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.types.error.ErrorFunctionDescriptor$newCopyBuilder$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: a */
            public FunctionDescriptor.CopyBuilder mo152743a(ReceiverParameterDescriptor receiverParameterDescriptor) {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: b */
            public FunctionDescriptor.CopyBuilder mo152744b(ReceiverParameterDescriptor receiverParameterDescriptor) {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: c */
            public FunctionDescriptor.CopyBuilder mo152745c(TypeSubstitution substitution) {
                Intrinsics.m151744j(substitution, "substitution");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: d */
            public FunctionDescriptor.CopyBuilder mo152746d(CallableDescriptor.UserDataKey userDataKey, Object obj) {
                Intrinsics.m151744j(userDataKey, "userDataKey");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: e */
            public FunctionDescriptor.CopyBuilder mo152747e() {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: f */
            public FunctionDescriptor.CopyBuilder mo152748f(Name name) {
                Intrinsics.m151744j(name, "name");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: g */
            public FunctionDescriptor.CopyBuilder mo152749g() {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: h */
            public FunctionDescriptor.CopyBuilder mo152750h(KotlinType type) {
                Intrinsics.m151744j(type, "type");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: i */
            public FunctionDescriptor.CopyBuilder mo152751i(CallableMemberDescriptor callableMemberDescriptor) {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: j */
            public FunctionDescriptor.CopyBuilder mo152752j(boolean z2) {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: k */
            public FunctionDescriptor.CopyBuilder mo152753k(List parameters) {
                Intrinsics.m151744j(parameters, "parameters");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: l */
            public FunctionDescriptor.CopyBuilder mo152754l(Annotations additionalAnnotations) {
                Intrinsics.m151744j(additionalAnnotations, "additionalAnnotations");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: m */
            public FunctionDescriptor.CopyBuilder mo152755m() {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: n */
            public FunctionDescriptor.CopyBuilder mo152756n(List parameters) {
                Intrinsics.m151744j(parameters, "parameters");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: o */
            public FunctionDescriptor.CopyBuilder mo152757o() {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: p */
            public FunctionDescriptor.CopyBuilder mo152758p(DescriptorVisibility visibility) {
                Intrinsics.m151744j(visibility, "visibility");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: q */
            public FunctionDescriptor.CopyBuilder mo152759q(Modality modality) {
                Intrinsics.m151744j(modality, "modality");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: r */
            public FunctionDescriptor.CopyBuilder mo152760r(DeclarationDescriptor owner) {
                Intrinsics.m151744j(owner, "owner");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: s */
            public FunctionDescriptor.CopyBuilder mo152761s(CallableMemberDescriptor.Kind kind) {
                Intrinsics.m151744j(kind, "kind");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: t */
            public FunctionDescriptor.CopyBuilder mo152762t() {
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public SimpleFunctionDescriptor build() {
                return this.f179959a;
            }
        };
    }
}
