package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes9.dex */
public interface DeserializedMemberDescriptor extends DeserializedDescriptor, MemberDescriptor, DescriptorWithContainerSource {
    /* JADX INFO: renamed from: J */
    MessageLite mo156905J();

    /* JADX INFO: renamed from: Z */
    NameResolver mo156906Z();

    /* JADX INFO: renamed from: a0 */
    DeserializedContainerSource mo156907a0();

    /* JADX INFO: renamed from: z */
    TypeTable mo156911z();
}
