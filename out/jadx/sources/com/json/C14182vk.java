package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.vk */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B'\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/vk;", "Lcom/ironsource/cc;", "Lcom/ironsource/uk;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Ljava/lang/String;", "adm", "Lcom/ironsource/oo;", "Lcom/ironsource/oo;", "providerName", "Lcom/ironsource/x2;", "c", "Lcom/ironsource/x2;", "adapterConfigs", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isSDKInitialized", "<init>", "(Ljava/lang/String;Lcom/ironsource/oo;Lcom/ironsource/x2;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14182vk implements InterfaceC13356cc<LoadTaskConfig> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String adm;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13882oo providerName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14238x2 adapterConfigs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isSDKInitialized;

    public C14182vk(@NotNull String adm, @NotNull InterfaceC13882oo providerName, @NotNull InterfaceC14238x2 adapterConfigs, boolean z2) {
        Intrinsics.m151744j(adm, "adm");
        Intrinsics.m151744j(providerName, "providerName");
        Intrinsics.m151744j(adapterConfigs, "adapterConfigs");
        this.adm = adm;
        this.providerName = providerName;
        this.adapterConfigs = adapterConfigs;
        this.isSDKInitialized = z2;
    }

    @Override // com.json.InterfaceC13356cc
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoadTaskConfig mo93894a() throws Exception {
        InterfaceC13435eh interfaceC13435ehMo95835a = this.adapterConfigs.mo95835a(this.providerName);
        new C13858o0(this.adm, interfaceC13435ehMo95835a, this.isSDKInitialized).mo93603a();
        if (interfaceC13435ehMo95835a != null) {
            return new LoadTaskConfig(interfaceC13435ehMo95835a.mo95712c(), interfaceC13435ehMo95835a.mo95711b(), interfaceC13435ehMo95835a.mo95714e(), interfaceC13435ehMo95835a.mo95710a(), false, 16, null);
        }
        return null;
    }
}
