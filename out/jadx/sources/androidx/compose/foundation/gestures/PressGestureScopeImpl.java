package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u0006*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u0006*\u00020\u000fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u0006*\u00020\u0007H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\u0014*\u00020\u0015H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\n*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\n*\u00020\u000fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b$\u0010#J\u0010\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010#R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b2\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m150671d2 = {"Landroidx/compose/foundation/gestures/PressGestureScopeImpl;", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/Dp;", "", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "R", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "", "m", "()V", C13832nb.f102296q, TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t1", "", "c1", "c", "Z", "isReleased", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isCanceled", "Lkotlinx/coroutines/sync/Mutex;", "f", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "getDensity", "()F", "C1", "fontScale", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PressGestureScopeImpl implements PressGestureScope, Density {

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ Density f6743b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isCanceled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Mutex mutex = MutexKt.m159733a(false);

    public PressGestureScopeImpl(Density density) {
        this.f6743b = density;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.f6743b.getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public float mo4383D1(float f3) {
        return this.f6743b.mo4383D1(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public long mo4384G0(long j3) {
        return this.f6743b.mo4384G0(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public int mo4385H1(long j3) {
        return this.f6743b.mo4385H1(j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public long mo4386O0(float f3) {
        return this.f6743b.mo4386O0(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public long mo4388R(long j3) {
        return this.f6743b.mo4388R(j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public float mo4389S(long j3) {
        return this.f6743b.mo4389S(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public long mo4390U(float f3) {
        return this.f6743b.mo4390U(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public int mo4391b1(float f3) {
        return this.f6743b.mo4391b1(f3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.PressGestureScope
    /* JADX INFO: renamed from: c1 */
    public Object mo4707c1(Continuation continuation) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        PressGestureScopeImpl pressGestureScopeImpl;
        if (continuation instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuation;
            int i3 = pressGestureScopeImpl$tryAwaitRelease$1.f6757o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.f6757o = i3 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuation);
            }
        } else {
            pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuation);
        }
        Object obj = pressGestureScopeImpl$tryAwaitRelease$1.f6755m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pressGestureScopeImpl$tryAwaitRelease$1.f6757o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.isReleased || this.isCanceled) {
                pressGestureScopeImpl = this;
            } else {
                Mutex mutex = this.mutex;
                pressGestureScopeImpl$tryAwaitRelease$1.f6754l = this;
                pressGestureScopeImpl$tryAwaitRelease$1.f6757o = 1;
                if (Mutex.DefaultImpls.m159707a(mutex, null, pressGestureScopeImpl$tryAwaitRelease$1, 1, null) == objF) {
                    return objF;
                }
                pressGestureScopeImpl = this;
            }
            return Boxing.m151433a(pressGestureScopeImpl.isReleased);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pressGestureScopeImpl = (PressGestureScopeImpl) pressGestureScopeImpl$tryAwaitRelease$1.f6754l;
        ResultKt.m150695b(obj);
        Mutex.DefaultImpls.m159709c(pressGestureScopeImpl.mutex, null, 1, null);
        return Boxing.m151433a(pressGestureScopeImpl.isReleased);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public float mo4392f1(long j3) {
        return this.f6743b.mo4392f1(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.f6743b.getDensity();
    }

    /* JADX INFO: renamed from: m */
    public final void m4709m() {
        this.isCanceled = true;
        Mutex.DefaultImpls.m159709c(this.mutex, null, 1, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m4710n() {
        this.isReleased = true;
        Mutex.DefaultImpls.m159709c(this.mutex, null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m4711p(Continuation continuation) {
        PressGestureScopeImpl$reset$1 pressGestureScopeImpl$reset$1;
        PressGestureScopeImpl pressGestureScopeImpl;
        if (continuation instanceof PressGestureScopeImpl$reset$1) {
            pressGestureScopeImpl$reset$1 = (PressGestureScopeImpl$reset$1) continuation;
            int i3 = pressGestureScopeImpl$reset$1.f6753o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$reset$1.f6753o = i3 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuation);
            }
        } else {
            pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuation);
        }
        Object obj = pressGestureScopeImpl$reset$1.f6751m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pressGestureScopeImpl$reset$1.f6753o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Mutex mutex = this.mutex;
            pressGestureScopeImpl$reset$1.f6750l = this;
            pressGestureScopeImpl$reset$1.f6753o = 1;
            if (Mutex.DefaultImpls.m159707a(mutex, null, pressGestureScopeImpl$reset$1, 1, null) == objF) {
                return objF;
            }
            pressGestureScopeImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pressGestureScopeImpl = (PressGestureScopeImpl) pressGestureScopeImpl$reset$1.f6750l;
            ResultKt.m150695b(obj);
        }
        pressGestureScopeImpl.isReleased = false;
        pressGestureScopeImpl.isCanceled = false;
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.PressGestureScope
    /* JADX INFO: renamed from: t1 */
    public Object mo4708t1(Continuation continuation) {
        PressGestureScopeImpl$awaitRelease$1 pressGestureScopeImpl$awaitRelease$1;
        if (continuation instanceof PressGestureScopeImpl$awaitRelease$1) {
            pressGestureScopeImpl$awaitRelease$1 = (PressGestureScopeImpl$awaitRelease$1) continuation;
            int i3 = pressGestureScopeImpl$awaitRelease$1.f6749n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$awaitRelease$1.f6749n = i3 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$awaitRelease$1 = new PressGestureScopeImpl$awaitRelease$1(this, continuation);
            }
        } else {
            pressGestureScopeImpl$awaitRelease$1 = new PressGestureScopeImpl$awaitRelease$1(this, continuation);
        }
        Object objMo4707c1 = pressGestureScopeImpl$awaitRelease$1.f6747l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pressGestureScopeImpl$awaitRelease$1.f6749n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo4707c1);
            pressGestureScopeImpl$awaitRelease$1.f6749n = 1;
            objMo4707c1 = mo4707c1(pressGestureScopeImpl$awaitRelease$1);
            if (objMo4707c1 == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo4707c1);
        }
        if (((Boolean) objMo4707c1).booleanValue()) {
            return Unit.f175455a;
        }
        throw new GestureCancellationException("The press gesture was canceled.");
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public float mo4394w(int i3) {
        return this.f6743b.mo4394w(i3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public float mo4395z0(float f3) {
        return this.f6743b.mo4395z0(f3);
    }
}
