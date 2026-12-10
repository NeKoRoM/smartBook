package com.kursx.smartbook;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;
import androidx.annotation.RequiresApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/TranslateTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "onClick", "", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslateTileService extends TileService {
    @Override // android.service.quicksettings.TileService
    public void onClick() {
        Intent intentAddFlags = new Intent(this, (Class<?>) ExternalTranslatorActivity.class).addFlags(DriveFile.MODE_READ_ONLY);
        Intrinsics.m151743i(intentAddFlags, "addFlags(...)");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, intentAddFlags, 67108864));
            return;
        }
        if (i3 < 31) {
            sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
        startActivity(intentAddFlags);
    }
}
