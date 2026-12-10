package com.yandex.div.core;

import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.view2.Div2View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/DivIdLoggingImageDownloadCallback;", "Lcom/yandex/div/core/images/DivImageDownloadCallback;", "", "divId", "<init>", "(Ljava/lang/String;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "(Lcom/yandex/div/core/view2/Div2View;)V", "a", "Ljava/lang/String;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivIdLoggingImageDownloadCallback extends DivImageDownloadCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String divId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DivIdLoggingImageDownloadCallback(Div2View divView) {
        this(divView.getLogId());
        Intrinsics.m151744j(divView, "divView");
    }

    public DivIdLoggingImageDownloadCallback(String divId) {
        Intrinsics.m151744j(divId, "divId");
        this.divId = divId;
    }
}
