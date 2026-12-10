package com.p346my.target.nativeads;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface INativeAd {
    int getAdChoicesPlacement();

    int getCachePolicy();

    void handleData(@NonNull String str);

    void load();

    void loadFromBid(@NonNull String str);

    void registerView(@NonNull View view);

    void registerView(@NonNull View view, @Nullable List<View> list);

    void setAdChoicesPlacement(int i3);

    void setCachePolicy(int i3);

    void unregisterView();
}
