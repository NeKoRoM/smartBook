package androidx.p504lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/lifecycle/CoroutineLiveData;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/LiveData;", "source", "Lkotlinx/coroutines/DisposableHandle;", "t", "(Landroidx/lifecycle/LiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "()V", "l", "Landroidx/lifecycle/BlockRunner;", "m", "Landroidx/lifecycle/BlockRunner;", "blockRunner", "Landroidx/lifecycle/EmittedSource;", C13832nb.f102296q, "Landroidx/lifecycle/EmittedSource;", "emittedSource", "lifecycle-livedata_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private BlockRunner blockRunner;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private EmittedSource emittedSource;

    /* JADX INFO: renamed from: androidx.lifecycle.CoroutineLiveData$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    final class C23611 extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ CoroutineLiveData f38120g;

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168295invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168295invoke() {
            this.f38120g.blockRunner = null;
        }
    }

    @Override // androidx.p504lifecycle.MediatorLiveData, androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: k */
    protected void mo31300k() {
        super.mo31300k();
        BlockRunner blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.m31290h();
        }
    }

    @Override // androidx.p504lifecycle.MediatorLiveData, androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: l */
    protected void mo31302l() {
        super.mo31302l();
        BlockRunner blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.m31289g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m31303s(Continuation continuation) {
        CoroutineLiveData$clearSource$1 coroutineLiveData$clearSource$1;
        CoroutineLiveData<T> coroutineLiveData;
        if (continuation instanceof CoroutineLiveData$clearSource$1) {
            coroutineLiveData$clearSource$1 = (CoroutineLiveData$clearSource$1) continuation;
            int i3 = coroutineLiveData$clearSource$1.f38124o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$clearSource$1.f38124o = i3 - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuation);
            }
        } else {
            coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, continuation);
        }
        Object obj = coroutineLiveData$clearSource$1.f38122m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = coroutineLiveData$clearSource$1.f38124o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            EmittedSource emittedSource = this.emittedSource;
            if (emittedSource != null) {
                coroutineLiveData$clearSource$1.f38121l = this;
                coroutineLiveData$clearSource$1.f38124o = 1;
                if (emittedSource.m31318c(coroutineLiveData$clearSource$1) == objF) {
                    return objF;
                }
            }
            coroutineLiveData = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineLiveData = (CoroutineLiveData) coroutineLiveData$clearSource$1.f38121l;
            ResultKt.m150695b(obj);
        }
        coroutineLiveData.emittedSource = null;
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m31304t(LiveData liveData, Continuation continuation) {
        CoroutineLiveData$emitSource$1 coroutineLiveData$emitSource$1;
        LiveData liveData2;
        CoroutineLiveData<T> coroutineLiveData;
        if (continuation instanceof CoroutineLiveData$emitSource$1) {
            coroutineLiveData$emitSource$1 = (CoroutineLiveData$emitSource$1) continuation;
            int i3 = coroutineLiveData$emitSource$1.f38129p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$emitSource$1.f38129p = i3 - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$emitSource$1 = new CoroutineLiveData$emitSource$1(this, continuation);
            }
        } else {
            coroutineLiveData$emitSource$1 = new CoroutineLiveData$emitSource$1(this, continuation);
        }
        Object objM31305a = coroutineLiveData$emitSource$1.f38127n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = coroutineLiveData$emitSource$1.f38129p;
        if (i4 != 0) {
            if (i4 == 1) {
                LiveData liveData3 = (LiveData) coroutineLiveData$emitSource$1.f38126m;
                CoroutineLiveData<T> coroutineLiveData2 = (CoroutineLiveData) coroutineLiveData$emitSource$1.f38125l;
                ResultKt.m150695b(objM31305a);
                liveData2 = liveData3;
                coroutineLiveData = coroutineLiveData2;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineLiveData = (CoroutineLiveData) coroutineLiveData$emitSource$1.f38125l;
                ResultKt.m150695b(objM31305a);
            }
            EmittedSource emittedSource = (EmittedSource) objM31305a;
            coroutineLiveData.emittedSource = emittedSource;
            return emittedSource;
        }
        ResultKt.m150695b(objM31305a);
        coroutineLiveData$emitSource$1.f38125l = this;
        coroutineLiveData$emitSource$1.f38126m = liveData;
        coroutineLiveData$emitSource$1.f38129p = 1;
        if (m31303s(coroutineLiveData$emitSource$1) == objF) {
            return objF;
        }
        liveData2 = liveData;
        coroutineLiveData = this;
        coroutineLiveData$emitSource$1.f38125l = coroutineLiveData;
        coroutineLiveData$emitSource$1.f38126m = null;
        coroutineLiveData$emitSource$1.f38129p = 2;
        objM31305a = CoroutineLiveDataKt.m31305a(coroutineLiveData, liveData2, coroutineLiveData$emitSource$1);
        if (objM31305a == objF) {
            return objF;
        }
        EmittedSource emittedSource2 = (EmittedSource) objM31305a;
        coroutineLiveData.emittedSource = emittedSource2;
        return emittedSource2;
    }
}
