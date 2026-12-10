package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;

/* JADX INFO: loaded from: classes8.dex */
@JsonFriendModuleApi
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "c", "()I", "", "buffer", "bufferOffset", "count", "a", "([CII)I", "", "Ljava/lang/Character;", "bufferedChar", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class InternalJsonReaderCodePointImpl implements InternalJsonReader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Character bufferedChar;

    @Override // kotlinx.serialization.json.internal.InternalJsonReader
    /* JADX INFO: renamed from: a */
    public final int mo160620a(char[] buffer, int bufferOffset, int count) {
        int i3;
        Intrinsics.m151744j(buffer, "buffer");
        Character ch = this.bufferedChar;
        if (ch != null) {
            Intrinsics.m151741g(ch);
            buffer[bufferOffset] = ch.charValue();
            this.bufferedChar = null;
            i3 = 1;
        } else {
            i3 = 0;
        }
        while (i3 < count && !mo160621b()) {
            int iMo160622c = mo160622c();
            if (iMo160622c <= 65535) {
                buffer[bufferOffset + i3] = (char) iMo160622c;
                i3++;
            } else {
                char c3 = (char) ((iMo160622c >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                char c4 = (char) ((iMo160622c & 1023) + Utf8.LOG_SURROGATE_HEADER);
                buffer[bufferOffset + i3] = c3;
                int i4 = i3 + 1;
                if (i4 < count) {
                    buffer[i4 + bufferOffset] = c4;
                    i3 += 2;
                } else {
                    this.bufferedChar = Character.valueOf(c4);
                    i3 = i4;
                }
            }
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo160621b();

    /* JADX INFO: renamed from: c */
    public abstract int mo160622c();
}
