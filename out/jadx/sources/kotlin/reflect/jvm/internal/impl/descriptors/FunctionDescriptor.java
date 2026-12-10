package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes11.dex */
public interface FunctionDescriptor extends CallableMemberDescriptor {

    /* JADX INFO: loaded from: classes6.dex */
    public interface CopyBuilder<D extends FunctionDescriptor> {
        /* JADX INFO: renamed from: a */
        CopyBuilder mo152743a(ReceiverParameterDescriptor receiverParameterDescriptor);

        /* JADX INFO: renamed from: b */
        CopyBuilder mo152744b(ReceiverParameterDescriptor receiverParameterDescriptor);

        FunctionDescriptor build();

        /* JADX INFO: renamed from: c */
        CopyBuilder mo152745c(TypeSubstitution typeSubstitution);

        /* JADX INFO: renamed from: d */
        CopyBuilder mo152746d(CallableDescriptor.UserDataKey userDataKey, Object obj);

        /* JADX INFO: renamed from: e */
        CopyBuilder mo152747e();

        /* JADX INFO: renamed from: f */
        CopyBuilder mo152748f(Name name);

        /* JADX INFO: renamed from: g */
        CopyBuilder mo152749g();

        /* JADX INFO: renamed from: h */
        CopyBuilder mo152750h(KotlinType kotlinType);

        /* JADX INFO: renamed from: i */
        CopyBuilder mo152751i(CallableMemberDescriptor callableMemberDescriptor);

        /* JADX INFO: renamed from: j */
        CopyBuilder mo152752j(boolean z2);

        /* JADX INFO: renamed from: k */
        CopyBuilder mo152753k(List list);

        /* JADX INFO: renamed from: l */
        CopyBuilder mo152754l(Annotations annotations);

        /* JADX INFO: renamed from: m */
        CopyBuilder mo152755m();

        /* JADX INFO: renamed from: n */
        CopyBuilder mo152756n(List list);

        /* JADX INFO: renamed from: o */
        CopyBuilder mo152757o();

        /* JADX INFO: renamed from: p */
        CopyBuilder mo152758p(DescriptorVisibility descriptorVisibility);

        /* JADX INFO: renamed from: q */
        CopyBuilder mo152759q(Modality modality);

        /* JADX INFO: renamed from: r */
        CopyBuilder mo152760r(DeclarationDescriptor declarationDescriptor);

        /* JADX INFO: renamed from: s */
        CopyBuilder mo152761s(CallableMemberDescriptor.Kind kind);

        /* JADX INFO: renamed from: t */
        CopyBuilder mo152762t();
    }

    /* JADX INFO: renamed from: D0 */
    boolean mo152739D0();

    /* JADX INFO: renamed from: R */
    boolean mo152740R();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    FunctionDescriptor mo152665a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo152520b();

    /* JADX INFO: renamed from: c */
    FunctionDescriptor mo152680c(TypeSubstitutor typeSubstitutor);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection mo152667e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    /* JADX INFO: renamed from: l */
    CopyBuilder mo152741l();

    /* JADX INFO: renamed from: x */
    boolean mo152559x();

    /* JADX INFO: renamed from: x0 */
    FunctionDescriptor mo152742x0();
}
