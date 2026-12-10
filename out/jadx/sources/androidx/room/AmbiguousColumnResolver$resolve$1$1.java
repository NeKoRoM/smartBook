package androidx.room;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"", "startIndex", "endIndex", "", "Landroidx/room/AmbiguousColumnResolver$ResultColumn;", "resultColumnsSublist", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IILjava/util/List;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class AmbiguousColumnResolver$resolve$1$1 extends Lambda implements Function3<Integer, Integer, List<? extends AmbiguousColumnResolver.ResultColumn>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String[] f46966g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f46967h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ int f46968i;

    /* JADX INFO: renamed from: b */
    public final void m40308b(int i3, int i4, List resultColumnsSublist) {
        Object next;
        Intrinsics.m151744j(resultColumnsSublist, "resultColumnsSublist");
        String[] strArr = this.f46966g;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Iterator it = resultColumnsSublist.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(str, ((AmbiguousColumnResolver.ResultColumn) next).getName()));
            AmbiguousColumnResolver.ResultColumn resultColumn = (AmbiguousColumnResolver.ResultColumn) next;
            if (resultColumn == null) {
                return;
            }
            arrayList.add(Integer.valueOf(resultColumn.getIndex()));
        }
        ((List) this.f46967h.get(this.f46968i)).add(new AmbiguousColumnResolver.Match(new IntRange(i3, i4 - 1), arrayList));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m40308b(((Number) obj).intValue(), ((Number) obj2).intValue(), (List) obj3);
        return Unit.f175455a;
    }
}
