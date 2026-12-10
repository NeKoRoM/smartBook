package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.bu */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0005\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/bu;", "Lcom/ironsource/ic;", "", "value", "Lcom/ironsource/vn;", "a", "Lcom/ironsource/vn;", "folderRootUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "version", "<init>", "(Lcom/ironsource/vn;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13338bu implements InterfaceC13585ic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14185vn folderRootUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String version;

    public C13338bu(@NotNull C14185vn folderRootUrl, @NotNull String version) {
        Intrinsics.m151744j(folderRootUrl, "folderRootUrl");
        Intrinsics.m151744j(version, "version");
        this.folderRootUrl = folderRootUrl;
        this.version = version;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // com.json.InterfaceC13585ic
    @NotNull
    public String value() {
        return this.folderRootUrl.m98727a() + "/versions/" + this.version + "/mobileController.html";
    }
}
