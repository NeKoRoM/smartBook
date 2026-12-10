package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.qm */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/qm;", "Lcom/ironsource/oo;", "", "value", "a", "Ljava/lang/String;", "networkInstanceId", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13954qm implements InterfaceC13882oo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String networkInstanceId;

    /* JADX INFO: renamed from: com.ironsource.qm$a */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/qm$a;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "IRON_SOURCE", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f102714a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String IRON_SOURCE = "IronSource";

        private a() {
        }
    }

    public C13954qm(@NotNull String networkInstanceId) {
        Intrinsics.m151744j(networkInstanceId, "networkInstanceId");
        this.networkInstanceId = networkInstanceId;
    }

    @Override // com.json.InterfaceC13882oo
    @NotNull
    public String value() {
        if (this.networkInstanceId.length() == 0) {
            return "";
        }
        if (Intrinsics.m151739e(this.networkInstanceId, "0") || Intrinsics.m151739e(this.networkInstanceId, "IronSource")) {
            return "IronSource";
        }
        return "IronSource_" + this.networkInstanceId;
    }
}
