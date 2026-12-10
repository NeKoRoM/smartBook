package androidx.room;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "Landroidx/room/AmbiguousColumnResolver$Match;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class AmbiguousColumnResolver$resolve$4 extends Lambda implements Function1<List<? extends AmbiguousColumnResolver.Match>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Ref.ObjectRef f46971g;

    /* JADX INFO: renamed from: b */
    public final void m40310b(List it) {
        Intrinsics.m151744j(it, "it");
        AmbiguousColumnResolver.Solution solutionM40307a = AmbiguousColumnResolver.Solution.INSTANCE.m40307a(it);
        if (solutionM40307a.compareTo((AmbiguousColumnResolver.Solution) this.f46971g.f175969b) < 0) {
            this.f46971g.f175969b = solutionM40307a;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m40310b((List) obj);
        return Unit.f175455a;
    }
}
