package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.yo */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/yo;", "Lcom/ironsource/eh;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/gh;", "c", "", "a", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "e", "Lcom/ironsource/v2;", "Lcom/ironsource/v2;", "adapterConfig", "Lcom/ironsource/pp;", "Lcom/ironsource/pp;", "adFormatConfigurations", "<init>", "(Lcom/ironsource/v2;Lcom/ironsource/pp;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14297yo implements InterfaceC13435eh {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14164v2 adapterConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13920pp adFormatConfigurations;

    public C14297yo(@NotNull C14164v2 adapterConfig, @NotNull C13920pp adFormatConfigurations) {
        Intrinsics.m151744j(adapterConfig, "adapterConfig");
        Intrinsics.m151744j(adFormatConfigurations, "adFormatConfigurations");
        this.adapterConfig = adapterConfig;
        this.adFormatConfigurations = adFormatConfigurations;
    }

    @Override // com.json.InterfaceC14201w2
    /* JADX INFO: renamed from: a */
    public boolean mo95710a() {
        return !this.adapterConfig.m98611j();
    }

    @Override // com.json.InterfaceC14201w2
    @NotNull
    /* JADX INFO: renamed from: b */
    public String mo95711b() {
        String strM98602a = this.adapterConfig.m98602a();
        Intrinsics.m151743i(strM98602a, "adapterConfig.adSourceNameForEvents");
        return strM98602a;
    }

    @Override // com.json.InterfaceC14201w2
    @NotNull
    /* JADX INFO: renamed from: c */
    public EnumC13516gh mo95712c() {
        return EnumC13516gh.INSTANCE.m94907a(this.adapterConfig.m98605d());
    }

    @Override // com.json.InterfaceC14201w2
    /* JADX INFO: renamed from: d */
    public boolean mo95713d() {
        return true;
    }

    @Override // com.json.InterfaceC14005s
    /* JADX INFO: renamed from: e */
    public long mo95714e() {
        return this.adFormatConfigurations.m97500i();
    }

    @Override // com.json.InterfaceC14201w2
    @NotNull
    /* JADX INFO: renamed from: f */
    public String mo95715f() {
        String strM98607f = this.adapterConfig.m98607f();
        Intrinsics.m151743i(strM98607f, "adapterConfig.providerName");
        return strM98607f;
    }
}
