package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Stable
@ExperimentalFoundationApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \t2\u00020\u0001:\u0001\fJ'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "", "", "offset", "size", "containerSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFF)F", "Landroidx/compose/animation/core/AnimationSpec;", "a", "()Landroidx/compose/animation/core/AnimationSpec;", "scrollAnimationSpec", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface BringIntoViewSpec {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f6334a;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec$Companion;", "", "<init>", "()V", "", "offset", "size", "containerSize", "a", "(FFF)F", "Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/AnimationSpec;", "c", "()Landroidx/compose/animation/core/AnimationSpec;", "DefaultScrollAnimationSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "DefaultBringIntoViewSpec", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f6334a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final AnimationSpec DefaultScrollAnimationSpec = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final BringIntoViewSpec DefaultBringIntoViewSpec = new BringIntoViewSpec() { // from class: androidx.compose.foundation.gestures.BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1
            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            /* JADX INFO: renamed from: a */
            public /* synthetic */ AnimationSpec mo4506a() {
                return AbstractC0649b.m4876b(this);
            }

            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            /* JADX INFO: renamed from: b */
            public /* synthetic */ float mo4507b(float f3, float f4, float f5) {
                return AbstractC0649b.m4875a(this, f3, f4, f5);
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final float m4508a(float offset, float size, float containerSize) {
            float f3 = size + offset;
            if ((offset >= 0.0f && f3 <= containerSize) || (offset < 0.0f && f3 > containerSize)) {
                return 0.0f;
            }
            float f4 = f3 - containerSize;
            return Math.abs(offset) < Math.abs(f4) ? offset : f4;
        }

        /* JADX INFO: renamed from: b */
        public final BringIntoViewSpec m4509b() {
            return DefaultBringIntoViewSpec;
        }

        /* JADX INFO: renamed from: c */
        public final AnimationSpec m4510c() {
            return DefaultScrollAnimationSpec;
        }
    }

    /* JADX INFO: renamed from: a */
    AnimationSpec mo4506a();

    /* JADX INFO: renamed from: b */
    float mo4507b(float offset, float size, float containerSize);
}
