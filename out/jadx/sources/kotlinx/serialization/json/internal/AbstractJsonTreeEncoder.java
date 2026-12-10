package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.MediationMetaData;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.NamedValueEncoder;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0002\r\u0012\b3\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0006H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0016H\u0014¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u000204H\u0014¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u000207H\u0014¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020:H\u0014¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020\u0007\"\u0004\b\u0000\u0010=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u0010.\u001a\u00028\u0000H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020BH\u0014¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001dH\u0014¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020GH\u0014¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000bH\u0014¢\u0006\u0004\bJ\u0010KJ'\u0010N\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u0016H\u0014¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020PH\u0014¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020S2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020S2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0010H\u0014¢\u0006\u0004\b[\u0010\\R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bY\u0010]\u001a\u0004\b^\u0010_R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020d8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b^\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010gR\u0011\u0010n\u001a\u00020k8F¢\u0006\u0006\u001a\u0004\bl\u0010m\u0082\u0001\u0003opq¨\u0006r"}, m150671d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder;", "Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "nodeConsumer", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;)V", "", "tag", "kotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1", "z0", "(Ljava/lang/String;)Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "inlineDescriptor", "kotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1", "y0", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1;", "descriptor", "", "index", "e0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "element", "r", "(Lkotlinx/serialization/json/JsonElement;)V", "", CampaignEx.JSON_KEY_AD_Q, "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "parentName", "childName", "d0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", C14170v8.h.f104159W, "A0", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "w0", "()Lkotlinx/serialization/json/JsonElement;", "E", "()V", "B", "s0", "(Ljava/lang/String;)V", "value", "q0", "(Ljava/lang/String;I)V", "", "k0", "(Ljava/lang/String;B)V", "", "t0", "(Ljava/lang/String;S)V", "", "r0", "(Ljava/lang/String;J)V", "", "o0", "(Ljava/lang/String;F)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "serializer", "e", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "", "m0", "(Ljava/lang/String;D)V", "j0", "(Ljava/lang/String;Z)V", "", "l0", "(Ljava/lang/String;C)V", "u0", "(Ljava/lang/String;Ljava/lang/String;)V", "enumDescriptor", MediationMetaData.KEY_ORDINAL, "n0", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "", "v0", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/Encoder;", "p0", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "h", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "X", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lkotlinx/serialization/json/Json;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/serialization/json/Json;", "c", "Lkotlin/jvm/functions/Function1;", "x0", "()Lkotlin/jvm/functions/Function1;", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Ljava/lang/String;", "polymorphicDiscriminator", "f", "polymorphicSerialName", "Lkotlinx/serialization/modules/SerializersModule;", "a", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "Lkotlinx/serialization/json/internal/JsonPrimitiveEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeListEncoder;", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ExperimentalSerializationApi
@SourceDebugExtension
abstract class AbstractJsonTreeEncoder extends NamedValueEncoder implements JsonEncoder {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 nodeConsumer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    protected final JsonConfiguration configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String polymorphicDiscriminator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String polymorphicSerialName;

    private AbstractJsonTreeEncoder(Json json, Function1 function1) {
        this.json = json;
        this.nodeConsumer = function1;
        this.configuration = json.getConfiguration();
    }

