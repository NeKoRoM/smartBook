package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006'"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonToStringWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "<init>", "()V", "", "firstEscapedChar", "currentSize", "", "string", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(IILjava/lang/String;)V", "expected", "e", "(I)V", "oldSize", "additional", "f", "(II)I", "", "value", "writeLong", "(J)V", "", "char", "a", "(C)V", "text", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "toString", "()Ljava/lang/String;", "", "[C", "array", "I", "size", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JsonToStringWriter implements InternalJsonWriter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private char[] array = CharArrayPool.f182913c.m160582d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: d */
    private final void m160678d(int firstEscapedChar, int currentSize, String string) {
        byte b3;
        int length = string.length();
        while (firstEscapedChar < length) {
            int iM160680f = m160680f(currentSize, 2);
            char cCharAt = string.charAt(firstEscapedChar);
            if (cCharAt >= StringOpsKt.m160732a().length || (b3 = StringOpsKt.m160732a()[cCharAt]) == 0) {
                int i3 = iM160680f + 1;
                this.array[iM160680f] = cCharAt;
                currentSize = i3;
            } else if (b3 == 1) {
                String str = StringOpsKt.m160733b()[cCharAt];
                Intrinsics.m151741g(str);
                int iM160680f2 = m160680f(iM160680f, str.length());
                str.getChars(0, str.length(), this.array, iM160680f2);
                currentSize = iM160680f2 + str.length();
                this.size = currentSize;
            } else {
                char[] cArr = this.array;
                cArr[iM160680f] = '\\';
                cArr[iM160680f + 1] = (char) b3;
                currentSize = iM160680f + 2;
                this.size = currentSize;
            }
            firstEscapedChar++;
        }
        int iM160680f3 = m160680f(currentSize, 1);
        this.array[iM160680f3] = '\"';
        this.size = iM160680f3 + 1;
    }

    /* JADX INFO: renamed from: e */
    private final void m160679e(int expected) {
        m160680f(this.size, expected);
    }

    /* JADX INFO: renamed from: f */
    private final int m160680f(int oldSize, int additional) {
        int i3 = additional + oldSize;
        char[] cArr = this.array;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.m151903d(i3, oldSize * 2));
            Intrinsics.m151743i(cArrCopyOf, "copyOf(...)");
            this.array = cArrCopyOf;
        }
        return oldSize;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: a */
    public void mo160623a(char c3) {
        m160679e(1);
        char[] cArr = this.array;
        int i3 = this.size;
        this.size = i3 + 1;
        cArr[i3] = c3;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: b */
    public void mo160624b(String text) {
        Intrinsics.m151744j(text, "text");
        m160679e(text.length() + 2);
        char[] cArr = this.array;
        int i3 = this.size;
        int i4 = i3 + 1;
        cArr[i3] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i4);
        int i5 = length + i4;
        for (int i6 = i4; i6 < i5; i6++) {
            char c3 = cArr[i6];
            if (c3 < StringOpsKt.m160732a().length && StringOpsKt.m160732a()[c3] != 0) {
                m160678d(i6 - i4, i6, text);
                return;
            }
        }
        cArr[i5] = '\"';
        this.size = i5 + 1;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: c */
    public void mo160625c(String text) {
        Intrinsics.m151744j(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        m160679e(length);
        text.getChars(0, text.length(), this.array, this.size);
        this.size += length;
    }

    /* JADX INFO: renamed from: g */
    public void m160681g() {
        CharArrayPool.f182913c.m160581c(this.array);
    }

    public String toString() {
        return new String(this.array, 0, this.size);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long value) {
        mo160625c(String.valueOf(value));
    }
}
