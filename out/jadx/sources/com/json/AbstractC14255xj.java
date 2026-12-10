package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.xj */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0007\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0011\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0007\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0007\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/xj;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Runnable;", "runnable", "", "a", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "()Lcom/ironsource/k1;", "adTools", "", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "adUnitId", "c", "Z", "()Z", "(Z)V", "isLoadAdCalled", "<init>", "(Lcom/ironsource/k1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC14255xj {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isLoadAdCalled;

    public AbstractC14255xj(@NotNull C13647k1 adTools) {
        Intrinsics.m151744j(adTools, "adTools");
        this.adTools = adTools;
        this.adUnitId = "";
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13647k1 getAdTools() {
        return this.adTools;
    }

    /* JADX INFO: renamed from: a */
    public final void m98949a(@NotNull C13309b1 adProperties) {
        Intrinsics.m151744j(adProperties, "adProperties");
        this.adTools.getEventSender().m95860a(new C14163v1(this.adTools, adProperties));
    }

    /* JADX INFO: renamed from: a */
    public final void m98950a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.adTools.m97288d(runnable);
    }

    /* JADX INFO: renamed from: a */
    public final void m98951a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.adUnitId = str;
    }

    /* JADX INFO: renamed from: a */
    protected final void m98952a(boolean z2) {
        this.isLoadAdCalled = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    /* JADX INFO: renamed from: b */
    public final void m98954b(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        this.adTools.m97289e(callback);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final boolean getIsLoadAdCalled() {
        return this.isLoadAdCalled;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo95221d();
}
