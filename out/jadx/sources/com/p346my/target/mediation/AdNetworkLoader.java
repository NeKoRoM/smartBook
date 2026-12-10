package com.p346my.target.mediation;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public interface AdNetworkLoader {

    /* JADX INFO: loaded from: classes12.dex */
    public interface AdParamsListener {
        void onLoad(@NonNull AdNetworkLoader adNetworkLoader, @NonNull Map<String, String> map, @Nullable String str);
    }

    void loadParams(@NonNull String str, @NonNull Context context);

    void setAdParamsListener(@Nullable AdParamsListener adParamsListener);
}
