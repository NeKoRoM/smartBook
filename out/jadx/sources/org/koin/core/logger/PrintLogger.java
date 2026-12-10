package org.koin.core.logger;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.PrintStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lorg/koin/core/logger/PrintLogger;", "Lorg/koin/core/logger/Logger;", "Lorg/koin/core/logger/Level;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "<init>", "(Lorg/koin/core/logger/Level;)V", "", "Lorg/koin/core/logger/MESSAGE;", NotificationCompat.CATEGORY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/logger/Level;Ljava/lang/String;)V", "Ljava/io/PrintStream;", "kotlin.jvm.PlatformType", "Ljava/io/PrintStream;", "printer", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class PrintLogger extends Logger {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PrintStream printer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintLogger(Level level) {
        super(level);
        Intrinsics.m151744j(level, "level");
        this.printer = level.compareTo(Level.WARNING) >= 0 ? System.err : System.out;
    }

    @Override // org.koin.core.logger.Logger
    /* JADX INFO: renamed from: b */
    public void mo164810b(Level level, String msg) {
        Intrinsics.m151744j(level, "level");
        Intrinsics.m151744j(msg, "msg");
        this.printer.println('[' + level + "] [Koin] " + msg);
    }
}
