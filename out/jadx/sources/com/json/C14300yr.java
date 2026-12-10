package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.yr */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/yr;", "", "", "a", "Ljava/lang/String;", "identifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "baseConst", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14300yr {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String baseConst;

    public C14300yr(@NotNull String identifier, @NotNull String baseConst) {
        Intrinsics.m151744j(identifier, "identifier");
        Intrinsics.m151744j(baseConst, "baseConst");
        this.identifier = identifier;
        this.baseConst = baseConst;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m99089a() {
        return this.identifier + '_' + this.baseConst;
    }
}
