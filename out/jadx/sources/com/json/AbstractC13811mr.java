package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mr */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H ¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/mr;", "", "Lcom/ironsource/tr;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/tr;", "Lcom/ironsource/dl;", "Lcom/ironsource/t;", "mapper", "a", "(Lcom/ironsource/dl;)Lcom/ironsource/t;", "Lcom/ironsource/k0;", "Lcom/ironsource/k0;", "()Lcom/ironsource/k0;", "adInternalInfo", "<init>", "(Lcom/ironsource/k0;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC13811mr {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final C13646k0 adInternalInfo;

    public AbstractC13811mr(@Nullable C13646k0 c13646k0) {
        this.adInternalInfo = c13646k0;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13646k0 getAdInternalInfo() {
        return this.adInternalInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C14087t m97023a(@NotNull InterfaceC13402dl<AbstractC13811mr, C14087t> mapper) {
        Intrinsics.m151744j(mapper, "mapper");
        return mapper.mo94304a(this);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract EnumC14115tr mo97024b();
}
