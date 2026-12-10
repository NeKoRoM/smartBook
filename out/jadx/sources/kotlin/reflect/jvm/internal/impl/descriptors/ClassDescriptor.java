package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

/* JADX INFO: loaded from: classes6.dex */
public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
    /* JADX INFO: renamed from: F */
    MemberScope mo152681F();

    /* JADX INFO: renamed from: F0 */
    boolean mo152510F0();

    /* JADX INFO: renamed from: G */
    MemberScope mo152682G();

    /* JADX INFO: renamed from: U */
    ReceiverParameterDescriptor mo152683U();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ClassDescriptor mo152665a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo152520b();

    /* JADX INFO: renamed from: f0 */
    ValueClassRepresentation mo152522f0();

    /* JADX INFO: renamed from: g */
    Collection mo152523g();

    ClassKind getKind();

    DescriptorVisibility getVisibility();

    /* JADX INFO: renamed from: i */
    Modality mo152525i();

    /* JADX INFO: renamed from: i0 */
    List mo152684i0();

    boolean isInline();

    /* JADX INFO: renamed from: k0 */
    boolean mo152526k0();

    /* JADX INFO: renamed from: m0 */
    boolean mo152528m0();

    /* JADX INFO: renamed from: n */
    Collection mo152529n();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    SimpleType mo152678r();

    /* JADX INFO: renamed from: r0 */
    MemberScope mo152532r0();

    /* JADX INFO: renamed from: s */
    List mo152533s();

    /* JADX INFO: renamed from: s0 */
    ClassDescriptor mo152534s0();

    /* JADX INFO: renamed from: t */
    boolean mo152535t();

    /* JADX INFO: renamed from: v0 */
    MemberScope mo152685v0(TypeSubstitution typeSubstitution);

    /* JADX INFO: renamed from: y */
    ClassConstructorDescriptor mo152537y();
}
