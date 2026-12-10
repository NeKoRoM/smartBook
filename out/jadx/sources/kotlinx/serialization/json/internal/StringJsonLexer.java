package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m150671d2 = {"Lkotlinx/serialization/json/internal/StringJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "source", "<init>", "(Ljava/lang/String;)V", "", C14170v8.h.f104147L, "J", "(I)I", "", "j", "()B", "", "e", "()Z", "L", "()I", "", "expected", "", "l", "(C)V", "i", "()Ljava/lang/String;", "keyToMatch", "isLenient", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Z)Ljava/lang/String;", "Ljava/lang/String;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class StringJsonLexer extends JsonReader {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String source;

    public StringJsonLexer(String source) {
        Intrinsics.m151744j(source, "source");
        this.source = source;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: G */
    public String mo160497G(String keyToMatch, boolean isLenient) {
        Intrinsics.m151744j(keyToMatch, "keyToMatch");
        int i3 = this.currentPosition;
        try {
            if (mo160511j() == 6 && Intrinsics.m151739e(m160499I(isLenient), keyToMatch)) {
                m160519t();
                if (mo160511j() == 5) {
                    return m160499I(isLenient);
                }
            }
            return null;
        } finally {
            this.currentPosition = i3;
            m160519t();
        }
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: J */
    public int mo160500J(int position) {
        if (position < mo160494D().length()) {
            return position;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: L */
    public int mo160502L() {
        char cCharAt;
        int i3 = this.currentPosition;
        if (i3 == -1) {
            return i3;
        }
        String strMo160494D = mo160494D();
        while (i3 < strMo160494D.length() && ((cCharAt = strMo160494D.charAt(i3)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i3++;
        }
        this.currentPosition = i3;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: T, reason: from getter and merged with bridge method [inline-methods] */
    public String mo160494D() {
        return this.source;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: e */
    public boolean mo160508e() {
        int i3 = this.currentPosition;
        if (i3 == -1) {
            return false;
        }
        String strMo160494D = mo160494D();
        while (i3 < strMo160494D.length()) {
            char cCharAt = strMo160494D.charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i3;
                return m160496F(cCharAt);
            }
            i3++;
        }
        this.currentPosition = i3;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: i */
    public String mo160510i() {
        mo160513l('\"');
        int i3 = this.currentPosition;
        int iJ0 = StringsKt.m158033j0(mo160494D(), '\"', i3, false, 4, null);
        if (iJ0 == -1) {
            m160517q();
            m160523y((byte) 1, false);
            throw new KotlinNothingValueException();
        }
        for (int i4 = i3; i4 < iJ0; i4++) {
            if (mo160494D().charAt(i4) == '\\') {
                return m160516p(mo160494D(), this.currentPosition, i4);
            }
        }
        this.currentPosition = iJ0 + 1;
        String strSubstring = mo160494D().substring(i3, iJ0);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: j */
    public byte mo160511j() {
        String strMo160494D = mo160494D();
        int i3 = this.currentPosition;
        while (i3 != -1 && i3 < strMo160494D.length()) {
            int i4 = i3 + 1;
            char cCharAt = strMo160494D.charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i4;
                return AbstractJsonLexerKt.m160524a(cCharAt);
            }
            i3 = i4;
        }
        this.currentPosition = strMo160494D.length();
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: l */
    public void mo160513l(char expected) {
        if (this.currentPosition == -1) {
            m160506R(expected);
        }
        String strMo160494D = mo160494D();
        int i3 = this.currentPosition;
        while (i3 < strMo160494D.length()) {
            int i4 = i3 + 1;
            char cCharAt = strMo160494D.charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i4;
                if (cCharAt == expected) {
                    return;
                } else {
                    m160506R(expected);
                }
            }
            i3 = i4;
        }
        this.currentPosition = -1;
        m160506R(expected);
    }
}
