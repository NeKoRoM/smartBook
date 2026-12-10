package kotlin.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "<anonymous parameter 0>", "Lkotlin/coroutines/CoroutineContext$Element;", "element", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/Unit;Lkotlin/coroutines/CoroutineContext$Element;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class CombinedContext$writeReplace$1 extends Lambda implements Function2<Unit, CoroutineContext.Element, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CoroutineContext[] f175691g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Ref.IntRef f175692h;

    /* JADX INFO: renamed from: b */
    public final void m151412b(Unit unit, CoroutineContext.Element element) {
        Intrinsics.m151744j(unit, "<anonymous parameter 0>");
        Intrinsics.m151744j(element, "element");
        CoroutineContext[] coroutineContextArr = this.f175691g;
        Ref.IntRef intRef = this.f175692h;
        int i3 = intRef.f175967b;
        intRef.f175967b = i3 + 1;
        coroutineContextArr[i3] = element;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m151412b((Unit) obj, (CoroutineContext.Element) obj2);
        return Unit.f175455a;
    }
}
