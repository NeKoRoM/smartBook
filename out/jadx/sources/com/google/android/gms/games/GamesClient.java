package com.google.android.gms.games;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes9.dex */
public interface GamesClient {
    @NonNull
    Task<Bundle> getActivationHint();

    @NonNull
    Task<String> getAppId();

    @NonNull
    @RequiresPermission
    Task<String> getCurrentAccountName();

    @NonNull
    Task<Intent> getSettingsIntent();

    @NonNull
    Task<Void> setGravityForPopups(int i3);

    @NonNull
    Task<Void> setViewForPopups(@NonNull View view);
}
