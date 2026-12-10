package androidx.p504lifecycle;

import androidx.arch.core.util.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"androidx/lifecycle/Transformations$switchMap$2", "Landroidx/lifecycle/Observer;", "value", "", "a", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V", "liveData", "lifecycle-livedata_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Transformations$switchMap$2 implements Observer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private LiveData liveData;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function f38365b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ MediatorLiveData f38366c;

    @Override // androidx.p504lifecycle.Observer
    /* JADX INFO: renamed from: a */
    public void mo30816a(Object value) {
        LiveData liveData = (LiveData) this.f38365b.apply(value);
        LiveData liveData2 = this.liveData;
        if (liveData2 == liveData) {
            return;
        }
        if (liveData2 != null) {
            MediatorLiveData mediatorLiveData = this.f38366c;
            Intrinsics.m151741g(liveData2);
            mediatorLiveData.m31391q(liveData2);
        }
        this.liveData = liveData;
        if (liveData != null) {
            MediatorLiveData mediatorLiveData2 = this.f38366c;
            Intrinsics.m151741g(liveData);
            final MediatorLiveData mediatorLiveData3 = this.f38366c;
            mediatorLiveData2.m31390p(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: androidx.lifecycle.Transformations$switchMap$2$onChanged$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m31470b(Object obj) {
                    mediatorLiveData3.mo31384o(obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m31470b(obj);
                    return Unit.f175455a;
                }
            }));
        }
    }
}
