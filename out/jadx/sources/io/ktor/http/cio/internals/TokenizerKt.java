package io.ktor.http.cio.internals;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"", "text", "Lio/ktor/http/cio/internals/MutableRange;", "range", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/CharSequence;", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/http/cio/internals/CharArrayBuilder;II)I", "", "c", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)V", "a", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)I", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TokenizerKt {
    /* JADX INFO: renamed from: a */
    public static final int m147471a(CharSequence text, MutableRange range) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        if (start < end && !kotlin.text.CharsKt.m157862c(text.charAt(start))) {
            do {
                start++;
                if (start >= end) {
                    break;
                }
            } while (!kotlin.text.CharsKt.m157862c(text.charAt(start)));
        }
        return start;
    }

    /* JADX INFO: renamed from: b */
    public static final CharSequence m147472b(CharSequence text, MutableRange range) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(range, "range");
        int iM147471a = m147471a(text, range);
        CharSequence charSequenceSubSequence = text.subSequence(range.getStart(), iM147471a);
        range.m147470d(iM147471a);
        return charSequenceSubSequence;
    }

    /* JADX INFO: renamed from: c */
    public static final void m147473c(CharSequence text, MutableRange range) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        if (start >= end || !kotlin.text.CharsKt.m157862c(text.charAt(start))) {
            return;
        }
        do {
            start++;
            if (start >= end) {
                break;
            }
        } while (kotlin.text.CharsKt.m157862c(text.charAt(start)));
        range.m147470d(start);
    }

    /* JADX INFO: renamed from: d */
    public static final int m147474d(CharArrayBuilder text, int i3, int i4) {
        Intrinsics.m151744j(text, "text");
        while (i3 < i4) {
            char cCharAt = text.charAt(i3);
            if (!kotlin.text.CharsKt.m157862c(cCharAt) && cCharAt != '\t') {
                break;
            }
            i3++;
        }
        return i3;
    }
}
