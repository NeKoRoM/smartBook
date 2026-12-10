package com.yandex.div.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.yandex.div.logging.Severity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/KLog;", "", "<init>", "()V", "Lcom/yandex/div/logging/Severity;", "minLevel", "", "a", "(Lcom/yandex/div/logging/Severity;)Z", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "tag", PglCryptUtils.KEY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/String;Ljava/lang/String;)V", "", "Lcom/yandex/div/internal/LogListener;", "Ljava/util/List;", "getListeners", "()Ljava/util/List;", "listeners", "logging_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class KLog {

    /* JADX INFO: renamed from: a */
    public static final KLog f135483a = new KLog();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final List listeners = new ArrayList();

    private KLog() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m123249a(Severity minLevel) {
        Intrinsics.m151744j(minLevel, "minLevel");
        return Log.m123255d(minLevel);
    }

    /* JADX INFO: renamed from: b */
    public final void m123250b(int priority, String tag, String message) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(message, "message");
        android.util.Log.println(priority, tag, message);
        List list = listeners;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((LogListener) it.next()).m123258a(priority, tag, message);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
