package com.json.mediationsdk.adunit.adapter.listener;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface NetworkInitializationListener {
    void onInitFailed(int i3, @Nullable String str);

    void onInitSuccess();
}
