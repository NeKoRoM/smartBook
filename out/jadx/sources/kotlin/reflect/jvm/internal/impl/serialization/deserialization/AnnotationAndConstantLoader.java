package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
public interface AnnotationAndConstantLoader<A, C> extends AnnotationLoader<A> {
    /* JADX INFO: renamed from: e */
    Object mo154051e(ProtoContainer protoContainer, ProtoBuf.Property property, KotlinType kotlinType);

    /* JADX INFO: renamed from: j */
    Object mo154052j(ProtoContainer protoContainer, ProtoBuf.Property property, KotlinType kotlinType);
}
