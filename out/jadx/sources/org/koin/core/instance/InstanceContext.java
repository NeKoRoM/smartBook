package org.koin.core.instance;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.logger.Logger;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lorg/koin/core/instance/InstanceContext;", "", "Lorg/koin/core/logger/Logger;", "logger", "Lorg/koin/core/scope/Scope;", "scope", "Lorg/koin/core/parameter/ParametersHolder;", "parameters", "<init>", "(Lorg/koin/core/logger/Logger;Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)V", "a", "Lorg/koin/core/logger/Logger;", "()Lorg/koin/core/logger/Logger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/koin/core/scope/Scope;", "c", "()Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "()Lorg/koin/core/parameter/ParametersHolder;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class InstanceContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Scope scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ParametersHolder parameters;

    public InstanceContext(Logger logger, Scope scope, ParametersHolder parametersHolder) {
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(scope, "scope");
        this.logger = logger;
        this.scope = scope;
        this.parameters = parametersHolder;
    }

    public /* synthetic */ InstanceContext(Logger logger, Scope scope, ParametersHolder parametersHolder, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger, scope, (i3 & 4) != 0 ? null : parametersHolder);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ParametersHolder getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Scope getScope() {
        return this.scope;
    }
}
