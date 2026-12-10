package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\bJ\"\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/layout/ContentScale;", "", "Landroidx/compose/ui/geometry/Size;", "srcSize", "dstSize", "Landroidx/compose/ui/layout/ScaleFactor;", "a", "(JJ)J", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface ContentScale {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f28030a;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\bR \u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\bR \u0010\u001d\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u0015\u0010\u001bR \u0010 \u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u0005\u0010\b¨\u0006!"}, m150671d2 = {"Landroidx/compose/ui/layout/ContentScale$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/layout/ContentScale;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/layout/ContentScale;", "a", "()Landroidx/compose/ui/layout/ContentScale;", "getCrop$annotations", "Crop", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getFit$annotations", "Fit", "getFillHeight", "getFillHeight$annotations", "FillHeight", "e", "getFillWidth$annotations", "FillWidth", "f", "getInside$annotations", "Inside", "Landroidx/compose/ui/layout/FixedScale;", "g", "Landroidx/compose/ui/layout/FixedScale;", "()Landroidx/compose/ui/layout/FixedScale;", "getNone$annotations", "None", "h", "getFillBounds$annotations", "FillBounds", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f28030a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final ContentScale Crop = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Crop$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                float fM19630f = ContentScaleKt.m19630f(srcSize, dstSize);
                return ScaleFactorKt.m19834a(fM19630f, fM19630f);
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final ContentScale Fit = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                float fM19631g = ContentScaleKt.m19631g(srcSize, dstSize);
                return ScaleFactorKt.m19834a(fM19631g, fM19631g);
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final ContentScale FillHeight = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillHeight$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                float fM19629e = ContentScaleKt.m19629e(srcSize, dstSize);
                return ScaleFactorKt.m19834a(fM19629e, fM19629e);
            }
        };

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final ContentScale FillWidth = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillWidth$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                float fM19632h = ContentScaleKt.m19632h(srcSize, dstSize);
                return ScaleFactorKt.m19834a(fM19632h, fM19632h);
            }
        };

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final ContentScale Inside = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Inside$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                if (Size.m17537i(srcSize) <= Size.m17537i(dstSize) && Size.m17535g(srcSize) <= Size.m17535g(dstSize)) {
                    return ScaleFactorKt.m19834a(1.0f, 1.0f);
                }
                float fM19631g = ContentScaleKt.m19631g(srcSize, dstSize);
                return ScaleFactorKt.m19834a(fM19631g, fM19631g);
            }
        };

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final FixedScale None = new FixedScale(1.0f);

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final ContentScale FillBounds = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillBounds$1
            @Override // androidx.compose.p005ui.layout.ContentScale
            /* JADX INFO: renamed from: a */
            public long mo19618a(long srcSize, long dstSize) {
                return ScaleFactorKt.m19834a(ContentScaleKt.m19632h(srcSize, dstSize), ContentScaleKt.m19629e(srcSize, dstSize));
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ContentScale m19619a() {
            return Crop;
        }

        /* JADX INFO: renamed from: b */
        public final ContentScale m19620b() {
            return FillBounds;
        }

        /* JADX INFO: renamed from: c */
        public final ContentScale m19621c() {
            return FillWidth;
        }

        /* JADX INFO: renamed from: d */
        public final ContentScale m19622d() {
            return Fit;
        }

        /* JADX INFO: renamed from: e */
        public final ContentScale m19623e() {
            return Inside;
        }

        /* JADX INFO: renamed from: f */
        public final FixedScale m19624f() {
            return None;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo19618a(long srcSize, long dstSize);
}
