package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes10.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitContextReceiver {

    /* JADX INFO: renamed from: c */
    private final CallableDescriptor f179374c;

    /* JADX INFO: renamed from: d */
    private final Name f179375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextReceiver(CallableDescriptor declarationDescriptor, KotlinType receiverType, Name name, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics.m151744j(declarationDescriptor, "declarationDescriptor");
        Intrinsics.m151744j(receiverType, "receiverType");
        this.f179374c = declarationDescriptor;
        this.f179375d = name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver
    /* JADX INFO: renamed from: a */
    public Name mo156731a() {
        return this.f179375d;
    }

    /* JADX INFO: renamed from: d */
    public CallableDescriptor m156732d() {
        return this.f179374c;
    }

    public String toString() {
        return "Cxt { " + m156732d() + " }";
    }
}
