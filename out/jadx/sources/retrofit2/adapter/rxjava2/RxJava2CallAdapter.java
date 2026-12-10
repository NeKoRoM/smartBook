package retrofit2.adapter.rxjava2;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: classes11.dex */
final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {

    /* JADX INFO: renamed from: a */
    private final Type f187811a;

    /* JADX INFO: renamed from: b */
    private final Scheduler f187812b;

    /* JADX INFO: renamed from: c */
    private final boolean f187813c;

    /* JADX INFO: renamed from: d */
    private final boolean f187814d;

    /* JADX INFO: renamed from: e */
    private final boolean f187815e;

    /* JADX INFO: renamed from: f */
    private final boolean f187816f;

    /* JADX INFO: renamed from: g */
    private final boolean f187817g;

    /* JADX INFO: renamed from: h */
    private final boolean f187818h;

    /* JADX INFO: renamed from: i */
    private final boolean f187819i;

    RxJava2CallAdapter(Type type, Scheduler scheduler, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f187811a = type;
        this.f187812b = scheduler;
        this.f187813c = z2;
        this.f187814d = z3;
        this.f187815e = z4;
        this.f187816f = z5;
        this.f187817g = z6;
        this.f187818h = z7;
        this.f187819i = z8;
    }

    @Override // retrofit2.CallAdapter
    /* JADX INFO: renamed from: a */
    public Type mo165439a() {
        return this.f187811a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    @Override // retrofit2.CallAdapter
    /* JADX INFO: renamed from: b */
    public Object mo165440b(Call call) {
        Observable bodyObservable;
        Scheduler scheduler;
        Observable callEnqueueObservable = this.f187813c ? new CallEnqueueObservable(call) : new CallExecuteObservable(call);
        if (!this.f187814d) {
            if (this.f187815e) {
                bodyObservable = new BodyObservable(callEnqueueObservable);
            }
            scheduler = this.f187812b;
            if (scheduler != null) {
                callEnqueueObservable = callEnqueueObservable.m149404A(scheduler);
            }
            if (this.f187816f) {
                return callEnqueueObservable.m149406C(BackpressureStrategy.MISSING);
            }
            if (this.f187817g) {
                return callEnqueueObservable.m149425y();
            }
            if (this.f187818h) {
                return callEnqueueObservable.m149424x();
            }
            return this.f187819i ? callEnqueueObservable.m149414m() : RxJavaPlugins.m150533n(callEnqueueObservable);
        }
        bodyObservable = new ResultObservable(callEnqueueObservable);
        callEnqueueObservable = bodyObservable;
        scheduler = this.f187812b;
        if (scheduler != null) {
            callEnqueueObservable = callEnqueueObservable.m149404A(scheduler);
        }
        if (this.f187816f) {
            return callEnqueueObservable.m149406C(BackpressureStrategy.MISSING);
        }
        if (this.f187817g) {
            return callEnqueueObservable.m149425y();
        }
        if (this.f187818h) {
            return callEnqueueObservable.m149424x();
        }
        if (this.f187819i) {
        }
    }
}
