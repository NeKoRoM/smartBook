package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/f4;", "Lcom/ironsource/sd;", "Lcom/ironsource/d4;", "settings", "", "a", "Lcom/ironsource/ij;", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/je;", "Lcom/ironsource/je;", "featureAvailabilityService", "Lcom/ironsource/g4;", "Lcom/ironsource/g4;", "handler", "<init>", "(Lcom/ironsource/je;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13466f4 implements InterfaceC14019sd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13623je featureAvailabilityService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13503g4 handler;

    /* JADX INFO: renamed from: com.ironsource.f4$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/f4$a;", "", "Lcom/ironsource/d4;", "settings", "Lcom/ironsource/je;", "featureAvailabilityService", "Lcom/ironsource/g4;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC13503g4 m94599a(@Nullable ApplicationGeneralSettings settings, @NotNull InterfaceC13623je featureAvailabilityService) {
            Intrinsics.m151744j(featureAvailabilityService, "featureAvailabilityService");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("isAndroidxApplicationLifecycleAvailable: " + featureAvailabilityService.mo94212a());
            StringBuilder sb = new StringBuilder();
            sb.append("isAndroidxApplicationLifecycleEnabled: ");
            sb.append(settings != null ? Boolean.valueOf(settings.getIsAndroidxApplicationLifecycleEnabled()) : null);
            ironLog.verbose(sb.toString());
            boolean z2 = false;
            if (featureAvailabilityService.mo94212a()) {
                C13994rp.m97779i().mo94818a(new C13657kb(IronSourceConstants.TROUBLESHOOTING_ANDROIDX_PROCESS_LIFECYCLE_OWNER_AVAILABLE, IronSourceUtils.getMediationAdditionalData(false)));
            }
            if ((settings != null ? settings.getIsAndroidxApplicationLifecycleEnabled() : false) && featureAvailabilityService.mo94212a()) {
                z2 = true;
            }
            ironLog.verbose("isAndroidxEnabled: " + z2);
            return z2 ? new C13861o3() : new C14250xe();
        }
    }

    public C13466f4(@NotNull InterfaceC13623je featureAvailabilityService) {
        Intrinsics.m151744j(featureAvailabilityService, "featureAvailabilityService");
        this.featureAvailabilityService = featureAvailabilityService;
    }

    @Override // com.json.InterfaceC14019sd
    /* JADX INFO: renamed from: a */
    public void mo94596a(@Nullable ApplicationGeneralSettings settings) {
        if (this.handler == null) {
            this.handler = new a().m94599a(settings, this.featureAvailabilityService);
        }
    }

    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: a */
    public void mo94597a(@NotNull InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        InterfaceC13503g4 interfaceC13503g4 = this.handler;
        if (interfaceC13503g4 != null) {
            interfaceC13503g4.mo94597a(observer);
        }
    }

    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: b */
    public void mo94598b(@NotNull InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        InterfaceC13503g4 interfaceC13503g4 = this.handler;
        if (interfaceC13503g4 != null) {
            interfaceC13503g4.mo94598b(observer);
        }
    }
}
