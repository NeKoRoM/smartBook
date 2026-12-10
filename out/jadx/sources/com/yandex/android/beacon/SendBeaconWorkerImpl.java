package com.yandex.android.beacon;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.Log;
import com.yandex.div.internal.util.Clock;
import com.yandex.div.internal.util.SingleThreadExecutor;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 42\u00020\u0001:\u000556789B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00060\u001cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006:"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconWorkerImpl;", "Lcom/yandex/android/beacon/SendBeaconWorker;", "Landroid/content/Context;", "context", "Lcom/yandex/android/beacon/SendBeaconConfiguration;", "configuration", "<init>", "(Landroid/content/Context;Lcom/yandex/android/beacon/SendBeaconConfiguration;)V", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", "", "tryImmediately", "", "i", "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;Z)V", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/android/beacon/SendBeaconConfiguration;", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerThreadExecutor;", "c", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerThreadExecutor;", "workerThreadExecutor", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$ImplThread;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$ImplThread;", "implThread", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$RunningJob;", "e", "Ljava/util/concurrent/atomic/AtomicReference;", "runningJob", "f", "Ljava/lang/Boolean;", "hasMoreWork", "Lcom/yandex/android/beacon/SendBeaconRequestExecutor;", "m", "()Lcom/yandex/android/beacon/SendBeaconRequestExecutor;", "requestExecutor", "Lcom/yandex/android/beacon/SendBeaconWorkerScheduler;", "l", "()Lcom/yandex/android/beacon/SendBeaconWorkerScheduler;", "hostCallback", "Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "extraLogger", "g", "Companion", "ImplThread", "RunningJob", "WorkerData", "WorkerThreadExecutor", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SendBeaconWorkerImpl implements SendBeaconWorker {

    /* JADX INFO: renamed from: h */
    public static final long f131570h = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SendBeaconConfiguration configuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WorkerThreadExecutor workerThreadExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ImplThread implThread;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicReference runningJob;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private volatile Boolean hasMoreWork;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0083\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\b\u001a\u00060\u0006R\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconWorkerImpl$ImplThread;", "", "<init>", "(Lcom/yandex/android/beacon/SendBeaconWorkerImpl;)V", "", "tryImmediately", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerData;", "Lcom/yandex/android/beacon/SendBeaconWorkerImpl;", "workerData", "Lcom/yandex/android/beacon/BeaconItem;", "beaconData", "", "a", "(ZLcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerData;Lcom/yandex/android/beacon/BeaconItem;)V", "e", "(Lcom/yandex/android/beacon/BeaconItem;)Z", "Lcom/yandex/android/beacon/SendBeaconResponse;", C13371cr.f99728n, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/android/beacon/SendBeaconResponse;)Z", "Landroid/net/Uri;", "url", "", "", "headers", "Lorg/json/JSONObject;", "payload", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Ljava/util/Map;Lorg/json/JSONObject;Z)V", "Lkotlin/Lazy;", "c", "()Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerData;", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @WorkerThread
    private final class ImplThread {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Lazy workerData;

        public ImplThread() {
            this.workerData = LazyKt.m150666b(new Function0<WorkerData>() { // from class: com.yandex.android.beacon.SendBeaconWorkerImpl$ImplThread$workerData$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final SendBeaconWorkerImpl.WorkerData invoke() {
                    SendBeaconWorkerImpl sendBeaconWorkerImpl = sendBeaconWorkerImpl;
                    return new SendBeaconWorkerImpl.WorkerData(sendBeaconWorkerImpl, sendBeaconWorkerImpl.context, sendBeaconWorkerImpl.configuration.getDatabaseName());
                }
            });
        }

        /* JADX INFO: renamed from: a */
        private final void m119917a(boolean tryImmediately, WorkerData workerData, BeaconItem beaconData) {
            if (tryImmediately && m119920e(beaconData)) {
                workerData.m119926d();
            } else if (((RunningJob) SendBeaconWorkerImpl.this.runningJob.get()) == null) {
                SendBeaconWorkerImpl.this.m119914l().m119930a(SendBeaconWorkerImpl.this);
            }
        }

        /* JADX INFO: renamed from: c */
        private final WorkerData m119918c() {
            return (WorkerData) this.workerData.getValue();
        }

        /* JADX INFO: renamed from: d */
        private final boolean m119919d(SendBeaconResponse response) {
            return response.m119902a() / 100 == 5;
        }

        /* JADX INFO: renamed from: e */
        private final boolean m119920e(BeaconItem beaconData) {
            SendBeaconRequest sendBeaconRequestM119900a = SendBeaconRequest.INSTANCE.m119900a(beaconData);
            Uri url = beaconData.getUrl();
            String string = sendBeaconRequestM119900a.getUrl().toString();
            Intrinsics.m151743i(string, "request.url.toString()");
            SendBeaconWorkerImpl.this.m119913k().mo119896b(string);
            try {
                SendBeaconResponse sendBeaconResponseM119901a = SendBeaconWorkerImpl.this.m119915m().m119901a(sendBeaconRequestM119900a);
                if (sendBeaconResponseM119901a.m119903b()) {
                    SendBeaconWorkerImpl.this.m119913k().mo119895a(string);
                    Log.m123252a("SendBeaconWorker", "Sent url ok " + url);
                } else {
                    if (!m119919d(sendBeaconResponseM119901a)) {
                        SendBeaconWorkerImpl.this.m119913k().mo119897c(string, false);
                        Log.m123253b("SendBeaconWorker", "Failed to send url " + url);
                        return false;
                    }
                    SendBeaconWorkerImpl.this.m119913k().mo119898d(string);
                    Log.m123253b("SendBeaconWorker", "Failed to send url " + url + ", but treat as sent.");
                }
                return true;
            } catch (IOException e3) {
                SendBeaconWorkerImpl.this.m119913k().mo119897c(string, true);
                Log.m123254c("SendBeaconWorker", "Failed to send url " + url, e3);
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m119921b(Uri url, Map headers, JSONObject payload, boolean tryImmediately) {
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(headers, "headers");
            m119917a(tryImmediately, m119918c(), m119918c().m119927f(url, headers, Clock.m123524a().m123525b(), payload));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconWorkerImpl$RunningJob;", "", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class RunningJob {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0014\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bJ\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerData;", "", "Lcom/yandex/android/beacon/BeaconItem;", "Landroid/content/Context;", "context", "", "databaseName", "<init>", "(Lcom/yandex/android/beacon/SendBeaconWorkerImpl;Landroid/content/Context;Ljava/lang/String;)V", "", "g", "()V", "Landroid/net/Uri;", "url", "", "headers", "", "nowMs", "Lorg/json/JSONObject;", "payload", "f", "(Landroid/net/Uri;Ljava/util/Map;JLorg/json/JSONObject;)Lcom/yandex/android/beacon/BeaconItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "iterator", "()Ljava/util/Iterator;", "Lcom/yandex/android/beacon/SendBeaconDb;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/android/beacon/SendBeaconDb;", "db", "Ljava/util/Deque;", "c", "Ljava/util/Deque;", "itemCache", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @WorkerThread
    final class WorkerData implements Iterable<BeaconItem>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SendBeaconDb db;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Deque itemCache;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SendBeaconWorkerImpl f131582d;

        public WorkerData(SendBeaconWorkerImpl sendBeaconWorkerImpl, Context context, String databaseName) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(databaseName, "databaseName");
            this.f131582d = sendBeaconWorkerImpl;
            SendBeaconDb sendBeaconDbMo119893a = SendBeaconDb.f131557d.mo119893a(context, databaseName);
            this.db = sendBeaconDbMo119893a;
            ArrayDeque arrayDeque = new ArrayDeque(sendBeaconDbMo119893a.m119891b());
            this.itemCache = arrayDeque;
            Log.m123253b("SendBeaconWorker", "Reading from database, items count: " + arrayDeque.size());
            m119925g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final void m119925g() {
            this.f131582d.hasMoreWork = Boolean.valueOf(!this.itemCache.isEmpty());
        }

        /* JADX INFO: renamed from: d */
        public final void m119926d() {
            this.db.m119892g(((BeaconItem) this.itemCache.pop()).mo119876a());
            m119925g();
        }

        /* JADX INFO: renamed from: f */
        public final BeaconItem m119927f(Uri url, Map headers, long nowMs, JSONObject payload) {
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(headers, "headers");
            BeaconItem.Persistent persistentM119890a = this.db.m119890a(url, headers, nowMs, payload);
            this.itemCache.push(persistentM119890a);
            m119925g();
            return persistentM119890a;
        }

        @Override // java.lang.Iterable
        public Iterator<BeaconItem> iterator() {
            Iterator it = this.itemCache.iterator();
            Intrinsics.m151743i(it, "itemCache.iterator()");
            return new SendBeaconWorkerImpl$WorkerData$iterator$1(it, this);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconWorkerImpl$WorkerThreadExecutor;", "Lcom/yandex/div/internal/util/SingleThreadExecutor;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "e", "", "h", "(Ljava/lang/RuntimeException;)V", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class WorkerThreadExecutor extends SingleThreadExecutor {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WorkerThreadExecutor(Executor executor) {
            super(executor, "SendBeacon");
            Intrinsics.m151744j(executor, "executor");
        }

        @Override // com.yandex.div.internal.util.SingleThreadExecutor
        /* JADX INFO: renamed from: h */
        protected void mo119929h(RuntimeException e3) {
            Intrinsics.m151744j(e3, "e");
        }
    }

    public SendBeaconWorkerImpl(Context context, SendBeaconConfiguration configuration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(configuration, "configuration");
        this.context = context;
        this.configuration = configuration;
        this.workerThreadExecutor = new WorkerThreadExecutor(configuration.getExecutor());
        this.implThread = new ImplThread();
        this.runningJob = new AtomicReference(null);
        Log.m123252a("SendBeaconWorker", "SendBeaconWorker created");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m119912j(SendBeaconWorkerImpl this$0, Uri url, Map headers, JSONObject jSONObject, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(url, "$url");
        Intrinsics.m151744j(headers, "$headers");
        this$0.implThread.m119921b(url, headers, jSONObject, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final SendBeaconPerWorkerLogger m119913k() {
        return this.configuration.getPerWorkerLogger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final SendBeaconWorkerScheduler m119914l() {
        return this.configuration.getWorkerScheduler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final SendBeaconRequestExecutor m119915m() {
        return this.configuration.getRequestExecutor();
    }

    /* JADX INFO: renamed from: i */
    public final void m119916i(final Uri url, final Map headers, final JSONObject payload, final boolean tryImmediately) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(headers, "headers");
        Log.m123252a("SendBeaconWorker", "Adding url " + url);
        this.workerThreadExecutor.m123558i(new Runnable() { // from class: com.yandex.android.beacon.a
            @Override // java.lang.Runnable
            public final void run() {
                SendBeaconWorkerImpl.m119912j(this.f131586b, url, headers, payload, tryImmediately);
            }
        });
    }
}
