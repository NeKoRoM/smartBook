package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes5.dex */
public final class ContextClassReceiver extends AbstractReceiverValue implements ImplicitContextReceiver {

    /* JADX INFO: renamed from: c */
    private final ClassDescriptor f179372c;

    /* JADX INFO: renamed from: d */
    private final Name f179373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextClassReceiver(ClassDescriptor classDescriptor, KotlinType receiverType, Name name, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        Intrinsics.m151744j(receiverType, "receiverType");
        this.f179372c = classDescriptor;
        this.f179373d = name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver
    /* JADX INFO: renamed from: a */
    public Name mo156731a() {
        return this.f179373d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f179372c + " }";
    }
}
