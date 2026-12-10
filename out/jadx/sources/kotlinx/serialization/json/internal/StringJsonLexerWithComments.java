package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/serialization/json/internal/StringJsonLexerWithComments;", "Lkotlinx/serialization/json/internal/StringJsonLexer;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "j", "()B", "", "e", "()Z", "", "expected", "", "l", "(C)V", "H", "", "L", "()I", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringJsonLexerWithComments extends StringJsonLexer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringJsonLexerWithComments(String source) {
        super(source);
        Intrinsics.m151744j(source, "source");
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: H */
    public byte mo160498H() {
        String strMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= strMo160494D.length() || iMo160502L == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo160502L;
        return AbstractJsonLexerKt.m160524a(strMo160494D.charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: L */
    public int mo160502L() {
        int i3;
        int iJ0 = this.currentPosition;
        if (iJ0 == -1) {
            return iJ0;
        }
        String strMo160494D = mo160494D();
        while (iJ0 < strMo160494D.length()) {
            char cCharAt = strMo160494D.charAt(iJ0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == '/' && (i3 = iJ0 + 1) < strMo160494D.length()) {
                    char cCharAt2 = strMo160494D.charAt(i3);
                    if (cCharAt2 != '/') {
                        if (cCharAt2 != '*') {
                            break;
                        }
                        int iK0 = StringsKt.m158035k0(strMo160494D, "*/", iJ0 + 2, false, 4, null);
                        if (iK0 == -1) {
                            this.currentPosition = strMo160494D.length();
                            JsonReader.m160490x(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                        iJ0 = iK0 + 2;
                    } else {
                        iJ0 = StringsKt.m158033j0(strMo160494D, '\n', iJ0 + 2, false, 4, null);
                        if (iJ0 == -1) {
                            iJ0 = strMo160494D.length();
                        }
                    }
                } else {
                    break;
                }
            }
            iJ0++;
        }
        this.currentPosition = iJ0;
        return iJ0;
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: e */
    public boolean mo160508e() {
        int iMo160502L = mo160502L();
        if (iMo160502L >= mo160494D().length() || iMo160502L == -1) {
            return false;
        }
        return m160496F(mo160494D().charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: j */
    public byte mo160511j() {
        String strMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= strMo160494D.length() || iMo160502L == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo160502L + 1;
        return AbstractJsonLexerKt.m160524a(strMo160494D.charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.StringJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: l */
    public void mo160513l(char expected) {
        String strMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= strMo160494D.length() || iMo160502L == -1) {
            this.currentPosition = -1;
            m160506R(expected);
        }
        char cCharAt = strMo160494D.charAt(iMo160502L);
        this.currentPosition = iMo160502L + 1;
        if (cCharAt == expected) {
            return;
        }
        m160506R(expected);
    }
}
