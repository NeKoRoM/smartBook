package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.work.impl.utils.AbstractC3706b;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.LogFileManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public class SessionReportingCoordinator {

    /* JADX INFO: renamed from: a */
    private final CrashlyticsReportDataCapture f89280a;

    /* JADX INFO: renamed from: b */
    private final CrashlyticsReportPersistence f89281b;

    /* JADX INFO: renamed from: c */
    private final DataTransportCrashlyticsReportSender f89282c;

    /* JADX INFO: renamed from: d */
    private final LogFileManager f89283d;

    /* JADX INFO: renamed from: e */
    private final UserMetadata f89284e;

    /* JADX INFO: renamed from: f */
    private final IdManager f89285f;

    /* JADX INFO: renamed from: g */
    private final CrashlyticsWorkers f89286g;

    SessionReportingCoordinator(CrashlyticsReportDataCapture crashlyticsReportDataCapture, CrashlyticsReportPersistence crashlyticsReportPersistence, DataTransportCrashlyticsReportSender dataTransportCrashlyticsReportSender, LogFileManager logFileManager, UserMetadata userMetadata, IdManager idManager, CrashlyticsWorkers crashlyticsWorkers) {
        this.f89280a = crashlyticsReportDataCapture;
        this.f89281b = crashlyticsReportPersistence;
        this.f89282c = dataTransportCrashlyticsReportSender;
        this.f89283d = logFileManager;
        this.f89284e = userMetadata;
        this.f89285f = idManager;
        this.f89286g = crashlyticsWorkers;
    }

    /* JADX INFO: renamed from: d */
    private CrashlyticsReport.Session.Event m82963d(CrashlyticsReport.Session.Event event, LogFileManager logFileManager, UserMetadata userMetadata) {
        CrashlyticsReport.Session.Event.Builder builderMo83298h = event.mo83298h();
        String strM83054c = logFileManager.m83054c();
        if (strM83054c != null) {
            builderMo83298h.mo83302d(CrashlyticsReport.Session.Event.Log.m83487a().mo83402b(strM83054c).mo83401a());
        } else {
            Logger.m82701f().m82708i("No log data to include with this event.");
        }
        List listM82971n = m82971n(userMetadata.m83125g());
        List listM82971n2 = m82971n(userMetadata.m83126h());
        if (!listM82971n.isEmpty() || !listM82971n2.isEmpty()) {
            builderMo83298h.mo83300b(event.mo83292b().mo83313i().mo83318e(listM82971n).mo83320g(listM82971n2).mo83314a());
        }
        return builderMo83298h.mo83299a();
    }

    /* JADX INFO: renamed from: e */
    private CrashlyticsReport.Session.Event m82964e(CrashlyticsReport.Session.Event event) {
        return m82965f(m82963d(event, this.f89283d, this.f89284e), this.f89284e);
    }

    /* JADX INFO: renamed from: f */
    private CrashlyticsReport.Session.Event m82965f(CrashlyticsReport.Session.Event event, UserMetadata userMetadata) {
        List listM83127i = userMetadata.m83127i();
        if (listM83127i.isEmpty()) {
            return event;
        }
        CrashlyticsReport.Session.Event.Builder builderMo83298h = event.mo83298h();
        builderMo83298h.mo83303e(CrashlyticsReport.Session.Event.RolloutsState.m83490a().mo83419b(listM83127i).mo83418a());
        return builderMo83298h.mo83299a();
    }

    /* JADX INFO: renamed from: g */
    private static CrashlyticsReport.ApplicationExitInfo m82966g(ApplicationExitInfo applicationExitInfo) {
        String strM82967h = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strM82967h = m82967h(traceInputStream);
            }
        } catch (IOException e3) {
            Logger.m82701f().m82710k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e3);
        }
        return CrashlyticsReport.ApplicationExitInfo.m83462a().mo83202c(applicationExitInfo.getImportance()).mo83204e(applicationExitInfo.getProcessName()).mo83206g(applicationExitInfo.getReason()).mo83208i(applicationExitInfo.getTimestamp()).mo83203d(applicationExitInfo.getPid()).mo83205f(applicationExitInfo.getPss()).mo83207h(applicationExitInfo.getRss()).mo83209j(strM82967h).mo83200a();
    }

    /* JADX INFO: renamed from: h */
    public static String m82967h(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: i */
    public static SessionReportingCoordinator m82968i(Context context, IdManager idManager, FileStore fileStore, AppData appData, LogFileManager logFileManager, UserMetadata userMetadata, StackTraceTrimmingStrategy stackTraceTrimmingStrategy, SettingsProvider settingsProvider, OnDemandCounter onDemandCounter, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber, CrashlyticsWorkers crashlyticsWorkers) {
        return new SessionReportingCoordinator(new CrashlyticsReportDataCapture(context, idManager, appData, stackTraceTrimmingStrategy, settingsProvider), new CrashlyticsReportPersistence(fileStore, settingsProvider, crashlyticsAppQualitySessionsSubscriber), DataTransportCrashlyticsReportSender.m83605b(context, settingsProvider, onDemandCounter), logFileManager, userMetadata, idManager, crashlyticsWorkers);
    }

    /* JADX INFO: renamed from: j */
    private CrashlyticsReportWithSessionId m82969j(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        if (crashlyticsReportWithSessionId.mo82726b().mo83170h() != null && crashlyticsReportWithSessionId.mo82726b().mo83169g() != null) {
            return crashlyticsReportWithSessionId;
        }
        FirebaseInstallationId firebaseInstallationIdM82945d = this.f89285f.m82945d(true);
        return CrashlyticsReportWithSessionId.m82912a(crashlyticsReportWithSessionId.mo82726b().m83459t(firebaseInstallationIdM82945d.getFid()).m83458s(firebaseInstallationIdM82945d.getAuthToken()), crashlyticsReportWithSessionId.mo82728d(), crashlyticsReportWithSessionId.mo82727c());
    }

    /* JADX INFO: renamed from: m */
    private ApplicationExitInfo m82970m(String str, List list) {
        long jM83574q = this.f89281b.m83574q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM42510a = AbstractC3706b.m42510a(it.next());
            if (applicationExitInfoM42510a.getTimestamp() < jM83574q) {
                return null;
            }
            if (applicationExitInfoM42510a.getReason() == 6) {
                return applicationExitInfoM42510a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private static List m82971n(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.CustomAttribute.m83464a().mo83220b((String) entry.getKey()).mo83221c((String) entry.getValue()).mo83219a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SessionReportingCoordinator.m82972p((CrashlyticsReport.CustomAttribute) obj, (CrashlyticsReport.CustomAttribute) obj2);
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m82972p(CrashlyticsReport.CustomAttribute customAttribute, CrashlyticsReport.CustomAttribute customAttribute2) {
        return customAttribute.mo83217b().compareTo(customAttribute2.mo83217b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void m82973q(CrashlyticsReport.Session.Event event, String str, boolean z2) {
        Logger.m82701f().m82702b("disk worker: log non-fatal event to persistence");
        this.f89281b.m83577y(event, str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public boolean m82974t(Task task) {
        if (!task.isSuccessful()) {
            Logger.m82701f().m82711l("Crashlytics report could not be enqueued to DataTransport", task.getException());
            return false;
        }
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) task.getResult();
        Logger.m82701f().m82702b("Crashlytics report successfully enqueued to DataTransport: " + crashlyticsReportWithSessionId.mo82728d());
        File fileMo82727c = crashlyticsReportWithSessionId.mo82727c();
        if (fileMo82727c.delete()) {
            Logger.m82701f().m82702b("Deleted report file: " + fileMo82727c.getPath());
            return true;
        }
        Logger.m82701f().m82710k("Crashlytics could not delete report file: " + fileMo82727c.getPath());
        return true;
    }

    /* JADX INFO: renamed from: u */
    private void m82975u(Throwable th, Thread thread, final String str, String str2, long j3, boolean z2) {
        final boolean zEquals = str2.equals(AppMeasurement.CRASH_ORIGIN);
        final CrashlyticsReport.Session.Event eventM82964e = m82964e(this.f89280a.m82910d(th, thread, str2, j3, 4, 8, z2));
        if (z2) {
            this.f89281b.m83577y(eventM82964e, str, zEquals);
        } else {
            this.f89286g.diskWrite.m83006f(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f89307b.m82973q(eventM82964e, str, zEquals);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A */
    public Task m82976A(Executor executor, String str) {
        List<CrashlyticsReportWithSessionId> listM83576w = this.f89281b.m83576w();
        ArrayList arrayList = new ArrayList();
        for (CrashlyticsReportWithSessionId crashlyticsReportWithSessionId : listM83576w) {
            if (str == null || str.equals(crashlyticsReportWithSessionId.mo82728d())) {
                arrayList.add(this.f89282c.m83608c(m82969j(crashlyticsReportWithSessionId), str != null).continueWith(executor, new Continuation() { // from class: com.google.firebase.crashlytics.internal.common.t
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.f89306a.m82974t(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public void m82977k(String str, List list, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        Logger.m82701f().m82702b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.FilesPayload.File fileMo82744b = ((NativeSessionFile) it.next()).mo82744b();
            if (fileMo82744b != null) {
                arrayList.add(fileMo82744b);
            }
        }
        this.f89281b.m83572l(str, CrashlyticsReport.FilesPayload.m83465a().mo83225b(Collections.unmodifiableList(arrayList)).mo83224a(), applicationExitInfo);
    }

    /* JADX INFO: renamed from: l */
    public void m82978l(long j3, String str) {
        this.f89281b.m83571k(str, j3);
    }

    /* JADX INFO: renamed from: o */
    public boolean m82979o() {
        return this.f89281b.m83575r();
    }

    /* JADX INFO: renamed from: r */
    public SortedSet m82980r() {
        return this.f89281b.m83573p();
    }

    /* JADX INFO: renamed from: s */
    public void m82981s(String str, long j3) {
        this.f89281b.m83578z(this.f89280a.m82911e(str, j3));
    }

    /* JADX INFO: renamed from: v */
    public void m82982v(Throwable th, Thread thread, String str, long j3) {
        Logger.m82701f().m82708i("Persisting fatal event for session " + str);
        m82975u(th, thread, str, AppMeasurement.CRASH_ORIGIN, j3, true);
    }

    /* JADX INFO: renamed from: w */
    public void m82983w(Throwable th, Thread thread, String str, long j3) {
        Logger.m82701f().m82708i("Persisting non-fatal event for session " + str);
        m82975u(th, thread, str, "error", j3, false);
    }

    /* JADX INFO: renamed from: x */
    public void m82984x(String str, List list, LogFileManager logFileManager, UserMetadata userMetadata) {
        ApplicationExitInfo applicationExitInfoM82970m = m82970m(str, list);
        if (applicationExitInfoM82970m == null) {
            Logger.m82701f().m82708i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.Session.Event eventM82909c = this.f89280a.m82909c(m82966g(applicationExitInfoM82970m));
        Logger.m82701f().m82702b("Persisting anr for session " + str);
        this.f89281b.m83577y(m82965f(m82963d(eventM82909c, logFileManager, userMetadata), userMetadata), str, true);
    }

    /* JADX INFO: renamed from: y */
    public void m82985y() {
        this.f89281b.m83570i();
    }

    /* JADX INFO: renamed from: z */
    public Task m82986z(Executor executor) {
        return m82976A(executor, null);
    }
}
