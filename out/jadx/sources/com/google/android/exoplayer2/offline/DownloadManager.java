package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DownloadManager {

    /* JADX INFO: renamed from: m */
    public static final Requirements f76724m = new Requirements(1);

    /* JADX INFO: renamed from: a */
    private final Context f76725a;

    /* JADX INFO: renamed from: b */
    private final InternalHandler f76726b;

    /* JADX INFO: renamed from: c */
    private final RequirementsWatcher.Listener f76727c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArraySet f76728d;

    /* JADX INFO: renamed from: e */
    private int f76729e;

    /* JADX INFO: renamed from: f */
    private int f76730f;

    /* JADX INFO: renamed from: g */
    private boolean f76731g;

    /* JADX INFO: renamed from: h */
    private boolean f76732h;

    /* JADX INFO: renamed from: i */
    private int f76733i;

    /* JADX INFO: renamed from: j */
    private boolean f76734j;

    /* JADX INFO: renamed from: k */
    private List f76735k;

    /* JADX INFO: renamed from: l */
    private RequirementsWatcher f76736l;

    private static final class DownloadUpdate {

        /* JADX INFO: renamed from: a */
        public final Download f76737a;

        /* JADX INFO: renamed from: b */
        public final boolean f76738b;

        /* JADX INFO: renamed from: c */
        public final List f76739c;

        /* JADX INFO: renamed from: d */
        public final Exception f76740d;

        public DownloadUpdate(Download download, boolean z2, List list, Exception exc) {
            this.f76737a = download;
            this.f76738b = z2;
            this.f76739c = list;
            this.f76740d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    static final class InternalHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f76741a;

        /* JADX INFO: renamed from: b */
        private final HandlerThread f76742b;

        /* JADX INFO: renamed from: c */
        private final WritableDownloadIndex f76743c;

        /* JADX INFO: renamed from: d */
        private final DownloaderFactory f76744d;

        /* JADX INFO: renamed from: e */
        private final Handler f76745e;

        /* JADX INFO: renamed from: f */
        private final ArrayList f76746f;

        /* JADX INFO: renamed from: g */
        private final HashMap f76747g;

        /* JADX INFO: renamed from: h */
        private int f76748h;

        /* JADX INFO: renamed from: i */
        private boolean f76749i;

        /* JADX INFO: renamed from: j */
        private int f76750j;

        /* JADX INFO: renamed from: k */
        private int f76751k;

        /* JADX INFO: renamed from: l */
        private int f76752l;

        /* JADX INFO: renamed from: m */
        private boolean f76753m;

        /* JADX INFO: renamed from: A */
        private void m70495A(Task task) {
            if (task != null) {
                Assertions.m73588g(!task.f76757f);
                task.m70533f(false);
            }
        }

        /* JADX INFO: renamed from: B */
        private void m70496B() {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f76746f.size(); i4++) {
                Download download = (Download) this.f76746f.get(i4);
                Task taskM70522y = (Task) this.f76747g.get(download.f76707a.f76765b);
                int i5 = download.f76708b;
                if (i5 == 0) {
                    taskM70522y = m70522y(taskM70522y, download);
                } else if (i5 == 1) {
                    m70495A(taskM70522y);
                } else if (i5 == 2) {
                    Assertions.m73586e(taskM70522y);
                    m70521x(taskM70522y, download, i3);
                } else {
                    if (i5 != 5 && i5 != 7) {
                        throw new IllegalStateException();
                    }
                    m70523z(taskM70522y, download);
                }
                if (taskM70522y != null && !taskM70522y.f76757f) {
                    i3++;
                }
            }
        }

        /* JADX INFO: renamed from: C */
        private void m70497C() {
            for (int i3 = 0; i3 < this.f76746f.size(); i3++) {
                Download download = (Download) this.f76746f.get(i3);
                if (download.f76708b == 2) {
                    try {
                        this.f76743c.mo70461h(download);
                    } catch (IOException e3) {
                        Log.m73737d("DownloadManager", "Failed to update index.", e3);
                    }
                }
            }
            sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }

        /* JADX INFO: renamed from: b */
        private void m70499b(DownloadRequest downloadRequest, int i3) {
            Download downloadM70503f = m70503f(downloadRequest.f76765b, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (downloadM70503f != null) {
                m70510m(DownloadManager.m70475j(downloadM70503f, downloadRequest, i3, jCurrentTimeMillis));
            } else {
                m70510m(new Download(downloadRequest, i3 != 0 ? 1 : 0, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i3, 0));
            }
            m70496B();
        }

        /* JADX INFO: renamed from: c */
        private boolean m70500c() {
            return !this.f76749i && this.f76748h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static int m70501d(Download download, Download download2) {
            return Util.m74046o(download.f76709c, download2.f76709c);
        }

        /* JADX INFO: renamed from: e */
        private static Download m70502e(Download download, int i3, int i4) {
            return new Download(download.f76707a, i3, download.f76709c, System.currentTimeMillis(), download.f76711e, i4, 0, download.f76714h);
        }

        /* JADX INFO: renamed from: f */
        private Download m70503f(String str, boolean z2) {
            int iM70504g = m70504g(str);
            if (iM70504g != -1) {
                return (Download) this.f76746f.get(iM70504g);
            }
            if (!z2) {
                return null;
            }
            try {
                return this.f76743c.mo70457d(str);
            } catch (IOException e3) {
                Log.m73737d("DownloadManager", "Failed to load download: " + str, e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: g */
        private int m70504g(String str) {
            for (int i3 = 0; i3 < this.f76746f.size(); i3++) {
                if (((Download) this.f76746f.get(i3)).f76707a.f76765b.equals(str)) {
                    return i3;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: h */
        private void m70505h(int i3) {
            this.f76748h = i3;
            DownloadCursor downloadCursorMo70456c = null;
            try {
                try {
                    this.f76743c.mo70460g();
                    downloadCursorMo70456c = this.f76743c.mo70456c(0, 1, 2, 5, 7);
                    while (downloadCursorMo70456c.moveToNext()) {
                        this.f76746f.add(downloadCursorMo70456c.mo70462G());
                    }
                } catch (IOException e3) {
                    Log.m73737d("DownloadManager", "Failed to load index.", e3);
                    this.f76746f.clear();
                }
                Util.m74044n(downloadCursorMo70456c);
                this.f76745e.obtainMessage(0, new ArrayList(this.f76746f)).sendToTarget();
                m70496B();
            } catch (Throwable th) {
                Util.m74044n(downloadCursorMo70456c);
                throw th;
            }
        }

        /* JADX INFO: renamed from: i */
        private void m70506i(Task task, long j3) {
            Download download = (Download) Assertions.m73586e(m70503f(task.f76754b.f76765b, false));
            if (j3 == download.f76711e || j3 == -1) {
                return;
            }
            m70510m(new Download(download.f76707a, download.f76708b, download.f76709c, System.currentTimeMillis(), j3, download.f76712f, download.f76713g, download.f76714h));
        }

        /* JADX INFO: renamed from: j */
        private void m70507j(Download download, Exception exc) {
            Download download2 = new Download(download.f76707a, exc == null ? 3 : 4, download.f76709c, System.currentTimeMillis(), download.f76711e, download.f76712f, exc == null ? 0 : 1, download.f76714h);
            this.f76746f.remove(m70504g(download2.f76707a.f76765b));
            try {
                this.f76743c.mo70461h(download2);
            } catch (IOException e3) {
                Log.m73737d("DownloadManager", "Failed to update index.", e3);
            }
            this.f76745e.obtainMessage(2, new DownloadUpdate(download2, false, new ArrayList(this.f76746f), exc)).sendToTarget();
        }

        /* JADX INFO: renamed from: k */
        private void m70508k(Download download) {
            if (download.f76708b == 7) {
                int i3 = download.f76712f;
                m70511n(download, i3 == 0 ? 0 : 1, i3);
                m70496B();
            } else {
                this.f76746f.remove(m70504g(download.f76707a.f76765b));
                try {
                    this.f76743c.mo70455b(download.f76707a.f76765b);
                } catch (IOException unused) {
                    Log.m73736c("DownloadManager", "Failed to remove from database");
                }
                this.f76745e.obtainMessage(2, new DownloadUpdate(download, true, new ArrayList(this.f76746f), null)).sendToTarget();
            }
        }

        /* JADX INFO: renamed from: l */
        private void m70509l(Task task) {
            String str = task.f76754b.f76765b;
            this.f76747g.remove(str);
            boolean z2 = task.f76757f;
            if (z2) {
                this.f76753m = false;
            } else {
                int i3 = this.f76752l - 1;
                this.f76752l = i3;
                if (i3 == 0) {
                    removeMessages(11);
                }
            }
            if (task.f76760i) {
                m70496B();
                return;
            }
            Exception exc = task.f76761j;
            if (exc != null) {
                Log.m73737d("DownloadManager", "Task failed: " + task.f76754b + ", " + z2, exc);
            }
            Download download = (Download) Assertions.m73586e(m70503f(str, false));
            int i4 = download.f76708b;
            if (i4 == 2) {
                Assertions.m73588g(!z2);
                m70507j(download, exc);
            } else {
                if (i4 != 5 && i4 != 7) {
                    throw new IllegalStateException();
                }
                Assertions.m73588g(z2);
                m70508k(download);
            }
            m70496B();
        }

        /* JADX INFO: renamed from: m */
        private Download m70510m(Download download) {
            int i3 = download.f76708b;
            Assertions.m73588g((i3 == 3 || i3 == 4) ? false : true);
            int iM70504g = m70504g(download.f76707a.f76765b);
            if (iM70504g == -1) {
                this.f76746f.add(download);
                Collections.sort(this.f76746f, new C10004b());
            } else {
                boolean z2 = download.f76709c != ((Download) this.f76746f.get(iM70504g)).f76709c;
                this.f76746f.set(iM70504g, download);
                if (z2) {
                    Collections.sort(this.f76746f, new C10004b());
                }
            }
            try {
                this.f76743c.mo70461h(download);
            } catch (IOException e3) {
                Log.m73737d("DownloadManager", "Failed to update index.", e3);
            }
            this.f76745e.obtainMessage(2, new DownloadUpdate(download, false, new ArrayList(this.f76746f), null)).sendToTarget();
            return download;
        }

        /* JADX INFO: renamed from: n */
        private Download m70511n(Download download, int i3, int i4) {
            Assertions.m73588g((i3 == 3 || i3 == 4) ? false : true);
            return m70510m(m70502e(download, i3, i4));
        }

        /* JADX INFO: renamed from: o */
        private void m70512o() {
            Iterator it = this.f76747g.values().iterator();
            while (it.hasNext()) {
                ((Task) it.next()).m70533f(true);
            }
            try {
                this.f76743c.mo70460g();
            } catch (IOException e3) {
                Log.m73737d("DownloadManager", "Failed to update index.", e3);
            }
            this.f76746f.clear();
            this.f76742b.quit();
            synchronized (this) {
                this.f76741a = true;
                notifyAll();
            }
        }

        /* JADX INFO: renamed from: p */
        private void m70513p() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor downloadCursorMo70456c = this.f76743c.mo70456c(3, 4);
                while (downloadCursorMo70456c.moveToNext()) {
                    try {
                        arrayList.add(downloadCursorMo70456c.mo70462G());
                    } catch (Throwable th) {
                        if (downloadCursorMo70456c != null) {
                            try {
                                downloadCursorMo70456c.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                downloadCursorMo70456c.close();
            } catch (IOException unused) {
                Log.m73736c("DownloadManager", "Failed to load downloads.");
            }
            for (int i3 = 0; i3 < this.f76746f.size(); i3++) {
                ArrayList arrayList2 = this.f76746f;
                arrayList2.set(i3, m70502e((Download) arrayList2.get(i3), 5, 0));
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                this.f76746f.add(m70502e((Download) arrayList.get(i4), 5, 0));
            }
            Collections.sort(this.f76746f, new C10004b());
            try {
                this.f76743c.mo70459f();
            } catch (IOException e3) {
                Log.m73737d("DownloadManager", "Failed to update index.", e3);
            }
            ArrayList arrayList3 = new ArrayList(this.f76746f);
            for (int i5 = 0; i5 < this.f76746f.size(); i5++) {
                this.f76745e.obtainMessage(2, new DownloadUpdate((Download) this.f76746f.get(i5), false, arrayList3, null)).sendToTarget();
            }
            m70496B();
        }

        /* JADX INFO: renamed from: q */
        private void m70514q(String str) {
            Download downloadM70503f = m70503f(str, true);
            if (downloadM70503f != null) {
                m70511n(downloadM70503f, 5, 0);
                m70496B();
            } else {
                Log.m73736c("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        /* JADX INFO: renamed from: r */
        private void m70515r(boolean z2) {
            this.f76749i = z2;
            m70496B();
        }

        /* JADX INFO: renamed from: s */
        private void m70516s(int i3) {
            this.f76750j = i3;
            m70496B();
        }

        /* JADX INFO: renamed from: t */
        private void m70517t(int i3) {
            this.f76751k = i3;
        }

        /* JADX INFO: renamed from: u */
        private void m70518u(int i3) {
            this.f76748h = i3;
            m70496B();
        }

        /* JADX INFO: renamed from: v */
        private void m70519v(Download download, int i3) {
            if (i3 == 0) {
                if (download.f76708b == 1) {
                    m70511n(download, 0, 0);
                }
            } else if (i3 != download.f76712f) {
                int i4 = download.f76708b;
                if (i4 == 0 || i4 == 2) {
                    i4 = 1;
                }
                m70510m(new Download(download.f76707a, i4, download.f76709c, System.currentTimeMillis(), download.f76711e, i3, 0, download.f76714h));
            }
        }

        /* JADX INFO: renamed from: w */
        private void m70520w(String str, int i3) {
            if (str == null) {
                for (int i4 = 0; i4 < this.f76746f.size(); i4++) {
                    m70519v((Download) this.f76746f.get(i4), i3);
                }
                try {
                    this.f76743c.mo70458e(i3);
                } catch (IOException e3) {
                    Log.m73737d("DownloadManager", "Failed to set manual stop reason", e3);
                }
            } else {
                Download downloadM70503f = m70503f(str, false);
                if (downloadM70503f != null) {
                    m70519v(downloadM70503f, i3);
                } else {
                    try {
                        this.f76743c.mo70454a(str, i3);
                    } catch (IOException e4) {
                        Log.m73737d("DownloadManager", "Failed to set manual stop reason: " + str, e4);
                    }
                }
            }
            m70496B();
        }

        /* JADX INFO: renamed from: x */
        private void m70521x(Task task, Download download, int i3) {
            Assertions.m73588g(!task.f76757f);
            if (!m70500c() || i3 >= this.f76750j) {
                m70511n(download, 0, 0);
                task.m70533f(false);
            }
        }

        /* JADX INFO: renamed from: y */
        private Task m70522y(Task task, Download download) {
            if (task != null) {
                Assertions.m73588g(!task.f76757f);
                task.m70533f(false);
                return task;
            }
            if (!m70500c() || this.f76752l >= this.f76750j) {
                return null;
            }
            Download downloadM70511n = m70511n(download, 2, 0);
            Task task2 = new Task(downloadM70511n.f76707a, this.f76744d.mo70466a(downloadM70511n.f76707a), downloadM70511n.f76714h, false, this.f76751k, this);
            this.f76747g.put(downloadM70511n.f76707a.f76765b, task2);
            int i3 = this.f76752l;
            this.f76752l = i3 + 1;
            if (i3 == 0) {
                sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            task2.start();
            return task2;
        }

        /* JADX INFO: renamed from: z */
        private void m70523z(Task task, Download download) {
            if (task != null) {
                if (task.f76757f) {
                    return;
                }
                task.m70533f(false);
            } else {
                if (this.f76753m) {
                    return;
                }
                Task task2 = new Task(download.f76707a, this.f76744d.mo70466a(download.f76707a), download.f76714h, true, this.f76751k, this);
                this.f76747g.put(download.f76707a.f76765b, task2);
                this.f76753m = true;
                task2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = 0;
            switch (message.what) {
                case 0:
                    m70505h(message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 1:
                    m70515r(message.arg1 != 0);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 2:
                    m70518u(message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 3:
                    m70520w((String) message.obj, message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 4:
                    m70516s(message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 5:
                    m70517t(message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 6:
                    m70499b((DownloadRequest) message.obj, message.arg1);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 7:
                    m70514q((String) message.obj);
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 8:
                    m70513p();
                    i3 = 1;
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 9:
                    m70509l((Task) message.obj);
                    this.f76745e.obtainMessage(1, i3, this.f76747g.size()).sendToTarget();
                    return;
                case 10:
                    m70506i((Task) message.obj, Util.m74023e1(message.arg1, message.arg2));
                    return;
                case 11:
                    m70497C();
                    return;
                case 12:
                    m70512o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo70524a(DownloadManager downloadManager, boolean z2);

        /* JADX INFO: renamed from: b */
        void mo70525b(DownloadManager downloadManager, Requirements requirements, int i3);

        /* JADX INFO: renamed from: c */
        void mo70526c(DownloadManager downloadManager, boolean z2);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class Task extends Thread implements Downloader.ProgressListener {

        /* JADX INFO: renamed from: b */
        private final DownloadRequest f76754b;

        /* JADX INFO: renamed from: c */
        private final Downloader f76755c;

        /* JADX INFO: renamed from: d */
        private final DownloadProgress f76756d;

        /* JADX INFO: renamed from: f */
        private final boolean f76757f;

        /* JADX INFO: renamed from: g */
        private final int f76758g;

        /* JADX INFO: renamed from: h */
        private volatile InternalHandler f76759h;

        /* JADX INFO: renamed from: i */
        private volatile boolean f76760i;

        /* JADX INFO: renamed from: j */
        private Exception f76761j;

        /* JADX INFO: renamed from: k */
        private long f76762k;

        private Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z2, int i3, InternalHandler internalHandler) {
            this.f76754b = downloadRequest;
            this.f76755c = downloader;
            this.f76756d = downloadProgress;
            this.f76757f = z2;
            this.f76758g = i3;
            this.f76759h = internalHandler;
            this.f76762k = -1L;
        }

        /* JADX INFO: renamed from: g */
        private static int m70531g(int i3) {
            return Math.min((i3 - 1) * 1000, 5000);
        }

        @Override // com.google.android.exoplayer2.offline.Downloader.ProgressListener
        /* JADX INFO: renamed from: a */
        public void mo70532a(long j3, long j4, float f3) {
            this.f76756d.f76763a = j4;
            this.f76756d.f76764b = f3;
            if (j3 != this.f76762k) {
                this.f76762k = j3;
                InternalHandler internalHandler = this.f76759h;
                if (internalHandler != null) {
                    internalHandler.obtainMessage(10, (int) (j3 >> 32), (int) j3, this).sendToTarget();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m70533f(boolean z2) {
            if (z2) {
                this.f76759h = null;
            }
            if (this.f76760i) {
                return;
            }
            this.f76760i = true;
            this.f76755c.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f76757f) {
                    this.f76755c.remove();
                } else {
                    long j3 = -1;
                    int i3 = 0;
                    while (!this.f76760i) {
                        try {
                            this.f76755c.mo70570a(this);
                            break;
                        } catch (IOException e3) {
                            if (!this.f76760i) {
                                long j4 = this.f76756d.f76763a;
                                if (j4 != j3) {
                                    j3 = j4;
                                    i3 = 0;
                                }
                                i3++;
                                if (i3 > this.f76758g) {
                                    throw e3;
                                }
                                Thread.sleep(m70531g(i3));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e4) {
                this.f76761j = e4;
            }
            InternalHandler internalHandler = this.f76759h;
            if (internalHandler != null) {
                internalHandler.obtainMessage(9, this).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    static Download m70475j(Download download, DownloadRequest downloadRequest, int i3, long j3) {
        int i4;
        int i5 = download.f76708b;
        long j4 = (i5 == 5 || download.m70469c()) ? j3 : download.f76709c;
        if (i5 == 5 || i5 == 7) {
            i4 = 7;
        } else {
            i4 = i3 != 0 ? 1 : 0;
        }
        return new Download(download.f76707a.m70534a(downloadRequest), i4, j4, j3, -1L, i3, 0);
    }

    /* JADX INFO: renamed from: k */
    private void m70476k() {
        Iterator it = this.f76728d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo70526c(this, this.f76734j);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m70477l(RequirementsWatcher requirementsWatcher, int i3) {
        Requirements requirementsM70637f = requirementsWatcher.m70637f();
        if (this.f76733i != i3) {
            this.f76733i = i3;
            this.f76729e++;
            this.f76726b.obtainMessage(2, i3, 0).sendToTarget();
        }
        boolean zM70479t = m70479t();
        Iterator it = this.f76728d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo70525b(this, requirementsM70637f, i3);
        }
        if (zM70479t) {
            m70476k();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m70478q(boolean z2) {
        if (this.f76732h == z2) {
            return;
        }
        this.f76732h = z2;
        this.f76729e++;
        this.f76726b.obtainMessage(1, z2 ? 1 : 0, 0).sendToTarget();
        boolean zM70479t = m70479t();
        Iterator it = this.f76728d.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo70524a(this, z2);
        }
        if (zM70479t) {
            m70476k();
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m70479t() {
        boolean z2;
        if (!this.f76732h && this.f76733i != 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f76735k.size()) {
                    z2 = false;
                    break;
                }
                if (((Download) this.f76735k.get(i3)).f76708b == 0) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = this.f76734j != z2;
        this.f76734j = z2;
        return z3;
    }

    /* JADX INFO: renamed from: a */
    public void m70480a(DownloadRequest downloadRequest, int i3) {
        this.f76729e++;
        this.f76726b.obtainMessage(6, i3, 0, downloadRequest).sendToTarget();
    }

    /* JADX INFO: renamed from: b */
    public void m70481b(Listener listener) {
        Assertions.m73586e(listener);
        this.f76728d.add(listener);
    }

    /* JADX INFO: renamed from: c */
    public List m70482c() {
        return this.f76735k;
    }

    /* JADX INFO: renamed from: d */
    public boolean m70483d() {
        return this.f76732h;
    }

    /* JADX INFO: renamed from: e */
    public int m70484e() {
        return this.f76733i;
    }

    /* JADX INFO: renamed from: f */
    public Requirements m70485f() {
        return this.f76736l.m70637f();
    }

    /* JADX INFO: renamed from: g */
    public boolean m70486g() {
        return this.f76730f == 0 && this.f76729e == 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m70487h() {
        return this.f76731g;
    }

    /* JADX INFO: renamed from: i */
    public boolean m70488i() {
        return this.f76734j;
    }

    /* JADX INFO: renamed from: m */
    public void m70489m() {
        m70478q(true);
    }

    /* JADX INFO: renamed from: n */
    public void m70490n() {
        this.f76729e++;
        this.f76726b.obtainMessage(8).sendToTarget();
    }

    /* JADX INFO: renamed from: o */
    public void m70491o(String str) {
        this.f76729e++;
        this.f76726b.obtainMessage(7, str).sendToTarget();
    }

    /* JADX INFO: renamed from: p */
    public void m70492p() {
        m70478q(false);
    }

    /* JADX INFO: renamed from: r */
    public void m70493r(Requirements requirements) {
        if (requirements.equals(this.f76736l.m70637f())) {
            return;
        }
        this.f76736l.m70639j();
        RequirementsWatcher requirementsWatcher = new RequirementsWatcher(this.f76725a, this.f76727c, requirements);
        this.f76736l = requirementsWatcher;
        m70477l(this.f76736l, requirementsWatcher.m70638i());
    }

    /* JADX INFO: renamed from: s */
    public void m70494s(String str, int i3) {
        this.f76729e++;
        this.f76726b.obtainMessage(3, i3, 0, str).sendToTarget();
    }
}
