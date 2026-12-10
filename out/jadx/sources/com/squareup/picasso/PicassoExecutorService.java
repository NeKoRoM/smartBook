package com.squareup.picasso;

import android.net.NetworkInfo;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
class PicassoExecutorService extends ThreadPoolExecutor {

    /* JADX INFO: loaded from: classes2.dex */
    private static final class PicassoFutureTask extends FutureTask<BitmapHunter> implements Comparable<PicassoFutureTask> {

        /* JADX INFO: renamed from: b */
        private final BitmapHunter f131068b;

        PicassoFutureTask(BitmapHunter bitmapHunter) {
            super(bitmapHunter, null);
            this.f131068b = bitmapHunter;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(PicassoFutureTask picassoFutureTask) {
            Picasso.Priority priorityM119534r = this.f131068b.m119534r();
            Picasso.Priority priorityM119534r2 = picassoFutureTask.f131068b.m119534r();
            return priorityM119534r == priorityM119534r2 ? this.f131068b.f130930b - picassoFutureTask.f131068b.f130930b : priorityM119534r2.ordinal() - priorityM119534r.ordinal();
        }
    }

    PicassoExecutorService() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new Utils.PicassoThreadFactory());
    }

    /* JADX INFO: renamed from: b */
    private void m119612b(int i3) {
        setCorePoolSize(i3);
        setMaximumPoolSize(i3);
    }

    /* JADX INFO: renamed from: a */
    void m119613a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            m119612b(3);
            return;
        }
        int type = networkInfo.getType();
        if (type != 0) {
            if (type == 1 || type == 6 || type == 9) {
                m119612b(4);
                return;
            } else {
                m119612b(3);
                return;
            }
        }
        int subtype = networkInfo.getSubtype();
        switch (subtype) {
            case 1:
            case 2:
                m119612b(1);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                switch (subtype) {
                    case 12:
                        break;
                    case 13:
                    case 14:
                    case 15:
                        m119612b(3);
                        break;
                    default:
                        m119612b(3);
                        break;
                }
                return;
        }
        m119612b(2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        PicassoFutureTask picassoFutureTask = new PicassoFutureTask((BitmapHunter) runnable);
        execute(picassoFutureTask);
        return picassoFutureTask;
    }
}
