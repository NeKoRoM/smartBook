package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: m */
    private static final HashMap f76779m = new HashMap();

    /* JADX INFO: renamed from: b */
    private final ForegroundNotificationUpdater f76780b;

    /* JADX INFO: renamed from: c */
    private final String f76781c;

    /* JADX INFO: renamed from: d */
    private final int f76782d;

    /* JADX INFO: renamed from: f */
    private final int f76783f;

    /* JADX INFO: renamed from: g */
    private DownloadManagerHelper f76784g;

    /* JADX INFO: renamed from: h */
    private int f76785h;

    /* JADX INFO: renamed from: i */
    private boolean f76786i;

    /* JADX INFO: renamed from: j */
    private boolean f76787j;

    /* JADX INFO: renamed from: k */
    private boolean f76788k;

    /* JADX INFO: renamed from: l */
    private boolean f76789l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class DownloadManagerHelper implements DownloadManager.Listener {

        /* JADX INFO: renamed from: a */
        private final Context f76790a;

        /* JADX INFO: renamed from: b */
        private final DownloadManager f76791b;

        /* JADX INFO: renamed from: c */
        private final boolean f76792c;

        /* JADX INFO: renamed from: d */
        private final Scheduler f76793d;

        /* JADX INFO: renamed from: e */
        private final Class f76794e;

        /* JADX INFO: renamed from: f */
        private DownloadService f76795f;

        /* JADX INFO: renamed from: g */
        private Requirements f76796g;

        private DownloadManagerHelper(Context context, DownloadManager downloadManager, boolean z2, Scheduler scheduler, Class cls) {
            this.f76790a = context;
            this.f76791b = downloadManager;
            this.f76792c = z2;
            this.f76793d = scheduler;
            this.f76794e = cls;
            downloadManager.m70481b(this);
            m70564m();
        }

        /* JADX INFO: renamed from: g */
        private void m70557g() {
            Requirements requirements = new Requirements(0);
            if (m70560k(requirements)) {
                this.f76793d.cancel();
                this.f76796g = requirements;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void m70558i(DownloadService downloadService) {
            downloadService.m70550k(this.f76791b.m70482c());
        }

        /* JADX INFO: renamed from: j */
        private void m70559j() {
            if (this.f76792c) {
                try {
                    Util.m74004X0(this.f76790a, DownloadService.m70547g(this.f76790a, this.f76794e, "com.google.android.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.m73742i("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f76790a.startService(DownloadService.m70547g(this.f76790a, this.f76794e, com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT));
            } catch (IllegalStateException unused2) {
                Log.m73742i("DownloadService", "Failed to restart (process is idle)");
            }
        }

        /* JADX INFO: renamed from: k */
        private boolean m70560k(Requirements requirements) {
            return !Util.m74015c(this.f76796g, requirements);
        }

        /* JADX INFO: renamed from: l */
        private boolean m70561l() {
            DownloadService downloadService = this.f76795f;
            return downloadService == null || downloadService.m70548i();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo70524a(DownloadManager downloadManager, boolean z2) {
            AbstractC10005c.m70599a(this, downloadManager, z2);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: b */
        public void mo70525b(DownloadManager downloadManager, Requirements requirements, int i3) {
            m70564m();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: c */
        public void mo70526c(DownloadManager downloadManager, boolean z2) {
            if (z2 || downloadManager.m70483d() || !m70561l()) {
                return;
            }
            List listM70482c = downloadManager.m70482c();
            for (int i3 = 0; i3 < listM70482c.size(); i3++) {
                if (((Download) listM70482c.get(i3)).f76708b == 0) {
                    m70559j();
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m70562f(final DownloadService downloadService) {
            Assertions.m73588g(this.f76795f == null);
            this.f76795f = downloadService;
            if (this.f76791b.m70487h()) {
                Util.m74066y().postAtFrontOfQueue(new Runnable() { // from class: com.google.android.exoplayer2.offline.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76846b.m70558i(downloadService);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: h */
        public void m70563h(DownloadService downloadService) {
            Assertions.m73588g(this.f76795f == downloadService);
            this.f76795f = null;
        }

        /* JADX INFO: renamed from: m */
        public boolean m70564m() {
            boolean zM70488i = this.f76791b.m70488i();
            if (this.f76793d == null) {
                return !zM70488i;
            }
            if (!zM70488i) {
                m70557g();
                return true;
            }
            Requirements requirementsM70485f = this.f76791b.m70485f();
            if (!this.f76793d.mo70612a(requirementsM70485f).equals(requirementsM70485f)) {
                m70557g();
                return false;
            }
            if (!m70560k(requirementsM70485f)) {
                return true;
            }
            if (this.f76793d.mo70613b(requirementsM70485f, this.f76790a.getPackageName(), "com.google.android.exoplayer.downloadService.action.RESTART")) {
                this.f76796g = requirementsM70485f;
                return true;
            }
            Log.m73742i("DownloadService", "Failed to schedule restart");
            m70557g();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    final class ForegroundNotificationUpdater {

        /* JADX INFO: renamed from: a */
        private final int f76797a;

        /* JADX INFO: renamed from: b */
        private final long f76798b;

        /* JADX INFO: renamed from: c */
        private final Handler f76799c;

        /* JADX INFO: renamed from: d */
        private boolean f76800d;

        /* JADX INFO: renamed from: e */
        private boolean f76801e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ DownloadService f76802f;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m70566e() {
            DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m73586e(this.f76802f.f76784g)).f76791b;
            Notification notificationM70553f = this.f76802f.m70553f(downloadManager.m70482c(), downloadManager.m70484e());
            if (this.f76801e) {
                ((NotificationManager) this.f76802f.getSystemService("notification")).notify(this.f76797a, notificationM70553f);
            } else {
                this.f76802f.startForeground(this.f76797a, notificationM70553f);
                this.f76801e = true;
            }
            if (this.f76800d) {
                this.f76799c.removeCallbacksAndMessages(null);
                this.f76799c.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.offline.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f76848b.m70566e();
                    }
                }, this.f76798b);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m70567b() {
            if (this.f76801e) {
                return;
            }
            m70566e();
        }

        /* JADX INFO: renamed from: c */
        public void m70568c() {
            this.f76800d = true;
            m70566e();
        }

        /* JADX INFO: renamed from: d */
        public void m70569d() {
            this.f76800d = false;
            this.f76799c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Intent m70547g(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m70548i() {
        return this.f76788k;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m70549j(int i3) {
        return i3 == 2 || i3 == 5 || i3 == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m70550k(List list) {
        if (this.f76780b != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (m70549j(((Download) list.get(i3)).f76708b)) {
                    this.f76780b.m70568c();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m70551l() {
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f76780b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m70569d();
        }
        if (((DownloadManagerHelper) Assertions.m73586e(this.f76784g)).m70564m()) {
            if (Util.f80617a >= 28 || !this.f76787j) {
                this.f76788k |= stopSelfResult(this.f76785h);
            } else {
                stopSelf();
                this.f76788k = true;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract DownloadManager m70552e();

    /* JADX INFO: renamed from: f */
    protected abstract Notification m70553f(List list, int i3);

    /* JADX INFO: renamed from: h */
    protected abstract Scheduler m70554h();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f76781c;
        if (str != null) {
            NotificationUtil.m73809a(this, str, this.f76782d, this.f76783f, 2);
        }
        Class<?> cls = getClass();
        HashMap map = f76779m;
        DownloadManagerHelper downloadManagerHelper = (DownloadManagerHelper) map.get(cls);
        if (downloadManagerHelper == null) {
            boolean z2 = this.f76780b != null;
            Scheduler schedulerM70554h = (z2 && (Util.f80617a < 31)) ? m70554h() : null;
            DownloadManager downloadManagerM70552e = m70552e();
            downloadManagerM70552e.m70492p();
            downloadManagerHelper = new DownloadManagerHelper(getApplicationContext(), downloadManagerM70552e, z2, schedulerM70554h, cls);
            map.put(cls, downloadManagerHelper);
        }
        this.f76784g = downloadManagerHelper;
        downloadManagerHelper.m70562f(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f76789l = true;
        ((DownloadManagerHelper) Assertions.m73586e(this.f76784g)).m70563h(this);
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f76780b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m70569d();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        String action;
        String stringExtra;
        ForegroundNotificationUpdater foregroundNotificationUpdater;
        this.f76785h = i4;
        this.f76787j = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra(AppLovinEventParameters.CONTENT_IDENTIFIER);
            this.f76786i |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT;
        }
        DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m73586e(this.f76784g)).f76791b;
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.m73586e(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    downloadManager.m70480a(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.m73736c("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                downloadManager.m70492p();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                downloadManager.m70490n();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.m73586e(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    downloadManager.m70493r(requirements);
                    break;
                } else {
                    Log.m73736c("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                downloadManager.m70489m();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.m73586e(intent)).hasExtra("stop_reason")) {
                    Log.m73736c("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    downloadManager.m70494s(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    downloadManager.m70491o(stringExtra);
                    break;
                } else {
                    Log.m73736c("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            default:
                Log.m73736c("DownloadService", "Ignored unrecognized action: " + action);
                break;
        }
        if (Util.f80617a >= 26 && this.f76786i && (foregroundNotificationUpdater = this.f76780b) != null) {
            foregroundNotificationUpdater.m70567b();
        }
        this.f76788k = false;
        if (downloadManager.m70486g()) {
            m70551l();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f76787j = true;
    }
}
