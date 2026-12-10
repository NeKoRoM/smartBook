package androidx.compose.p005ui.input.key;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0001\u001a\u00020\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "nativeKeyCode", "Landroidx/compose/ui/input/key/Key;", "a", "(I)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)I", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Key_androidKt {
    /* JADX INFO: renamed from: a */
    public static final long m19217a(int i3) {
        return Key.m19169n((((long) i3) << 32) | (((long) 0) & 4294967295L));
    }

    /* JADX INFO: renamed from: b */
    public static final int m19218b(long j3) {
        return (int) (j3 >> 32);
    }
}
