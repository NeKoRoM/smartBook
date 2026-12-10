package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes14.dex */
public interface CallableDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility, Substitutable<CallableDescriptor> {

    /* JADX INFO: loaded from: classes10.dex */
    public interface UserDataKey<V> {
    }

    /* JADX INFO: renamed from: A0 */
    List mo152663A0();

    /* JADX INFO: renamed from: M */
    Object mo152664M(UserDataKey userDataKey);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    CallableDescriptor mo152665a();

    /* JADX INFO: renamed from: b0 */
    ReceiverParameterDescriptor mo152666b0();

    /* JADX INFO: renamed from: e */
    Collection mo152667e();

    /* JADX INFO: renamed from: e0 */
    ReceiverParameterDescriptor mo152668e0();

    KotlinType getReturnType();

    List getTypeParameters();

    /* JADX INFO: renamed from: h */
    List mo152669h();

    /* JADX INFO: renamed from: n0 */
    boolean mo152670n0();
}
