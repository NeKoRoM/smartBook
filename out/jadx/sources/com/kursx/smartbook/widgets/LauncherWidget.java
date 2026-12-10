package com.kursx.smartbook.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/widgets/LauncherWidget;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroid/content/Intent;", "", "c", "()I", "a", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "widgets_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class LauncherWidget extends AppWidgetProvider {
    /* JADX INFO: renamed from: a */
    public abstract int mo111191a();

    /* JADX INFO: renamed from: b */
    public abstract Intent mo111192b(Context context);

    /* JADX INFO: renamed from: c */
    public abstract int mo111193c();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(intent, "intent");
        super.onReceive(context, intent);
        if (Intrinsics.m151739e(intent.getAction(), "android.intent.action.RUN")) {
            context.startActivity(mo111192b(context).addFlags(DriveFile.MODE_READ_ONLY));
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appWidgetManager, "appWidgetManager");
        Intrinsics.m151744j(appWidgetIds, "appWidgetIds");
        for (int i3 : appWidgetIds) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.f121633a);
            Intent intent = new Intent(context, getClass());
            intent.setAction("android.intent.action.RUN");
            PendingIntent broadcast = Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(context, i3, intent, 67108864) : PendingIntent.getBroadcast(context, i3, intent, 134217728);
            remoteViews.setTextViewText(R.id.f121632b, context.getString(mo111193c()));
            remoteViews.setImageViewResource(R.id.f121631a, mo111191a());
            remoteViews.setOnClickPendingIntent(R.id.f121631a, broadcast);
            appWidgetManager.updateAppWidget(i3, remoteViews);
        }
    }
}
