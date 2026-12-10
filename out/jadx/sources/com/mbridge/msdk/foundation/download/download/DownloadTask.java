package com.mbridge.msdk.foundation.download.download;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.same.p258e.C16413b;

/* JADX INFO: loaded from: classes9.dex */
public class DownloadTask {
    private C16413b mLoader;

    /* JADX INFO: loaded from: classes13.dex */
    private static class DownloadTaskHolder {
        public static DownloadTask instance = new DownloadTask();

        private DownloadTaskHolder() {
        }
    }

    private DownloadTask() {
        init();
    }

    public static DownloadTask getInstance() {
        return DownloadTaskHolder.instance;
    }

    private void init() {
        if (C16315c.m112030m().m111984c() != null) {
            this.mLoader = new C16413b(C16315c.m112030m().m111984c());
        }
    }

    public void runTask(AbstractRunnableC16412a abstractRunnableC16412a) {
        C16413b c16413b = this.mLoader;
        if (c16413b != null) {
            c16413b.m112547a(abstractRunnableC16412a);
        }
    }
}
