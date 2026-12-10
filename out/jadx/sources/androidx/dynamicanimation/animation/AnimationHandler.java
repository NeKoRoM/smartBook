package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
class AnimationHandler {

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal f37252g = new ThreadLocal();

    /* JADX INFO: renamed from: d */
    private AnimationFrameCallbackProvider f37256d;

    /* JADX INFO: renamed from: a */
    private final SimpleArrayMap f37253a = new SimpleArrayMap();

    /* JADX INFO: renamed from: b */
    final ArrayList f37254b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final AnimationCallbackDispatcher f37255c = new AnimationCallbackDispatcher();

    /* JADX INFO: renamed from: e */
    long f37257e = 0;

    /* JADX INFO: renamed from: f */
    private boolean f37258f = false;

    class AnimationCallbackDispatcher {
        AnimationCallbackDispatcher() {
        }

        /* JADX INFO: renamed from: a */
        void m30331a() {
            AnimationHandler.this.f37257e = SystemClock.uptimeMillis();
            AnimationHandler animationHandler = AnimationHandler.this;
            animationHandler.m30328c(animationHandler.f37257e);
            if (AnimationHandler.this.f37254b.size() > 0) {
                AnimationHandler.this.m30329e().mo30333a();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface AnimationFrameCallback {
        /* JADX INFO: renamed from: a */
        boolean mo30332a(long j3);
    }

    /* JADX INFO: loaded from: classes.dex */
    static abstract class AnimationFrameCallbackProvider {

        /* JADX INFO: renamed from: a */
        final AnimationCallbackDispatcher f37260a;

        AnimationFrameCallbackProvider(AnimationCallbackDispatcher animationCallbackDispatcher) {
            this.f37260a = animationCallbackDispatcher;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo30333a();
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {

        /* JADX INFO: renamed from: b */
        private final Runnable f37261b;

        /* JADX INFO: renamed from: c */
        private final Handler f37262c;

        /* JADX INFO: renamed from: d */
        long f37263d;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.AnimationHandler$FrameCallbackProvider14$1 */
        /* JADX INFO: loaded from: classes12.dex */
        class RunnableC22581 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ FrameCallbackProvider14 f37264b;

            @Override // java.lang.Runnable
            public void run() {
                this.f37264b.f37263d = SystemClock.uptimeMillis();
                this.f37264b.f37260a.m30331a();
            }
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        /* JADX INFO: renamed from: a */
        void mo30333a() {
            this.f37262c.postDelayed(this.f37261b, Math.max(10 - (SystemClock.uptimeMillis() - this.f37263d), 0L));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {

        /* JADX INFO: renamed from: b */
        private final Choreographer f37265b;

        /* JADX INFO: renamed from: c */
        private final Choreographer.FrameCallback f37266c;

        FrameCallbackProvider16(AnimationCallbackDispatcher animationCallbackDispatcher) {
            super(animationCallbackDispatcher);
            this.f37265b = Choreographer.getInstance();
            this.f37266c = new Choreographer.FrameCallback() { // from class: androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider16.1
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j3) {
                    FrameCallbackProvider16.this.f37260a.m30331a();
                }
            };
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        /* JADX INFO: renamed from: a */
        void mo30333a() {
            this.f37265b.postFrameCallback(this.f37266c);
        }
    }

    AnimationHandler() {
    }

    /* JADX INFO: renamed from: b */
    private void m30324b() {
        if (this.f37258f) {
            for (int size = this.f37254b.size() - 1; size >= 0; size--) {
                if (this.f37254b.get(size) == null) {
                    this.f37254b.remove(size);
                }
            }
            this.f37258f = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static AnimationHandler m30325d() {
        ThreadLocal threadLocal = f37252g;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler());
        }
        return (AnimationHandler) threadLocal.get();
    }

    /* JADX INFO: renamed from: f */
    private boolean m30326f(AnimationFrameCallback animationFrameCallback, long j3) {
        Long l2 = (Long) this.f37253a.get(animationFrameCallback);
        if (l2 == null) {
            return true;
        }
        if (l2.longValue() >= j3) {
            return false;
        }
        this.f37253a.remove(animationFrameCallback);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m30327a(AnimationFrameCallback animationFrameCallback, long j3) {
        if (this.f37254b.size() == 0) {
            m30329e().mo30333a();
        }
        if (!this.f37254b.contains(animationFrameCallback)) {
            this.f37254b.add(animationFrameCallback);
        }
        if (j3 > 0) {
            this.f37253a.put(animationFrameCallback, Long.valueOf(SystemClock.uptimeMillis() + j3));
        }
    }

    /* JADX INFO: renamed from: c */
    void m30328c(long j3) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i3 = 0; i3 < this.f37254b.size(); i3++) {
            AnimationFrameCallback animationFrameCallback = (AnimationFrameCallback) this.f37254b.get(i3);
            if (animationFrameCallback != null && m30326f(animationFrameCallback, jUptimeMillis)) {
                animationFrameCallback.mo30332a(j3);
            }
        }
        m30324b();
    }

    /* JADX INFO: renamed from: e */
    AnimationFrameCallbackProvider m30329e() {
        if (this.f37256d == null) {
            this.f37256d = new FrameCallbackProvider16(this.f37255c);
        }
        return this.f37256d;
    }

    /* JADX INFO: renamed from: g */
    public void m30330g(AnimationFrameCallback animationFrameCallback) {
        this.f37253a.remove(animationFrameCallback);
        int iIndexOf = this.f37254b.indexOf(animationFrameCallback);
        if (iIndexOf >= 0) {
            this.f37254b.set(iIndexOf, null);
            this.f37258f = true;
        }
    }
}
