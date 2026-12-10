package androidx.collection.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"", PglCryptUtils.KEY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "a", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RuntimeHelpersKt {
    /* JADX INFO: renamed from: a */
    public static final void m2670a(String message) {
        Intrinsics.m151744j(message, "message");
        throw new IllegalArgumentException(message);
    }

    /* JADX INFO: renamed from: b */
    public static final void m2671b(String message) {
        Intrinsics.m151744j(message, "message");
        throw new IllegalStateException(message);
    }
}
