package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Build;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.Logger;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0013"}, m150671d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorker;", "a", "Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorker;", "common", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "diskWrite", "c", "dataCollect", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "network", "e", "Companion", "com.google.firebase-firebase-crashlytics"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CrashlyticsWorkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static boolean f89317f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CrashlyticsWorker common;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CrashlyticsWorker diskWrite;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CrashlyticsWorker dataCollect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CrashlyticsWorker network;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers$Companion;", "", "<init>", "()V", "", "m", "()Z", "l", CampaignEx.JSON_KEY_AD_K, "Lkotlin/Function0;", "isCorrectThread", "", "failureMessage", "", "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "g", "f", "e", "kotlin.jvm.PlatformType", "j", "()Ljava/lang/String;", "threadName", "enforcement", "Z", "i", C13832nb.f102296q, "(Z)V", "getEnforcement$annotations", "com.google.firebase-firebase-crashlytics"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: h */
        private final void m83018h(Function0 isCorrectThread, Function0 failureMessage) {
            if (((Boolean) isCorrectThread.invoke()).booleanValue()) {
                return;
            }
            Logger.m82701f().m82702b((String) failureMessage.invoke());
            m83026i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public final String m83019j() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public final boolean m83020k() {
            String threadName = m83019j();
            Intrinsics.m151743i(threadName, "threadName");
            return StringsKt.m158007W(threadName, "Firebase Background Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public final boolean m83021l() {
            String threadName = m83019j();
            Intrinsics.m151743i(threadName, "threadName");
            return StringsKt.m158007W(threadName, "Firebase Blocking Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public final boolean m83022m() {
            if (Build.VERSION.SDK_INT >= 23) {
                if (Looper.getMainLooper().isCurrentThread()) {
                    return false;
                }
            } else if (Intrinsics.m151739e(Looper.getMainLooper(), Looper.myLooper())) {
                return false;
            }
            return true;
        }

        /* JADX INFO: renamed from: e */
        public final void m83023e() {
            m83018h(new CrashlyticsWorkers$Companion$checkBackgroundThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBackgroundThread$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Must be called on a background thread, was called on " + CrashlyticsWorkers.INSTANCE.m83019j() + '.';
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public final void m83024f() {
            m83018h(new CrashlyticsWorkers$Companion$checkBlockingThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBlockingThread$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Must be called on a blocking thread, was called on " + CrashlyticsWorkers.INSTANCE.m83019j() + '.';
                }
            });
        }

        /* JADX INFO: renamed from: g */
        public final void m83025g() {
            m83018h(new CrashlyticsWorkers$Companion$checkNotMainThread$1(this), new Function0<String>() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkNotMainThread$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Must not be called on a main thread, was called on " + CrashlyticsWorkers.INSTANCE.m83019j() + '.';
                }
            });
        }

        /* JADX INFO: renamed from: i */
        public final boolean m83026i() {
            return CrashlyticsWorkers.f89317f;
        }

        /* JADX INFO: renamed from: n */
        public final void m83027n(boolean z2) {
            CrashlyticsWorkers.f89317f = z2;
        }
    }

    public CrashlyticsWorkers(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.m151744j(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.m151744j(blockingExecutorService, "blockingExecutorService");
        this.common = new CrashlyticsWorker(backgroundExecutorService);
        this.diskWrite = new CrashlyticsWorker(backgroundExecutorService);
        this.dataCollect = new CrashlyticsWorker(backgroundExecutorService);
        this.network = new CrashlyticsWorker(blockingExecutorService);
    }

    /* JADX INFO: renamed from: c */
    public static final void m83010c() {
        INSTANCE.m83023e();
    }

    /* JADX INFO: renamed from: d */
    public static final void m83011d() {
        INSTANCE.m83024f();
    }

    /* JADX INFO: renamed from: e */
    public static final void m83012e() {
        INSTANCE.m83025g();
    }

    /* JADX INFO: renamed from: f */
    public static final void m83013f(boolean z2) {
        INSTANCE.m83027n(z2);
    }
}
