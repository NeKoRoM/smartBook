package org.apache.commons.p422io;

import java.io.File;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FileCleaningTracker {

    /* JADX INFO: renamed from: a */
    ReferenceQueue f184574a = new ReferenceQueue();

    /* JADX INFO: renamed from: b */
    final Collection f184575b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c */
    final List f184576c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d */
    volatile boolean f184577d;

    /* JADX INFO: loaded from: classes13.dex */
    private final class Reaper extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FileCleaningTracker f184578b;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                if (this.f184578b.f184577d && this.f184578b.f184575b.isEmpty()) {
                    return;
                }
                try {
                    Tracker tracker = (Tracker) this.f184578b.f184574a.remove();
                    this.f184578b.f184575b.remove(tracker);
                    if (!tracker.m162190a()) {
                        this.f184578b.f184576c.add(tracker.m162191b());
                    }
                    tracker.clear();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class Tracker extends PhantomReference<Object> {

        /* JADX INFO: renamed from: a */
        private final String f184579a;

        /* JADX INFO: renamed from: b */
        private final FileDeleteStrategy f184580b;

        /* JADX INFO: renamed from: a */
        public boolean m162190a() {
            return this.f184580b.m162192a(new File(this.f184579a));
        }

        /* JADX INFO: renamed from: b */
        public String m162191b() {
            return this.f184579a;
        }
    }
}
