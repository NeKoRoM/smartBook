package com.group_ib.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.group_ib.sdk.f1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C12534f1 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f94228a = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: b */
    public static final a f94229b = new a().m89013a(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static final a f94230c = new a();

    /* JADX INFO: renamed from: com.group_ib.sdk.f1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class a implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        public volatile Handler f94231b = null;

        /* JADX INFO: renamed from: c */
        public final HashMap f94232c = new HashMap();

        /* JADX INFO: renamed from: d */
        public final HashSet f94233d = new HashSet();

        /* JADX INFO: renamed from: f */
        public final HashSet f94234f = new HashSet();

        /* JADX INFO: renamed from: g */
        public int f94235g = 0;

        /* JADX INFO: renamed from: a */
        public final a m89013a(Looper looper) {
            if (looper != null) {
                this.f94232c.clear();
                this.f94233d.clear();
                this.f94234f.clear();
                this.f94231b = new Handler(looper, this);
            } else {
                this.f94231b = null;
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final void m89014b(int i3, b bVar) {
            if (bVar == null) {
                return;
            }
            Handler handler = this.f94231b;
            if (handler == null) {
                C12572n1.m89092f("Dispatcher", "Empty Dispatcher accessed", new Exception());
                return;
            }
            if (Thread.currentThread() != handler.getLooper().getThread()) {
                handler.sendMessage(handler.obtainMessage(1, i3, 0, bVar));
                return;
            }
            if (this.f94235g == i3) {
                this.f94233d.add(bVar);
                this.f94234f.remove(bVar);
                return;
            }
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f94232c.get(Integer.valueOf(i3));
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.f94232c.put(Integer.valueOf(i3), linkedHashSet);
            }
            linkedHashSet.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        public final void m89015c(int i3, Object obj) {
            Handler handler = this.f94231b;
            if (handler == null) {
                return;
            }
            if (Thread.currentThread() != handler.getLooper().getThread()) {
                handler.sendMessage(handler.obtainMessage(3, i3, 0, obj));
                return;
            }
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f94232c.get(Integer.valueOf(i3));
            if (linkedHashSet == null) {
                return;
            }
            this.f94235g = i3;
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                try {
                    ((b) it.next()).mo88969a(i3, obj);
                } catch (Exception e3) {
                    C12572n1.m89092f("Dispatcher", "Exception in " + handler.getLooper().getThread() + " thread", e3);
                }
            }
            if (!this.f94233d.isEmpty()) {
                linkedHashSet.addAll(this.f94233d);
                this.f94233d.clear();
            }
            if (!this.f94234f.isEmpty()) {
                linkedHashSet.removeAll(this.f94234f);
                this.f94234f.clear();
            }
            this.f94235g = 0;
        }

        /* JADX INFO: renamed from: d */
        public final void m89016d(int i3, b bVar) {
            Handler handler = this.f94231b;
            if (handler == null) {
                C12572n1.m89092f("Dispatcher", "Empty Dispatcher accessed", new Exception());
                return;
            }
            if (Thread.currentThread() != handler.getLooper().getThread()) {
                handler.sendMessage(handler.obtainMessage(2, i3, 0, bVar));
                return;
            }
            if (this.f94235g == i3) {
                this.f94234f.add(bVar);
                this.f94233d.remove(bVar);
            } else {
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.f94232c.get(Integer.valueOf(i3));
                if (linkedHashSet != null) {
                    linkedHashSet.remove(bVar);
                }
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                Object obj = message.obj;
                if (obj instanceof b) {
                    m89014b(message.arg1, (b) obj);
                }
            } else if (i3 == 2) {
                Object obj2 = message.obj;
                if (obj2 instanceof b) {
                    m89016d(message.arg1, (b) obj2);
                }
            } else if (i3 == 3) {
                m89015c(message.arg1, message.obj);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.f1$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo88969a(int i3, Object obj);
    }
}
