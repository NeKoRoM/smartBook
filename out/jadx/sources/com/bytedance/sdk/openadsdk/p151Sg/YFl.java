package com.bytedance.sdk.openadsdk.p151Sg;

import com.bytedance.sdk.component.utils.C6135vc;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public abstract class YFl {
    protected boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    private final ExecutorService f65249Sg = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes11.dex */
    private class CallableC28294YFl implements Callable<Void> {

        /* JADX INFO: renamed from: Sg */
        private final File f65250Sg;

        private CallableC28294YFl(File file) {
            this.f65250Sg = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            YFl.this.m57988Sg(this.f65250Sg);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m57988Sg(File file) throws IOException {
        if (!this.YFl) {
            try {
                C6135vc.m57515Sg(file);
            } catch (Throwable unused) {
            }
            YFl(C6135vc.YFl(file.getParentFile()));
        } else {
            List<File> listYFl = C6135vc.YFl(file);
            listYFl.toString();
            YFl(listYFl);
        }
    }

    /* JADX INFO: renamed from: Sg */
    long m57989Sg(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    public void YFl(File file) throws IOException {
        this.f65249Sg.submit(new CallableC28294YFl(file));
    }

    protected abstract void YFl(List<File> list);

    protected abstract boolean YFl(long j3, int i3);

    protected abstract boolean YFl(File file, long j3, int i3);
}
