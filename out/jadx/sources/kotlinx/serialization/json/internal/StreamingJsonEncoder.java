package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u00020\u0013\"\u0004\b\u0000\u0010!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010$\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010 JA\u0010.\u001a\u00020\u0013\"\b\b\u0000\u0010!*\u00020-2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\b\u0010$\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00132\u0006\u0010$\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010$\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010$\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00132\u0006\u0010$\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00132\u0006\u0010$\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00132\u0006\u0010$\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020\u00132\u0006\u0010M\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010UR\u001e\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010VR\u001a\u0010Z\u001a\u00020W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010X\u001a\u0004\bP\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\\R\u0016\u0010_\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`¨\u0006d"}, m150671d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/encoding/AbstractEncoder;", "Lkotlinx/serialization/json/internal/Composer;", "composer", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/internal/WriteMode;", C14170v8.a.f104004s, "", "modeReuseCache", "<init>", "(Lkotlinx/serialization/json/internal/Composer;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "output", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "", "discriminator", "serialName", "", "K", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlinx/serialization/json/JsonElement;", "element", "r", "(Lkotlinx/serialization/json/JsonElement;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "index", "", CampaignEx.JSON_KEY_AD_Q, "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "serializer", "value", "e", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/CompositeEncoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "H", "", "y", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/Encoder;", "h", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "B", "()V", "l", "(Z)V", "", "f", "(B)V", "", CampaignEx.JSON_KEY_AD_K, "(S)V", "s", "(I)V", "", "A", "(J)V", "", "m", "(F)V", "", "x", "(D)V", "", "D", "(C)V", "v", "(Ljava/lang/String;)V", "enumDescriptor", "g", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "a", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/Json;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/WriteMode;", "[Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Z", "forceQuoting", "Ljava/lang/String;", "polymorphicDiscriminator", "i", "polymorphicSerialName", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StreamingJsonEncoder extends AbstractEncoder implements JsonEncoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Composer composer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WriteMode mode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final JsonEncoder[] modeReuseCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final SerializersModule serializersModule;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean forceQuoting;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String polymorphicDiscriminator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private String polymorphicSerialName;

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f183020a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f183020a = iArr;
        }
    }

    public StreamingJsonEncoder(Composer composer, Json json, WriteMode mode, JsonEncoder[] jsonEncoderArr) {
        Intrinsics.m151744j(composer, "composer");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(mode, "mode");
        this.composer = composer;
        this.json = json;
        this.mode = mode;
        this.modeReuseCache = jsonEncoderArr;
        this.serializersModule = getJson().getSerializersModule();
        this.configuration = getJson().getConfiguration();
        int iOrdinal = mode.ordinal();
        if (jsonEncoderArr != null) {
            JsonEncoder jsonEncoder = jsonEncoderArr[iOrdinal];
            if (jsonEncoder == null && jsonEncoder == this) {
                return;
            }
            jsonEncoderArr[iOrdinal] = this;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StreamingJsonEncoder(InternalJsonWriter output, Json json, WriteMode mode, JsonEncoder[] modeReuseCache) {
        this(ComposersKt.m160615a(output, json), json, mode, modeReuseCache);
        Intrinsics.m151744j(output, "output");
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(modeReuseCache, "modeReuseCache");
    }

    /* JADX INFO: renamed from: K */
    private final void m160727K(String discriminator, String serialName) {
        this.composer.mo160600c();
        mo160006v(discriminator);
        this.composer.m160603f(':');
        this.composer.mo160613p();
        mo160006v(serialName);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: A */
    public void mo159982A(long value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf(value));
        } else {
            this.composer.mo160607j(value);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: B */
    public void mo39146B() {
        this.composer.m160608k("null");
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: D */
    public void mo159984D(char value) {
        mo160006v(String.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    /* JADX INFO: renamed from: H */
    public boolean mo39147H(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        int i3 = WhenMappings.f183020a[this.mode.ordinal()];
        if (i3 != 1) {
            boolean z2 = false;
            if (i3 != 2) {
                if (i3 != 3) {
                    if (!this.composer.getWritingFirst()) {
                        this.composer.m160603f(',');
                    }
                    this.composer.mo160600c();
                    mo160006v(JsonNamesMapKt.m160654i(descriptor, getJson(), index));
                    this.composer.m160603f(':');
                    this.composer.mo160613p();
                } else {
                    if (index == 0) {
                        this.forceQuoting = true;
                    }
                    if (index == 1) {
                        this.composer.m160603f(',');
                        this.composer.mo160613p();
                        this.forceQuoting = false;
                    }
                }
            } else if (this.composer.getWritingFirst()) {
                this.forceQuoting = true;
                this.composer.mo160600c();
            } else {
                if (index % 2 == 0) {
                    this.composer.m160603f(',');
                    this.composer.mo160600c();
                    z2 = true;
                } else {
                    this.composer.m160603f(':');
                    this.composer.mo160613p();
                }
                this.forceQuoting = z2;
            }
        } else {
            if (!this.composer.getWritingFirst()) {
                this.composer.m160603f(',');
            }
            this.composer.mo160600c();
        }
        return true;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: b */
    public CompositeEncoder mo159989b(SerialDescriptor descriptor) {
        JsonEncoder jsonEncoder;
        Intrinsics.m151744j(descriptor, "descriptor");
        WriteMode writeModeM160747b = WriteModeKt.m160747b(getJson(), descriptor);
        char c3 = writeModeM160747b.begin;
        if (c3 != 0) {
            this.composer.m160603f(c3);
            this.composer.mo160599b();
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            String serialName = this.polymorphicSerialName;
            if (serialName == null) {
                serialName = descriptor.getSerialName();
            }
            m160727K(str, serialName);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == writeModeM160747b) {
            return this;
        }
        JsonEncoder[] jsonEncoderArr = this.modeReuseCache;
        return (jsonEncoderArr == null || (jsonEncoder = jsonEncoderArr[writeModeM160747b.ordinal()]) == null) ? new StreamingJsonEncoder(this.composer, getJson(), writeModeM160747b, this.modeReuseCache) : jsonEncoder;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: c */
    public void mo159990c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (this.mode.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String != 0) {
            this.composer.mo160614q();
            this.composer.mo160601d();
            this.composer.m160603f(this.mode.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String);
        }
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public Json getJson() {
        return this.json;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: e */
    public void mo39151e(SerializationStrategy serializer, Object value) {
        String strM160700c;
        Intrinsics.m151744j(serializer, "serializer");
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

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: f */
    public void mo159991f(byte value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf((int) value));
        } else {
            this.composer.mo160602e(value);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: g */
    public void mo159992g(SerialDescriptor enumDescriptor, int index) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        mo160006v(enumDescriptor.mo55171f(index));
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: h */
    public Encoder mo159993h(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (StreamingJsonEncoderKt.m160729b(descriptor)) {
            Composer composerForUnsignedNumbers = this.composer;
            if (!(composerForUnsignedNumbers instanceof ComposerForUnsignedNumbers)) {
                composerForUnsignedNumbers = new ComposerForUnsignedNumbers(composerForUnsignedNumbers.writer, this.forceQuoting);
            }
            return new StreamingJsonEncoder(composerForUnsignedNumbers, getJson(), this.mode, (JsonEncoder[]) null);
        }
        if (StreamingJsonEncoderKt.m160728a(descriptor)) {
            Composer composerForUnquotedLiterals = this.composer;
            if (!(composerForUnquotedLiterals instanceof ComposerForUnquotedLiterals)) {
                composerForUnquotedLiterals = new ComposerForUnquotedLiterals(composerForUnquotedLiterals.writer, this.forceQuoting);
            }
            return new StreamingJsonEncoder(composerForUnquotedLiterals, getJson(), this.mode, (JsonEncoder[]) null);
        }
        if (this.polymorphicDiscriminator == null) {
            return super.mo159993h(descriptor);
        }
        this.polymorphicSerialName = descriptor.getSerialName();
        return this;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: k */
    public void mo159996k(short value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf((int) value));
        } else {
            this.composer.mo160609l(value);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: l */
    public void mo159997l(boolean value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf(value));
        } else {
            this.composer.m160610m(value);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: m */
    public void mo159998m(float value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf(value));
        } else {
            this.composer.m160605h(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(value) || Float.isNaN(value)) {
            throw JsonExceptionsKt.m160634b(Float.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: q */
    public boolean mo160002q(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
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

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: s */
    public void mo160003s(int value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf(value));
        } else {
            this.composer.mo160606i(value);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: v */
    public void mo160006v(String value) {
        Intrinsics.m151744j(value, "value");
        this.composer.mo160611n(value);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: x */
    public void mo160008x(double value) {
        if (this.forceQuoting) {
            mo160006v(String.valueOf(value));
        } else {
            this.composer.m160604g(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw JsonExceptionsKt.m160634b(Double.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: y */
    public void mo160009y(SerialDescriptor descriptor, int index, SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.mo160009y(descriptor, index, serializer, value);
        }
    }
}
