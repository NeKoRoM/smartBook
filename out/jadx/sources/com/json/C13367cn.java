package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.cn */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/cn;", "Lcom/ironsource/bn;", "Lcom/ironsource/t5;", "loadListener", "", "a", "Lcom/ironsource/v5;", "showListener", "onBannerInitSuccess", "", "description", "onBannerInitFailed", "onBannerClick", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/jf;", "adContainer", "onBannerLoadSuccess", "onBannerLoadFail", "onBannerShowSuccess", "Lcom/ironsource/t5;", "Ljava/lang/ref/WeakReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/WeakReference;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13367cn implements InterfaceC13331bn {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private InterfaceC14093t5 loadListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC14167v5> showListener = new WeakReference<>(null);

    /* JADX INFO: renamed from: a */
    public final void m94056a(@NotNull InterfaceC14093t5 loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        this.loadListener = loadListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m94057a(@NotNull InterfaceC14167v5 showListener) {
        Intrinsics.m151744j(showListener, "showListener");
        this.showListener = new WeakReference<>(showListener);
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerClick() {
        InterfaceC14167v5 interfaceC14167v5 = this.showListener.get();
        if (interfaceC14167v5 != null) {
            interfaceC14167v5.onBannerClick();
        }
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerInitFailed(@Nullable String description) {
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerInitSuccess() {
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerLoadFail(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        InterfaceC14093t5 interfaceC14093t5 = this.loadListener;
        if (interfaceC14093t5 != null) {
            interfaceC14093t5.onBannerLoadFail(description);
        }
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerLoadSuccess(@NotNull C13802mi adInstance, @NotNull C13624jf adContainer) {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(adContainer, "adContainer");
        InterfaceC14093t5 interfaceC14093t5 = this.loadListener;
        if (interfaceC14093t5 != null) {
            interfaceC14093t5.onBannerLoadSuccess(adInstance, adContainer);
        }
    }

    @Override // com.json.InterfaceC13331bn
    public void onBannerShowSuccess() {
        InterfaceC14167v5 interfaceC14167v5 = this.showListener.get();
        if (interfaceC14167v5 != null) {
            interfaceC14167v5.onBannerShowSuccess();
        }
    }
}
