package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.NamedValueDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H$¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010.\u001a\u00020!H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b4\u00103J\u0017\u00106\u001a\u0002052\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020C2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bI\u0010\u0016J\u001f\u0010L\u001a\u00020K2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010J\u001a\u00020!H\u0014¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020K2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bN\u0010OR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010S\u001a\u0004\bT\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\u0082\u0001\u0003abc¨\u0006d"}, m150671d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/JsonElement;", "value", "", "polymorphicDiscriminator", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)V", "Lkotlinx/serialization/json/JsonPrimitive;", "literal", "primitive", "tag", "", "E0", "(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "o0", "()Lkotlinx/serialization/json/JsonElement;", "currentTag", "D0", "(Ljava/lang/String;)Ljava/lang/String;", "t", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "parentName", "childName", "g0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/encoding/CompositeDecoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "D", "()Z", "n0", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "enumDescriptor", "", "t0", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "y0", "(Ljava/lang/String;)Z", "p0", "", "q0", "(Ljava/lang/String;)B", "", "z0", "(Ljava/lang/String;)S", "w0", "(Ljava/lang/String;)I", "", "x0", "(Ljava/lang/String;)J", "", "u0", "(Ljava/lang/String;)F", "", "s0", "(Ljava/lang/String;)D", "", "r0", "(Ljava/lang/String;)C", "A0", "inlineDescriptor", "Lkotlinx/serialization/encoding/Decoder;", "v0", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "x", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/json/Json;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/JsonElement;", "C0", "e", "Ljava/lang/String;", "B0", "()Ljava/lang/String;", "Lkotlinx/serialization/json/JsonConfiguration;", "f", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Lkotlinx/serialization/modules/SerializersModule;", "a", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeListDecoder;", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final JsonElement value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String polymorphicDiscriminator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    protected final JsonConfiguration configuration;

    private AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str) {
        this.json = json;
        this.value = jsonElement;
        this.polymorphicDiscriminator = str;
        this.configuration = getJson().getConfiguration();
    }

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement, (i3 & 4) != 0 ? null : str, null);
    }

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement, str);
    }

    /* JADX INFO: renamed from: E0 */
    private final Void m160527E0(JsonPrimitive literal, String primitive, String tag) {
        StringBuilder sb;
        String str;
        if (StringsKt.m157971R(primitive, "i", false, 2, null)) {
            sb = new StringBuilder();
            str = "an ";
        } else {
            sb = new StringBuilder();
            str = "a ";
        }
        sb.append(str);
        sb.append(primitive);
        throw JsonExceptionsKt.m160638f(-1, "Failed to parse literal '" + literal + "' as " + sb.toString() + " value at element: " + m160533D0(tag), m160535o0().toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public String mo160295Y(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (!(jsonElementMo160534n0 instanceof JsonPrimitive)) {
            throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of string at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
        if (!(jsonPrimitive instanceof JsonLiteral)) {
            throw JsonExceptionsKt.m160638f(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + m160533D0(tag), m160535o0().toString());
        }
        JsonLiteral jsonLiteral = (JsonLiteral) jsonPrimitive;
        if (jsonLiteral.getIsString() || getJson().getConfiguration().getIsLenient()) {
            return jsonLiteral.getContent();
        }
        throw JsonExceptionsKt.m160638f(-1, "String literal for key '" + tag + "' should be quoted at element: " + m160533D0(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", m160535o0().toString());
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    protected final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public JsonElement getValue() {
        return this.value;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: D */
    public boolean mo39139D() {
        return !(m160535o0() instanceof JsonNull);
    }

    /* JADX INFO: renamed from: D0 */
    public final String m160533D0(String currentTag) {
        Intrinsics.m151744j(currentTag, "currentTag");
        return m160185k0() + '.' + currentTag;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: G */
    public Object mo39140G(DeserializationStrategy deserializer) {
        JsonPrimitive jsonPrimitiveM160416j;
        Intrinsics.m151744j(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractPolymorphicSerializer) || getJson().getConfiguration().getUseArrayPolymorphism()) {
            return deserializer.deserialize(this);
        }
        AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) deserializer;
        String strM160700c = PolymorphicKt.m160700c(abstractPolymorphicSerializer.getDescriptor(), getJson());
        JsonElement jsonElementMo160406t = mo160406t();
        String serialName = abstractPolymorphicSerializer.getDescriptor().getSerialName();
        if (jsonElementMo160406t instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElementMo160406t;
            JsonElement jsonElement = (JsonElement) jsonObject.get(strM160700c);
            try {
                DeserializationStrategy deserializationStrategyM159829a = PolymorphicSerializerKt.m159829a((AbstractPolymorphicSerializer) deserializer, this, (jsonElement == null || (jsonPrimitiveM160416j = JsonElementKt.m160416j(jsonElement)) == null) ? null : JsonElementKt.m160412f(jsonPrimitiveM160416j));
                Intrinsics.m151742h(deserializationStrategyM159829a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return TreeJsonDecoderKt.m160738b(getJson(), strM160700c, jsonObject, deserializationStrategyM159829a);
            } catch (SerializationException e3) {
                String message = e3.getMessage();
                Intrinsics.m151741g(message);
                throw JsonExceptionsKt.m160638f(-1, message, jsonObject.toString());
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonObject.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160406t.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + m160185k0(), jsonElementMo160406t.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a */
    public SerializersModule getSerializersModule() {
        return getJson().getSerializersModule();
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: b */
    public CompositeDecoder mo159961b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        JsonElement jsonElementM160535o0 = m160535o0();
        SerialKind kind = descriptor.getKind();
        if (Intrinsics.m151739e(kind, StructureKind.LIST.f182611a) || (kind instanceof PolymorphicKind)) {
            Json json = getJson();
            String serialName = descriptor.getSerialName();
            if (jsonElementM160535o0 instanceof JsonArray) {
                return new JsonTreeListDecoder(json, (JsonArray) jsonElementM160535o0);
            }
            throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonArray.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementM160535o0.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + m160185k0(), jsonElementM160535o0.toString());
        }
        if (!Intrinsics.m151739e(kind, StructureKind.MAP.f182612a)) {
            Json json2 = getJson();
            String serialName2 = descriptor.getSerialName();
            if (jsonElementM160535o0 instanceof JsonObject) {
                return new JsonTreeDecoder(json2, (JsonObject) jsonElementM160535o0, this.polymorphicDiscriminator, null, 8, null);
            }
            throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonObject.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementM160535o0.getClass()).mo151714I() + " as the serialized body of " + serialName2 + " at element: " + m160185k0(), jsonElementM160535o0.toString());
        }
        Json json3 = getJson();
        SerialDescriptor serialDescriptorM160746a = WriteModeKt.m160746a(descriptor.mo55169d(0), json3.getSerializersModule());
        SerialKind kind2 = serialDescriptorM160746a.getKind();
        if ((kind2 instanceof PrimitiveKind) || Intrinsics.m151739e(kind2, SerialKind.ENUM.f182609a)) {
            Json json4 = getJson();
            String serialName3 = descriptor.getSerialName();
            if (jsonElementM160535o0 instanceof JsonObject) {
                return new JsonTreeMapDecoder(json4, (JsonObject) jsonElementM160535o0);
            }
            throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonObject.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementM160535o0.getClass()).mo151714I() + " as the serialized body of " + serialName3 + " at element: " + m160185k0(), jsonElementM160535o0.toString());
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw JsonExceptionsKt.m160636d(serialDescriptorM160746a);
        }
        Json json5 = getJson();
        String serialName4 = descriptor.getSerialName();
        if (jsonElementM160535o0 instanceof JsonArray) {
            return new JsonTreeListDecoder(json5, (JsonArray) jsonElementM160535o0);
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonArray.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementM160535o0.getClass()).mo151714I() + " as the serialized body of " + serialName4 + " at element: " + m160185k0(), jsonElementM160535o0.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public Json getJson() {
        return this.json;
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    /* JADX INFO: renamed from: g0 */
    protected String mo160181g0(String parentName, String childName) {
        Intrinsics.m151744j(parentName, "parentName");
        Intrinsics.m151744j(childName, "childName");
        return childName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: n0 */
    public abstract JsonElement mo160534n0(String tag);

    /* JADX INFO: renamed from: o0 */
    protected final JsonElement m160535o0() {
        JsonElement jsonElementMo160534n0;
        String str = (String) m160297a0();
        return (str == null || (jsonElementMo160534n0 = mo160534n0(str)) == null) ? getValue() : jsonElementMo160534n0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public boolean mo160284N(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                Boolean boolM160411e = JsonElementKt.m160411e(jsonPrimitive);
                if (boolM160411e != null) {
                    return boolM160411e.booleanValue();
                }
                m160527E0(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of boolean at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public byte mo160285O(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                int iM160415i = JsonElementKt.m160415i(jsonPrimitive);
                Byte bValueOf = (-128 > iM160415i || iM160415i > 127) ? null : Byte.valueOf((byte) iM160415i);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                m160527E0(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of byte at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public char mo160286P(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                return StringsKt.m158068D1(jsonPrimitive.getContent());
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of char at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public double mo160287Q(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                double dM160413g = JsonElementKt.m160413g(jsonPrimitive);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Double.isInfinite(dM160413g) || Double.isNaN(dM160413g))) {
                    return dM160413g;
                }
                throw JsonExceptionsKt.m160633a(Double.valueOf(dM160413g), tag, m160535o0().toString());
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of double at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: t */
    public JsonElement mo160406t() {
        return m160535o0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public int mo160288R(String tag, SerialDescriptor enumDescriptor) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        Json json = getJson();
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        String serialName = enumDescriptor.getSerialName();
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            return JsonNamesMapKt.m160657l(enumDescriptor, json, ((JsonPrimitive) jsonElementMo160534n0).getContent(), null, 4, null);
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public float mo160289S(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                float fM160414h = JsonElementKt.m160414h(jsonPrimitive);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues() || !(Float.isInfinite(fM160414h) || Float.isNaN(fM160414h))) {
                    return fM160414h;
                }
                throw JsonExceptionsKt.m160633a(Float.valueOf(fM160414h), tag, m160535o0().toString());
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of float at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Decoder mo160290T(String tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(inlineDescriptor, "inlineDescriptor");
        if (!StreamingJsonEncoderKt.m160729b(inlineDescriptor)) {
            return super.mo160290T(tag, inlineDescriptor);
        }
        Json json = getJson();
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        String serialName = inlineDescriptor.getSerialName();
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            return new JsonDecoderForUnsignedTypes(StringJsonLexerKt.m160731a(json, ((JsonPrimitive) jsonElementMo160534n0).getContent()), getJson());
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public int mo160291U(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                return JsonElementKt.m160415i(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of int at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: x */
    public Decoder mo159979x(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return m160297a0() != null ? super.mo159979x(descriptor) : new JsonPrimitiveDecoder(getJson(), getValue(), this.polymorphicDiscriminator).mo159979x(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public long mo160292V(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                return JsonElementKt.m160418l(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "long", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of long at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public boolean mo160293W(String tag) {
        Intrinsics.m151744j(tag, "tag");
        return mo160534n0(tag) != JsonNull.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public short mo160294X(String tag) {
        Intrinsics.m151744j(tag, "tag");
        JsonElement jsonElementMo160534n0 = mo160534n0(tag);
        if (jsonElementMo160534n0 instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementMo160534n0;
            try {
                int iM160415i = JsonElementKt.m160415i(jsonPrimitive);
                Short shValueOf = (-32768 > iM160415i || iM160415i > 32767) ? null : Short.valueOf((short) iM160415i);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                m160527E0(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                m160527E0(jsonPrimitive, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonPrimitive.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160534n0.getClass()).mo151714I() + " as the serialized body of short at element: " + m160533D0(tag), jsonElementMo160534n0.toString());
    }
}
