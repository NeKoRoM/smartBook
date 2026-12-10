package com.yandex.div.internal.viewpool;

import android.view.View;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.util.UtilsKt;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession;
import com.yandex.div.internal.viewpool.optimization.PerformanceDependentSessionProfiler;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0002#$B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR(\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/AdvanceViewPool;", "Lcom/yandex/div/internal/viewpool/ViewPool;", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;", "profiler", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "sessionProfiler", "Lcom/yandex/div/internal/viewpool/ViewCreator;", "viewCreator", "<init>", "(Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;Lcom/yandex/div/internal/viewpool/ViewCreator;)V", "Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "tag", "Lcom/yandex/div/internal/viewpool/ViewFactory;", "factory", "", "capacity", "", "a", "(Ljava/lang/String;Lcom/yandex/div/internal/viewpool/ViewFactory;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/view/View;", "newCapacity", "c", "(Ljava/lang/String;I)V", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "Lcom/yandex/div/internal/viewpool/ViewCreator;", "", "Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "viewFactories", "e", "Channel", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class AdvanceViewPool implements ViewPool {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ViewPoolProfiler profiler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PerformanceDependentSessionProfiler sessionProfiler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ViewCreator viewCreator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map viewFactories;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00018B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\"\u00107\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Channel;", "Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/internal/viewpool/ViewFactory;", "", "viewName", "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;", "profiler", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", "sessionProfiler", "viewFactory", "Lcom/yandex/div/internal/viewpool/ViewCreator;", "viewCreator", "", "initCapacity", "<init>", "(Ljava/lang/String;Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;Lcom/yandex/div/internal/viewpool/ViewFactory;Lcom/yandex/div/internal/viewpool/ViewCreator;I)V", "h", "()Landroid/view/View;", "", CampaignEx.JSON_KEY_AD_K, "()V", "a", "g", "f", "Ljava/lang/String;", "j", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/viewpool/ViewPoolProfiler;", "c", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSessionProfiler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/internal/viewpool/ViewFactory;", "e", "Lcom/yandex/div/internal/viewpool/ViewCreator;", "Ljava/util/concurrent/BlockingQueue;", "Ljava/util/concurrent/BlockingQueue;", "viewQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "realQueueSize", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", C14170v8.h.f104177h0, "", "i", "Z", "()Z", "notEmpty", "I", "getCapacity", "()I", "l", "(I)V", "capacity", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Channel<T extends View> implements ViewFactory<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String viewName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ViewPoolProfiler profiler;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final PerformanceDependentSessionProfiler sessionProfiler;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ViewFactory viewFactory;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final ViewCreator viewCreator;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final BlockingQueue viewQueue;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private AtomicInteger realQueueSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final AtomicBoolean stopped;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final boolean notEmpty;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private volatile int capacity;

        public Channel(String viewName, ViewPoolProfiler viewPoolProfiler, PerformanceDependentSessionProfiler sessionProfiler, ViewFactory viewFactory, ViewCreator viewCreator, int i3) {
            Intrinsics.m151744j(viewName, "viewName");
            Intrinsics.m151744j(sessionProfiler, "sessionProfiler");
            Intrinsics.m151744j(viewFactory, "viewFactory");
            Intrinsics.m151744j(viewCreator, "viewCreator");
            this.viewName = viewName;
            this.profiler = viewPoolProfiler;
            this.sessionProfiler = sessionProfiler;
            this.viewFactory = viewFactory;
            this.viewCreator = viewCreator;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            this.viewQueue = linkedBlockingQueue;
            this.realQueueSize = new AtomicInteger(i3);
            this.stopped = new AtomicBoolean(false);
            this.notEmpty = !linkedBlockingQueue.isEmpty();
            this.capacity = i3;
            for (int i4 = 0; i4 < i3; i4++) {
                this.viewCreator.m123612b(this, 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final View m123576h() {
            try {
                this.viewCreator.m123611a(this);
                View viewMo121310a = (View) this.viewQueue.poll(16L, TimeUnit.MILLISECONDS);
                if (viewMo121310a != null) {
                    this.realQueueSize.decrementAndGet();
                } else {
                    viewMo121310a = this.viewFactory.mo121310a();
                }
                return viewMo121310a;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return this.viewFactory.mo121310a();
            }
        }

        /* JADX INFO: renamed from: k */
        private final void m123577k() {
            if (this.capacity <= this.realQueueSize.get()) {
                return;
            }
            Companion companion = AdvanceViewPool.INSTANCE;
            long jNanoTime = System.nanoTime();
            this.viewCreator.m123612b(this, this.viewQueue.size());
            this.realQueueSize.incrementAndGet();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            ViewPoolProfiler viewPoolProfiler = this.profiler;
            if (viewPoolProfiler != null) {
                viewPoolProfiler.m123622d(jNanoTime2);
            }
        }

        @Override // com.yandex.div.internal.viewpool.ViewFactory
        /* JADX INFO: renamed from: a */
        public View mo121310a() {
            return m123579g();
        }

        /* JADX INFO: renamed from: f */
        public final void m123578f() {
            if (this.stopped.get()) {
                return;
            }
            try {
                this.viewQueue.offer(this.viewFactory.mo121310a());
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: g */
        public final View m123579g() {
            Companion companion = AdvanceViewPool.INSTANCE;
            long jNanoTime = System.nanoTime();
            Object objPoll = this.viewQueue.poll();
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (objPoll == null) {
                long jNanoTime3 = System.nanoTime();
                objPoll = m123576h();
                long jNanoTime4 = System.nanoTime() - jNanoTime3;
                ViewPoolProfiler viewPoolProfiler = this.profiler;
                if (viewPoolProfiler != null) {
                    viewPoolProfiler.m123620b(this.viewName, jNanoTime4);
                }
                PerformanceDependentSessionProfiler performanceDependentSessionProfiler = this.sessionProfiler;
                String str = this.viewName;
                int size = this.viewQueue.size();
                PerformanceDependentSession performanceDependentSession = performanceDependentSessionProfiler.session;
                if (performanceDependentSession != null) {
                    performanceDependentSession.mo123653b(str, jNanoTime4, size, true);
                }
            } else {
                this.realQueueSize.decrementAndGet();
                ViewPoolProfiler viewPoolProfiler2 = this.profiler;
                if (viewPoolProfiler2 != null) {
                    viewPoolProfiler2.m123621c(jNanoTime2);
                }
                PerformanceDependentSessionProfiler performanceDependentSessionProfiler2 = this.sessionProfiler;
                String str2 = this.viewName;
                int size2 = this.viewQueue.size();
                PerformanceDependentSession performanceDependentSession2 = performanceDependentSessionProfiler2.session;
                if (performanceDependentSession2 != null) {
                    performanceDependentSession2.mo123653b(str2, jNanoTime2, size2, false);
                }
            }
            m123577k();
            Intrinsics.m151741g(objPoll);
            return (View) objPoll;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getNotEmpty() {
            return this.notEmpty;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getViewName() {
            return this.viewName;
        }

        /* JADX INFO: renamed from: l */
        public final void m123582l(int i3) {
            this.capacity = i3;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/AdvanceViewPool$Companion;", "", "<init>", "()V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AdvanceViewPool(ViewPoolProfiler viewPoolProfiler, PerformanceDependentSessionProfiler sessionProfiler, ViewCreator viewCreator) {
        Intrinsics.m151744j(sessionProfiler, "sessionProfiler");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        this.profiler = viewPoolProfiler;
        this.sessionProfiler = sessionProfiler;
        this.viewCreator = viewCreator;
        this.viewFactories = new ArrayMap();
    }

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: a */
    public void mo123569a(String tag, ViewFactory factory, int capacity) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(factory, "factory");
        synchronized (this.viewFactories) {
            if (this.viewFactories.containsKey(tag)) {
                Assert.m123222k("Factory is already registered");
            } else {
                this.viewFactories.put(tag, new Channel(tag, this.profiler, this.sessionProfiler, factory, this.viewCreator, capacity));
                Unit unit = Unit.f175455a;
            }
        }
    }

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: b */
    public View mo123570b(String tag) {
        Channel channel;
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.viewFactories) {
            channel = (Channel) UtilsKt.m123565a(this.viewFactories, tag, "Factory is not registered");
        }
        View viewMo121310a = channel.mo121310a();
        Intrinsics.m151742h(viewMo121310a, "null cannot be cast to non-null type T of com.yandex.div.internal.viewpool.AdvanceViewPool.obtain");
        return viewMo121310a;
    }

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: c */
    public void mo123571c(String tag, int newCapacity) {
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.viewFactories) {
            Object objM123565a = UtilsKt.m123565a(this.viewFactories, tag, "Factory is not registered");
            ((Channel) objM123565a).m123582l(newCapacity);
        }
    }
}
