package coil.p513util;

import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: renamed from: coil.util.-Logs, reason: invalid class name */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcoil/util/Logger;", "", "tag", "", "throwable", "", "a", "(Lcoil/util/Logger;Ljava/lang/String;Ljava/lang/Throwable;)V", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class Logs {
    /* JADX INFO: renamed from: a */
    public static final void m43331a(Logger logger, String str, Throwable th) {
        if (logger.getLevel() <= 6) {
            logger.mo43368a(str, 6, null, th);
        }
    }
}
