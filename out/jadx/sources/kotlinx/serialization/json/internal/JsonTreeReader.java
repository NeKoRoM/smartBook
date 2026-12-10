package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonTreeReader;", "", "Lkotlinx/serialization/json/JsonConfiguration;", "configuration", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "lexer", "<init>", "(Lkotlinx/serialization/json/JsonConfiguration;Lkotlinx/serialization/json/internal/AbstractJsonLexer;)V", "Lkotlinx/serialization/json/JsonElement;", "i", "()Lkotlinx/serialization/json/JsonElement;", "Lkotlin/DeepRecursiveScope;", "", "h", "(Lkotlin/DeepRecursiveScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", "isString", "Lkotlinx/serialization/json/JsonPrimitive;", "j", "(Z)Lkotlinx/serialization/json/JsonPrimitive;", "g", "e", "a", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isLenient", "c", "trailingCommaAllowed", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "stackDepth", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JsonTreeReader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isLenient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean trailingCommaAllowed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int stackDepth;

    public JsonTreeReader(JsonConfiguration configuration, JsonReader lexer) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.getIsLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final JsonElement m160691f() {
        byte bMo160511j = this.lexer.mo160511j();
        if (this.lexer.mo160498H() == 4) {
            JsonReader.m160490x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.lexer.mo160508e()) {
            arrayList.add(m160696e());
            bMo160511j = this.lexer.mo160511j();
            if (bMo160511j != 4) {
                JsonReader jsonReader = this.lexer;
                boolean z2 = bMo160511j == 9;
                int i3 = jsonReader.currentPosition;
                if (!z2) {
                    JsonReader.m160490x(jsonReader, "Expected end of the array or comma", i3, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bMo160511j == 8) {
            this.lexer.m160512k((byte) 9);
        } else if (bMo160511j == 4) {
            if (!this.trailingCommaAllowed) {
                JsonExceptionsKt.m160640h(this.lexer, "array");
                throw new KotlinNothingValueException();
            }
            this.lexer.m160512k((byte) 9);
        }
        return new JsonArray(arrayList);
    }

    /* JADX INFO: renamed from: g */
    private final JsonElement m160692g() {
        return (JsonElement) DeepRecursiveKt.m150655b(new DeepRecursiveFunction(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.f175455a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m160693h(kotlin.DeepRecursiveScope r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.m160693h(kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    private final JsonElement m160694i() {
        byte bM160512k = this.lexer.m160512k((byte) 6);
        if (this.lexer.mo160498H() == 4) {
            JsonReader.m160490x(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.lexer.mo160508e()) {
            String strM160517q = this.isLenient ? this.lexer.m160517q() : this.lexer.m160515o();
            this.lexer.m160512k((byte) 5);
            linkedHashMap.put(strM160517q, m160696e());
            bM160512k = this.lexer.mo160511j();
            if (bM160512k != 4) {
                if (bM160512k == 7) {
                    break;
                }
                JsonReader.m160490x(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        if (bM160512k == 6) {
            this.lexer.m160512k((byte) 7);
        } else if (bM160512k == 4) {
            if (!this.trailingCommaAllowed) {
                JsonExceptionsKt.m160641i(this.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.lexer.m160512k((byte) 7);
        }
        return new JsonObject(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final JsonPrimitive m160695j(boolean isString) {
        String strM160517q = (this.isLenient || !isString) ? this.lexer.m160517q() : this.lexer.m160515o();
        return (isString || !Intrinsics.m151739e(strM160517q, "null")) ? new JsonLiteral(strM160517q, isString, null, 4, null) : JsonNull.INSTANCE;
    }

    /* JADX INFO: renamed from: e */
    public final JsonElement m160696e() {
        byte bMo160498H = this.lexer.mo160498H();
        if (bMo160498H == 1) {
            return m160695j(true);
        }
        if (bMo160498H == 0) {
            return m160695j(false);
        }
        if (bMo160498H == 6) {
            int i3 = this.stackDepth + 1;
            this.stackDepth = i3;
            JsonElement jsonElementM160692g = i3 == 200 ? m160692g() : m160694i();
            this.stackDepth--;
            return jsonElementM160692g;
        }
        if (bMo160498H == 8) {
            return m160691f();
        }
        JsonReader.m160490x(this.lexer, "Cannot read Json element because of unexpected " + AbstractJsonLexerKt.m160526c(bMo160498H), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
