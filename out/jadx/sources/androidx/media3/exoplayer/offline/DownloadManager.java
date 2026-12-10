package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DownloadManager {

    /* JADX INFO: renamed from: m */
    public static final Requirements f42334m = new Requirements(1);

    /* JADX INFO: renamed from: a */
    private final Context f42335a;

    /* JADX INFO: renamed from: b */
    private final InternalHandler f42336b;

    /* JADX INFO: renamed from: c */
    private final RequirementsWatcher.Listener f42337c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArraySet f42338d;

    /* JADX INFO: renamed from: e */
    private int f42339e;

    /* JADX INFO: renamed from: f */
    private int f42340f;

    /* JADX INFO: renamed from: g */
    private boolean f42341g;

    /* JADX INFO: renamed from: h */
    private boolean f42342h;

    /* JADX INFO: renamed from: i */
    private int f42343i;

    /* JADX INFO: renamed from: j */
    private boolean f42344j;

    /* JADX INFO: renamed from: k */
    private List f42345k;

    /* JADX INFO: renamed from: l */
    private RequirementsWatcher f42346l;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class DownloadUpdate {

        /* JADX INFO: renamed from: a */
        public final Download f42347a;

        /* JADX INFO: renamed from: b */
        public final boolean f42348b;

        /* JADX INFO: renamed from: c */
        public final List f42349c;

        /* JADX INFO: renamed from: d */
        public final Exception f42350d;

        public DownloadUpdate(Download download, boolean z2, List list, Exception exc) {
            this.f42347a = download;
            this.f42348b = z2;
            this.f42349c = list;
            this.f42350d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    static final class InternalHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f42351a;

        /* JADX INFO: renamed from: b */
        private final HandlerThread f42352b;

        /* JADX INFO: renamed from: c */
        private final WritableDownloadIndex f42353c;

        /* JADX INFO: renamed from: d */
        private final DownloaderFactory f42354d;

        /* JADX INFO: renamed from: e */
        private final Handler f42355e;

        /* JADX INFO: renamed from: f */
        private final ArrayList f42356f;

        /* JADX INFO: renamed from: g */
        private final HashMap f42357g;

        /* JADX INFO: renamed from: h */
        private int f42358h;

        /* JADX INFO: renamed from: i */
        private boolean f42359i;

        /* JADX INFO: renamed from: j */
        private int f42360j;

        /* JADX INFO: renamed from: k */
        private int f42361k;

        /* JADX INFO: renamed from: l */
        private int f42362l;

        /* JADX INFO: renamed from: m */
        private boolean f42363m;

        /* JADX INFO: renamed from: A */
        private void m35696A(Task task) {
            if (task != null) {
                Assertions.m32646g(!task.f42367f);
                task.m35734f(false);
            }
        }

        /* JADX INFO: renamed from: B */
        private void m35697B() {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f42356f.size(); i4++) {
                Download download = (Download) this.f42356f.get(i4);
                Task taskM35723y = (Task) this.f42357g.get(download.f42317a.f42375b);
                int i5 = download.f42318b;
                if (i5 == 0) {
                    taskM35723y = m35723y(taskM35723y, download);
                } else if (i5 == 1) {
                    m35696A(taskM35723y);
                } else if (i5 == 2) {
                    Assertions.m32644e(taskM35723y);
                    m35722x(taskM35723y, download, i3);
                } else {
                    if (i5 != 5 && i5 != 7) {
                        throw new IllegalStateException();
                    }
                    m35724z(taskM35723y, download);
                }
                if (taskM35723y != null && !taskM35723y.f42367f) {
                    i3++;
                }
            }
        }

        /* JADX INFO: renamed from: C */
        private void m35698C() {
            for (int i3 = 0; i3 < this.f42356f.size(); i3++) {
                Download download = (Download) this.f42356f.get(i3);
                if (download.f42318b == 2) {
                    try {
                        this.f42353c.mo35661h(download);
                    } catch (IOException e3) {
                        Log.m32762d("DownloadManager", "Failed to update index.", e3);
                    }
                }
            }
            sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }

        /* JADX INFO: renamed from: b */
        private void m35700b(DownloadRequest downloadRequest, int i3) {
            Download downloadM35704f = m35704f(downloadRequest.f42375b, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (downloadM35704f != null) {
                m35711m(DownloadManager.m35676j(downloadM35704f, downloadRequest, i3, jCurrentTimeMillis));
            } else {
                m35711m(new Download(downloadRequest, i3 != 0 ? 1 : 0, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i3, 0));
            }
            m35697B();
        }

        /* JADX INFO: renamed from: c */
        private boolean m35701c() {
            return !this.f42359i && this.f42358h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static int m35702d(Download download, Download download2) {
            return Util.m33014n(download.f42319c, download2.f42319c);
        }

        /* JADX INFO: renamed from: e */
        private static Download m35703e(Download download, int i3, int i4) {
            return new Download(download.f42317a, i3, download.f42319c, System.currentTimeMillis(), download.f42321e, i4, 0, download.f42324h);
        }

        /* JADX INFO: renamed from: f */
        private Download m35704f(String str, boolean z2) {
            int iM35705g = m35705g(str);
            if (iM35705g != -1) {
                return (Download) this.f42356f.get(iM35705g);
            }
            if (!z2) {
                return null;
            }
            try {
                return this.f42353c.mo35657d(str);
            } catch (IOException e3) {
                Log.m32762d("DownloadManager", "Failed to load download: " + str, e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: g */
        private int m35705g(String str) {
            for (int i3 = 0; i3 < this.f42356f.size(); i3++) {
                if (((Download) this.f42356f.get(i3)).f42317a.f42375b.equals(str)) {
                    return i3;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: h */
        private void m35706h(int i3) {
            this.f42358h = i3;
            DownloadCursor downloadCursorMo35656c = null;
            try {
                try {
                    this.f42353c.mo35660g();
                    downloadCursorMo35656c = this.f42353c.mo35656c(0, 1, 2, 5, 7);
                    while (downloadCursorMo35656c.moveToNext()) {
                        this.f42356f.add(downloadCursorMo35656c.mo35662G());
                    }
                } catch (IOException e3) {
                    Log.m32762d("DownloadManager", "Failed to load index.", e3);
                    this.f42356f.clear();
                }
                Util.m33011m(downloadCursorMo35656c);
                this.f42355e.obtainMessage(0, new ArrayList(this.f42356f)).sendToTarget();
                m35697B();
            } catch (Throwable th) {
                Util.m33011m(downloadCursorMo35656c);
                throw th;
            }
        }

        /* JADX INFO: renamed from: i */
        private void m35707i(Task task, long j3) {
            Download download = (Download) Assertions.m32644e(m35704f(task.f42364b.f42375b, false));
            if (j3 == download.f42321e || j3 == -1) {
                return;
            }
            m35711m(new Download(download.f42317a, download.f42318b, download.f42319c, System.currentTimeMillis(), j3, download.f42322f, download.f42323g, download.f42324h));
        }

        /* JADX INFO: renamed from: j */
        private void m35708j(Download download, Exception exc) {
            Download download2 = new Download(download.f42317a, exc == null ? 3 : 4, download.f42319c, System.currentTimeMillis(), download.f42321e, download.f42322f, exc == null ? 0 : 1, download.f42324h);
            this.f42356f.remove(m35705g(download2.f42317a.f42375b));
            try {
                this.f42353c.mo35661h(download2);
            } catch (IOException e3) {
                Log.m32762d("DownloadManager", "Failed to update index.", e3);
            }
            this.f42355e.obtainMessage(2, new DownloadUpdate(download2, false, new ArrayList(this.f42356f), exc)).sendToTarget();
        }

        /* JADX INFO: renamed from: k */
        private void m35709k(Download download) {
            if (download.f42318b == 7) {
                int i3 = download.f42322f;
                m35712n(download, i3 == 0 ? 0 : 1, i3);
                m35697B();
            } else {
                this.f42356f.remove(m35705g(download.f42317a.f42375b));
                try {
                    this.f42353c.mo35655b(download.f42317a.f42375b);
                } catch (IOException unused) {
                    Log.m32761c("DownloadManager", "Failed to remove from database");
                }
                this.f42355e.obtainMessage(2, new DownloadUpdate(download, true, new ArrayList(this.f42356f), null)).sendToTarget();
            }
        }

        /* JADX INFO: renamed from: l */
        private void m35710l(Task task) {
            String str = task.f42364b.f42375b;
            this.f42357g.remove(str);
            boolean z2 = task.f42367f;
            if (z2) {
                this.f42363m = false;
            } else {
                int i3 = this.f42362l - 1;
                this.f42362l = i3;
                if (i3 == 0) {
                    removeMessages(11);
                }
            }
            if (task.f42370i) {
                m35697B();
                return;
            }
            Exception exc = task.f42371j;
            if (exc != null) {
                Log.m32762d("DownloadManager", "Task failed: " + task.f42364b + ", " + z2, exc);
            }
            Download download = (Download) Assertions.m32644e(m35704f(str, false));
            int i4 = download.f42318b;
            if (i4 == 2) {
                Assertions.m32646g(!z2);
                m35708j(download, exc);
            } else {
                if (i4 != 5 && i4 != 7) {
                    throw new IllegalStateException();
                }
                Assertions.m32646g(z2);
                m35709k(download);
            }
            m35697B();
        }

        /* JADX INFO: renamed from: m */
        private Download m35711m(Download download) {
            int i3 = download.f42318b;
            Assertions.m32646g((i3 == 3 || i3 == 4) ? false : true);
            int iM35705g = m35705g(download.f42317a.f42375b);
            if (iM35705g == -1) {
                this.f42356f.add(download);
                Collections.sort(this.f42356f, new C2897b());
            } else {
                boolean z2 = download.f42319c != ((Download) this.f42356f.get(iM35705g)).f42319c;
                this.f42356f.set(iM35705g, download);
                if (z2) {
                    Collections.sort(this.f42356f, new C2897b());
                }
            }
            try {
                this.f42353c.mo35661h(download);
            } catch (IOException e3) {
                Log.m32762d("DownloadManager", "Failed to update index.", e3);
            }
            this.f42355e.obtainMessage(2, new DownloadUpdate(download, false, new ArrayList(this.f42356f), null)).sendToTarget();
            return download;
        }

        /* JADX INFO: renamed from: n */
        private Download m35712n(Download download, int i3, int i4) {
            Assertions.m32646g((i3 == 3 || i3 == 4) ? false : true);
            return m35711m(m35703e(download, i3, i4));
        }

        /* JADX INFO: renamed from: o */
        private void m35713o() {
            Iterator it = this.f42357g.values().iterator();
            while (it.hasNext()) {
                ((Task) it.next()).m35734f(true);
            }
            try {
                this.f42353c.mo35660g();
            } catch (IOException e3) {
                Log.m32762d("DownloadManager", "Failed to update index.", e3);
            }
            this.f42356f.clear();
            this.f42352b.quit();
            synchronized (this) {
                this.f42351a = true;
                notifyAll();
            }
        }

        /* JADX INFO: renamed from: p */
        private void m35714p() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor downloadCursorMo35656c = this.f42353c.mo35656c(3, 4);
                while (downloadCursorMo35656c.moveToNext()) {
                    try {
                        arrayList.add(downloadCursorMo35656c.mo35662G());
                    } catch (Throwable th) {
                        if (downloadCursorMo35656c != null) {
                            try {
                                downloadCursorMo35656c.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                downloadCursorMo35656c.close();
            } catch (IOException unused) {
                Log.m32761c("DownloadManager", "Failed to load downloads.");
            }
            for (int i3 = 0; i3 < this.f42356f.size(); i3++) {
                ArrayList arrayList2 = this.f42356f;
                arrayList2.set(i3, m35703e((Download) arrayList2.get(i3), 5, 0));
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                this.f42356f.add(m35703e((Download) arrayList.get(i4), 5, 0));
            }
            Collections.sort(this.f42356f, new C2897b());
            try {
                this.f42353c.mo35659f();
            } catch (IOException e3) {
                Log.m32762d("DownloadManager", "Failed to update index.", e3);
            }
            ArrayList arrayList3 = new ArrayList(this.f42356f);
            for (int i5 = 0; i5 < this.f42356f.size(); i5++) {
                this.f42355e.obtainMessage(2, new DownloadUpdate((Download) this.f42356f.get(i5), false, arrayList3, null)).sendToTarget();
            }
            m35697B();
        }

        /* JADX INFO: renamed from: q */
        private void m35715q(String str) {
            Download downloadM35704f = m35704f(str, true);
            if (downloadM35704f != null) {
                m35712n(downloadM35704f, 5, 0);
                m35697B();
            } else {
                Log.m32761c("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        /* JADX INFO: renamed from: r */
        private void m35716r(boolean z2) {
            this.f42359i = z2;
            m35697B();
        }

        /* JADX INFO: renamed from: s */
        private void m35717s(int i3) {
            this.f42360j = i3;
            m35697B();
        }

        /* JADX INFO: renamed from: t */
        private void m35718t(int i3) {
            this.f42361k = i3;
        }

        /* JADX INFO: renamed from: u */
        private void m35719u(int i3) {
            this.f42358h = i3;
            m35697B();
        }

        /* JADX INFO: renamed from: v */
        private void m35720v(Download download, int i3) {
            if (i3 == 0) {
                if (download.f42318b == 1) {
                    m35712n(download, 0, 0);
                }
            } else if (i3 != download.f42322f) {
                int i4 = download.f42318b;
                if (i4 == 0 || i4 == 2) {
                    i4 = 1;
                }
                m35711m(new Download(download.f42317a, i4, download.f42319c, System.currentTimeMillis(), download.f42321e, i3, 0, download.f42324h));
            }
        }

        /* JADX INFO: renamed from: w */
        private void m35721w(String str, int i3) {
            if (str == null) {
                for (int i4 = 0; i4 < this.f42356f.size(); i4++) {
                    m35720v((Download) this.f42356f.get(i4), i3);
                }
                try {
                    this.f42353c.mo35658e(i3);
                } catch (IOException e3) {
                    Log.m32762d("DownloadManager", "Failed to set manual stop reason", e3);
                }
            } else {
                Download downloadM35704f = m35704f(str, false);
                if (downloadM35704f != null) {
                    m35720v(downloadM35704f, i3);
                } else {
                    try {
                        this.f42353c.mo35654a(str, i3);
                    } catch (IOException e4) {
                        Log.m32762d("DownloadManager", "Failed to set manual stop reason: " + str, e4);
                    }
                }
            }
            m35697B();
        }

        /* JADX INFO: renamed from: x */
        private void m35722x(Task task, Download download, int i3) {
            Assertions.m32646g(!task.f42367f);
            if (!m35701c() || i3 >= this.f42360j) {
                m35712n(download, 0, 0);
                task.m35734f(false);
            }
        }

        /* JADX INFO: renamed from: y */
        private Task m35723y(Task task, Download download) {
            if (task != null) {
                Assertions.m32646g(!task.f42367f);
                task.m35734f(false);
                return task;
            }
            if (!m35701c() || this.f42362l >= this.f42360j) {
                return null;
            }
            Download downloadM35712n = m35712n(download, 2, 0);
            Task task2 = new Task(downloadM35712n.f42317a, this.f42354d.mo35666a(downloadM35712n.f42317a), downloadM35712n.f42324h, false, this.f42361k, this);
            this.f42357g.put(downloadM35712n.f42317a.f42375b, task2);
            int i3 = this.f42362l;
            this.f42362l = i3 + 1;
            if (i3 == 0) {
                sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            task2.start();
            return task2;
        }

        /* JADX INFO: renamed from: z */
        private void m35724z(Task task, Download download) {
            if (task != null) {
                if (task.f42367f) {
                    return;
                }
                task.m35734f(false);
            } else {
                if (this.f42363m) {
                    return;
                }
                Task task2 = new Task(download.f42317a, this.f42354d.mo35666a(download.f42317a), download.f42324h, true, this.f42361k, this);
                this.f42357g.put(download.f42317a.f42375b, task2);
                this.f42363m = true;
                task2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = 0;
            switch (message.what) {
                case 0:
                    m35706h(message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 1:
                    m35716r(message.arg1 != 0);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 2:
                    m35719u(message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 3:
                    m35721w((String) message.obj, message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 4:
                    m35717s(message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 5:
                    m35718t(message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 6:
                    m35700b((DownloadRequest) message.obj, message.arg1);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 7:
                    m35715q((String) message.obj);
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 8:
                    m35714p();
                    i3 = 1;
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 9:
                    m35710l((Task) message.obj);
                    this.f42355e.obtainMessage(1, i3, this.f42357g.size()).sendToTarget();
                    return;
                case 10:
                    m35707i((Task) message.obj, Util.m33007k1(message.arg1, message.arg2));
                    return;
                case 11:
                    m35698C();
                    return;
                case 12:
                    m35713o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo35725a(DownloadManager downloadManager, boolean z2);

        /* JADX INFO: renamed from: b */
        void mo35726b(DownloadManager downloadManager, boolean z2);

        /* JADX INFO: renamed from: c */
        void mo35727c(DownloadManager downloadManager, Requirements requirements, int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class Task extends Thread implements Downloader.ProgressListener {

        /* JADX INFO: renamed from: b */
        private final DownloadRequest f42364b;

        /* JADX INFO: renamed from: c */
        private final Downloader f42365c;

        /* JADX INFO: renamed from: d */
        private final DownloadProgress f42366d;

        /* JADX INFO: renamed from: f */
        private final boolean f42367f;

        /* JADX INFO: renamed from: g */
        private final int f42368g;

        /* JADX INFO: renamed from: h */
        private volatile InternalHandler f42369h;

        /* JADX INFO: renamed from: i */
        private volatile boolean f42370i;

        /* JADX INFO: renamed from: j */
        private Exception f42371j;

        /* JADX INFO: renamed from: k */
        private long f42372k;

        private Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z2, int i3, InternalHandler internalHandler) {
            this.f42364b = downloadRequest;
            this.f42365c = downloader;
            this.f42366d = downloadProgress;
            this.f42367f = z2;
            this.f42368g = i3;
            this.f42369h = internalHandler;
            this.f42372k = -1L;
        }

        /* JADX INFO: renamed from: g */
        private static int m35732g(int i3) {
            return Math.min((i3 - 1) * 1000, 5000);
        }

        @Override // androidx.media3.exoplayer.offline.Downloader.ProgressListener
        /* JADX INFO: renamed from: a */
        public void mo35733a(long j3, long j4, float f3) {
            this.f42366d.f42373a = j4;
            this.f42366d.f42374b = f3;
            if (j3 != this.f42372k) {
                this.f42372k = j3;
                InternalHandler internalHandler = this.f42369h;
                if (internalHandler != null) {
                    internalHandler.obtainMessage(10, (int) (j3 >> 32), (int) j3, this).sendToTarget();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m35734f(boolean z2) {
            if (z2) {
                this.f42369h = null;
            }
            if (this.f42370i) {
                return;
            }
            this.f42370i = true;
            this.f42365c.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f42367f) {
                    this.f42365c.remove();
                } else {
                    long j3 = -1;
                    int i3 = 0;
                    while (!this.f42370i) {
                        try {
                            this.f42365c.mo35772a(this);
                            break;
                        } catch (IOException e3) {
                            if (!this.f42370i) {
                                long j4 = this.f42366d.f42373a;
                                if (j4 != j3) {
                                    j3 = j4;
                                    i3 = 0;
                                }
                                i3++;
                                if (i3 > this.f42368g) {
                                    throw e3;
                                }
                                Thread.sleep(m35732g(i3));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e4) {
                this.f42371j = e4;
            }
            InternalHandler internalHandler = this.f42369h;
            if (internalHandler != null) {
                internalHandler.obtainMessage(9, this).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    static Download m35676j(Download download, DownloadRequest downloadRequest, int i3, long j3) {
        int i4;
        int i5 = download.f42318b;
        long j4 = (i5 == 5 || download.m35669c()) ? j3 : download.f42319c;
        if (i5 == 5 || i5 == 7) {
            i4 = 7;
        } else {
            i4 = i3 != 0 ? 1 : 0;
        }
        return new Download(download.f42317a.m35736a(downloadRequest), i4, j4, j3, -1L, i3, 0);
    }

    /* JADX INFO: renamed from: k */
    private void m35677k() {
        Iterator it = this.f42338d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo35725a(this, this.f42344j);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m35678l(RequirementsWatcher requirementsWatcher, int i3) {
        Requirements requirementsM35840f = requirementsWatcher.m35840f();
        if (this.f42343i != i3) {
            this.f42343i = i3;
            this.f42339e++;
            this.f42336b.obtainMessage(2, i3, 0).sendToTarget();
        }
        boolean zM35680t = m35680t();
        Iterator it = this.f42338d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo35727c(this, requirementsM35840f, i3);
        }
        if (zM35680t) {
            m35677k();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m35679q(boolean z2) {
        if (this.f42342h == z2) {
            return;
        }
        this.f42342h = z2;
        this.f42339e++;
        this.f42336b.obtainMessage(1, z2 ? 1 : 0, 0).sendToTarget();
        boolean zM35680t = m35680t();
        Iterator it = this.f42338d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo35726b(this, z2);
        }
        if (zM35680t) {
            m35677k();
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m35680t() {
        boolean z2;
        if (!this.f42342h && this.f42343i != 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f42345k.size()) {
                    z2 = false;
                    break;
                }
                if (((Download) this.f42345k.get(i3)).f42318b == 0) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = this.f42344j != z2;
        this.f42344j = z2;
        return z3;
    }

    /* JADX INFO: renamed from: a */
    public void m35681a(DownloadRequest downloadRequest, int i3) {
        this.f42339e++;
        this.f42336b.obtainMessage(6, i3, 0, downloadRequest).sendToTarget();
    }

    /* JADX INFO: renamed from: b */
    public void m35682b(Listener listener) {
        Assertions.m32644e(listener);
        this.f42338d.add(listener);
    }

    /* JADX INFO: renamed from: c */
    public List m35683c() {
        return this.f42345k;
    }

    /* JADX INFO: renamed from: d */
    public boolean m35684d() {
        return this.f42342h;
    }

    /* JADX INFO: renamed from: e */
    public int m35685e() {
        return this.f42343i;
    }

    /* JADX INFO: renamed from: f */
    public Requirements m35686f() {
        return this.f42346l.m35840f();
    }

    /* JADX INFO: renamed from: g */
    public boolean m35687g() {
        return this.f42340f == 0 && this.f42339e == 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m35688h() {
        return this.f42341g;
    }

    /* JADX INFO: renamed from: i */
    public boolean m35689i() {
        return this.f42344j;
    }

    /* JADX INFO: renamed from: m */
    public void m35690m() {
        m35679q(true);
    }

    /* JADX INFO: renamed from: n */
    public void m35691n() {
        this.f42339e++;
        this.f42336b.obtainMessage(8).sendToTarget();
    }

    /* JADX INFO: renamed from: o */
    public void m35692o(String str) {
        this.f42339e++;
        this.f42336b.obtainMessage(7, str).sendToTarget();
    }

    /* JADX INFO: renamed from: p */
    public void m35693p() {
        m35679q(false);
    }

    /* JADX INFO: renamed from: r */
    public void m35694r(Requirements requirements) {
        if (requirements.equals(this.f42346l.m35840f())) {
            return;
        }
        this.f42346l.m35842j();
        RequirementsWatcher requirementsWatcher = new RequirementsWatcher(this.f42335a, this.f42337c, requirements);
        this.f42346l = requirementsWatcher;
        m35678l(this.f42346l, requirementsWatcher.m35841i());
    }

    /* JADX INFO: renamed from: s */
    public void m35695s(String str, int i3) {
        this.f42339e++;
        this.f42336b.obtainMessage(3, i3, 0, str).sendToTarget();
    }
}
