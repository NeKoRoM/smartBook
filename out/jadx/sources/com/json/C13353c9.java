package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.c9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/c9;", "Lcom/ironsource/be;", "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/vn;", "a", "Ljava/lang/String;", "controllerUrl", "cacheFolder", "Z", "shouldUseVersionedFlow", "Lcom/ironsource/vn;", "rootFolder", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/ironsource/vn;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13353c9 implements InterfaceC13322be {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String controllerUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String cacheFolder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean shouldUseVersionedFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C14185vn rootFolder;

    public C13353c9() {
        this(null, null, false, null, 15, null);
    }

    public C13353c9(@NotNull String controllerUrl, @NotNull String cacheFolder, boolean z2, @NotNull C14185vn rootFolder) {
        Intrinsics.m151744j(controllerUrl, "controllerUrl");
        Intrinsics.m151744j(cacheFolder, "cacheFolder");
        Intrinsics.m151744j(rootFolder, "rootFolder");
        this.controllerUrl = controllerUrl;
        this.cacheFolder = cacheFolder;
        this.shouldUseVersionedFlow = z2;
        this.rootFolder = rootFolder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C13353c9(String str, String str2, boolean z2, C14185vn c14185vn, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 1) != 0 ? "" : str;
        this(str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? new C14185vn(str) : c14185vn);
    }

    @Override // com.json.InterfaceC13322be
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public C14185vn getRootFolder() {
        return this.rootFolder;
    }

    @Override // com.json.InterfaceC13322be
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getCacheFolder() {
        return this.cacheFolder;
    }

    @Override // com.json.InterfaceC13322be
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getControllerUrl() {
        return this.controllerUrl;
    }

    @Override // com.json.InterfaceC13322be
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getShouldUseVersionedFlow() {
        return this.shouldUseVersionedFlow;
    }
}
