package io.ktor.util.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "name", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "a", "(Ljava/lang/String;)Lorg/slf4j/Logger;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class KtorSimpleLoggerJvmKt {
    /* JADX INFO: renamed from: a */
    public static final Logger m148224a(String name) {
        Intrinsics.m151744j(name, "name");
        Logger loggerM165260j = LoggerFactory.m165260j(name);
        Intrinsics.m151743i(loggerM165260j, "getLogger(name)");
        return loggerM165260j;
    }
}
