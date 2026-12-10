package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.LogFileManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.Settings;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
class CrashlyticsController {

    /* JADX INFO: renamed from: t */
    static final FilenameFilter f89175t = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.c
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return CrashlyticsController.m82800K(file, str);
        }
    };

    /* JADX INFO: renamed from: a */
    private final Context f89176a;

    /* JADX INFO: renamed from: b */
    private final DataCollectionArbiter f89177b;

    /* JADX INFO: renamed from: c */
    private final CrashlyticsFileMarker f89178c;

    /* JADX INFO: renamed from: d */
    private final UserMetadata f89179d;

    /* JADX INFO: renamed from: e */
    private final CrashlyticsWorkers f89180e;

    /* JADX INFO: renamed from: f */
    private final IdManager f89181f;

    /* JADX INFO: renamed from: g */
    private final FileStore f89182g;

    /* JADX INFO: renamed from: h */
    private final AppData f89183h;

    /* JADX INFO: renamed from: i */
    private final LogFileManager f89184i;

    /* JADX INFO: renamed from: j */
    private final CrashlyticsNativeComponent f89185j;

    /* JADX INFO: renamed from: k */
    private final AnalyticsEventLogger f89186k;

    /* JADX INFO: renamed from: l */
    private final CrashlyticsAppQualitySessionsSubscriber f89187l;

    /* JADX INFO: renamed from: m */
    private final SessionReportingCoordinator f89188m;

    /* JADX INFO: renamed from: n */
    private CrashlyticsUncaughtExceptionHandler f89189n;

    /* JADX INFO: renamed from: o */
    private SettingsProvider f89190o = null;

    /* JADX INFO: renamed from: p */
    final TaskCompletionSource f89191p = new TaskCompletionSource();

    /* JADX INFO: renamed from: q */
    final TaskCompletionSource f89192q = new TaskCompletionSource();

    /* JADX INFO: renamed from: r */
    final TaskCompletionSource f89193r = new TaskCompletionSource();

    /* JADX INFO: renamed from: s */
    final AtomicBoolean f89194s = new AtomicBoolean(false);

    CrashlyticsController(Context context, IdManager idManager, DataCollectionArbiter dataCollectionArbiter, FileStore fileStore, CrashlyticsFileMarker crashlyticsFileMarker, AppData appData, UserMetadata userMetadata, LogFileManager logFileManager, SessionReportingCoordinator sessionReportingCoordinator, CrashlyticsNativeComponent crashlyticsNativeComponent, AnalyticsEventLogger analyticsEventLogger, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber, CrashlyticsWorkers crashlyticsWorkers) {
        this.f89176a = context;
        this.f89181f = idManager;
        this.f89177b = dataCollectionArbiter;
        this.f89182g = fileStore;
        this.f89178c = crashlyticsFileMarker;
        this.f89183h = appData;
        this.f89179d = userMetadata;
        this.f89184i = logFileManager;
        this.f89185j = crashlyticsNativeComponent;
        this.f89186k = analyticsEventLogger;
        this.f89187l = crashlyticsAppQualitySessionsSubscriber;
        this.f89188m = sessionReportingCoordinator;
        this.f89180e = crashlyticsWorkers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public String m82794A() {
        SortedSet sortedSetM82980r = this.f89188m.m82980r();
        if (sortedSetM82980r.isEmpty()) {
            return null;
        }
        return (String) sortedSetM82980r.first();
    }

    /* JADX INFO: renamed from: B */
    private static long m82795B() {
        return m82798E(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: C */
    static List m82796C(NativeSessionFileProvider nativeSessionFileProvider, String str, FileStore fileStore, byte[] bArr) {
        File fileM83602q = fileStore.m83602q(str, "user-data");
        File fileM83602q2 = fileStore.m83602q(str, "keys");
        File fileM83602q3 = fileStore.m83602q(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BytesBackedNativeSessionFile("logs_file", "logs", bArr));
        arrayList.add(new FileBackedNativeSessionFile("crash_meta_file", TtmlNode.TAG_METADATA, nativeSessionFileProvider.mo82690g()));
        arrayList.add(new FileBackedNativeSessionFile("session_meta_file", "session", nativeSessionFileProvider.mo82689f()));
        arrayList.add(new FileBackedNativeSessionFile("app_meta_file", MBridgeConstans.DYNAMIC_VIEW_WX_APP, nativeSessionFileProvider.mo82687d()));
        arrayList.add(new FileBackedNativeSessionFile("device_meta_file", C14170v8.h.f104137G, nativeSessionFileProvider.mo82684a()));
        arrayList.add(new FileBackedNativeSessionFile("os_meta_file", C12918ad.f95495y, nativeSessionFileProvider.mo82688e()));
        arrayList.add(m82804P(nativeSessionFileProvider));
        arrayList.add(new FileBackedNativeSessionFile("user_meta_file", "user", fileM83602q));
        arrayList.add(new FileBackedNativeSessionFile("keys_file", "keys", fileM83602q2));
        arrayList.add(new FileBackedNativeSessionFile("rollouts_file", "rollouts", fileM83602q3));
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    private InputStream m82797D(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            Logger.m82701f().m82710k("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        Logger.m82701f().m82706g("No version control information found");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static long m82798E(long j3) {
        return j3 / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void m82799J(String str) {
        m82826u(str, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m82800K(File file, String str) {
        return str.startsWith(".ae");
    }

    /* JADX INFO: renamed from: M */
    private Task m82801M(final long j3) {
        if (m82829z()) {
            Logger.m82701f().m82710k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        Logger.m82701f().m82702b("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                Bundle bundle = new Bundle();
                bundle.putInt("fatal", 1);
                bundle.putLong("timestamp", j3);
                CrashlyticsController.this.f89186k.mo82675a("_ae", bundle);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public Task m82802N() {
        ArrayList arrayList = new ArrayList();
        for (File file : m82834L()) {
            try {
                arrayList.add(m82801M(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                Logger.m82701f().m82710k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX INFO: renamed from: O */
    private static boolean m82803O(String str, File file, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        if (file == null || !file.exists()) {
            Logger.m82701f().m82710k("No minidump data found for session " + str);
        }
        if (applicationExitInfo == null) {
            Logger.m82701f().m82706g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && applicationExitInfo == null;
    }

    /* JADX INFO: renamed from: P */
    private static NativeSessionFile m82804P(NativeSessionFileProvider nativeSessionFileProvider) {
        File fileMo82686c = nativeSessionFileProvider.mo82686c();
        return (fileMo82686c == null || !fileMo82686c.exists()) ? new BytesBackedNativeSessionFile("minidump_file", "minidump", new byte[]{0}) : new FileBackedNativeSessionFile("minidump_file", "minidump", fileMo82686c);
    }

    /* JADX INFO: renamed from: R */
    private static byte[] m82805R(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: W */
    private Task m82806W() {
        if (this.f89177b.m82922d()) {
            Logger.m82701f().m82702b("Automatic data collection is enabled. Allowing upload.");
            this.f89191p.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        Logger.m82701f().m82702b("Automatic data collection is disabled.");
        Logger.m82701f().m82708i("Notifying that unsent reports are available.");
        this.f89191p.trySetResult(Boolean.TRUE);
        Task taskOnSuccessTask = this.f89177b.m82924j().onSuccessTask(new SuccessContinuation<Void, Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.3
            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task then(Void r2) {
                return Tasks.forResult(Boolean.TRUE);
            }
        });
        Logger.m82701f().m82702b("Waiting for send/deleteUnsentReports to be called.");
        return CrashlyticsTasks.m83000c(taskOnSuccessTask, this.f89192q.getTask());
    }

    /* JADX INFO: renamed from: X */
    private void m82807X(String str) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            Logger.m82701f().m82708i("ANR feature enabled, but device is API " + i3);
            return;
        }
        List historicalProcessExitReasons = ((ActivityManager) this.f89176a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f89188m.m82984x(str, historicalProcessExitReasons, new LogFileManager(this.f89182g, str), UserMetadata.m83122m(str, this.f89182g, this.f89180e));
        } else {
            Logger.m82701f().m82708i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    /* JADX INFO: renamed from: n */
    private static StaticSessionData.AppData m82821n(IdManager idManager, AppData appData) {
        return StaticSessionData.AppData.m83495b(idManager.m82946f(), appData.f89135f, appData.f89136g, idManager.mo82944a().mo82729c(), DeliveryMechanism.m82927b(appData.f89133d).m82928c(), appData.f89137h);
    }

    /* JADX INFO: renamed from: o */
    private static StaticSessionData.DeviceData m82822o(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return StaticSessionData.DeviceData.m83496c(CommonUtils.m82762k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.m82753b(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), CommonUtils.m82774w(), CommonUtils.m82763l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    /* JADX INFO: renamed from: p */
    private static StaticSessionData.OsData m82823p() {
        return StaticSessionData.OsData.m83497a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.m82775x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m82824q(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    private void m82825t(boolean z2, SettingsProvider settingsProvider, boolean z3) {
        String str;
        CrashlyticsWorkers.m83010c();
        ArrayList arrayList = new ArrayList(this.f89188m.m82980r());
        if (arrayList.size() <= z2) {
            Logger.m82701f().m82708i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z2 ? 1 : 0);
        if (z3 && settingsProvider.mo83654a().f89879b.f89887b) {
            m82807X(str2);
        } else {
            Logger.m82701f().m82708i("ANR feature disabled.");
        }
        if (z3 && this.f89185j.mo82679d(str2)) {
            m82828x(str2);
        }
        if (z2 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f89187l.m82793e(null);
            str = null;
        }
        this.f89188m.m82978l(m82795B(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m82826u(String str, Boolean bool) {
        long jM82795B = m82795B();
        Logger.m82701f().m82702b("Opening a new session with ID " + str);
        this.f89185j.mo82676a(str, String.format(Locale.US, "Crashlytics Android SDK/%s", CrashlyticsCore.m82863m()), jM82795B, StaticSessionData.m83494b(m82821n(this.f89181f, this.f89183h), m82823p(), m82822o(this.f89176a)));
        if (bool.booleanValue() && str != null) {
            this.f89179d.m83130q(str);
        }
        this.f89184i.m83055e(str);
        this.f89187l.m82793e(str);
        this.f89188m.m82981s(str, jM82795B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m82827v(long j3) {
        try {
            if (this.f89182g.m83593g(".ae" + j3).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Could not create app exception marker file.", e3);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m82828x(String str) {
        Logger.m82701f().m82708i("Finalizing native report for session " + str);
        NativeSessionFileProvider nativeSessionFileProviderMo82677b = this.f89185j.mo82677b(str);
        File fileMo82686c = nativeSessionFileProviderMo82677b.mo82686c();
        CrashlyticsReport.ApplicationExitInfo applicationExitInfoMo82685b = nativeSessionFileProviderMo82677b.mo82685b();
        if (m82803O(str, fileMo82686c, applicationExitInfoMo82685b)) {
            Logger.m82701f().m82710k("No native core present");
            return;
        }
        long jLastModified = fileMo82686c.lastModified();
        LogFileManager logFileManager = new LogFileManager(this.f89182g, str);
        File fileM83597k = this.f89182g.m83597k(str);
        if (!fileM83597k.isDirectory()) {
            Logger.m82701f().m82710k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        m82827v(jLastModified);
        List listM82796C = m82796C(nativeSessionFileProviderMo82677b, str, this.f89182g, logFileManager.m83053b());
        NativeSessionFileGzipper.m82956b(fileM83597k, listM82796C);
        Logger.m82701f().m82702b("CrashlyticsController#finalizePreviousNativeSession");
        this.f89188m.m82977k(str, listM82796C, applicationExitInfoMo82685b);
        logFileManager.m83052a();
    }

    /* JADX INFO: renamed from: z */
    private static boolean m82829z() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: F */
    String m82830F() {
        InputStream inputStreamM82797D = m82797D("META-INF/version-control-info.textproto");
        if (inputStreamM82797D == null) {
            return null;
        }
        Logger.m82701f().m82702b("Read version control info");
        return Base64.encodeToString(m82805R(inputStreamM82797D), 0);
    }

    /* JADX INFO: renamed from: G */
    void m82831G(SettingsProvider settingsProvider, Thread thread, Throwable th) {
        m82832H(settingsProvider, thread, th, false);
    }

    /* JADX INFO: renamed from: H */
    synchronized void m82832H(final SettingsProvider settingsProvider, final Thread thread, final Throwable th, final boolean z2) {
        Logger.m82701f().m82702b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskM83007g = this.f89180e.common.m83007g(new Callable<Task<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task call() {
                long jM82798E = CrashlyticsController.m82798E(jCurrentTimeMillis);
                final String strM82794A = CrashlyticsController.this.m82794A();
                if (strM82794A == null) {
                    Logger.m82701f().m82704d("Tried to write a fatal exception while no session was open.");
                    return Tasks.forResult(null);
                }
                CrashlyticsController.this.f89178c.m82882a();
                CrashlyticsController.this.f89188m.m82982v(th, thread, strM82794A, jM82798E);
                CrashlyticsController.this.m82827v(jCurrentTimeMillis);
                CrashlyticsController.this.m82843s(settingsProvider);
                CrashlyticsController.this.m82826u(new CLSUUID().m82750c(), Boolean.valueOf(z2));
                return !CrashlyticsController.this.f89177b.m82922d() ? Tasks.forResult(null) : settingsProvider.mo83655b().onSuccessTask(CrashlyticsController.this.f89180e.common, new SuccessContinuation<Settings, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2.1
                    @Override // com.google.android.gms.tasks.SuccessContinuation
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Task then(Settings settings) {
                        if (settings != null) {
                            return Tasks.whenAll((Task<?>[]) new Task[]{CrashlyticsController.this.m82802N(), CrashlyticsController.this.f89188m.m82976A(CrashlyticsController.this.f89180e.common, z2 ? strM82794A : null)});
                        }
                        Logger.m82701f().m82710k("Received null app settings, cannot send reports at crash time.");
                        return Tasks.forResult(null);
                    }
                });
            }
        });
        if (!z2) {
            try {
                try {
                    Utils.m82988b(taskM83007g);
                } catch (TimeoutException unused) {
                    Logger.m82701f().m82704d("Cannot send reports. Timed out while fetching settings.");
                }
            } catch (Exception e3) {
                Logger.m82701f().m82705e("Error handling uncaught exception", e3);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    boolean m82833I() {
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = this.f89189n;
        return crashlyticsUncaughtExceptionHandler != null && crashlyticsUncaughtExceptionHandler.m82914a();
    }

    /* JADX INFO: renamed from: L */
    List m82834L() {
        return this.f89182g.m83594h(f89175t);
    }

    /* JADX INFO: renamed from: Q */
    void m82835Q(final String str) {
        this.f89180e.common.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f89288b.m82799J(str);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    void m82836S() {
        try {
            String strM82830F = m82830F();
            if (strM82830F != null) {
                m82837T("com.crashlytics.version-control-info", strM82830F);
                Logger.m82701f().m82706g("Saved version control info");
            }
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Unable to save version control info", e3);
        }
    }

    /* JADX INFO: renamed from: T */
    void m82837T(String str, String str2) {
        try {
            this.f89179d.m83129p(str, str2);
        } catch (IllegalArgumentException e3) {
            Context context = this.f89176a;
            if (context != null && CommonUtils.m82772u(context)) {
                throw e3;
            }
            Logger.m82701f().m82704d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* JADX INFO: renamed from: U */
    void m82838U(String str) {
        this.f89179d.m83131r(str);
    }

    /* JADX INFO: renamed from: V */
    void m82839V(final Task task) {
        if (this.f89188m.m82979o()) {
            Logger.m82701f().m82708i("Crash reports are available to be sent.");
            m82806W().onSuccessTask(this.f89180e.common, new SuccessContinuation<Boolean, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4
                @Override // com.google.android.gms.tasks.SuccessContinuation
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Task then(Boolean bool) {
                    if (bool.booleanValue()) {
                        Logger.m82701f().m82702b("Sending cached crash reports...");
                        CrashlyticsController.this.f89177b.m82921c(bool.booleanValue());
                        return task.onSuccessTask(CrashlyticsController.this.f89180e.common, new SuccessContinuation<Settings, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4.1
                            @Override // com.google.android.gms.tasks.SuccessContinuation
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Task then(Settings settings) {
                                if (settings == null) {
                                    Logger.m82701f().m82710k("Received null app settings at app startup. Cannot send cached reports");
                                    return Tasks.forResult(null);
                                }
                                CrashlyticsController.this.m82802N();
                                CrashlyticsController.this.f89188m.m82986z(CrashlyticsController.this.f89180e.common);
                                CrashlyticsController.this.f89193r.trySetResult(null);
                                return Tasks.forResult(null);
                            }
                        });
                    }
                    Logger.m82701f().m82708i("Deleting cached crash reports...");
                    CrashlyticsController.m82824q(CrashlyticsController.this.m82834L());
                    CrashlyticsController.this.f89188m.m82985y();
                    CrashlyticsController.this.f89193r.trySetResult(null);
                    return Tasks.forResult(null);
                }
            });
        } else {
            Logger.m82701f().m82708i("No crash reports are available to be sent.");
            this.f89191p.trySetResult(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: Y */
    void m82840Y(Thread thread, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m82833I()) {
            return;
        }
        long jM82798E = m82798E(jCurrentTimeMillis);
        String strM82794A = m82794A();
        if (strM82794A == null) {
            Logger.m82701f().m82710k("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f89188m.m82983w(th, thread, strM82794A, jM82798E);
        }
    }

    /* JADX INFO: renamed from: Z */
    void m82841Z(long j3, String str) {
        if (m82833I()) {
            return;
        }
        this.f89184i.m83057g(j3, str);
    }

    /* JADX INFO: renamed from: r */
    boolean m82842r() {
        CrashlyticsWorkers.m83010c();
        if (!this.f89178c.m82883c()) {
            String strM82794A = m82794A();
            return strM82794A != null && this.f89185j.mo82679d(strM82794A);
        }
        Logger.m82701f().m82708i("Found previous crash marker.");
        this.f89178c.m82884d();
        return true;
    }

    /* JADX INFO: renamed from: s */
    void m82843s(SettingsProvider settingsProvider) {
        m82825t(false, settingsProvider, false);
    }

    /* JADX INFO: renamed from: w */
    void m82844w(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, SettingsProvider settingsProvider) {
        this.f89190o = settingsProvider;
        m82835Q(str);
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = new CrashlyticsUncaughtExceptionHandler(new CrashlyticsUncaughtExceptionHandler.CrashListener() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.1
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler.CrashListener
            /* JADX INFO: renamed from: a */
            public void mo82846a(SettingsProvider settingsProvider2, Thread thread, Throwable th) {
                CrashlyticsController.this.m82831G(settingsProvider2, thread, th);
            }
        }, settingsProvider, uncaughtExceptionHandler, this.f89185j);
        this.f89189n = crashlyticsUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(crashlyticsUncaughtExceptionHandler);
    }

    /* JADX INFO: renamed from: y */
    boolean m82845y(SettingsProvider settingsProvider) {
        CrashlyticsWorkers.m83010c();
        if (m82833I()) {
            Logger.m82701f().m82710k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        Logger.m82701f().m82708i("Finalizing previously open sessions.");
        try {
            m82825t(true, settingsProvider, true);
            Logger.m82701f().m82708i("Closed all previously open sessions.");
            return true;
        } catch (Exception e3) {
            Logger.m82701f().m82705e("Unable to finalize previously open sessions.", e3);
            return false;
        }
    }
}
