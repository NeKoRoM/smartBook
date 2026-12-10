package com.bytedance.sdk.openadsdk.api;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface PAGExpressAdWrapperListener extends PAGAdWrapperListener {
    void onAdDismissed();

    void onAdShow(View view, int i3);

    void onRenderFail(View view, String str, int i3);

    void onRenderSuccess(View view, float f3, float f4);
}
