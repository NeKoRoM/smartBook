package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class ProfileInstallerInitializer implements Initializer<Result> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Choreographer16Impl {
        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static void m39494c(final Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.profileinstaller.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j3) {
                    runnable.run();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Handler28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Handler m39495a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static class Result {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static void m39488j(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: androidx.profileinstaller.f
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstaller.m39478i(context);
            }
        });
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Result create(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new Result();
        }
        m39490e(context.getApplicationContext());
        return new Result();
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: e */
    void m39490e(final Context context) {
        Choreographer16Impl.m39494c(new Runnable() { // from class: androidx.profileinstaller.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f46401b.m39485g(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m39485g(final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? Handler28Impl.m39495a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: androidx.profileinstaller.e
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m39488j(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
