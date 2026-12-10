package kotlinx.serialization.json.internal;

import com.json.C14170v8;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lkotlinx/serialization/json/internal/ReaderJsonLexerWithComments;", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "reader", "", "buffer", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonReader;[C)V", "", C14170v8.h.f104147L, "Lkotlin/Pair;", "", "X", "(I)Lkotlin/Pair;", "Y", "(I)I", "", "expected", "", "l", "(C)V", "e", "()Z", "", "j", "()B", "H", "L", "()I", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReaderJsonLexerWithComments extends ReaderJsonLexer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderJsonLexerWithComments(InternalJsonReader reader, char[] buffer) {
        super(reader, buffer);
        Intrinsics.m151744j(reader, "reader");
        Intrinsics.m151744j(buffer, "buffer");
    }

    /* JADX INFO: renamed from: X */
    private final Pair m160716X(int position) {
        int i3 = position + 2;
        char cCharAt = mo160494D().charAt(position + 1);
        if (cCharAt == '/') {
            int iMo160500J = i3;
            while (position != -1) {
                int iJ0 = StringsKt.m158033j0(mo160494D(), '\n', iMo160500J, false, 4, null);
                if (iJ0 != -1) {
                    return TuplesKt.m150704a(Integer.valueOf(iJ0 + 1), Boolean.TRUE);
                }
                iMo160500J = mo160500J(mo160494D().length());
                position = iMo160500J;
            }
            return TuplesKt.m150704a(-1, Boolean.TRUE);
        }
        if (cCharAt != '*') {
            return TuplesKt.m150704a(Integer.valueOf(position), Boolean.FALSE);
        }
        boolean z2 = false;
        int iMo160500J2 = i3;
        while (position != -1) {
            int iK0 = StringsKt.m158035k0(mo160494D(), "*/", iMo160500J2, false, 4, null);
            if (iK0 == -1) {
                if (mo160494D().charAt(mo160494D().length() - 1) == '*') {
                    iMo160500J2 = m160717Y(mo160494D().length() - 1);
                    if (z2) {
                        break;
                    }
                    position = iMo160500J2;
                    z2 = true;
                } else {
                    iMo160500J2 = mo160500J(mo160494D().length());
                    position = iMo160500J2;
                }
            } else {
                return TuplesKt.m150704a(Integer.valueOf(iK0 + 2), Boolean.TRUE);
            }
        }
        this.currentPosition = mo160494D().length();
        JsonReader.m160490x(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: Y */
    private final int m160717Y(int position) {
        if (mo160494D().length() - position > this.threshold) {
            return position;
        }
        this.currentPosition = position;
        mo160520u();
        return (this.currentPosition != 0 || mo160494D().length() == 0) ? -1 : 0;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: H */
    public byte mo160498H() {
        mo160520u();
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= arrayAsSequenceMo160494D.length() || iMo160502L == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo160502L;
        return AbstractJsonLexerKt.m160524a(arrayAsSequenceMo160494D.charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: L */
    public int mo160502L() {
        int iMo160500J;
        int i3 = this.currentPosition;
        while (true) {
            iMo160500J = mo160500J(i3);
            if (iMo160500J == -1) {
                break;
            }
            char cCharAt = mo160494D().charAt(iMo160500J);
            if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                i3 = iMo160500J + 1;
            } else {
                if (cCharAt != '/' || iMo160500J + 1 >= mo160494D().length()) {
                    break;
                }
                Pair pairM160716X = m160716X(iMo160500J);
                int iIntValue = ((Number) pairM160716X.getFirst()).intValue();
                if (!((Boolean) pairM160716X.getSecond()).booleanValue()) {
                    iMo160500J = iIntValue;
                    break;
                }
                i3 = iIntValue;
            }
        }
        this.currentPosition = iMo160500J;
        return iMo160500J;
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: e */
    public boolean mo160508e() {
        mo160520u();
        int iMo160502L = mo160502L();
        if (iMo160502L >= mo160494D().length() || iMo160502L == -1) {
            return false;
        }
        return m160496F(mo160494D().charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: j */
    public byte mo160511j() {
        mo160520u();
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= arrayAsSequenceMo160494D.length() || iMo160502L == -1) {
            return (byte) 10;
        }
        this.currentPosition = iMo160502L + 1;
        return AbstractJsonLexerKt.m160524a(arrayAsSequenceMo160494D.charAt(iMo160502L));
    }

    @Override // kotlinx.serialization.json.internal.ReaderJsonLexer, kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: l */
    public void mo160513l(char expected) {
        mo160520u();
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int iMo160502L = mo160502L();
        if (iMo160502L >= arrayAsSequenceMo160494D.length() || iMo160502L == -1) {
            this.currentPosition = -1;
            m160506R(expected);
        }
        char cCharAt = arrayAsSequenceMo160494D.charAt(iMo160502L);
        this.currentPosition = iMo160502L + 1;
        if (cCharAt == expected) {
            return;
        }
        m160506R(expected);
    }
}
