package androidx.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* JADX INFO: loaded from: classes13.dex */
    private static class MediaButtonConnectionCallback extends MediaBrowserCompat.ConnectionCallback {

        /* JADX INFO: renamed from: a */
        private final Context f38776a;

        /* JADX INFO: renamed from: b */
        private final Intent f38777b;

        /* JADX INFO: renamed from: c */
        private final BroadcastReceiver.PendingResult f38778c;

        /* JADX INFO: renamed from: d */
        private MediaBrowserCompat f38779d;

        MediaButtonConnectionCallback(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f38776a = context;
            this.f38777b = intent;
            this.f38778c = pendingResult;
        }

        /* JADX INFO: renamed from: a */
        private void m31729a() {
            this.f38779d.disconnect();
            this.f38778c.finish();
        }

        /* JADX INFO: renamed from: b */
        void m31730b(MediaBrowserCompat mediaBrowserCompat) {
            this.f38779d = mediaBrowserCompat;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            new MediaControllerCompat(this.f38776a, this.f38779d.getSessionToken()).dispatchMediaButtonEvent((KeyEvent) this.f38777b.getParcelableExtra("android.intent.extra.KEY_EVENT"));
            m31729a();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            m31729a();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            m31729a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static ComponentName m31727a(Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            return new ComponentName(activityInfo.packageName, activityInfo.name);
        }
        if (listQueryBroadcastReceivers.size() <= 1) {
            return null;
        }
        Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static ComponentName m31728b(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + str + ", found " + listQueryIntentServices.size());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName componentNameM31728b = m31728b(context, "android.intent.action.MEDIA_BUTTON");
        if (componentNameM31728b != null) {
            intent.setComponent(componentNameM31728b);
            ContextCompat.startForegroundService(context, intent);
            return;
        }
        ComponentName componentNameM31728b2 = m31728b(context, "android.media.browse.MediaBrowserService");
        if (componentNameM31728b2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        MediaButtonConnectionCallback mediaButtonConnectionCallback = new MediaButtonConnectionCallback(applicationContext, intent, pendingResultGoAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, componentNameM31728b2, mediaButtonConnectionCallback, null);
        mediaButtonConnectionCallback.m31730b(mediaBrowserCompat);
        mediaBrowserCompat.connect();
    }
}
