package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.ChunkedDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b7\u00108J=\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010+2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\b\u00109\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010!J\u000f\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u00105J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001aH\u0016¢\u0006\u0004\bD\u0010\u001cJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010'J\u0017\u0010S\u001a\u00020R2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010[R\u0014\u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b3\u0010\\R\u001a\u0010`\u001a\u00020]8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010^\u001a\u0004\bW\u0010_R\u0016\u0010c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010gR\u0016\u0010k\u001a\u0004\u0018\u00010i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010j¨\u0006m"}, m150671d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/ChunkedDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/json/Json;", "json", "Lkotlinx/serialization/json/internal/WriteMode;", C14170v8.a.f104004s, "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "lexer", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "discriminatorHolder", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;)V", "", "unknownKey", "", "S", "(Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;Ljava/lang/String;)Z", "", "R", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "K", "()V", "", "N", "()I", "index", "L", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "O", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", C14170v8.h.f104159W, "Q", "(Ljava/lang/String;)Z", "M", "P", "()Ljava/lang/String;", "Lkotlinx/serialization/json/JsonElement;", "t", "()Lkotlinx/serialization/json/JsonElement;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/CompositeDecoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "c", "D", "()Z", "", "g", "()Ljava/lang/Void;", "previousValue", TtmlNode.TAG_P, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "w", "A", "", "H", "()B", "", "m", "()S", "u", "", "h", "()J", "", "y", "()F", "", C13832nb.f102296q, "()D", "", "o", "()C", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/serialization/encoding/Decoder;", "x", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "enumDescriptor", "s", "a", "Lkotlinx/serialization/json/Json;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/WriteMode;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "e", "I", "currentIndex", "f", "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Lkotlinx/serialization/json/internal/JsonElementMarker;", "Lkotlinx/serialization/json/internal/JsonElementMarker;", "elementMarker", "DiscriminatorHolder", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class StreamingJsonDecoder extends AbstractDecoder implements JsonDecoder, ChunkedDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WriteMode mode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonReader lexer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SerializersModule serializersModule;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private DiscriminatorHolder discriminatorHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final JsonElementMarker elementMarker;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "", "", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DiscriminatorHolder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String discriminatorToSkip;

        public DiscriminatorHolder(String str) {
            this.discriminatorToSkip = str;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f183010a;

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
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f183010a = iArr;
        }
    }

    public StreamingJsonDecoder(Json json, WriteMode mode, JsonReader lexer, SerialDescriptor descriptor, DiscriminatorHolder discriminatorHolder) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(mode, "mode");
        Intrinsics.m151744j(lexer, "lexer");
        Intrinsics.m151744j(descriptor, "descriptor");
        this.json = json;
        this.mode = mode;
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
        this.currentIndex = -1;
        this.discriminatorHolder = discriminatorHolder;
        JsonConfiguration configuration = json.getConfiguration();
        this.configuration = configuration;
        this.elementMarker = configuration.getExplicitNulls() ? null : new JsonElementMarker(descriptor);
    }

    /* JADX INFO: renamed from: K */
    private final void m160718K() {
        if (this.lexer.mo160498H() != 4) {
            return;
        }
        JsonReader.m160490x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: L */
    private final boolean m160719L(SerialDescriptor descriptor, int index) {
        String strM160499I;
        Json json = this.json;
        boolean zMo55174i = descriptor.mo55174i(index);
        SerialDescriptor serialDescriptorMo55169d = descriptor.mo55169d(index);
        if (zMo55174i && !serialDescriptorMo55169d.mo55167b() && this.lexer.m160505P(true)) {
            return true;
        }
        if (Intrinsics.m151739e(serialDescriptorMo55169d.getKind(), SerialKind.ENUM.f182609a) && ((!serialDescriptorMo55169d.mo55167b() || !this.lexer.m160505P(false)) && (strM160499I = this.lexer.m160499I(this.configuration.getIsLenient())) != null)) {
            int iM160655j = JsonNamesMapKt.m160655j(serialDescriptorMo55169d, json, strM160499I);
            boolean z2 = !json.getConfiguration().getExplicitNulls() && serialDescriptorMo55169d.mo55167b();
            if (iM160655j == -3 && (zMo55174i || z2)) {
                this.lexer.m160515o();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    private final int m160720M() {
        boolean zM160504O = this.lexer.m160504O();
        if (!this.lexer.mo160508e()) {
            if (!zM160504O || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            JsonExceptionsKt.m160640h(this.lexer, "array");
            throw new KotlinNothingValueException();
        }
        int i3 = this.currentIndex;
        if (i3 != -1 && !zM160504O) {
            JsonReader.m160490x(this.lexer, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i4 = i3 + 1;
        this.currentIndex = i4;
        return i4;
    }

    /* JADX INFO: renamed from: N */
    private final int m160721N() {
        int i3 = this.currentIndex;
        boolean zM160504O = false;
        boolean z2 = i3 % 2 != 0;
        if (!z2) {
            this.lexer.mo160513l(':');
        } else if (i3 != -1) {
            zM160504O = this.lexer.m160504O();
        }
        if (!this.lexer.mo160508e()) {
            if (!zM160504O || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            JsonExceptionsKt.m160641i(this.lexer, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z2) {
            if (this.currentIndex == -1) {
                JsonReader jsonReader = this.lexer;
                int i4 = jsonReader.currentPosition;
                if (zM160504O) {
                    JsonReader.m160490x(jsonReader, "Unexpected leading comma", i4, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                JsonReader jsonReader2 = this.lexer;
                int i5 = jsonReader2.currentPosition;
                if (!zM160504O) {
                    JsonReader.m160490x(jsonReader2, "Expected comma after the key-value pair", i5, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i6 = this.currentIndex + 1;
        this.currentIndex = i6;
        return i6;
    }

    /* JADX INFO: renamed from: O */
    private final int m160722O(SerialDescriptor descriptor) {
        boolean zM160504O;
        boolean zM160504O2 = this.lexer.m160504O();
        while (true) {
            boolean z2 = true;
            if (!this.lexer.mo160508e()) {
                if (zM160504O2 && !this.json.getConfiguration().getAllowTrailingComma()) {
                    JsonExceptionsKt.m160641i(this.lexer, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                JsonElementMarker jsonElementMarker = this.elementMarker;
                if (jsonElementMarker != null) {
                    return jsonElementMarker.m160631d();
                }
                return -1;
            }
            String strM160723P = m160723P();
            this.lexer.mo160513l(':');
            int iM160655j = JsonNamesMapKt.m160655j(descriptor, this.json, strM160723P);
            if (iM160655j == -3) {
                zM160504O = false;
            } else {
                if (!this.configuration.getCoerceInputValues() || !m160719L(descriptor, iM160655j)) {
                    JsonElementMarker jsonElementMarker2 = this.elementMarker;
                    if (jsonElementMarker2 != null) {
                        jsonElementMarker2.m160630c(iM160655j);
                    }
                    return iM160655j;
                }
                zM160504O = this.lexer.m160504O();
                z2 = false;
            }
            zM160504O2 = z2 ? m160724Q(strM160723P) : zM160504O;
        }
    }

    /* JADX INFO: renamed from: P */
    private final String m160723P() {
        return this.configuration.getIsLenient() ? this.lexer.m160518r() : this.lexer.mo160510i();
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m160724Q(String key) {
        if (this.configuration.getIgnoreUnknownKeys() || m160726S(this.discriminatorHolder, key)) {
            this.lexer.m160501K(this.configuration.getIsLenient());
        } else {
            this.lexer.m160492A(key);
        }
        return this.lexer.m160504O();
    }

    /* JADX INFO: renamed from: R */
    private final void m160725R(SerialDescriptor descriptor) {
        while (mo39144w(descriptor) != -1) {
        }
    }

    /* JADX INFO: renamed from: S */
    private final boolean m160726S(DiscriminatorHolder discriminatorHolder, String str) {
        if (discriminatorHolder == null || !Intrinsics.m151739e(discriminatorHolder.discriminatorToSkip, str)) {
            return false;
        }
        discriminatorHolder.discriminatorToSkip = null;
        return true;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: A */
    public boolean mo159954A() {
        return this.lexer.m160509g();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: D */
    public boolean mo39139D() {
        JsonElementMarker jsonElementMarker = this.elementMarker;
        return ((jsonElementMarker != null ? jsonElementMarker.getIsUnmarkedNull() : false) || JsonReader.m160481Q(this.lexer, false, 1, null)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0159  */
    /* JADX WARN: Code duplicated, block: B:46:0x015a  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x015a, please report this as an issue */
    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: G */
    public Object mo39140G(DeserializationStrategy deserializer) {
        String message;
        JsonPrimitive jsonPrimitiveM160416j;
        Intrinsics.m151744j(deserializer, "deserializer");
        try {
            if ((deserializer instanceof AbstractPolymorphicSerializer) && !this.json.getConfiguration().getUseArrayPolymorphism()) {
                String strM160700c = PolymorphicKt.m160700c(((AbstractPolymorphicSerializer) deserializer).getDescriptor(), this.json);
                String strMo160497G = this.lexer.mo160497G(strM160700c, this.configuration.getIsLenient());
                if (strMo160497G != null) {
                    try {
                        DeserializationStrategy deserializationStrategyM159829a = PolymorphicSerializerKt.m159829a((AbstractPolymorphicSerializer) deserializer, this, strMo160497G);
                        Intrinsics.m151742h(deserializationStrategyM159829a, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        this.discriminatorHolder = new DiscriminatorHolder(strM160700c);
                        return deserializationStrategyM159829a.deserialize(this);
                    } catch (SerializationException e3) {
                        String message2 = e3.getMessage();
                        Intrinsics.m151741g(message2);
                        String strF0 = StringsKt.m157986F0(StringsKt.m158030h1(message2, '\n', null, 2, null), ".");
                        String message3 = e3.getMessage();
                        Intrinsics.m151741g(message3);
                        JsonReader.m160490x(this.lexer, strF0, 0, StringsKt.m158010X0(message3, '\n', ""), 2, null);
                        throw new KotlinNothingValueException();
                    }
                }
                if ((deserializer instanceof AbstractPolymorphicSerializer) && !getJson().getConfiguration().getUseArrayPolymorphism()) {
                    String strM160700c2 = PolymorphicKt.m160700c(((AbstractPolymorphicSerializer) deserializer).getDescriptor(), getJson());
                    JsonElement jsonElementMo160406t = mo160406t();
                    String serialName = ((AbstractPolymorphicSerializer) deserializer).getDescriptor().getSerialName();
                    if (jsonElementMo160406t instanceof JsonObject) {
                        JsonObject jsonObject = (JsonObject) jsonElementMo160406t;
                        JsonElement jsonElement = (JsonElement) jsonObject.get(strM160700c2);
                        try {
                            DeserializationStrategy deserializationStrategyM159829a2 = PolymorphicSerializerKt.m159829a((AbstractPolymorphicSerializer) deserializer, this, (jsonElement == null || (jsonPrimitiveM160416j = JsonElementKt.m160416j(jsonElement)) == null) ? null : JsonElementKt.m160412f(jsonPrimitiveM160416j));
                            Intrinsics.m151742h(deserializationStrategyM159829a2, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                            return TreeJsonDecoderKt.m160738b(getJson(), strM160700c2, jsonObject, deserializationStrategyM159829a2);
                        } catch (SerializationException e4) {
                            String message4 = e4.getMessage();
                            Intrinsics.m151741g(message4);
                            throw JsonExceptionsKt.m160638f(-1, message4, jsonObject.toString());
                        }
                    }
                    throw JsonExceptionsKt.m160638f(-1, "Expected " + Reflection.m151767b(JsonObject.class).mo151714I() + ", but had " + Reflection.m151767b(jsonElementMo160406t.getClass()).mo151714I() + " as the serialized body of " + serialName + " at element: " + this.lexer.path.m160664a(), jsonElementMo160406t.toString());
                }
                return deserializer.deserialize(this);
                message = e.getMessage();
                Intrinsics.m151741g(message);
                if (StringsKt.m158007W(message, "at path", false, 2, null)) {
                    throw e;
                }
                throw new MissingFieldException(e.getMissingFields(), e.getMessage() + " at path: " + this.lexer.path.m160664a(), e);
            }
            return deserializer.deserialize(this);
        } catch (MissingFieldException e5) {
            message = e5.getMessage();
            Intrinsics.m151741g(message);
            if (StringsKt.m158007W(message, "at path", false, 2, null)) {
                throw e5;
            }
            throw new MissingFieldException(e5.getMissingFields(), e5.getMessage() + " at path: " + this.lexer.path.m160664a(), e5);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: H */
    public byte mo159959H() {
        long jM160514m = this.lexer.m160514m();
        byte b3 = (byte) jM160514m;
        if (jM160514m == b3) {
            return b3;
        }
        JsonReader.m160490x(this.lexer, "Failed to parse byte for input '" + jM160514m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: b */
    public CompositeDecoder mo159961b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        WriteMode writeModeM160747b = WriteModeKt.m160747b(this.json, descriptor);
        this.lexer.path.m160666c(descriptor);
        this.lexer.mo160513l(writeModeM160747b.begin);
        m160718K();
        int i3 = WhenMappings.f183010a[writeModeM160747b.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            return new StreamingJsonDecoder(this.json, writeModeM160747b, this.lexer, descriptor, this.discriminatorHolder);
        }
        return (this.mode == writeModeM160747b && this.json.getConfiguration().getExplicitNulls()) ? this : new StreamingJsonDecoder(this.json, writeModeM160747b, this.lexer, descriptor, this.discriminatorHolder);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (this.json.getConfiguration().getIgnoreUnknownKeys() && descriptor.getElementsCount() == 0) {
            m160725R(descriptor);
        }
        if (this.lexer.m160504O() && !this.json.getConfiguration().getAllowTrailingComma()) {
            JsonExceptionsKt.m160640h(this.lexer, "");
            throw new KotlinNothingValueException();
        }
        this.lexer.mo160513l(this.mode.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String);
        this.lexer.path.m160665b();
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Json getJson() {
        return this.json;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: g */
    public Void mo39143g() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: h */
    public long mo159965h() {
        return this.lexer.m160514m();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: m */
    public short mo159970m() {
        long jM160514m = this.lexer.m160514m();
        short s2 = (short) jM160514m;
        if (jM160514m == s2) {
            return s2;
        }
        JsonReader.m160490x(this.lexer, "Failed to parse short for input '" + jM160514m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: n */
    public double mo159971n() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            double d3 = Double.parseDouble(strM160517q);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues() || !(Double.isInfinite(d3) || Double.isNaN(d3))) {
                return d3;
            }
            JsonExceptionsKt.m160644l(this.lexer, Double.valueOf(d3));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'double' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: o */
    public char mo159972o() {
        String strM160517q = this.lexer.m160517q();
        if (strM160517q.length() == 1) {
            return strM160517q.charAt(0);
        }
        JsonReader.m160490x(this.lexer, "Expected single char, but got '" + strM160517q + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: p */
    public Object mo159973p(SerialDescriptor descriptor, int index, DeserializationStrategy deserializer, Object previousValue) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(deserializer, "deserializer");
        boolean z2 = this.mode == WriteMode.MAP && (index & 1) == 0;
        if (z2) {
            this.lexer.path.m160667d();
        }
        Object objMo159973p = super.mo159973p(descriptor, index, deserializer, previousValue);
        if (z2) {
            this.lexer.path.m160668f(objMo159973p);
        }
        return objMo159973p;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: q */
    public String mo159974q() {
        return this.configuration.getIsLenient() ? this.lexer.m160518r() : this.lexer.m160515o();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: s */
    public int mo159976s(SerialDescriptor enumDescriptor) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        return JsonNamesMapKt.m160656k(enumDescriptor, this.json, mo159974q(), " at path " + this.lexer.path.m160664a());
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: t */
    public JsonElement mo160406t() {
        return new JsonTreeReader(this.json.getConfiguration(), this.lexer).m160696e();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: u */
    public int mo159977u() {
        long jM160514m = this.lexer.m160514m();
        int i3 = (int) jM160514m;
        if (jM160514m == i3) {
            return i3;
        }
        JsonReader.m160490x(this.lexer, "Failed to parse int for input '" + jM160514m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: w */
    public int mo39144w(SerialDescriptor descriptor) {
        int iM160721N;
        Intrinsics.m151744j(descriptor, "descriptor");
        int i3 = WhenMappings.f183010a[this.mode.ordinal()];
        if (i3 != 2) {
            iM160721N = i3 != 4 ? m160720M() : m160722O(descriptor);
        } else {
            iM160721N = m160721N();
        }
        if (this.mode != WriteMode.MAP) {
            this.lexer.path.m160669g(iM160721N);
        }
        return iM160721N;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: x */
    public Decoder mo159979x(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return StreamingJsonEncoderKt.m160729b(descriptor) ? new JsonDecoderForUnsignedTypes(this.lexer, this.json) : super.mo159979x(descriptor);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: y */
    public float mo159980y() {
        JsonReader jsonReader = this.lexer;
        String strM160517q = jsonReader.m160517q();
        try {
            float f3 = Float.parseFloat(strM160517q);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues() || !(Float.isInfinite(f3) || Float.isNaN(f3))) {
                return f3;
            }
            JsonExceptionsKt.m160644l(this.lexer, Float.valueOf(f3));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.m160490x(jsonReader, "Failed to parse type 'float' for input '" + strM160517q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
