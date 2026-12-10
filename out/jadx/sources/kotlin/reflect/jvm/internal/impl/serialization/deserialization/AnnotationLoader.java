package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* JADX INFO: loaded from: classes10.dex */
public interface AnnotationLoader<A> {
    /* JADX INFO: renamed from: a */
    List mo154070a(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i3, ProtoBuf.ValueParameter valueParameter);

    /* JADX INFO: renamed from: b */
    List mo154071b(ProtoContainer.Class r2);

    /* JADX INFO: renamed from: c */
    List mo154072c(ProtoContainer protoContainer, ProtoBuf.EnumEntry enumEntry);

    /* JADX INFO: renamed from: d */
    List mo154073d(ProtoBuf.TypeParameter typeParameter, NameResolver nameResolver);

    /* JADX INFO: renamed from: f */
    List mo154074f(ProtoContainer protoContainer, ProtoBuf.Property property);

    /* JADX INFO: renamed from: g */
    List mo154075g(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind);

    /* JADX INFO: renamed from: h */
    List mo154076h(ProtoBuf.Type type, NameResolver nameResolver);

    /* JADX INFO: renamed from: i */
    List mo154077i(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind);

    /* JADX INFO: renamed from: k */
    List mo154078k(ProtoContainer protoContainer, ProtoBuf.Property property);
}
