package com.json;

import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.ISBannerSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.s6 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/s6;", "Lcom/ironsource/ho;", "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "", "a", "Lcom/ironsource/k1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/mediationsdk/ISBannerSize;", "c", "Lcom/ironsource/mediationsdk/ISBannerSize;", "size", "placement", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/mediationsdk/ISBannerSize;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14012s6 extends C13560ho {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ISBannerSize size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14012s6(@NotNull C13647k1 adTools, @NotNull ISBannerSize size, @NotNull String placement) {
        super(placement);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(size, "size");
        Intrinsics.m151744j(placement, "placement");
        this.adTools = adTools;
        this.size = size;
    }

    @Override // com.json.C13560ho, com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@Nullable EnumC14126u1 event) {
        Map<String, Object> mapF = MapsKt.m151205F(super.mo94201a(event));
        this.adTools.m95597a(mapF, this.size);
        return mapF;
    }
}
