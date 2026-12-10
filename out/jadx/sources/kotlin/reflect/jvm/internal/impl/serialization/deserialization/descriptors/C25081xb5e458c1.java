package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class C25081xb5e458c1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Parser f179652g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ByteArrayInputStream f179653h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ DeserializedMemberScope f179654i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25081xb5e458c1(Parser parser, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
        super(0);
        this.f179652g = parser;
        this.f179653h = byteArrayInputStream;
        this.f179654i = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MessageLite invoke() {
        return (MessageLite) this.f179652g.mo155720a(this.f179653h, this.f179654i.m156974p().m156815c().m156793j());
    }
}
