package com.json.mediationsdk.adapter;

import com.json.C14170v8;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.INetworkInitCallbackListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0004J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0004J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/mediationsdk/adapter/AbstractAdUnitAdapter;", "AdNetworkAdapter", "Lcom/ironsource/mediationsdk/INetworkInitCallbackListener;", "adapter", "(Ljava/lang/Object;)V", "getAdapter", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getAdUnitIdMissingErrorString", "", C14170v8.h.f104159W, "getConfigStringValueFromKey", "config", "Lorg/json/JSONObject;", "onNetworkInitCallbackFailed", "", "error", "onNetworkInitCallbackSuccess", "postBackgroundThread", "runnable", "Ljava/lang/Runnable;", "postOnUIThread", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class AbstractAdUnitAdapter<AdNetworkAdapter> implements INetworkInitCallbackListener {
    private final AdNetworkAdapter adapter;

    public AbstractAdUnitAdapter(AdNetworkAdapter adnetworkadapter) {
        this.adapter = adnetworkadapter;
    }

    @NotNull
    protected final String getAdUnitIdMissingErrorString(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        return "Missing params - " + key;
    }

    public final AdNetworkAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    protected final String getConfigStringValueFromKey(@NotNull JSONObject config, @NotNull String key) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(key, "key");
        String strOptString = config.optString(key);
        Intrinsics.m151743i(strOptString, "config.optString(key)");
        return strOptString;
    }

    @Override // com.json.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(@Nullable String error) {
    }

    @Override // com.json.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
    }

    public final void postBackgroundThread(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        IronSourceThreadManager.postAdapterBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    public final void postOnUIThread(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }
}
