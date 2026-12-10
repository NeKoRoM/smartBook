package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.FunctionN;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Stable
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000b\"\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Landroidx/compose/runtime/internal/ComposableLambdaNImpl;", "Landroidx/compose/runtime/internal/ComposableLambdaN;", "Landroidx/compose/runtime/Composer;", "composer", "", "c", "(Landroidx/compose/runtime/Composer;)V", "", "params", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "", "args", "L", "([Ljava/lang/Object;)Ljava/lang/Object;", "I", "getKey", "()I", C14170v8.h.f104159W, "", "Z", "tracked", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getArity", "arity", "f", "Ljava/lang/Object;", "_block", "Landroidx/compose/runtime/RecomposeScope;", "g", "Landroidx/compose/runtime/RecomposeScope;", "scope", "", "h", "Ljava/util/List;", "scopes", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposableLambdaNImpl implements ComposableLambdaN {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean tracked;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int arity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Object _block;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private RecomposeScope scope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List scopes;

    /* JADX INFO: renamed from: b */
    private final int m16519b(int params) {
        int i3 = params - 2;
        for (int i4 = 1; i4 * 10 < i3; i4++) {
            i3--;
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    private final void m16520c(Composer composer) {
        RecomposeScope recomposeScopeMo14906I;
        if (!this.tracked || (recomposeScopeMo14906I = composer.mo14906I()) == null) {
            return;
        }
        composer.mo14932m(recomposeScopeMo14906I);
        if (ComposableLambdaKt.m16517f(this.scope, recomposeScopeMo14906I)) {
            this.scope = recomposeScopeMo14906I;
            return;
        }
        List list = this.scopes;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.scopes = arrayList;
            arrayList.add(recomposeScopeMo14906I);
            return;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (ComposableLambdaKt.m16517f((RecomposeScope) list.get(i3), recomposeScopeMo14906I)) {
                list.set(i3, recomposeScopeMo14906I);
                return;
            }
        }
        list.add(recomposeScopeMo14906I);
    }

    @Override // kotlin.jvm.functions.FunctionN
    /* JADX INFO: renamed from: L */
    public Object mo16521L(final Object... args) {
        final int iM16519b = m16519b(args.length);
        Object obj = args[iM16519b];
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.compose.runtime.Composer");
        Object[] array = ArraysKt.m150979h1(args, RangesKt.m151920u(0, args.length - 1)).toArray(new Object[0]);
        Object obj2 = args[args.length - 1];
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Composer composerMo14944y = ((Composer) obj).mo14944y(this.key);
        m16520c(composerMo14944y);
        int iM16515d = iIntValue | (composerMo14944y.mo14935p(this) ? ComposableLambdaKt.m16515d(iM16519b) : ComposableLambdaKt.m16518g(iM16519b));
        Object obj3 = this._block;
        Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.m151794b(array);
        spreadBuilder.m151793a(Integer.valueOf(iM16515d));
        Object objMo16521L = ((FunctionN) obj3).mo16521L(spreadBuilder.m151796d(new Object[spreadBuilder.m151795c()]));
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.internal.ComposableLambdaNImpl$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m16522b(Composer composer, int i3) {
                    Object[] array2 = ArraysKt.m150979h1(args, RangesKt.m151920u(0, iM16519b)).toArray(new Object[0]);
                    Object obj4 = args[iM16519b + 1];
                    Intrinsics.m151742h(obj4, "null cannot be cast to non-null type kotlin.Int");
                    int iM15433a = RecomposeScopeImplKt.m15433a(((Integer) obj4).intValue());
                    int length = (args.length - iM16519b) - 2;
                    Object[] objArr = new Object[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        Object obj5 = args[iM16519b + 2 + i4];
                        Intrinsics.m151742h(obj5, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i4] = Integer.valueOf(RecomposeScopeImplKt.m15433a(((Integer) obj5).intValue()));
                    }
                    ComposableLambdaNImpl composableLambdaNImpl = this;
                    SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
                    spreadBuilder2.m151794b(array2);
                    spreadBuilder2.m151793a(composer);
                    spreadBuilder2.m151793a(Integer.valueOf(iM15433a | 1));
                    spreadBuilder2.m151794b(objArr);
                    composableLambdaNImpl.mo16521L(spreadBuilder2.m151796d(new Object[spreadBuilder2.m151795c()]));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    m16522b((Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            });
        }
        return objMo16521L;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }
}
