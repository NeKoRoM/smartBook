package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: H */
    ValueParameterDescriptor mo152833H(CallableDescriptor callableDescriptor, Name name, int i3);

    /* JADX INFO: renamed from: P */
    boolean mo152834P();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ValueParameterDescriptor mo152665a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    CallableDescriptor mo152520b();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection mo152667e();

    int getIndex();

    /* JADX INFO: renamed from: u0 */
    boolean mo152835u0();

    /* JADX INFO: renamed from: w0 */
    boolean mo152836w0();

    /* JADX INFO: renamed from: z0 */
    KotlinType mo152837z0();
}
