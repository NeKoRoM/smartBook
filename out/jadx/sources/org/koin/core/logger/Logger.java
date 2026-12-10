package org.koin.core.logger;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u000bJ#\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0005¨\u0006\u001d"}, m150671d2 = {"Lorg/koin/core/logger/Logger;", "", "Lorg/koin/core/logger/Level;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "<init>", "(Lorg/koin/core/logger/Level;)V", "", "Lorg/koin/core/logger/MESSAGE;", NotificationCompat.CATEGORY_MESSAGE, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/logger/Level;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)V", "e", "i", "c", IronSourceSegment.LEVEL, "", "f", "(Lorg/koin/core/logger/Level;)Z", "g", "Lkotlin/Function0;", "h", "(Lorg/koin/core/logger/Level;Lkotlin/jvm/functions/Function0;)V", "Lorg/koin/core/logger/Level;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/koin/core/logger/Level;", "setLevel", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class Logger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Level level;

    public Logger(Level level) {
        Intrinsics.m151744j(level, "level");
        this.level = level;
    }

    /* JADX INFO: renamed from: a */
    public final void m165039a(String msg) {
        Intrinsics.m151744j(msg, "msg");
        m165044g(Level.DEBUG, msg);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo164810b(Level level, String msg);

    /* JADX INFO: renamed from: c */
    public final void m165040c(String msg) {
        Intrinsics.m151744j(msg, "msg");
        m165044g(Level.ERROR, msg);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Level getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: e */
    public final void m165042e(String msg) {
        Intrinsics.m151744j(msg, "msg");
        m165044g(Level.INFO, msg);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m165043f(Level lvl) {
        Intrinsics.m151744j(lvl, "lvl");
        return this.level.compareTo(lvl) <= 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m165044g(Level lvl, String msg) {
        Intrinsics.m151744j(lvl, "lvl");
        Intrinsics.m151744j(msg, "msg");
        if (m165043f(lvl)) {
            mo164810b(lvl, msg);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m165045h(Level lvl, Function0 msg) {
        Intrinsics.m151744j(lvl, "lvl");
        Intrinsics.m151744j(msg, "msg");
        if (m165043f(lvl)) {
            mo164810b(lvl, (String) msg.invoke());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m165046i(String msg) {
        Intrinsics.m151744j(msg, "msg");
        m165044g(Level.WARNING, msg);
    }
}
