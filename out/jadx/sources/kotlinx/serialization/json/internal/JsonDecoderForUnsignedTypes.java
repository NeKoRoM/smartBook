package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.UStringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "lexer", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/json/Json;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "w", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "u", "()I", "", "h", "()J", "", "H", "()B", "", "m", "()S", "a", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "Lkotlinx/serialization/modules/SerializersModule;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JsonDecoderForUnsignedTypes extends AbstractDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SerializersModule serializersModule;

    public JsonDecoderForUnsignedTypes(JsonReader lexer, Json json) {
        Intrinsics.m151744j(lexer, "lexer");
        Intrinsics.m151744j(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: H */
    public byte mo159959H() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            return UStringsKt.m158088a(strM160517q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'UByte' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: h */
    public long mo159965h() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            return UStringsKt.m158095h(strM160517q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'ULong' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: m */
    public short mo159970m() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            return UStringsKt.m158098k(strM160517q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'UShort' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: u */
    public int mo159977u() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            return UStringsKt.m158091d(strM160517q);
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'UInt' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: w */
    public int mo39144w(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }
}
