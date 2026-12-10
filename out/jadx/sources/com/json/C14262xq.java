package com.json;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.xq */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0016J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\fH\u0016¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/xq;", "Lcom/ironsource/kg;", "Landroid/content/Context;", "context", "", C14170v8.h.f104159W, "", "value", "", "a", "defaultValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14262xq implements InterfaceC13662kg {
    @Override // com.json.InterfaceC13662kg
    /* JADX INFO: renamed from: a */
    public void mo95705a(@NotNull Context context, @NotNull String key, int value) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(key, "key");
        IronSourceUtils.saveIntToSharedPrefs(context, key, value);
    }

    @Override // com.json.InterfaceC13662kg
    /* JADX INFO: renamed from: a */
    public void mo95706a(@NotNull Context context, @NotNull String key, long value) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(key, "key");
        IronSourceUtils.saveLongToSharedPrefs(context, key, value);
    }

    @Override // com.json.InterfaceC13662kg
    /* JADX INFO: renamed from: b */
    public int mo95707b(@NotNull Context context, @NotNull String key, int defaultValue) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(key, "key");
        return IronSourceUtils.getIntFromSharedPrefs(context, key, defaultValue);
    }

    @Override // com.json.InterfaceC13662kg
    /* JADX INFO: renamed from: b */
    public long mo95708b(@NotNull Context context, @NotNull String key, long defaultValue) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(key, "key");
        return IronSourceUtils.getLongFromSharedPrefs(context, key, defaultValue);
    }
}
