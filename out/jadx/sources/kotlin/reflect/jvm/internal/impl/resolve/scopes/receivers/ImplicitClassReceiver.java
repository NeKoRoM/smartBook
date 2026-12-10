package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes6.dex */
public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver {

    /* JADX INFO: renamed from: a */
    private final ClassDescriptor f179377a;

    /* JADX INFO: renamed from: b */
    private final ImplicitClassReceiver f179378b;

    /* JADX INFO: renamed from: c */
    private final ClassDescriptor f179379c;

    public ImplicitClassReceiver(ClassDescriptor classDescriptor, ImplicitClassReceiver implicitClassReceiver) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        this.f179377a = classDescriptor;
        this.f179378b = implicitClassReceiver == null ? this : implicitClassReceiver;
        this.f179379c = classDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        SimpleType simpleTypeMo152678r = this.f179377a.mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "classDescriptor.defaultType");
        return simpleTypeMo152678r;
    }

    public boolean equals(Object obj) {
        ClassDescriptor classDescriptor = this.f179377a;
        ImplicitClassReceiver implicitClassReceiver = obj instanceof ImplicitClassReceiver ? (ImplicitClassReceiver) obj : null;
        return Intrinsics.m151739e(classDescriptor, implicitClassReceiver != null ? implicitClassReceiver.f179377a : null);
    }

    public int hashCode() {
        return this.f179377a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver
    /* JADX INFO: renamed from: k */
    public final ClassDescriptor mo156735k() {
        return this.f179377a;
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }
}
