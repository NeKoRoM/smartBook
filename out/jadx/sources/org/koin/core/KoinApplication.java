package org.koin.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.KoinApplicationDslMarker;
import org.koin.core.module.Module;
import org.koin.p423mp.KoinPlatformTimeTools;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lorg/koin/core/KoinApplication;", "", "<init>", "()V", "", "Lorg/koin/core/module/Module;", "modules", "", "c", "(Ljava/util/List;)V", "f", "(Lorg/koin/core/module/Module;)Lorg/koin/core/KoinApplication;", "e", "(Ljava/util/List;)Lorg/koin/core/KoinApplication;", "a", "Lorg/koin/core/logger/Logger;", "logger", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/koin/core/logger/Logger;)Lorg/koin/core/KoinApplication;", "Lorg/koin/core/Koin;", "Lorg/koin/core/Koin;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/koin/core/Koin;", "koin", "", "Z", "allowOverride", "Companion", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@KoinApplicationDslMarker
@SourceDebugExtension
public final class KoinApplication {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Koin koin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean allowOverride;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lorg/koin/core/KoinApplication$Companion;", "", "<init>", "()V", "Lorg/koin/core/KoinApplication;", "a", "()Lorg/koin/core/KoinApplication;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KoinApplication m164995a() {
            return new KoinApplication(null);
        }
    }

    private KoinApplication() {
        this.koin = new Koin();
        this.allowOverride = true;
    }

    public /* synthetic */ KoinApplication(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: c */
    private final void m164989c(List modules) {
        this.koin.m164986k(modules, this.allowOverride, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m164990a() {
        this.koin.m164978a();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Koin getKoin() {
        return this.koin;
    }

    /* JADX INFO: renamed from: d */
    public final KoinApplication m164992d(Logger logger) {
        Intrinsics.m151744j(logger, "logger");
        this.koin.m164987m(logger);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final KoinApplication m164993e(List modules) {
        Intrinsics.m151744j(modules, "modules");
        Logger logger = this.koin.getLogger();
        Level level = Level.INFO;
        if (logger.m165043f(level)) {
            KoinPlatformTimeTools koinPlatformTimeTools = KoinPlatformTimeTools.f187485a;
            long jM165214a = koinPlatformTimeTools.m165214a();
            m164989c(modules);
            double dDoubleValue = ((Number) new Pair(Unit.f175455a, Double.valueOf((koinPlatformTimeTools.m165214a() - jM165214a) / 1000000.0d)).m150682f()).doubleValue();
            int iM165169l = this.koin.getInstanceRegistry().m165169l();
            this.koin.getLogger().mo164810b(level, "Started " + iM165169l + " definitions in " + dDoubleValue + " ms");
        } else {
            m164989c(modules);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final KoinApplication m164994f(Module modules) {
        Intrinsics.m151744j(modules, "modules");
        return m164993e(CollectionsKt.m151033e(modules));
    }
}