    public /* synthetic */ AbstractJsonTreeEncoder(Json json, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final Unit m160548i0(AbstractJsonTreeEncoder this$0, JsonElement node) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(node, "node");
        this$0.mo160551A0((String) this$0.m160318Y(), node);
        return Unit.f175455a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1] */
    /* JADX INFO: renamed from: y0 */
    private final AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1 m160549y0(final String tag, final SerialDescriptor inlineDescriptor) {
        return new AbstractEncoder() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnquotedLiteralEncoder$1
            @Override // kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: a */
            public SerializersModule getSerializersModule() {
                return this.f182900a.getJson().getSerializersModule();
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: v */
            public void mo160006v(String value) {
                Intrinsics.m151744j(value, "value");
                this.f182900a.mo160551A0(tag, new JsonLiteral(value, false, inlineDescriptor));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1] */
    /* JADX INFO: renamed from: z0 */
    private final AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1 m160550z0(final String tag) {
        return new AbstractEncoder() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$inlineUnsignedNumberEncoder$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final SerializersModule serializersModule;

            {
                this.serializersModule = this.f182904b.getJson().getSerializersModule();
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: A */
            public void mo159982A(long value) {
                m160567K(AbstractC25285e.m160751a(ULong.m150752b(value), 10));
            }

            /* JADX INFO: renamed from: K */
            public final void m160567K(String s2) {
                Intrinsics.m151744j(s2, "s");
                this.f182904b.mo160551A0(tag, new JsonLiteral(s2, false, null, 4, null));
            }

            @Override // kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: a, reason: from getter */
            public SerializersModule getSerializersModule() {
                return this.serializersModule;
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: f */
            public void mo159991f(byte value) {
                m160567K(UByte.m150709e(UByte.m150706b(value)));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: k */
            public void mo159996k(short value) {
                m160567K(UShort.m150779e(UShort.m150776b(value)));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: s */
            public void mo160003s(int value) {
                m160567K(Long.toString(((long) UInt.m150729b(value)) & 4294967295L, 10));
            }
        };
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo160551A0(String key, JsonElement element);

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: B */
    public void mo39146B() {
        String str = (String) m160319Z();
        if (str == null) {
            this.nodeConsumer.invoke(JsonNull.INSTANCE);
        } else {
            mo160313T(str);
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: E */
    public void mo159985E() {
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: X */
    protected void mo160317X(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        this.nodeConsumer.invoke(mo160565w0());
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public final SerializersModule getSerializersModule() {
        return this.json.getSerializersModule();
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: b */
    public CompositeEncoder mo159989b(SerialDescriptor descriptor) {
        AbstractJsonTreeEncoder jsonTreeListEncoder;
        Intrinsics.m151744j(descriptor, "descriptor");
        Function1 function1 = m160319Z() == null ? this.nodeConsumer : new Function1() { // from class: kotlinx.serialization.json.internal.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractJsonTreeEncoder.m160548i0(this.f183033b, (JsonElement) obj);
            }
        };
        SerialKind kind = descriptor.getKind();
        if (Intrinsics.m151739e(kind, StructureKind.LIST.f182611a) || (kind instanceof PolymorphicKind)) {
            jsonTreeListEncoder = new JsonTreeListEncoder(this.json, function1);
        } else if (Intrinsics.m151739e(kind, StructureKind.MAP.f182612a)) {
            Json json = this.json;
            SerialDescriptor serialDescriptorM160746a = WriteModeKt.m160746a(descriptor.mo55169d(0), json.getSerializersModule());
            SerialKind kind2 = serialDescriptorM160746a.getKind();
            if ((kind2 instanceof PrimitiveKind) || Intrinsics.m151739e(kind2, SerialKind.ENUM.f182609a)) {
                jsonTreeListEncoder = new JsonTreeMapEncoder(this.json, function1);
            } else {
                if (!json.getConfiguration().getAllowStructuredMapKeys()) {
                    throw JsonExceptionsKt.m160636d(serialDescriptorM160746a);
                }
                jsonTreeListEncoder = new JsonTreeListEncoder(this.json, function1);
            }
        } else {
            jsonTreeListEncoder = new JsonTreeEncoder(this.json, function1);
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            if (jsonTreeListEncoder instanceof JsonTreeMapEncoder) {
                JsonTreeMapEncoder jsonTreeMapEncoder = (JsonTreeMapEncoder) jsonTreeListEncoder;
                jsonTreeMapEncoder.mo160551A0(C14170v8.h.f104159W, JsonElementKt.m160409c(str));
                String serialName = this.polymorphicSerialName;
                if (serialName == null) {
                    serialName = descriptor.getSerialName();
                }
                jsonTreeMapEncoder.mo160551A0("value", JsonElementKt.m160409c(serialName));
            } else {
                String serialName2 = this.polymorphicSerialName;
                if (serialName2 == null) {
                    serialName2 = descriptor.getSerialName();
                }
                jsonTreeListEncoder.mo160551A0(str, JsonElementKt.m160409c(serialName2));
            }
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        return jsonTreeListEncoder;
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getJson() {
        return this.json;
    }

    @Override // kotlinx.serialization.internal.NamedValueEncoder
    /* JADX INFO: renamed from: d0 */
    protected String mo160187d0(String parentName, String childName) {
        Intrinsics.m151744j(parentName, "parentName");
        Intrinsics.m151744j(childName, "childName");
        return childName;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: e */
    public void mo39151e(SerializationStrategy serializer, Object value) {
        String strM160700c;
        Intrinsics.m151744j(serializer, "serializer");
        if (m160319Z() == null && TreeJsonEncoderKt.m160741c(WriteModeKt.m160746a(serializer.getDescriptor(), getSerializersModule()))) {
            new JsonPrimitiveEncoder(this.json, this.nodeConsumer).mo39151e(serializer, value);
            return;
        }
        if (getJson().getConfiguration().getUseArrayPolymorphism()) {
            serializer.serialize(this, value);
            return;
        }
        boolean z2 = serializer instanceof AbstractPolymorphicSerializer;
        if (!z2) {
            int i3 = PolymorphicKt.WhenMappings.f182994a[getJson().getConfiguration().getClassDiscriminatorMode().ordinal()];
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                SerialKind kind = serializer.getDescriptor().getKind();
                strM160700c = (Intrinsics.m151739e(kind, StructureKind.CLASS.f182610a) || Intrinsics.m151739e(kind, StructureKind.OBJECT.f182613a)) ? PolymorphicKt.m160700c(serializer.getDescriptor(), getJson()) : null;
            }
        } else if (getJson().getConfiguration().getClassDiscriminatorMode() != ClassDiscriminatorMode.NONE) {
        }
        if (z2) {
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) serializer;
            if (value == null) {
                throw new IllegalArgumentException(("Value for serializer " + abstractPolymorphicSerializer.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            SerializationStrategy serializationStrategyM159830b = PolymorphicSerializerKt.m159830b(abstractPolymorphicSerializer, this, value);
            if (strM160700c != null) {
                PolymorphicKt.m160702e(serializer, serializationStrategyM159830b, strM160700c);
            }
            PolymorphicKt.m160699b(serializationStrategyM159830b.getDescriptor().getKind());
            Intrinsics.m151742h(serializationStrategyM159830b, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            serializer = serializationStrategyM159830b;
        }
        if (strM160700c != null) {
            String serialName = serializer.getDescriptor().getSerialName();
            this.polymorphicDiscriminator = strM160700c;
            this.polymorphicSerialName = serialName;
        }
        serializer.serialize(this, value);
    }

    @Override // kotlinx.serialization.internal.NamedValueEncoder
    /* JADX INFO: renamed from: e0 */
    protected String mo160188e0(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return JsonNamesMapKt.m160654i(descriptor, this.json, index);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: h */
    public Encoder mo159993h(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (m160319Z() == null) {
            return new JsonPrimitiveEncoder(this.json, this.nodeConsumer).mo159993h(descriptor);
        }
        if (this.polymorphicDiscriminator != null) {
            this.polymorphicSerialName = descriptor.getSerialName();
        }
        return super.mo159993h(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void mo160303J(String tag, boolean value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160407a(Boolean.valueOf(value)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void mo160304K(String tag, byte value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Byte.valueOf(value)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void mo160305L(String tag, char value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160409c(String.valueOf(value)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void mo160306M(String tag, double value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Double.valueOf(value)));
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw JsonExceptionsKt.m160635c(Double.valueOf(value), tag, mo160565w0().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void mo160307N(String tag, SerialDescriptor enumDescriptor, int ordinal) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        mo160551A0(tag, JsonElementKt.m160409c(enumDescriptor.mo55171f(ordinal)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void mo160308O(String tag, float value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Float.valueOf(value)));
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(value) || Float.isNaN(value)) {
            throw JsonExceptionsKt.m160635c(Float.valueOf(value), tag, mo160565w0().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public Encoder mo160309P(String tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(inlineDescriptor, "inlineDescriptor");
        if (StreamingJsonEncoderKt.m160729b(inlineDescriptor)) {
            return m160550z0(tag);
        }
        return StreamingJsonEncoderKt.m160728a(inlineDescriptor) ? m160549y0(tag, inlineDescriptor) : super.mo160309P(tag, inlineDescriptor);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: q */
    public boolean mo160002q(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void mo160310Q(String tag, int value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Integer.valueOf(value)));
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: r */
    public void mo160443r(JsonElement element) {
        Intrinsics.m151744j(element, "element");
        if (this.polymorphicDiscriminator == null || (element instanceof JsonObject)) {
            mo39151e(JsonElementSerializer.f182862a, element);
        } else {
            PolymorphicKt.m160701d(this.polymorphicSerialName, element);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void mo160311R(String tag, long value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Long.valueOf(value)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public void mo160313T(String tag) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonNull.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void mo160314U(String tag, short value) {
        Intrinsics.m151744j(tag, "tag");
        mo160551A0(tag, JsonElementKt.m160408b(Short.valueOf(value)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void mo160315V(String tag, String value) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(value, "value");
        mo160551A0(tag, JsonElementKt.m160409c(value));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedEncoder
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void mo160316W(String tag, Object value) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(value, "value");
        mo160551A0(tag, JsonElementKt.m160409c(value.toString()));
    }

    /* JADX INFO: renamed from: w0 */
    public abstract JsonElement mo160565w0();

    /* JADX INFO: renamed from: x0, reason: from getter */
    protected final Function1 getNodeConsumer() {
        return this.nodeConsumer;
    }
}
