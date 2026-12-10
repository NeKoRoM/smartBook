package com.yandex.div.internal;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/LogListener;", "", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "tag", PglCryptUtils.KEY_MESSAGE, "", "a", "(ILjava/lang/String;Ljava/lang/String;)V", "logging_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface LogListener {
    /* JADX INFO: renamed from: a */
    void m123258a(int priority, String tag, String message);
}
