package androidx.compose.foundation.text.input.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, m150671d2 = {"", "", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/CharSequence;I)I", "codePoint", "a", "(I)I", "c", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CodepointHelpers_jvmKt {
    /* JADX INFO: renamed from: a */
    public static final int m7609a(int i3) {
        return Character.charCount(i3);
    }

    /* JADX INFO: renamed from: b */
    public static final int m7610b(CharSequence charSequence, int i3) {
        return Character.codePointAt(charSequence, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final int m7611c(CharSequence charSequence, int i3) {
        return Character.codePointBefore(charSequence, i3);
    }
}
