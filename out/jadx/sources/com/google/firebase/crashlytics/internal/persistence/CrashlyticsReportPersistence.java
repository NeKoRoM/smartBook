package com.google.firebase.crashlytics.internal.persistence;

import androidx.core.app.NotificationCompat;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public class CrashlyticsReportPersistence {

    /* JADX INFO: renamed from: e */
    private static final Charset f89832e = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: f */
    private static final int f89833f = 15;

    /* JADX INFO: renamed from: g */
    private static final CrashlyticsReportJsonTransform f89834g = new CrashlyticsReportJsonTransform();

    /* JADX INFO: renamed from: h */
    private static final Comparator f89835h = new Comparator() { // from class: v.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CrashlyticsReportPersistence.m83567u((File) obj, (File) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final FilenameFilter f89836i = new FilenameFilter() { // from class: v.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return CrashlyticsReportPersistence.m83568v(file, str);
        }
    };

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f89837a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private final FileStore f89838b;

    /* JADX INFO: renamed from: c */
    private final SettingsProvider f89839c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsAppQualitySessionsSubscriber f89840d;

    public CrashlyticsReportPersistence(FileStore fileStore, SettingsProvider settingsProvider, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber) {
        this.f89838b = fileStore;
        this.f89839c = settingsProvider;
        this.f89840d = crashlyticsAppQualitySessionsSubscriber;
    }

    /* JADX INFO: renamed from: A */
    private static String m83546A(File file) throws IOException {
        byte[] bArr = new byte[Segment.SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i3 = fileInputStream.read(bArr);
                if (i3 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f89832e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m83547B(File file, CrashlyticsReport.FilesPayload filesPayload, String str, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        String strM82792d = this.f89840d.m82792d(str);
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f89834g;
            m83551F(this.f89838b.m83595i(str), crashlyticsReportJsonTransform.m83534M(crashlyticsReportJsonTransform.m83533L(m83546A(file)).m83460u(filesPayload).m83456q(applicationExitInfo).m83455p(strM82792d)));
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Could not synthesize final native report file for " + file, e3);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m83548C(String str, long j3) {
        boolean z2;
        List listM83603r = this.f89838b.m83603r(str, f89836i);
        if (listM83603r.isEmpty()) {
            Logger.m82701f().m82708i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM83603r);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM83603r.iterator();
        loop0: while (true) {
            z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File file = (File) it.next();
                try {
                    arrayList.add(f89834g.m83535j(m83546A(file)));
                    if (z2 || m83565s(file.getName())) {
                        z2 = true;
                    }
                } catch (IOException e3) {
                    Logger.m82701f().m82711l("Could not add event to report for " + file, e3);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m83549D(this.f89838b.m83602q(str, "report"), arrayList, j3, z2, UserMetadata.m83123n(str, this.f89838b), this.f89840d.m82792d(str));
        } else {
            Logger.m82701f().m82710k("Could not parse event files for session " + str);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m83549D(File file, List list, long j3, boolean z2, String str, String str2) {
        try {
            CrashlyticsReportJsonTransform crashlyticsReportJsonTransform = f89834g;
            CrashlyticsReport crashlyticsReportM83457r = crashlyticsReportJsonTransform.m83533L(m83546A(file)).m83461v(j3, z2, str).m83455p(str2).m83457r(list);
            CrashlyticsReport.Session sessionMo83176n = crashlyticsReportM83457r.mo83176n();
            if (sessionMo83176n == null) {
                return;
            }
            Logger.m82701f().m82702b("appQualitySessionId: " + str2);
            m83551F(z2 ? this.f89838b.m83598l(sessionMo83176n.mo83239i()) : this.f89838b.m83600n(sessionMo83176n.mo83239i()), crashlyticsReportJsonTransform.m83534M(crashlyticsReportM83457r));
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Could not synthesize final report file for " + file, e3);
        }
    }

    /* JADX INFO: renamed from: E */
    private int m83550E(String str, int i3) {
        List listM83603r = this.f89838b.m83603r(str, new FilenameFilter() { // from class: v.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return CrashlyticsReportPersistence.m83566t(file, str2);
            }
        });
        Collections.sort(listM83603r, new Comparator() { // from class: v.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CrashlyticsReportPersistence.m83569x((File) obj, (File) obj2);
            }
        });
        return m83558f(listM83603r, i3);
    }

    /* JADX INFO: renamed from: F */
    private static void m83551F(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f89832e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: G */
    private static void m83552G(File file, String str, long j3) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f89832e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m83560h(j3));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private SortedSet m83557e(String str) {
        this.f89838b.m83590d();
        SortedSet sortedSetM83573p = m83573p();
        if (str != null) {
            sortedSetM83573p.remove(str);
        }
        if (sortedSetM83573p.size() <= 8) {
            return sortedSetM83573p;
        }
        while (sortedSetM83573p.size() > 8) {
            String str2 = (String) sortedSetM83573p.last();
            Logger.m82701f().m82702b("Removing session over cap: " + str2);
            this.f89838b.m83591e(str2);
            sortedSetM83573p.remove(str2);
        }
        return sortedSetM83573p;
    }

    /* JADX INFO: renamed from: f */
    private static int m83558f(List list, int i3) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i3) {
                return size;
            }
            FileStore.m83586v(file);
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: g */
    private void m83559g() {
        int i3 = this.f89839c.mo83654a().f89878a.f89890b;
        List listM83563n = m83563n();
        int size = listM83563n.size();
        if (size <= i3) {
            return;
        }
        Iterator it = listM83563n.subList(i3, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: h */
    private static long m83560h(long j3) {
        return j3 * 1000;
    }

    /* JADX INFO: renamed from: j */
    private void m83561j(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: m */
    private static String m83562m(int i3, boolean z2) {
        return NotificationCompat.CATEGORY_EVENT + String.format(Locale.US, "%010d", Integer.valueOf(i3)) + (z2 ? "_" : "");
    }

    /* JADX INFO: renamed from: n */
    private List m83563n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f89838b.m83599m());
        arrayList.addAll(this.f89838b.m83596j());
        Comparator comparator = f89835h;
        Collections.sort(arrayList, comparator);
        List listM83601o = this.f89838b.m83601o();
        Collections.sort(listM83601o, comparator);
        arrayList.addAll(listM83601o);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private static String m83564o(String str) {
        return str.substring(0, f89833f);
    }

    /* JADX INFO: renamed from: s */
    private static boolean m83565s(String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT) && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static boolean m83566t(File file, String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT) && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ int m83567u(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ boolean m83568v(File file, String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static int m83569x(File file, File file2) {
        return m83564o(file.getName()).compareTo(m83564o(file2.getName()));
    }

    /* JADX INFO: renamed from: i */
    public void m83570i() {
        m83561j(this.f89838b.m83601o());
        m83561j(this.f89838b.m83599m());
        m83561j(this.f89838b.m83596j());
    }

    /* JADX INFO: renamed from: k */
    public void m83571k(String str, long j3) {
        for (String str2 : m83557e(str)) {
            Logger.m82701f().m82708i("Finalizing report for session " + str2);
            m83548C(str2, j3);
            this.f89838b.m83591e(str2);
        }
        m83559g();
    }

    /* JADX INFO: renamed from: l */
    public void m83572l(String str, CrashlyticsReport.FilesPayload filesPayload, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        File fileM83602q = this.f89838b.m83602q(str, "report");
        Logger.m82701f().m82702b("Writing native session report for " + str + " to file: " + fileM83602q);
        m83547B(fileM83602q, filesPayload, str, applicationExitInfo);
    }

    /* JADX INFO: renamed from: p */
    public SortedSet m83573p() {
        return new TreeSet(this.f89838b.m83592f()).descendingSet();
    }

    /* JADX INFO: renamed from: q */
    public long m83574q(String str) {
        return this.f89838b.m83602q(str, "start-time").lastModified();
    }

    /* JADX INFO: renamed from: r */
    public boolean m83575r() {
        return (this.f89838b.m83601o().isEmpty() && this.f89838b.m83599m().isEmpty() && this.f89838b.m83596j().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public List m83576w() {
        List<File> listM83563n = m83563n();
        ArrayList arrayList = new ArrayList();
        for (File file : listM83563n) {
            try {
                arrayList.add(CrashlyticsReportWithSessionId.m82912a(f89834g.m83533L(m83546A(file)), file.getName(), file));
            } catch (IOException e3) {
                Logger.m82701f().m82711l("Could not load report file " + file + "; deleting", e3);
                file.delete();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public void m83577y(CrashlyticsReport.Session.Event event, String str, boolean z2) {
        int i3 = this.f89839c.mo83654a().f89878a.f89889a;
        try {
            m83551F(this.f89838b.m83602q(str, m83562m(this.f89837a.getAndIncrement(), z2)), f89834g.m83536k(event));
        } catch (IOException e3) {
            Logger.m82701f().m82711l("Could not persist event for session " + str, e3);
        }
        m83550E(str, i3);
    }

    /* JADX INFO: renamed from: z */
    public void m83578z(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.Session sessionMo83176n = crashlyticsReport.mo83176n();
        if (sessionMo83176n == null) {
            Logger.m82701f().m82702b("Could not get session for report");
            return;
        }
        String strMo83239i = sessionMo83176n.mo83239i();
        try {
            m83551F(this.f89838b.m83602q(strMo83239i, "report"), f89834g.m83534M(crashlyticsReport));
            m83552G(this.f89838b.m83602q(strMo83239i, "start-time"), "", sessionMo83176n.mo83241l());
        } catch (IOException e3) {
            Logger.m82701f().m82703c("Could not persist report for session " + strMo83239i, e3);
        }
    }
}
