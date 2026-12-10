package androidx.compose.p005ui.input.nestedscroll;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.node.TraversableNode;
import androidx.compose.p005ui.node.TraversableNodeKt;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\"\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b \u0010\bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010/\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010$R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00108\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, m150671d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/Modifier$Node;", "connection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "dispatcher", "<init>", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "newDispatcher", "", "w2", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "x2", "()V", "v2", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b2", "c2", "y2", TtmlNode.TAG_P, "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setConnection", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "resolvedDispatcher", "", "r", "Ljava/lang/Object;", "M0", "()Ljava/lang/Object;", "traverseKey", "t2", "parentConnection", "Lkotlinx/coroutines/CoroutineScope;", "s2", "()Lkotlinx/coroutines/CoroutineScope;", "nestedCoroutineScope", "u2", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "parentNestedScrollNode", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NestedScrollNode extends Modifier.Node implements TraversableNode, NestedScrollConnection {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private NestedScrollConnection connection;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private NestedScrollDispatcher resolvedDispatcher;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Object traverseKey;

    public NestedScrollNode(NestedScrollConnection nestedScrollConnection, NestedScrollDispatcher nestedScrollDispatcher) {
        this.connection = nestedScrollConnection;
        this.resolvedDispatcher = nestedScrollDispatcher == null ? new NestedScrollDispatcher() : nestedScrollDispatcher;
        this.traverseKey = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s2 */
    public final CoroutineScope m19237s2() {
        CoroutineScope coroutineScopeM19228h;
        NestedScrollNode nestedScrollNodeM19242u2 = m19242u2();
        if ((nestedScrollNodeM19242u2 == null || (coroutineScopeM19228h = nestedScrollNodeM19242u2.m19237s2()) == null) && (coroutineScopeM19228h = this.resolvedDispatcher.getScope()) == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return coroutineScopeM19228h;
    }

    /* JADX INFO: renamed from: t2 */
    private final NestedScrollConnection m19238t2() {
        if (getIsAttached()) {
            return m19242u2();
        }
        return null;
    }

    /* JADX INFO: renamed from: v2 */
    private final void m19239v2() {
        if (this.resolvedDispatcher.getNestedScrollNode() == this) {
            this.resolvedDispatcher.m19230j(null);
        }
    }

    /* JADX INFO: renamed from: w2 */
    private final void m19240w2(NestedScrollDispatcher newDispatcher) {
        m19239v2();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new NestedScrollDispatcher();
        } else if (!Intrinsics.m151739e(newDispatcher, this.resolvedDispatcher)) {
            this.resolvedDispatcher = newDispatcher;
        }
        if (getIsAttached()) {
            m19241x2();
        }
    }

    /* JADX INFO: renamed from: x2 */
    private final void m19241x2() {
        this.resolvedDispatcher.m19230j(this);
        this.resolvedDispatcher.m19229i(new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollNode$updateDispatcherFields$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CoroutineScope invoke() {
                return this.f27763g.m19237s2();
            }
        });
        this.resolvedDispatcher.m19231k(m16944R1());
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        NestedScrollConnection nestedScrollConnectionM19238t2 = m19238t2();
        long jMo4740B1 = nestedScrollConnectionM19238t2 != null ? nestedScrollConnectionM19238t2.mo4740B1(available, source) : Offset.INSTANCE.m17474c();
        return Offset.m17467r(jMo4740B1, this.connection.mo4740B1(Offset.m17466q(available, jMo4740B1), source));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        NestedScrollNode$onPreFling$1 nestedScrollNode$onPreFling$1;
        long jM23699a;
        NestedScrollNode nestedScrollNode;
        long j4;
        if (continuation instanceof NestedScrollNode$onPreFling$1) {
            nestedScrollNode$onPreFling$1 = (NestedScrollNode$onPreFling$1) continuation;
            int i3 = nestedScrollNode$onPreFling$1.f27762p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPreFling$1.f27762p = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPreFling$1 = new NestedScrollNode$onPreFling$1(this, continuation);
            }
        } else {
            nestedScrollNode$onPreFling$1 = new NestedScrollNode$onPreFling$1(this, continuation);
        }
        Object objMo4741D0 = nestedScrollNode$onPreFling$1.f27760n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = nestedScrollNode$onPreFling$1.f27762p;
        if (i4 != 0) {
            if (i4 == 1) {
                j3 = nestedScrollNode$onPreFling$1.f27759m;
                nestedScrollNode = (NestedScrollNode) nestedScrollNode$onPreFling$1.f27758l;
                ResultKt.m150695b(objMo4741D0);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = nestedScrollNode$onPreFling$1.f27759m;
                ResultKt.m150695b(objMo4741D0);
            }
            return Velocity.m23685b(Velocity.m23695l(j4, ((Velocity) objMo4741D0).getPackedValue()));
        }
        ResultKt.m150695b(objMo4741D0);
        NestedScrollConnection nestedScrollConnectionM19238t2 = m19238t2();
        if (nestedScrollConnectionM19238t2 != null) {
            nestedScrollNode$onPreFling$1.f27758l = this;
            nestedScrollNode$onPreFling$1.f27759m = j3;
            nestedScrollNode$onPreFling$1.f27762p = 1;
            objMo4741D0 = nestedScrollConnectionM19238t2.mo4741D0(j3, nestedScrollNode$onPreFling$1);
            if (objMo4741D0 == objF) {
                return objF;
            }
            nestedScrollNode = this;
        } else {
            jM23699a = Velocity.INSTANCE.m23699a();
            nestedScrollNode = this;
        }
        long j5 = j3;
        j4 = jM23699a;
        NestedScrollConnection nestedScrollConnection = nestedScrollNode.connection;
        long jM23694k = Velocity.m23694k(j5, j4);
        nestedScrollNode$onPreFling$1.f27758l = null;
        nestedScrollNode$onPreFling$1.f27759m = j4;
        nestedScrollNode$onPreFling$1.f27762p = 2;
        objMo4741D0 = nestedScrollConnection.mo4741D0(jM23694k, nestedScrollNode$onPreFling$1);
        if (objMo4741D0 == objF) {
            return objF;
        }
        return Velocity.m23685b(Velocity.m23695l(j4, ((Velocity) objMo4741D0).getPackedValue()));
        jM23699a = ((Velocity) objMo4741D0).getPackedValue();
        long j6 = j3;
        j4 = jM23699a;
        NestedScrollConnection nestedScrollConnection2 = nestedScrollNode.connection;
        long jM23694k2 = Velocity.m23694k(j6, j4);
        nestedScrollNode$onPreFling$1.f27758l = null;
        nestedScrollNode$onPreFling$1.f27759m = j4;
        nestedScrollNode$onPreFling$1.f27762p = 2;
        objMo4741D0 = nestedScrollConnection2.mo4741D0(jM23694k2, nestedScrollNode$onPreFling$1);
        if (objMo4741D0 == objF) {
            return objF;
        }
        return Velocity.m23685b(Velocity.m23695l(j4, ((Velocity) objMo4741D0).getPackedValue()));
    }

    @Override // androidx.compose.p005ui.node.TraversableNode
    /* JADX INFO: renamed from: M0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        long j5;
        long j6;
        NestedScrollNode nestedScrollNode;
        long j7;
        long jM23699a;
        long j8;
        if (continuation instanceof NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (NestedScrollNode$onPostFling$1) continuation;
            int i3 = nestedScrollNode$onPostFling$1.f27757q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.f27757q = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, continuation);
            }
        } else {
            nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, continuation);
        }
        Object objMo4742Q = nestedScrollNode$onPostFling$1.f27755o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = nestedScrollNode$onPostFling$1.f27757q;
        if (i4 != 0) {
            if (i4 == 1) {
                long j9 = nestedScrollNode$onPostFling$1.f27754n;
                long j10 = nestedScrollNode$onPostFling$1.f27753m;
                nestedScrollNode = (NestedScrollNode) nestedScrollNode$onPostFling$1.f27752l;
                ResultKt.m150695b(objMo4742Q);
                j6 = j9;
                j5 = j10;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j8 = nestedScrollNode$onPostFling$1.f27753m;
                ResultKt.m150695b(objMo4742Q);
            }
            jM23699a = ((Velocity) objMo4742Q).getPackedValue();
            j7 = j8;
            return Velocity.m23685b(Velocity.m23695l(j7, jM23699a));
        }
        ResultKt.m150695b(objMo4742Q);
        NestedScrollConnection nestedScrollConnection = this.connection;
        nestedScrollNode$onPostFling$1.f27752l = this;
        j5 = j3;
        nestedScrollNode$onPostFling$1.f27753m = j5;
        j6 = j4;
        nestedScrollNode$onPostFling$1.f27754n = j6;
        nestedScrollNode$onPostFling$1.f27757q = 1;
        objMo4742Q = nestedScrollConnection.mo4742Q(j3, j4, nestedScrollNode$onPostFling$1);
        if (objMo4742Q == objF) {
            return objF;
        }
        nestedScrollNode = this;
        long packedValue = ((Velocity) objMo4742Q).getPackedValue();
        NestedScrollConnection nestedScrollConnectionM19238t2 = nestedScrollNode.m19238t2();
        if (nestedScrollConnectionM19238t2 != null) {
            long jM23695l = Velocity.m23695l(j5, packedValue);
            long jM23694k = Velocity.m23694k(j6, packedValue);
            nestedScrollNode$onPostFling$1.f27752l = null;
            nestedScrollNode$onPostFling$1.f27753m = packedValue;
            nestedScrollNode$onPostFling$1.f27757q = 2;
            objMo4742Q = nestedScrollConnectionM19238t2.mo4742Q(jM23695l, jM23694k, nestedScrollNode$onPostFling$1);
            if (objMo4742Q == objF) {
                return objF;
            }
            j8 = packedValue;
            jM23699a = ((Velocity) objMo4742Q).getPackedValue();
            j7 = j8;
        } else {
            j7 = packedValue;
            jM23699a = Velocity.INSTANCE.m23699a();
        }
        return Velocity.m23685b(Velocity.m23695l(j7, jM23699a));
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        m19241x2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        m19239v2();
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        long jMo4744f0 = this.connection.mo4744f0(consumed, available, source);
        NestedScrollConnection nestedScrollConnectionM19238t2 = m19238t2();
        return Offset.m17467r(jMo4744f0, nestedScrollConnectionM19238t2 != null ? nestedScrollConnectionM19238t2.mo4744f0(Offset.m17467r(consumed, jMo4744f0), Offset.m17466q(available, jMo4744f0), source) : Offset.INSTANCE.m17474c());
    }

    /* JADX INFO: renamed from: u2 */
    public final NestedScrollNode m19242u2() {
        if (getIsAttached()) {
            return (NestedScrollNode) TraversableNodeKt.m20745b(this);
        }
        return null;
    }

    /* JADX INFO: renamed from: y2 */
    public final void m19243y2(NestedScrollConnection connection, NestedScrollDispatcher dispatcher) {
        this.connection = connection;
        m19240w2(dispatcher);
    }
}
