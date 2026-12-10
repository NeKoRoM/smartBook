package androidx.core.service.quicksettings;

import android.app.PendingIntent;
import android.content.Intent;
import android.service.quicksettings.TileService;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes13.dex */
public class TileServiceCompat {

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27547a(TileService tileService, Intent intent) {
            tileService.startActivityAndCollapse(intent);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27548a(TileService tileService, PendingIntent pendingIntent) {
            tileService.startActivityAndCollapse(pendingIntent);
        }
    }

    interface TileServiceWrapper {
    }
}
