package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\n2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0014¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\b8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010@\u001a\u00020;8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, m150671d2 = {"Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "reader", "", "buffer", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonReader;[C)V", "", "unprocessedCount", "", "V", "(I)V", "", "e", "()Z", C14170v8.h.f104147L, "J", "(I)I", "", "j", "()B", "", "expected", "l", "(C)V", "L", "()I", "u", "()V", "", "i", "()Ljava/lang/String;", "char", "startPos", "U", "(CI)I", "endPos", "M", "(II)Ljava/lang/String;", "fromIndex", "toIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)V", "keyToMatch", "isLenient", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Z)Ljava/lang/String;", "W", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "getReader", "()Lkotlinx/serialization/json/internal/InternalJsonReader;", "f", "[C", "getBuffer", "()[C", "g", "I", "threshold", "Lkotlinx/serialization/json/internal/ArrayAsSequence;", "h", "Lkotlinx/serialization/json/internal/ArrayAsSequence;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Lkotlinx/serialization/json/internal/ArrayAsSequence;", "source", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class ReaderJsonLexer extends JsonReader {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final InternalJsonReader reader;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final char[] buffer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    protected int threshold;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ArrayAsSequence source;

    public ReaderJsonLexer(InternalJsonReader reader, char[] buffer) {
        Intrinsics.m151744j(reader, "reader");
        Intrinsics.m151744j(buffer, "buffer");
        this.reader = reader;
        this.buffer = buffer;
        this.threshold = 128;
        this.source = new ArrayAsSequence(buffer);
        m160710V(0);
    }

    /* JADX INFO: renamed from: V */
    private final void m160710V(int unprocessedCount) {
        char[] buffer = mo160494D().getBuffer();
        if (unprocessedCount != 0) {
            int i3 = this.currentPosition;
            ArraysKt.m150874k(buffer, buffer, 0, i3, i3 + unprocessedCount);
        }
        int length = mo160494D().length();
        while (unprocessedCount != length) {
            int iMo160620a = this.reader.mo160620a(buffer, unprocessedCount, length - unprocessedCount);
            if (iMo160620a == -1) {
                mo160494D().m160573f(unprocessedCount);
                this.threshold = -1;
                break;
            }
            unprocessedCount += iMo160620a;
        }
        this.currentPosition = 0;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: G */
    public String mo160497G(String keyToMatch, boolean isLenient) {
        Intrinsics.m151744j(keyToMatch, "keyToMatch");
        return null;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: J */
    public int mo160500J(int position) {
        if (position < mo160494D().length()) {
            return position;
        }
        this.currentPosition = position;
        mo160520u();
        return (this.currentPosition != 0 || mo160494D().length() == 0) ? -1 : 0;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: L */
    public int mo160502L() {
        int iMo160500J;
        char cCharAt;
        int i3 = this.currentPosition;
        while (true) {
            iMo160500J = mo160500J(i3);
            if (iMo160500J == -1 || !((cCharAt = mo160494D().charAt(iMo160500J)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i3 = iMo160500J + 1;
        }
        this.currentPosition = iMo160500J;
        return iMo160500J;
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: M */
    public String mo160503M(int startPos, int endPos) {
        return mo160494D().m160572e(startPos, endPos);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: T, reason: from getter and merged with bridge method [inline-methods] */
    public ArrayAsSequence mo160494D() {
        return this.source;
    }

    /* JADX INFO: renamed from: U */
    public int m160712U(char c3, int startPos) {
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int length = arrayAsSequenceMo160494D.length();
        while (startPos < length) {
            if (arrayAsSequenceMo160494D.charAt(startPos) == c3) {
                return startPos;
            }
            startPos++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: W */
    public final void m160713W() {
        CharArrayPoolBatchSize.f182916c.m160585c(this.buffer);
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: d */
    protected void mo160507d(int fromIndex, int toIndex) {
        StringBuilder escapedString = getEscapedString();
        escapedString.append(mo160494D().getBuffer(), fromIndex, toIndex - fromIndex);
        Intrinsics.m151743i(escapedString, "append(...)");
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: e */
    public boolean mo160508e() {
        mo160520u();
        int i3 = this.currentPosition;
        while (true) {
            int iMo160500J = mo160500J(i3);
            if (iMo160500J == -1) {
                this.currentPosition = iMo160500J;
                return false;
            }
            char cCharAt = mo160494D().charAt(iMo160500J);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = iMo160500J;
                return m160496F(cCharAt);
            }
            i3 = iMo160500J + 1;
        }
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: i */
    public String mo160510i() {
        mo160513l('\"');
        int i3 = this.currentPosition;
        int iM160712U = m160712U('\"', i3);
        if (iM160712U == -1) {
            int iMo160500J = mo160500J(i3);
            if (iMo160500J != -1) {
                return m160516p(mo160494D(), this.currentPosition, iMo160500J);
            }
            JsonReader.m160491z(this, (byte) 1, false, 2, null);
            throw new KotlinNothingValueException();
        }
        for (int i4 = i3; i4 < iM160712U; i4++) {
            if (mo160494D().charAt(i4) == '\\') {
                return m160516p(mo160494D(), this.currentPosition, i4);
            }
        }
        this.currentPosition = iM160712U + 1;
        return mo160503M(i3, iM160712U);
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: j */
    public byte mo160511j() {
        mo160520u();
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int i3 = this.currentPosition;
        while (true) {
            int iMo160500J = mo160500J(i3);
            if (iMo160500J == -1) {
                this.currentPosition = iMo160500J;
                return (byte) 10;
            }
            int i4 = iMo160500J + 1;
            byte bM160524a = AbstractJsonLexerKt.m160524a(arrayAsSequenceMo160494D.charAt(iMo160500J));
            if (bM160524a != 3) {
                this.currentPosition = i4;
                return bM160524a;
            }
            i3 = i4;
        }
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: l */
    public void mo160513l(char expected) {
        mo160520u();
        ArrayAsSequence arrayAsSequenceMo160494D = mo160494D();
        int i3 = this.currentPosition;
        while (true) {
            int iMo160500J = mo160500J(i3);
            if (iMo160500J == -1) {
                this.currentPosition = iMo160500J;
                m160506R(expected);
                return;
            }
            int i4 = iMo160500J + 1;
            char cCharAt = arrayAsSequenceMo160494D.charAt(iMo160500J);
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
    }

    @Override // kotlinx.serialization.json.internal.JsonReader
    /* JADX INFO: renamed from: u */
    public void mo160520u() {
        int length = mo160494D().length() - this.currentPosition;
        if (length > this.threshold) {
            return;
        }
        m160710V(length);
    }
}
