package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.wj */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/wj;", "", "", "a", "Ljava/util/UUID;", "Ljava/util/UUID;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/UUID;", "id", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14218wj {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final UUID id;

    public C14218wj() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.m151743i(uuidRandomUUID, "randomUUID()");
        this.id = uuidRandomUUID;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m98771a() {
        String string = this.id.toString();
        Intrinsics.m151743i(string, "id.toString()");
        return string;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final UUID getId() {
        return this.id;
    }
}
