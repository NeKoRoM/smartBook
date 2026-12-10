package androidx.p504lifecycle.p505compose;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ LifecycleOwner f38404g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Lifecycle.State f38405h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function0 f38406i;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168297invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168297invoke() {
        if (this.f38404g.getLifecycle().getState().m31339b(this.f38405h)) {
            this.f38406i.invoke();
        }
    }
}
