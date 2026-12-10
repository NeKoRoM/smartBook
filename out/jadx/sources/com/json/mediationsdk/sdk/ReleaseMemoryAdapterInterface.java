package com.json.mediationsdk.sdk;

import com.json.mediationsdk.IronSource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mediationsdk/sdk/ReleaseMemoryAdapterInterface;", "", "releaseMemory", "", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "config", "Lorg/json/JSONObject;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface ReleaseMemoryAdapterInterface {
    void releaseMemory(@NotNull IronSource.AD_UNIT adUnit, @Nullable JSONObject config);
}
