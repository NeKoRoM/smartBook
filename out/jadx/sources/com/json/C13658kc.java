package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.kc */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/kc;", "Lcom/ironsource/ij;", "", "f", "", "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/er;", "Lcom/ironsource/er;", "task", "J", "sessionStartTime", "Lcom/ironsource/sd;", "applicationLifecycleService", "<init>", "(Lcom/ironsource/sd;Lcom/ironsource/er;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13658kc implements InterfaceC13592ij {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final RunnableC13452er task;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long sessionStartTime;

    public C13658kc(@NotNull InterfaceC14019sd applicationLifecycleService, @NotNull RunnableC13452er task) {
        Intrinsics.m151744j(applicationLifecycleService, "applicationLifecycleService");
        Intrinsics.m151744j(task, "task");
        this.task = task;
        applicationLifecycleService.mo94597a(this);
        m95700f();
    }

    /* JADX INFO: renamed from: e */
    private final long m95699e() {
        return System.currentTimeMillis() - this.sessionStartTime;
    }

    /* JADX INFO: renamed from: f */
    private final void m95700f() {
        this.sessionStartTime = System.currentTimeMillis();
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: a */
    public void mo95361a() {
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: b */
    public void mo95362b() {
        this.task.m94488a(Long.valueOf(m95699e()));
        this.task.run();
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: c */
    public void mo95363c() {
        m95700f();
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: d */
    public void mo95364d() {
    }
}
