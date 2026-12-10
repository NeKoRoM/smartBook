package androidx.room;

import android.annotation.SuppressLint;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.p504lifecycle.LiveData;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\u0017\u00102\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010:\u001a\u0002038\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b-\u00107R\u0011\u0010=\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\b0\u0010<¨\u0006>"}, m150671d2 = {"Landroidx/room/RoomTrackingLiveData;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/lifecycle/LiveData;", "Landroidx/room/RoomDatabase;", "database", "Landroidx/room/InvalidationLiveDataContainer;", "container", "", "inTransaction", "Ljava/util/concurrent/Callable;", "computeFunction", "", "", "tableNames", "<init>", "(Landroidx/room/RoomDatabase;Landroidx/room/InvalidationLiveDataContainer;ZLjava/util/concurrent/Callable;[Ljava/lang/String;)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "l", "Landroidx/room/RoomDatabase;", "getDatabase", "()Landroidx/room/RoomDatabase;", "m", "Landroidx/room/InvalidationLiveDataContainer;", C13832nb.f102296q, "Z", "getInTransaction", "()Z", "o", "Ljava/util/concurrent/Callable;", "getComputeFunction", "()Ljava/util/concurrent/Callable;", "Landroidx/room/InvalidationTracker$Observer;", TtmlNode.TAG_P, "Landroidx/room/InvalidationTracker$Observer;", "getObserver", "()Landroidx/room/InvalidationTracker$Observer;", "observer", "Ljava/util/concurrent/atomic/AtomicBoolean;", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInvalid", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "r", "getComputing", "computing", "s", "getRegisteredObserver", "registeredObserver", "Ljava/lang/Runnable;", "t", "Ljava/lang/Runnable;", "getRefreshRunnable", "()Ljava/lang/Runnable;", "refreshRunnable", "u", "invalidationRunnable", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "queryExecutor", "room-runtime_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@SuppressLint({"RestrictedApi"})
public final class RoomTrackingLiveData<T> extends LiveData<T> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RoomDatabase database;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final InvalidationLiveDataContainer container;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final boolean inTransaction;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Callable computeFunction;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final InvalidationTracker.Observer observer;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final AtomicBoolean invalid;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final AtomicBoolean computing;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final AtomicBoolean registeredObserver;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Runnable refreshRunnable;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Runnable invalidationRunnable;

    public RoomTrackingLiveData(RoomDatabase database, InvalidationLiveDataContainer container, boolean z2, Callable computeFunction, final String[] tableNames) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(computeFunction, "computeFunction");
        Intrinsics.m151744j(tableNames, "tableNames");
        this.database = database;
        this.container = container;
        this.inTransaction = z2;
        this.computeFunction = computeFunction;
        this.observer = new InvalidationTracker.Observer(tableNames) { // from class: androidx.room.RoomTrackingLiveData$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            /* JADX INFO: renamed from: c */
            public void mo40400c(Set tables2) {
                Intrinsics.m151744j(tables2, "tables");
                ArchTaskExecutor.m1953h().m1961b(this.getInvalidationRunnable());
            }
        };
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.refreshRunnable = new Runnable() { // from class: androidx.room.v
            @Override // java.lang.Runnable
            public final void run() {
                RoomTrackingLiveData.m40596u(this.f47370b);
            }
        };
        this.invalidationRunnable = new Runnable() { // from class: androidx.room.w
            @Override // java.lang.Runnable
            public final void run() {
                RoomTrackingLiveData.m40595t(this.f47371b);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m40595t(RoomTrackingLiveData this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        boolean zM31379h = this$0.m31379h();
        if (this$0.invalid.compareAndSet(false, true) && zM31379h) {
            this$0.m40598s().execute(this$0.refreshRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0034 */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m40596u(RoomTrackingLiveData this$0) {
        boolean z2;
        Intrinsics.m151744j(this$0, "this$0");
        if (this$0.registeredObserver.compareAndSet(false, true)) {
            this$0.database.getInvalidationTracker().m40425c(this$0.observer);
        }
        do {
            if (this$0.computing.compareAndSet(false, true)) {
                Object objCall = null;
                z2 = false;
                while (this$0.invalid.compareAndSet(true, false)) {
                    try {
                        objCall = this$0.computeFunction.call();
                        z2 = true;
                    } catch (Exception e3) {
                        throw new RuntimeException("Exception while computing database live data.", e3);
                    }
                }
                if (z2) {
                    this$0.mo31382m(objCall);
                }
                this$0.computing.set(false);
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
        } while (this$0.invalid.get());
    }

    @Override // androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: k */
    protected void mo31300k() {
        super.mo31300k();
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.container;
        Intrinsics.m151742h(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        invalidationLiveDataContainer.m40417b(this);
        m40598s().execute(this.refreshRunnable);
    }

    @Override // androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: l */
    protected void mo31302l() {
        super.mo31302l();
        InvalidationLiveDataContainer invalidationLiveDataContainer = this.container;
        Intrinsics.m151742h(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        invalidationLiveDataContainer.m40418c(this);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Runnable getInvalidationRunnable() {
        return this.invalidationRunnable;
    }

    /* JADX INFO: renamed from: s */
    public final Executor m40598s() {
        return this.inTransaction ? this.database.m40534s() : this.database.m40530o();
    }
}
