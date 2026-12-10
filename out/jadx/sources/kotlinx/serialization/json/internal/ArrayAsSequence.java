package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\"\u0010\u001f\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u0015¨\u0006 "}, m150671d2 = {"Lkotlinx/serialization/json/internal/ArrayAsSequence;", "", "", "buffer", "<init>", "([C)V", "", "index", "", "a", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "e", "(II)Ljava/lang/String;", "newSize", "", "f", "(I)V", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[C", "()[C", "c", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "length", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ArrayAsSequence implements CharSequence {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final char[] buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int length;

    public ArrayAsSequence(char[] buffer) {
        Intrinsics.m151744j(buffer, "buffer");
        this.buffer = buffer;
        this.length = buffer.length;
    }

    /* JADX INFO: renamed from: a */
    public char m160568a(int index) {
        return this.buffer[index];
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final char[] getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLength() {
        return this.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i3) {
        return m160568a(i3);
    }

    /* JADX INFO: renamed from: d */
    public void m160571d(int i3) {
        this.length = i3;
    }

    /* JADX INFO: renamed from: e */
    public final String m160572e(int startIndex, int endIndex) {
        return StringsKt.m157975u(this.buffer, startIndex, Math.min(endIndex, length()));
    }

    /* JADX INFO: renamed from: f */
    public final void m160573f(int newSize) {
        m160571d(Math.min(this.buffer.length, newSize));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int startIndex, int endIndex) {
        return StringsKt.m157975u(this.buffer, startIndex, Math.min(endIndex, length()));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return m160572e(0, length());
    }
}
