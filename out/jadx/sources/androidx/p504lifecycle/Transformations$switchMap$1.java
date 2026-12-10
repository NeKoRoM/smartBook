package androidx.p504lifecycle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"X", "Y", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Transformations$switchMap$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f38360g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Ref.ObjectRef f38361h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ MediatorLiveData f38362i;

    /* JADX INFO: renamed from: b */
    public final void m31468b(Object obj) {
        LiveData liveData = (LiveData) this.f38360g.invoke(obj);
        Object obj2 = this.f38361h.f175969b;
        if (obj2 != liveData) {
            if (obj2 != null) {
                MediatorLiveData mediatorLiveData = this.f38362i;
                Intrinsics.m151741g(obj2);
                mediatorLiveData.m31391q((LiveData) obj2);
            }
            this.f38361h.f175969b = liveData;
            if (liveData != null) {
                MediatorLiveData mediatorLiveData2 = this.f38362i;
                Intrinsics.m151741g(liveData);
                final MediatorLiveData mediatorLiveData3 = this.f38362i;
                mediatorLiveData2.m31390p(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Object, Unit>() { // from class: androidx.lifecycle.Transformations$switchMap$1.1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m31469b(Object obj3) {
                        mediatorLiveData3.mo31384o(obj3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        m31469b(obj3);
                        return Unit.f175455a;
                    }
                }));
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m31468b(obj);
        return Unit.f175455a;
    }
}
