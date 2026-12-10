package kotlinx.serialization.json.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.AbstractJsonLexer, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u000b\n\u0002\u0010\u0001\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010\u0003J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0011J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u000fH&¢\u0006\u0004\b&\u0010\u0011J\u000f\u0010(\u001a\u00020'H&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u0011J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020+H\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u001f¢\u0006\u0004\b.\u0010\u0003J\u0015\u00100\u001a\u00020'2\u0006\u0010/\u001a\u00020'¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020+H&¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020+H\u0004¢\u0006\u0004\b4\u00103J!\u00108\u001a\u0002072\u0006\u00105\u001a\u00020'2\b\b\u0002\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020'H\u0016¢\u0006\u0004\b:\u0010)J\u0017\u0010<\u001a\u00020\u000f2\b\b\u0002\u0010;\u001a\u00020\u000f¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0004H&¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u000fH&¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0004\u0018\u00010\n2\u0006\u0010A\u001a\u00020\u000f¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u001f¢\u0006\u0004\bF\u0010\u0003J\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010\fJ\u000f\u0010I\u001a\u00020\nH&¢\u0006\u0004\bI\u0010\u000eJ\r\u0010J\u001a\u00020\n¢\u0006\u0004\bJ\u0010\u000eJ'\u0010K\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0005¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\n¢\u0006\u0004\bM\u0010\u000eJ\r\u0010N\u001a\u00020\n¢\u0006\u0004\bN\u0010\u000eJ\u001f\u0010Q\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0004H\u0014¢\u0006\u0004\bQ\u0010RJ\u0015\u0010T\u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u000f¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\u000eJ\u0015\u0010X\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\n¢\u0006\u0004\bX\u0010YJ)\u0010\\\u001a\u0002072\u0006\u0010Z\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010[\u001a\u00020\n¢\u0006\u0004\b\\\u0010]J\r\u0010_\u001a\u00020^¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020\u000f¢\u0006\u0004\ba\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u0014\u0010d\u001a\u00020b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010eR\"\u0010m\u001a\u00020g8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bQ\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010\u0016\u001a\u00020\u00158$X¤\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006p"}, m150671d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "<init>", "()V", "", "lastPosition", "current", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)I", "currentPosition", "", "s", "(II)Ljava/lang/String;", "N", "()Ljava/lang/String;", "", "S", "()Z", "startPosition", "a", "(I)I", "", "source", "startPos", "c", "(Ljava/lang/CharSequence;I)I", "B", "start", "f", "(I)Z", "literalSuffix", "", "h", "(Ljava/lang/String;I)V", "u", "E", C14170v8.h.f104147L, "J", "e", "", "j", "()B", "O", "", "F", "(C)Z", "v", "expected", CampaignEx.JSON_KEY_AD_K, "(B)B", "l", "(C)V", "R", "expectedToken", "wasConsumed", "", "y", "(BZ)Ljava/lang/Void;", "H", "doConsume", "P", "(Z)Z", "L", "()I", "keyToMatch", "isLenient", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Z)Ljava/lang/String;", "I", "(Z)Ljava/lang/String;", "t", "endPos", "M", "i", "o", TtmlNode.TAG_P, "(Ljava/lang/CharSequence;II)Ljava/lang/String;", "r", CampaignEx.JSON_KEY_AD_Q, "fromIndex", "toIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)V", "allowLenientStrings", "K", "(Z)V", "toString", C14170v8.h.f104159W, "A", "(Ljava/lang/String;)V", PglCryptUtils.KEY_MESSAGE, "hint", "w", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/Void;", "", "m", "()J", "g", "Lkotlinx/serialization/json/internal/JsonPath;", "Lkotlinx/serialization/json/internal/JsonPath;", "path", "Ljava/lang/String;", "peekedString", "Ljava/lang/StringBuilder;", "Ljava/lang/StringBuilder;", "C", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "escapedString", "D", "()Ljava/lang/CharSequence;", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class JsonReader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int currentPosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String peekedString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonPath path = new JsonPath();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private StringBuilder escapedString = new StringBuilder();

    /* JADX INFO: renamed from: B */
    private final int m160479B(CharSequence source, int currentPosition) {
        char cCharAt = source.charAt(currentPosition);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m160490x(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: N */
    private final String m160480N() {
        String str = this.peekedString;
        Intrinsics.m151741g(str);
        this.peekedString = null;
        return str;
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ boolean m160481Q(JsonReader jsonReader, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return jsonReader.m160505P(z2);
    }

    /* JADX INFO: renamed from: S */
    private final boolean m160482S() {
        return mo160494D().charAt(this.currentPosition - 1) != '\"';
    }

    /* JADX INFO: renamed from: a */
    private final int m160483a(int startPosition) {
        int iMo160500J = mo160500J(startPosition);
        if (iMo160500J == -1) {
            m160490x(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i3 = iMo160500J + 1;
        char cCharAt = mo160494D().charAt(iMo160500J);
        if (cCharAt == 'u') {
            return m160485c(mo160494D(), i3);
        }
        char cM160525b = AbstractJsonLexerKt.m160525b(cCharAt);
        if (cM160525b != 0) {
            this.escapedString.append(cM160525b);
            return i3;
        }
        m160490x(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: b */
    private final int m160484b(int lastPosition, int current) {
        mo160507d(lastPosition, current);
        return m160483a(current + 1);
    }

    /* JADX INFO: renamed from: c */
    private final int m160485c(CharSequence source, int startPos) {
        int i3 = startPos + 4;
        if (i3 < source.length()) {
            this.escapedString.append((char) ((m160479B(source, startPos) << 12) + (m160479B(source, startPos + 1) << 8) + (m160479B(source, startPos + 2) << 4) + m160479B(source, startPos + 3)));
            return i3;
        }
        this.currentPosition = startPos;
        mo160520u();
        if (this.currentPosition + 4 < source.length()) {
            return m160485c(source, this.currentPosition);
        }
        m160490x(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: f */
    private final boolean m160486f(int start) {
        int iMo160500J = mo160500J(start);
        if (iMo160500J >= mo160494D().length() || iMo160500J == -1) {
            m160490x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i3 = iMo160500J + 1;
        int iCharAt = mo160494D().charAt(iMo160500J) | ' ';
        if (iCharAt == 102) {
            m160487h("alse", i3);
            return false;
        }
        if (iCharAt == 116) {
            m160487h("rue", i3);
            return true;
        }
        m160490x(this, "Expected valid boolean literal prefix, but had '" + m160517q() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: h */
    private final void m160487h(String literalSuffix, int current) {
        if (mo160494D().length() - current < literalSuffix.length()) {
            m160490x(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = literalSuffix.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (literalSuffix.charAt(i3) != (mo160494D().charAt(current + i3) | ' ')) {
                m160490x(this, "Expected valid boolean literal prefix, but had '" + m160517q() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.currentPosition = current + literalSuffix.length();
    }

    /* JADX INFO: renamed from: n */
    private static final double m160488n(long j3, boolean z2) {
        if (!z2) {
            return Math.pow(10.0d, -j3);
        }
        if (z2) {
            return Math.pow(10.0d, j3);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: s */
    private final String m160489s(int lastPosition, int currentPosition) {
        mo160507d(lastPosition, currentPosition);
        String string = this.escapedString.toString();
        Intrinsics.m151743i(string, "toString(...)");
        this.escapedString.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ Void m160490x(JsonReader jsonReader, String str, int i3, String str2, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i4 & 2) != 0) {
            i3 = jsonReader.currentPosition;
        }
        if ((i4 & 4) != 0) {
            str2 = "";
        }
        return jsonReader.m160522w(str, i3, str2);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Void m160491z(JsonReader jsonReader, byte b3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return jsonReader.m160523y(b3, z2);
    }

    /* JADX INFO: renamed from: A */
    public final void m160492A(String key) {
        Intrinsics.m151744j(key, "key");
        m160522w("Encountered an unknown key '" + key + '\'', StringsKt.m158051s0(mo160503M(0, this.currentPosition), key, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    protected final StringBuilder getEscapedString() {
        return this.escapedString;
    }

    /* JADX INFO: renamed from: D */
    protected abstract CharSequence mo160494D();

    /* JADX INFO: renamed from: E */
    public final boolean m160495E() {
        return mo160498H() != 10;
    }

    /* JADX INFO: renamed from: F */
    protected final boolean m160496F(char c3) {
        return (c3 == '}' || c3 == ']' || c3 == ':' || c3 == ',') ? false : true;
    }

    /* JADX INFO: renamed from: G */
    public abstract String mo160497G(String keyToMatch, boolean isLenient);

    /* JADX INFO: renamed from: H */
    public byte mo160498H() {
        CharSequence charSequenceMo160494D = mo160494D();
        int i3 = this.currentPosition;
        while (true) {
            int iMo160500J = mo160500J(i3);
            if (iMo160500J == -1) {
                this.currentPosition = iMo160500J;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo160494D.charAt(iMo160500J);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = iMo160500J;
                return AbstractJsonLexerKt.m160524a(cCharAt);
            }
            i3 = iMo160500J + 1;
        }
    }

    /* JADX INFO: renamed from: I */
    public final String m160499I(boolean isLenient) {
        String strM160515o;
        byte bMo160498H = mo160498H();
        if (isLenient) {
            if (bMo160498H != 1 && bMo160498H != 0) {
                return null;
            }
            strM160515o = m160517q();
        } else {
            if (bMo160498H != 1) {
                return null;
            }
            strM160515o = m160515o();
        }
        this.peekedString = strM160515o;
        return strM160515o;
    }

    /* JADX INFO: renamed from: J */
    public abstract int mo160500J(int position);

    /* JADX INFO: renamed from: K */
    public final void m160501K(boolean allowLenientStrings) {
        ArrayList arrayList = new ArrayList();
        byte bMo160498H = mo160498H();
        if (bMo160498H != 8 && bMo160498H != 6) {
            m160517q();
            return;
        }
        while (true) {
            byte bMo160498H2 = mo160498H();
            if (bMo160498H2 != 1) {
                if (bMo160498H2 == 8 || bMo160498H2 == 6) {
                    arrayList.add(Byte.valueOf(bMo160498H2));
                } else if (bMo160498H2 == 9) {
                    if (((Number) CollectionsKt.m151093G0(arrayList)).byteValue() != 8) {
                        throw JsonExceptionsKt.m160638f(this.currentPosition, "found ] instead of } at path: " + this.path, mo160494D());
                    }
                    CollectionsKt.m151071P(arrayList);
                } else if (bMo160498H2 == 7) {
                    if (((Number) CollectionsKt.m151093G0(arrayList)).byteValue() != 6) {
                        throw JsonExceptionsKt.m160638f(this.currentPosition, "found } instead of ] at path: " + this.path, mo160494D());
                    }
                    CollectionsKt.m151071P(arrayList);
                } else if (bMo160498H2 == 10) {
                    m160490x(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                mo160511j();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (allowLenientStrings) {
                m160517q();
            } else {
                mo160510i();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public abstract int mo160502L();

    /* JADX INFO: renamed from: M */
    public String mo160503M(int startPos, int endPos) {
        return mo160494D().subSequence(startPos, endPos).toString();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m160504O() {
        int iMo160502L = mo160502L();
        CharSequence charSequenceMo160494D = mo160494D();
        if (iMo160502L >= charSequenceMo160494D.length() || iMo160502L == -1 || charSequenceMo160494D.charAt(iMo160502L) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m160505P(boolean doConsume) {
        int iMo160500J = mo160500J(mo160502L());
        int length = mo160494D().length() - iMo160500J;
        if (length < 4 || iMo160500J == -1) {
            return false;
        }
        for (int i3 = 0; i3 < 4; i3++) {
            if ("null".charAt(i3) != mo160494D().charAt(iMo160500J + i3)) {
                return false;
            }
        }
        if (length > 4 && AbstractJsonLexerKt.m160524a(mo160494D().charAt(iMo160500J + 4)) == 0) {
            return false;
        }
        if (!doConsume) {
            return true;
        }
        this.currentPosition = iMo160500J + 4;
        return true;
    }

    /* JADX INFO: renamed from: R */
    protected final void m160506R(char expected) {
        int i3 = this.currentPosition;
        if (i3 > 0 && expected == '\"') {
            try {
                this.currentPosition = i3 - 1;
                String strM160517q = m160517q();
                this.currentPosition = i3;
                if (Intrinsics.m151739e(strM160517q, "null")) {
                    m160522w("Expected string literal but 'null' literal was found", this.currentPosition - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th) {
                this.currentPosition = i3;
                throw th;
            }
        }
        m160491z(this, AbstractJsonLexerKt.m160524a(expected), false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: d */
    protected void mo160507d(int fromIndex, int toIndex) {
        this.escapedString.append(mo160494D(), fromIndex, toIndex);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo160508e();

    /* JADX INFO: renamed from: g */
    public final boolean m160509g() {
        boolean z2;
        int iMo160502L = mo160502L();
        if (iMo160502L == mo160494D().length()) {
            m160490x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo160494D().charAt(iMo160502L) == '\"') {
            iMo160502L++;
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zM160486f = m160486f(iMo160502L);
        if (z2) {
            if (this.currentPosition == mo160494D().length()) {
                m160490x(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (mo160494D().charAt(this.currentPosition) != '\"') {
                m160490x(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            this.currentPosition++;
        }
        return zM160486f;
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo160510i();

    /* JADX INFO: renamed from: j */
    public abstract byte mo160511j();

    /* JADX INFO: renamed from: k */
    public final byte m160512k(byte expected) {
        byte bMo160511j = mo160511j();
        if (bMo160511j == expected) {
            return bMo160511j;
        }
        m160491z(this, expected, false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo160513l(char expected);

    /* JADX INFO: renamed from: m */
    public final long m160514m() {
        boolean z2;
        boolean z3;
        int iMo160500J = mo160500J(mo160502L());
        if (iMo160500J >= mo160494D().length() || iMo160500J == -1) {
            m160490x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo160494D().charAt(iMo160500J) == '\"') {
            iMo160500J++;
            if (iMo160500J == mo160494D().length()) {
                m160490x(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = iMo160500J;
        long j3 = 0;
        long j4 = 0;
        boolean z4 = false;
        boolean z5 = false;
        loop0: while (true) {
            z3 = false;
            while (true) {
                if (i3 == mo160494D().length()) {
                    break loop0;
                }
                char cCharAt = mo160494D().charAt(i3);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z4) {
                    if (i3 == iMo160500J) {
                        m160490x(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    i3++;
                    z4 = true;
                } else if (cCharAt != '-' || !z4) {
                    if (cCharAt != '+' || !z4) {
                        if (cCharAt != '-') {
                            if (AbstractJsonLexerKt.m160524a(cCharAt) != 0) {
                                break loop0;
                            }
                            i3++;
                            int i4 = cCharAt - '0';
                            if (i4 < 0 || i4 >= 10) {
                                m160490x(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            if (z4) {
                                j4 = (j4 * ((long) 10)) + ((long) i4);
                            } else {
                                j3 = (j3 * ((long) 10)) - ((long) i4);
                                if (j3 > 0) {
                                    m160490x(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new KotlinNothingValueException();
                                }
                            }
                        } else {
                            if (i3 != iMo160500J) {
                                m160490x(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            i3++;
                            z5 = true;
                        }
                    } else {
                        if (i3 == iMo160500J) {
                            m160490x(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                        i3++;
                    }
                }
                z3 = true;
            }
            if (i3 == iMo160500J) {
                m160490x(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i3++;
        }
        boolean z6 = i3 != iMo160500J;
        if (iMo160500J == i3 || (z5 && iMo160500J == i3 - 1)) {
            m160490x(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (z2) {
            if (!z6) {
                m160490x(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (mo160494D().charAt(i3) != '\"') {
                m160490x(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            i3++;
        }
        this.currentPosition = i3;
        if (z4) {
            double dM160488n = j3 * m160488n(j4, z3);
            if (dM160488n > 9.223372036854776E18d || dM160488n < -9.223372036854776E18d) {
                m160490x(this, "Numeric value overflow", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (Math.floor(dM160488n) != dM160488n) {
                m160490x(this, "Can't convert " + dM160488n + " to Long", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            j3 = (long) dM160488n;
        }
        if (z5) {
            return j3;
        }
        if (j3 != Long.MIN_VALUE) {
            return -j3;
        }
        m160490x(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: o */
    public final String m160515o() {
        return this.peekedString != null ? m160480N() : mo160510i();
    }

    /* JADX INFO: renamed from: p */
    protected final String m160516p(CharSequence source, int startPosition, int current) {
        int iMo160500J;
        Intrinsics.m151744j(source, "source");
        char cCharAt = source.charAt(current);
        boolean z2 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                iMo160500J = mo160500J(m160484b(startPosition, current));
                if (iMo160500J == -1) {
                    m160490x(this, "Unexpected EOF", iMo160500J, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                current++;
                if (current >= source.length()) {
                    mo160507d(startPosition, current);
                    iMo160500J = mo160500J(current);
                    if (iMo160500J == -1) {
                        m160490x(this, "Unexpected EOF", iMo160500J, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    continue;
                }
                cCharAt = source.charAt(current);
            }
            startPosition = iMo160500J;
            current = startPosition;
            z2 = true;
            cCharAt = source.charAt(current);
        }
        String strMo160503M = !z2 ? mo160503M(startPosition, current) : m160489s(startPosition, current);
        this.currentPosition = current + 1;
        return strMo160503M;
    }

    /* JADX INFO: renamed from: q */
    public final String m160517q() {
        if (this.peekedString != null) {
            return m160480N();
        }
        int iMo160502L = mo160502L();
        if (iMo160502L >= mo160494D().length() || iMo160502L == -1) {
            m160490x(this, "EOF", iMo160502L, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bM160524a = AbstractJsonLexerKt.m160524a(mo160494D().charAt(iMo160502L));
        if (bM160524a == 1) {
            return m160515o();
        }
        if (bM160524a != 0) {
            m160490x(this, "Expected beginning of the string, but got " + mo160494D().charAt(iMo160502L), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z2 = false;
        while (AbstractJsonLexerKt.m160524a(mo160494D().charAt(iMo160502L)) == 0) {
            iMo160502L++;
            if (iMo160502L >= mo160494D().length()) {
                mo160507d(this.currentPosition, iMo160502L);
                int iMo160500J = mo160500J(iMo160502L);
                if (iMo160500J == -1) {
                    this.currentPosition = iMo160502L;
                    return m160489s(0, 0);
                }
                iMo160502L = iMo160500J;
                z2 = true;
            }
        }
        String strMo160503M = !z2 ? mo160503M(this.currentPosition, iMo160502L) : m160489s(this.currentPosition, iMo160502L);
        this.currentPosition = iMo160502L;
        return strMo160503M;
    }

    /* JADX INFO: renamed from: r */
    public final String m160518r() {
        String strM160517q = m160517q();
        if (!Intrinsics.m151739e(strM160517q, "null") || !m160482S()) {
            return strM160517q;
        }
        m160490x(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: t */
    public final void m160519t() {
        this.peekedString = null;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) mo160494D()) + "', currentPosition=" + this.currentPosition + ')';
    }

    /* JADX INFO: renamed from: u */
    public void mo160520u() {
    }

    /* JADX INFO: renamed from: v */
    public final void m160521v() {
        if (mo160511j() == 10) {
            return;
        }
        m160490x(this, "Expected EOF after parsing, but had " + mo160494D().charAt(this.currentPosition - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: w */
    public final Void m160522w(String message, int position, String hint) {
        String str;
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw JsonExceptionsKt.m160638f(position, message + " at path: " + this.path.m160664a() + str, mo160494D());
    }

    /* JADX INFO: renamed from: y */
    public final Void m160523y(byte expectedToken, boolean wasConsumed) {
        String strM160526c = AbstractJsonLexerKt.m160526c(expectedToken);
        int i3 = wasConsumed ? this.currentPosition - 1 : this.currentPosition;
        m160490x(this, "Expected " + strM160526c + ", but had '" + ((this.currentPosition == mo160494D().length() || i3 < 0) ? "EOF" : String.valueOf(mo160494D().charAt(i3))) + "' instead", i3, null, 4, null);
        throw new KotlinNothingValueException();
    }
}
