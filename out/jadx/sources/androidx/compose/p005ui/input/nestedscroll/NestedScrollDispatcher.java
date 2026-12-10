package androidx.compose.p005ui.input.nestedscroll;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b'\u0010#R\u0016\u0010,\u001a\u0004\u0018\u00010)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JI)J", "consumed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "f", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "j", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;)V", "nestedScrollNode", "Lkotlin/Function0;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function0;", "getCalculateNestedScrollScope$ui_release", "()Lkotlin/jvm/functions/Function0;", "i", "(Lkotlin/jvm/functions/Function0;)V", "calculateNestedScrollScope", "Lkotlinx/coroutines/CoroutineScope;", "h", "()Lkotlinx/coroutines/CoroutineScope;", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/coroutines/CoroutineScope;)V", "scope", "e", "coroutineScope", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "g", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "parent", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NestedScrollDispatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private NestedScrollNode nestedScrollNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function0 calculateNestedScrollScope = new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineScope invoke() {
            return this.f27740g.getScope();
        }
    };

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private CoroutineScope scope;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m19221a(long j3, long j4, Continuation continuation) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        long jM23699a;
        if (continuation instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuation;
            int i3 = nestedScrollDispatcher$dispatchPostFling$1.f27743n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.f27743n = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuation);
            }
        } else {
            nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuation);
        }
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$2 = nestedScrollDispatcher$dispatchPostFling$1;
        Object objMo4742Q = nestedScrollDispatcher$dispatchPostFling$2.f27741l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = nestedScrollDispatcher$dispatchPostFling$2.f27743n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo4742Q);
            NestedScrollConnection nestedScrollConnectionM19227g = m19227g();
            if (nestedScrollConnectionM19227g != null) {
                nestedScrollDispatcher$dispatchPostFling$2.f27743n = 1;
                objMo4742Q = nestedScrollConnectionM19227g.mo4742Q(j3, j4, nestedScrollDispatcher$dispatchPostFling$2);
                if (objMo4742Q == objF) {
                    return objF;
                }
            } else {
                jM23699a = Velocity.INSTANCE.m23699a();
            }
            return Velocity.m23685b(jM23699a);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objMo4742Q);
        jM23699a = ((Velocity) objMo4742Q).getPackedValue();
        return Velocity.m23685b(jM23699a);
    }

    /* JADX INFO: renamed from: b */
    public final long m19222b(long consumed, long available, int source) {
        NestedScrollConnection nestedScrollConnectionM19227g = m19227g();
        return nestedScrollConnectionM19227g != null ? nestedScrollConnectionM19227g.mo4744f0(consumed, available, source) : Offset.INSTANCE.m17474c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m19223c(long j3, Continuation continuation) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        long jM23699a;
        if (continuation instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuation;
            int i3 = nestedScrollDispatcher$dispatchPreFling$1.f27746n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.f27746n = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuation);
            }
        } else {
            nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuation);
        }
        Object objMo4741D0 = nestedScrollDispatcher$dispatchPreFling$1.f27744l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = nestedScrollDispatcher$dispatchPreFling$1.f27746n;
        if (i4 == 0) {
            ResultKt.m150695b(objMo4741D0);
            NestedScrollConnection nestedScrollConnectionM19227g = m19227g();
            if (nestedScrollConnectionM19227g != null) {
                nestedScrollDispatcher$dispatchPreFling$1.f27746n = 1;
                objMo4741D0 = nestedScrollConnectionM19227g.mo4741D0(j3, nestedScrollDispatcher$dispatchPreFling$1);
                if (objMo4741D0 == objF) {
                    return objF;
                }
            } else {
                jM23699a = Velocity.INSTANCE.m23699a();
            }
            return Velocity.m23685b(jM23699a);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objMo4741D0);
        jM23699a = ((Velocity) objMo4741D0).getPackedValue();
        return Velocity.m23685b(jM23699a);
    }

    /* JADX INFO: renamed from: d */
    public final long m19224d(long available, int source) {
        NestedScrollConnection nestedScrollConnectionM19227g = m19227g();
        return nestedScrollConnectionM19227g != null ? nestedScrollConnectionM19227g.mo4740B1(available, source) : Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: e */
    public final CoroutineScope m19225e() {
        CoroutineScope coroutineScope = (CoroutineScope) this.calculateNestedScrollScope.invoke();
        if (coroutineScope != null) {
            return coroutineScope;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final NestedScrollNode getNestedScrollNode() {
        return this.nestedScrollNode;
    }

    /* JADX INFO: renamed from: g */
    public final NestedScrollConnection m19227g() {
        NestedScrollNode nestedScrollNode = this.nestedScrollNode;
        if (nestedScrollNode != null) {
            return nestedScrollNode.m19242u2();
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: i */
    public final void m19229i(Function0 function0) {
        this.calculateNestedScrollScope = function0;
    }

    /* JADX INFO: renamed from: j */
    public final void m19230j(NestedScrollNode nestedScrollNode) {
        this.nestedScrollNode = nestedScrollNode;
    }

    /* JADX INFO: renamed from: k */
    public final void m19231k(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }
}
