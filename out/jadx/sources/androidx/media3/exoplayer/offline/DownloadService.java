package androidx.media3.exoplayer.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NotificationUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.Scheduler;
import com.applovin.sdk.AppLovinEventParameters;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: m */
    private static final HashMap f42389m = new HashMap();

    /* JADX INFO: renamed from: b */
    private final ForegroundNotificationUpdater f42390b;

    /* JADX INFO: renamed from: c */
    private final String f42391c;

    /* JADX INFO: renamed from: d */
    private final int f42392d;

    /* JADX INFO: renamed from: f */
    private final int f42393f;

    /* JADX INFO: renamed from: g */
    private DownloadManagerHelper f42394g;

    /* JADX INFO: renamed from: h */
    private int f42395h;

    /* JADX INFO: renamed from: i */
    private boolean f42396i;

    /* JADX INFO: renamed from: j */
    private boolean f42397j;

    /* JADX INFO: renamed from: k */
    private boolean f42398k;

    /* JADX INFO: renamed from: l */
    private boolean f42399l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    static final class DownloadManagerHelper implements DownloadManager.Listener {

        /* JADX INFO: renamed from: a */
        private final Context f42400a;

        /* JADX INFO: renamed from: b */
        private final DownloadManager f42401b;

        /* JADX INFO: renamed from: c */
        private final boolean f42402c;

        /* JADX INFO: renamed from: d */
        private final Scheduler f42403d;

        /* JADX INFO: renamed from: e */
        private final Class f42404e;

        /* JADX INFO: renamed from: f */
        private DownloadService f42405f;

        /* JADX INFO: renamed from: g */
        private Requirements f42406g;

        private DownloadManagerHelper(Context context, DownloadManager downloadManager, boolean z2, Scheduler scheduler, Class cls) {
            this.f42400a = context;
            this.f42401b = downloadManager;
            this.f42402c = z2;
            this.f42403d = scheduler;
            this.f42404e = cls;
            downloadManager.m35682b(this);
            m35766m();
        }

        /* JADX INFO: renamed from: g */
        private void m35759g() {
            Requirements requirements = new Requirements(0);
            if (m35762k(requirements)) {
                this.f42403d.cancel();
                this.f42406g = requirements;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void m35760i(DownloadService downloadService) {
            downloadService.m35752k(this.f42401b.m35683c());
        }

        /* JADX INFO: renamed from: j */
        private void m35761j() {
            if (this.f42402c) {
                try {
                    Util.m32986d1(this.f42400a, DownloadService.m35749g(this.f42400a, this.f42404e, "androidx.media3.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.m32767i("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f42400a.startService(DownloadService.m35749g(this.f42400a, this.f42404e, "androidx.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                Log.m32767i("DownloadService", "Failed to restart (process is idle)");
            }
        }

        /* JADX INFO: renamed from: k */
        private boolean m35762k(Requirements requirements) {
            return !Util.m32981c(this.f42406g, requirements);
        }

        /* JADX INFO: renamed from: l */
        private boolean m35763l() {
            DownloadService downloadService = this.f42405f;
            return downloadService == null || downloadService.m35750i();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: a */
        public void mo35725a(DownloadManager downloadManager, boolean z2) {
            if (z2 || downloadManager.m35684d() || !m35763l()) {
                return;
            }
            List listM35683c = downloadManager.m35683c();
            for (int i3 = 0; i3 < listM35683c.size(); i3++) {
                if (((Download) listM35683c.get(i3)).f42318b == 0) {
                    m35761j();
                    return;
                }
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo35726b(DownloadManager downloadManager, boolean z2) {
            AbstractC2898c.m35793a(this, downloadManager, z2);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: c */
        public void mo35727c(DownloadManager downloadManager, Requirements requirements, int i3) {
            m35766m();
        }

        /* JADX INFO: renamed from: f */
        public void m35764f(final DownloadService downloadService) {
            Assertions.m32646g(this.f42405f == null);
            this.f42405f = downloadService;
            if (this.f42401b.m35688h()) {
                Util.m33036x().postAtFrontOfQueue(new Runnable() { // from class: androidx.media3.exoplayer.offline.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42450b.m35760i(downloadService);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: h */
        public void m35765h(DownloadService downloadService) {
            Assertions.m32646g(this.f42405f == downloadService);
            this.f42405f = null;
        }

        /* JADX INFO: renamed from: m */
        public boolean m35766m() {
            boolean zM35689i = this.f42401b.m35689i();
            if (this.f42403d == null) {
                return !zM35689i;
            }
            if (!zM35689i) {
                m35759g();
                return true;
            }
            Requirements requirementsM35686f = this.f42401b.m35686f();
            if (!this.f42403d.mo35816b(requirementsM35686f).equals(requirementsM35686f)) {
                m35759g();
                return false;
            }
            if (!m35762k(requirementsM35686f)) {
                return true;
            }
            if (this.f42403d.mo35815a(requirementsM35686f, this.f42400a.getPackageName(), "androidx.media3.exoplayer.downloadService.action.RESTART")) {
                this.f42406g = requirementsM35686f;
                return true;
            }
            Log.m32767i("DownloadService", "Failed to schedule restart");
            m35759g();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    final class ForegroundNotificationUpdater {

        /* JADX INFO: renamed from: a */
        private final int f42407a;

        /* JADX INFO: renamed from: b */
        private final long f42408b;

        /* JADX INFO: renamed from: c */
        private final Handler f42409c;

        /* JADX INFO: renamed from: d */
        private boolean f42410d;

        /* JADX INFO: renamed from: e */
        private boolean f42411e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ DownloadService f42412f;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m35768e() {
            DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m32644e(this.f42412f.f42394g)).f42401b;
            Notification notificationM35755f = this.f42412f.m35755f(downloadManager.m35683c(), downloadManager.m35685e());
            if (this.f42411e) {
                ((NotificationManager) this.f42412f.getSystemService("notification")).notify(this.f42407a, notificationM35755f);
            } else {
                Util.m32970X0(this.f42412f, this.f42407a, notificationM35755f, 1, "dataSync");
                this.f42411e = true;
            }
            if (this.f42410d) {
                this.f42409c.removeCallbacksAndMessages(null);
                this.f42409c.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.offline.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42452b.m35768e();
                    }
                }, this.f42408b);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m35769b() {
            if (this.f42411e) {
                return;
            }
            m35768e();
        }

        /* JADX INFO: renamed from: c */
        public void m35770c() {
            this.f42410d = true;
            m35768e();
        }

        /* JADX INFO: renamed from: d */
        public void m35771d() {
            this.f42410d = false;
            this.f42409c.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Intent m35749g(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m35750i() {
        return this.f42398k;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m35751j(int i3) {
        return i3 == 2 || i3 == 5 || i3 == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m35752k(List list) {
        if (this.f42390b != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (m35751j(((Download) list.get(i3)).f42318b)) {
                    this.f42390b.m35770c();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m35753l() {
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f42390b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m35771d();
        }
        if (((DownloadManagerHelper) Assertions.m32644e(this.f42394g)).m35766m()) {
            if (Util.f39943a >= 28 || !this.f42397j) {
                this.f42398k |= stopSelfResult(this.f42395h);
            } else {
                stopSelf();
                this.f42398k = true;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract DownloadManager m35754e();

    /* JADX INFO: renamed from: f */
    protected abstract Notification m35755f(List list, int i3);

    /* JADX INFO: renamed from: h */
    protected abstract Scheduler m35756h();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f42391c;
        if (str != null) {
            NotificationUtil.m32808a(this, str, this.f42392d, this.f42393f, 2);
        }
        Class<?> cls = getClass();
        HashMap map = f42389m;
        DownloadManagerHelper downloadManagerHelper = (DownloadManagerHelper) map.get(cls);
        if (downloadManagerHelper == null) {
            boolean z2 = this.f42390b != null;
            Scheduler schedulerM35756h = (z2 && (Util.f39943a < 31)) ? m35756h() : null;
            DownloadManager downloadManagerM35754e = m35754e();
            downloadManagerM35754e.m35693p();
            downloadManagerHelper = new DownloadManagerHelper(getApplicationContext(), downloadManagerM35754e, z2, schedulerM35756h, cls);
            map.put(cls, downloadManagerHelper);
        }
        this.f42394g = downloadManagerHelper;
        downloadManagerHelper.m35764f(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f42399l = true;
        ((DownloadManagerHelper) Assertions.m32644e(this.f42394g)).m35765h(this);
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f42390b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m35771d();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i3, int i4) {
        String action;
        String stringExtra;
        ForegroundNotificationUpdater foregroundNotificationUpdater;
        this.f42395h = i4;
        this.f42397j = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra(AppLovinEventParameters.CONTENT_IDENTIFIER);
            this.f42396i |= intent.getBooleanExtra("foreground", false) || "androidx.media3.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m32644e(this.f42394g)).f42401b;
        switch (action) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.m32644e(intent)).hasExtra("stop_reason")) {
                    Log.m32761c("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    downloadManager.m35695s(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    downloadManager.m35692o(stringExtra);
                    break;
                } else {
                    Log.m32761c("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                downloadManager.m35693p();
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                downloadManager.m35691n();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.m32644e(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    downloadManager.m35681a(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.m32761c("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.m32644e(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    downloadManager.m35694r(requirements);
                    break;
                } else {
                    Log.m32761c("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                downloadManager.m35690m();
                break;
            default:
                Log.m32761c("DownloadService", "Ignored unrecognized action: " + action);
                break;
        }
        if (Util.f39943a >= 26 && this.f42396i && (foregroundNotificationUpdater = this.f42390b) != null) {
            foregroundNotificationUpdater.m35769b();
        }
        this.f42398k = false;
        if (downloadManager.m35687g()) {
            m35753l();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f42397j = true;
    }
}
