package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.cq */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\bR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/cq;", "Lcom/ironsource/ig;", "Lcom/ironsource/ig$a;", "Lcom/ironsource/bq;", "sdkConfig", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/bq;", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "isSDKInitialized", "Lcom/ironsource/ak;", "()Lcom/ironsource/ak;", "levelPlayConfig", "Lcom/ironsource/oi;", "()Lcom/ironsource/oi;", "ironSourceAdsConfig", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13370cq implements InterfaceC13589ig, InterfaceC13589ig.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private C13334bq sdkConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isSDKInitialized;

    @Override // com.json.InterfaceC13589ig
    @Nullable
    /* JADX INFO: renamed from: a */
    public C13291ak mo94069a() {
        C13334bq c13334bq = this.sdkConfig;
        if (c13334bq != null) {
            return new C13291ak(c13334bq);
        }
        return null;
    }

    @Override // com.json.InterfaceC13589ig.a
    /* JADX INFO: renamed from: a */
    public void mo94070a(@NotNull C13334bq sdkConfig) {
        Intrinsics.m151744j(sdkConfig, "sdkConfig");
        this.sdkConfig = sdkConfig;
    }

    @Override // com.json.InterfaceC13589ig
    @Nullable
    /* JADX INFO: renamed from: b */
    public C13876oi mo94071b() {
        C13334bq c13334bq = this.sdkConfig;
        if (c13334bq != null) {
            return new C13876oi(c13334bq);
        }
        return null;
    }

    @Override // com.json.InterfaceC13589ig
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsSDKInitialized() {
        return this.isSDKInitialized;
    }

    @Override // com.json.InterfaceC13589ig.a
    /* JADX INFO: renamed from: d */
    public void mo94073d() {
        this.isSDKInitialized = true;
    }
}
