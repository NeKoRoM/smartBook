package androidx.recyclerview.widget;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class C33171 implements ThreadUtil.MainThreadCallback<Object> {

        /* JADX INFO: renamed from: a */
        final MessageQueue f46742a;

        /* JADX INFO: renamed from: b */
        private final Handler f46743b;

        /* JADX INFO: renamed from: c */
        private Runnable f46744c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ThreadUtil.MainThreadCallback f46745d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        class AnonymousClass1 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C33171 f46746b;

            @Override // java.lang.Runnable
            public void run() {
                SyncQueueItem syncQueueItemM39948a = this.f46746b.f46742a.m39948a();
                while (syncQueueItemM39948a != null) {
                    int i3 = syncQueueItemM39948a.f46758b;
                    if (i3 == 1) {
                        this.f46746b.f46745d.mo39603a(syncQueueItemM39948a.f46759c, syncQueueItemM39948a.f46760d);
                    } else if (i3 == 2) {
                        this.f46746b.f46745d.mo39605c(syncQueueItemM39948a.f46759c, (TileList.Tile) syncQueueItemM39948a.f46764h);
                    } else if (i3 != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + syncQueueItemM39948a.f46758b);
                    } else {
                        this.f46746b.f46745d.mo39604b(syncQueueItemM39948a.f46759c, syncQueueItemM39948a.f46760d);
                    }
                    syncQueueItemM39948a = this.f46746b.f46742a.m39948a();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m39944d(SyncQueueItem syncQueueItem) {
            this.f46742a.m39950c(syncQueueItem);
            this.f46743b.post(this.f46744c);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: a */
        public void mo39603a(int i3, int i4) {
            m39944d(SyncQueueItem.m39952a(1, i3, i4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: b */
        public void mo39604b(int i3, int i4) {
            m39944d(SyncQueueItem.m39952a(3, i3, i4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: c */
        public void mo39605c(int i3, TileList.Tile tile) {
            m39944d(SyncQueueItem.m39954c(2, i3, tile));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2 */
    /* JADX INFO: loaded from: classes10.dex */
    class C33182 implements ThreadUtil.BackgroundCallback<Object> {

        /* JADX INFO: renamed from: a */
        final MessageQueue f46747a;

        /* JADX INFO: renamed from: b */
        private final Executor f46748b;

        /* JADX INFO: renamed from: c */
        AtomicBoolean f46749c;

        /* JADX INFO: renamed from: d */
        private Runnable f46750d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ThreadUtil.BackgroundCallback f46751e;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        class AnonymousClass1 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C33182 f46752b;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    SyncQueueItem syncQueueItemM39948a = this.f46752b.f46747a.m39948a();
                    if (syncQueueItemM39948a == null) {
                        this.f46752b.f46749c.set(false);
                        return;
                    }
                    int i3 = syncQueueItemM39948a.f46758b;
                    if (i3 == 1) {
                        this.f46752b.f46747a.m39949b(1);
                        this.f46752b.f46751e.mo39615c(syncQueueItemM39948a.f46759c);
                    } else if (i3 == 2) {
                        this.f46752b.f46747a.m39949b(2);
                        this.f46752b.f46747a.m39949b(3);
                        this.f46752b.f46751e.mo39613a(syncQueueItemM39948a.f46759c, syncQueueItemM39948a.f46760d, syncQueueItemM39948a.f46761e, syncQueueItemM39948a.f46762f, syncQueueItemM39948a.f46763g);
                    } else if (i3 == 3) {
                        this.f46752b.f46751e.mo39614b(syncQueueItemM39948a.f46759c, syncQueueItemM39948a.f46760d);
                    } else if (i3 != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + syncQueueItemM39948a.f46758b);
                    } else {
                        this.f46752b.f46751e.mo39616d((TileList.Tile) syncQueueItemM39948a.f46764h);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m39945e() {
            if (this.f46749c.compareAndSet(false, true)) {
                this.f46748b.execute(this.f46750d);
            }
        }

        /* JADX INFO: renamed from: f */
        private void m39946f(SyncQueueItem syncQueueItem) {
            this.f46747a.m39950c(syncQueueItem);
            m39945e();
        }

        /* JADX INFO: renamed from: g */
        private void m39947g(SyncQueueItem syncQueueItem) {
            this.f46747a.m39951d(syncQueueItem);
            m39945e();
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: a */
        public void mo39613a(int i3, int i4, int i5, int i6, int i7) {
            m39947g(SyncQueueItem.m39953b(2, i3, i4, i5, i6, i7, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: b */
        public void mo39614b(int i3, int i4) {
            m39946f(SyncQueueItem.m39952a(3, i3, i4));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: c */
        public void mo39615c(int i3) {
            m39947g(SyncQueueItem.m39954c(1, i3, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: d */
        public void mo39616d(TileList.Tile tile) {
            m39946f(SyncQueueItem.m39954c(4, 0, tile));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class MessageQueue {

        /* JADX INFO: renamed from: a */
        private SyncQueueItem f46753a;

        /* JADX INFO: renamed from: b */
        private final Object f46754b;

        /* JADX INFO: renamed from: a */
        SyncQueueItem m39948a() {
            synchronized (this.f46754b) {
                try {
                    SyncQueueItem syncQueueItem = this.f46753a;
                    if (syncQueueItem == null) {
                        return null;
                    }
                    this.f46753a = syncQueueItem.f46757a;
                    return syncQueueItem;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m39949b(int i3) {
            SyncQueueItem syncQueueItem;
            synchronized (this.f46754b) {
                while (true) {
                    try {
                        syncQueueItem = this.f46753a;
                        if (syncQueueItem == null || syncQueueItem.f46758b != i3) {
                            break;
                        }
                        this.f46753a = syncQueueItem.f46757a;
                        syncQueueItem.m39955d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (syncQueueItem != null) {
                    SyncQueueItem syncQueueItem2 = syncQueueItem.f46757a;
                    while (syncQueueItem2 != null) {
                        SyncQueueItem syncQueueItem3 = syncQueueItem2.f46757a;
                        if (syncQueueItem2.f46758b == i3) {
                            syncQueueItem.f46757a = syncQueueItem3;
                            syncQueueItem2.m39955d();
                        } else {
                            syncQueueItem = syncQueueItem2;
                        }
                        syncQueueItem2 = syncQueueItem3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m39950c(SyncQueueItem syncQueueItem) {
            synchronized (this.f46754b) {
                try {
                    SyncQueueItem syncQueueItem2 = this.f46753a;
                    if (syncQueueItem2 == null) {
                        this.f46753a = syncQueueItem;
                        return;
                    }
                    while (true) {
                        SyncQueueItem syncQueueItem3 = syncQueueItem2.f46757a;
                        if (syncQueueItem3 == null) {
                            syncQueueItem2.f46757a = syncQueueItem;
                            return;
                        }
                        syncQueueItem2 = syncQueueItem3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m39951d(SyncQueueItem syncQueueItem) {
            synchronized (this.f46754b) {
                syncQueueItem.f46757a = this.f46753a;
                this.f46753a = syncQueueItem;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class SyncQueueItem {

        /* JADX INFO: renamed from: i */
        private static SyncQueueItem f46755i;

        /* JADX INFO: renamed from: j */
        private static final Object f46756j = new Object();

        /* JADX INFO: renamed from: a */
        SyncQueueItem f46757a;

        /* JADX INFO: renamed from: b */
        public int f46758b;

        /* JADX INFO: renamed from: c */
        public int f46759c;

        /* JADX INFO: renamed from: d */
        public int f46760d;

        /* JADX INFO: renamed from: e */
        public int f46761e;

        /* JADX INFO: renamed from: f */
        public int f46762f;

        /* JADX INFO: renamed from: g */
        public int f46763g;

        /* JADX INFO: renamed from: h */
        public Object f46764h;

        SyncQueueItem() {
        }

        /* JADX INFO: renamed from: a */
        static SyncQueueItem m39952a(int i3, int i4, int i5) {
            return m39953b(i3, i4, i5, 0, 0, 0, null);
        }

        /* JADX INFO: renamed from: b */
        static SyncQueueItem m39953b(int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
            SyncQueueItem syncQueueItem;
            synchronized (f46756j) {
                try {
                    syncQueueItem = f46755i;
                    if (syncQueueItem == null) {
                        syncQueueItem = new SyncQueueItem();
                    } else {
                        f46755i = syncQueueItem.f46757a;
                        syncQueueItem.f46757a = null;
                    }
                    syncQueueItem.f46758b = i3;
                    syncQueueItem.f46759c = i4;
                    syncQueueItem.f46760d = i5;
                    syncQueueItem.f46761e = i6;
                    syncQueueItem.f46762f = i7;
                    syncQueueItem.f46763g = i8;
                    syncQueueItem.f46764h = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return syncQueueItem;
        }

        /* JADX INFO: renamed from: c */
        static SyncQueueItem m39954c(int i3, int i4, Object obj) {
            return m39953b(i3, i4, 0, 0, 0, 0, obj);
        }

        /* JADX INFO: renamed from: d */
        void m39955d() {
            this.f46757a = null;
            this.f46763g = 0;
            this.f46762f = 0;
            this.f46761e = 0;
            this.f46760d = 0;
            this.f46759c = 0;
            this.f46758b = 0;
            this.f46764h = null;
            synchronized (f46756j) {
                try {
                    SyncQueueItem syncQueueItem = f46755i;
                    if (syncQueueItem != null) {
                        this.f46757a = syncQueueItem;
                    }
                    f46755i = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
