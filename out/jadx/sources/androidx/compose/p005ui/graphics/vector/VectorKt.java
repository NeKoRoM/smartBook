package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.BlendModeColorFilter;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\t\u001a\u00020\b*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\b*\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0017\u0010\u001a\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016\"\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m150671d2 = {"", "pathStr", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "a", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/compose/ui/graphics/Color;", "other", "", "f", "(JJ)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "g", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "EmptyPath", "Landroidx/compose/ui/graphics/StrokeCap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", "DefaultStrokeLineCap", "Landroidx/compose/ui/graphics/StrokeJoin;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DefaultStrokeLineJoin", "Landroidx/compose/ui/graphics/BlendMode;", "getDefaultTintBlendMode", "DefaultTintBlendMode", "J", "getDefaultTintColor", "()J", "DefaultTintColor", "Landroidx/compose/ui/graphics/PathFillType;", "DefaultFillType", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class VectorKt {

    /* JADX INFO: renamed from: a */
    private static final List f27327a = CollectionsKt.m151042n();

    /* JADX INFO: renamed from: b */
    private static final int f27328b = StrokeCap.INSTANCE.m18176a();

    /* JADX INFO: renamed from: c */
    private static final int f27329c = StrokeJoin.INSTANCE.m18190b();

    /* JADX INFO: renamed from: d */
    private static final int f27330d = BlendMode.INSTANCE.m17782z();

    /* JADX INFO: renamed from: e */
    private static final long f27331e = Color.INSTANCE.m17841e();

    /* JADX INFO: renamed from: f */
    private static final int f27332f = PathFillType.INSTANCE.m18050b();

    /* JADX INFO: renamed from: a */
    public static final List m19013a(String str) {
        return str == null ? f27327a : new PathParser().m18945a(str).m18947d();
    }

    /* JADX INFO: renamed from: b */
    public static final int m19014b() {
        return f27332f;
    }

    /* JADX INFO: renamed from: c */
    public static final int m19015c() {
        return f27328b;
    }

    /* JADX INFO: renamed from: d */
    public static final int m19016d() {
        return f27329c;
    }

    /* JADX INFO: renamed from: e */
    public static final List m19017e() {
        return f27327a;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19018f(long j3, long j4) {
        return Color.m17833s(j3) == Color.m17833s(j4) && Color.m17832r(j3) == Color.m17832r(j4) && Color.m17830p(j3) == Color.m17830p(j4);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m19019g(ColorFilter colorFilter) {
        if (colorFilter instanceof BlendModeColorFilter) {
            BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
            int blendMode = blendModeColorFilter.getBlendMode();
            BlendMode.Companion companion = BlendMode.INSTANCE;
            if (BlendMode.m17724F(blendMode, companion.m17782z()) || BlendMode.m17724F(blendModeColorFilter.getBlendMode(), companion.m17755B())) {
                return true;
            }
        } else if (colorFilter == null) {
            return true;
        }
        return false;
    }
}
