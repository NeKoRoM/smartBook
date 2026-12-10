package com.yandex.mobile.ads.instream;

import androidx.annotation.MainThread;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdBreakEventListener;", "", "onInstreamAdBreakCompleted", "", "onInstreamAdBreakError", "reason", "", "onInstreamAdBreakPrepared", "onInstreamAdBreakStarted", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@MainThread
public interface InstreamAdBreakEventListener {
    void onInstreamAdBreakCompleted();

    void onInstreamAdBreakError(@NotNull String reason);

    void onInstreamAdBreakPrepared();

    void onInstreamAdBreakStarted();
}
