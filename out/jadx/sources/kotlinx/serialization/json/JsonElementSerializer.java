package kotlinx.serialization.json;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/serialization/json/JsonElementSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonElement;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", C13832nb.f102296q, "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/serialization/json/JsonElement;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "m", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
public final class JsonElementSerializer implements KSerializer<JsonElement> {

    /* JADX INFO: renamed from: a */
    public static final JsonElementSerializer f182862a = new JsonElementSerializer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.m159951d("kotlinx.serialization.json.JsonElement", PolymorphicKind.SEALED.f182580a, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.json.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return JsonElementSerializer.m160425g((ClassSerialDescriptorBuilder) obj);
        }
    });

    private JsonElementSerializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m160425g(ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.m151744j(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "JsonPrimitive", JsonElementSerializersKt.m160438f(new Function0() { // from class: kotlinx.serialization.json.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonElementSerializer.m160426h();
            }
        }), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "JsonNull", JsonElementSerializersKt.m160438f(new Function0() { // from class: kotlinx.serialization.json.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonElementSerializer.m160427i();
            }
        }), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "JsonLiteral", JsonElementSerializersKt.m160438f(new Function0() { // from class: kotlinx.serialization.json.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonElementSerializer.m160428j();
            }
        }), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "JsonObject", JsonElementSerializersKt.m160438f(new Function0() { // from class: kotlinx.serialization.json.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonElementSerializer.m160429k();
            }
        }), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "JsonArray", JsonElementSerializersKt.m160438f(new Function0() { // from class: kotlinx.serialization.json.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JsonElementSerializer.m160430l();
            }
        }), null, false, 12, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final SerialDescriptor m160426h() {
        return JsonPrimitiveSerializer.f182884a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final SerialDescriptor m160427i() {
        return JsonNullSerializer.f182876a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final SerialDescriptor m160428j() {
        return JsonLiteralSerializer.f182868a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final SerialDescriptor m160429k() {
        return JsonObjectSerializer.f182879a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final SerialDescriptor m160430l() {
        return JsonArraySerializer.f182818a.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public JsonElement deserialize(Decoder decoder) {
        Intrinsics.m151744j(decoder, "decoder");
        return JsonElementSerializersKt.m160436d(decoder).mo160406t();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, JsonElement value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        JsonElementSerializersKt.m160440h(encoder);
        if (value instanceof JsonPrimitive) {
            encoder.mo39151e(JsonPrimitiveSerializer.f182884a, value);
        } else if (value instanceof JsonObject) {
            encoder.mo39151e(JsonObjectSerializer.f182879a, value);
        } else {
            if (!(value instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.mo39151e(JsonArraySerializer.f182818a, value);
        }
    }
}
