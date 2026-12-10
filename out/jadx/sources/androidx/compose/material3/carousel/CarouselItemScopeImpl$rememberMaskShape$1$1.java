package androidx.compose.material3.carousel;

import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.OutlineKt;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/unit/LayoutDirection;", "direction", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/Path;JLandroidx/compose/ui/unit/LayoutDirection;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class CarouselItemScopeImpl$rememberMaskShape$1$1 extends Lambda implements Function3<Path, Size, LayoutDirection, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CarouselItemScopeImpl f21992g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Shape f21993h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Density f21994i;

    /* JADX INFO: renamed from: b */
    public final void m13501b(Path path, long j3, LayoutDirection layoutDirection) {
        Rect rectM17505x = this.f21992g.getItemInfo().mo13494a().m17505x(SizeKt.m17546c(j3));
        OutlineKt.m18019a(path, this.f21993h.mo3980a(rectM17505x.m17498q(), layoutDirection, this.f21994i));
        path.mo17662g(OffsetKt.m17475a(rectM17505x.m17496o(), rectM17505x.m17499r()));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m13501b((Path) obj, ((Size) obj2).getPackedValue(), (LayoutDirection) obj3);
        return Unit.f175455a;
    }
}
