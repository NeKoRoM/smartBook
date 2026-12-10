package com.json.mediationsdk.adunit.adapter.internal.listener;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface AdapterAdInteractionListener extends AdapterAdListener {
    void onAdClosed();

    void onAdEnded();

    void onAdShowFailed(int i3, @Nullable String str);

    void onAdShowSuccess();

    void onAdStarted();

    void onAdVisible();
}
