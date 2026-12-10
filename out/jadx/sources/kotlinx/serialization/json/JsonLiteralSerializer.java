package kotlinx.serialization.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.internal.JsonExceptionsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lkotlinx/serialization/json/JsonLiteralSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonLiteral;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/serialization/json/JsonLiteral;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/serialization/json/JsonLiteral;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class JsonLiteralSerializer implements KSerializer<JsonLiteral> {

    /* JADX INFO: renamed from: a */
    public static final JsonLiteralSerializer f182868a = new JsonLiteralSerializer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.m159949b("kotlinx.serialization.json.JsonLiteral", PrimitiveKind.STRING.f182589a);

    private JsonLiteralSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonLiteral deserialize(Decoder decoder) {
        Intrinsics.m151744j(decoder, "decoder");
        JsonElement jsonElementMo160406t = JsonElementSerializersKt.m160436d(decoder).mo160406t();
        if (jsonElementMo160406t instanceof JsonLiteral) {
            return (JsonLiteral) jsonElementMo160406t;
        }
        throw JsonExceptionsKt.m160638f(-1, "Unexpected JSON element, expected JsonLiteral, had " + Reflection.m151767b(jsonElementMo160406t.getClass()), jsonElementMo160406t.toString());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, JsonLiteral value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        JsonElementSerializersKt.m160440h(encoder);
        if (value.getIsString()) {
            encoder.mo160006v(value.getContent());
            return;
        }
        if (value.getCoerceToInlineType() != null) {
            encoder.mo159993h(value.getCoerceToInlineType()).mo160006v(value.getContent());
            return;
        }
        Long lP = StringsKt.m157952p(value.getContent());
        if (lP != null) {
            encoder.mo159982A(lP.longValue());
            return;
        }
        ULong uLongM158096i = UStringsKt.m158096i(value.getContent());
        if (uLongM158096i != null) {
            encoder.mo159993h(BuiltinSerializersKt.m159919x(ULong.INSTANCE).getDescriptor()).mo159982A(uLongM158096i.getData());
            return;
        }
        Double dK = StringsKt.m157947k(value.getContent());
        if (dK != null) {
            encoder.mo160008x(dK.doubleValue());
            return;
        }
        Boolean boolN1 = StringsKt.m158042n1(value.getContent());
        if (boolN1 != null) {
            encoder.mo159997l(boolN1.booleanValue());
        } else {
            encoder.mo160006v(value.getContent());
        }
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
