package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.p005ui.SessionMutex;
import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"androidx/compose/ui/platform/ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", "request", "", "a", "(Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroid/view/View;", "getView", "()Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1 implements PlatformTextInputSessionScope {

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ PlatformTextInputSessionScope f29003b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ PlatformTextInputSessionScope f29004c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ AtomicReference f29005d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ ChainedPlatformTextInputInterceptor f29006f;

    ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1(PlatformTextInputSessionScope platformTextInputSessionScope, AtomicReference atomicReference, ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor) {
        this.f29004c = platformTextInputSessionScope;
        this.f29005d = atomicReference;
        this.f29006f = chainedPlatformTextInputInterceptor;
        this.f29003b = platformTextInputSessionScope;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.platform.PlatformTextInputSession
    /* JADX INFO: renamed from: a */
    public Object mo21100a(PlatformTextInputMethodRequest platformTextInputMethodRequest, Continuation continuation) {
        C1675x61f42b4d c1675x61f42b4d;
        if (continuation instanceof C1675x61f42b4d) {
            c1675x61f42b4d = (C1675x61f42b4d) continuation;
            int i3 = c1675x61f42b4d.f29009n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1675x61f42b4d.f29009n = i3 - Integer.MIN_VALUE;
            } else {
                c1675x61f42b4d = new C1675x61f42b4d(this, continuation);
            }
        } else {
            c1675x61f42b4d = new C1675x61f42b4d(this, continuation);
        }
        Object obj = c1675x61f42b4d.f29007l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1675x61f42b4d.f29009n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AtomicReference atomicReference = this.f29005d;
            C1676x61f42b4e c1676x61f42b4e = new Function1<CoroutineScope, Unit>() { // from class: androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$2
                /* JADX INFO: renamed from: b */
                public final void m21146b(CoroutineScope coroutineScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m21146b((CoroutineScope) obj2);
                    return Unit.f175455a;
                }
            };
            C1677x61f42b4f c1677x61f42b4f = new C1677x61f42b4f(this.f29006f, platformTextInputMethodRequest, this.f29004c, null);
            c1675x61f42b4d.f29009n = 1;
            if (SessionMutex.m16978h(atomicReference, c1676x61f42b4e, c1677x61f42b4f, c1675x61f42b4d) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f29003b.getCoroutineContext();
    }

    @Override // androidx.compose.p005ui.platform.PlatformTextInputSession
    public View getView() {
        return this.f29003b.getView();
    }
}
