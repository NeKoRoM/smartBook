package androidx.compose.animation;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.layout.LookaheadScope;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@ExperimentalSharedTransitionApi
@Stable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "", "m", "()Z", "isTransitionActive", "OverlayClip", "PlaceHolderSize", "ResizeMode", "SharedContentState", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SharedTransitionScope extends LookaheadScope {

    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "state", "Landroidx/compose/ui/geometry/Rect;", "bounds", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/graphics/Path;", "a", "(Landroidx/compose/animation/SharedTransitionScope$SharedContentState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Path;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface OverlayClip {
        /* JADX INFO: renamed from: a */
        Path mo3075a(SharedContentState state, Rect bounds, LayoutDirection layoutDirection, Density density);
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0007J\"\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "", "Landroidx/compose/ui/unit/IntSize;", "contentSize", "animatedSize", "a", "(JJ)J", "Companion", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface PlaceHolderSize {

        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "getAnimatedSize", "()Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "animatedSize", "c", "getContentSize", "contentSize", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f4638a = new Companion();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private static final PlaceHolderSize animatedSize = new PlaceHolderSize() { // from class: androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$animatedSize$1
                @Override // androidx.compose.animation.SharedTransitionScope.PlaceHolderSize
                /* JADX INFO: renamed from: a */
                public final long mo3076a(long j3, long j4) {
                    return j4;
                }
            };

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private static final PlaceHolderSize contentSize = new PlaceHolderSize() { // from class: androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$contentSize$1
                @Override // androidx.compose.animation.SharedTransitionScope.PlaceHolderSize
                /* JADX INFO: renamed from: a */
                public final long mo3076a(long j3, long j4) {
                    return j3;
                }
            };

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: a */
        long mo3076a(long contentSize, long animatedSize);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "", "Companion", "Landroidx/compose/animation/RemeasureImpl;", "Landroidx/compose/animation/ScaleToBoundsImpl;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface ResizeMode {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$ResizeMode$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "getRemeasureToBounds", "()Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "RemeasureToBounds", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f4643a = new Companion();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private static final ResizeMode RemeasureToBounds = RemeasureImpl.f4580a;

            private Companion() {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005R/\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0016R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "", "a", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", C14170v8.h.f104159W, "Landroidx/compose/animation/SharedElementInternalState;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/animation/SharedElementInternalState;", "g", "(Landroidx/compose/animation/SharedElementInternalState;)V", "internalState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "nonNullInternalState", "", "f", "()Z", "isMatchFound", "Landroidx/compose/ui/graphics/Path;", "()Landroidx/compose/ui/graphics/Path;", "clipPathInOverlay", "e", "()Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "parentSharedContentState", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class SharedContentState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final MutableState internalState;

        /* JADX INFO: renamed from: d */
        private final SharedElementInternalState m3077d() {
            SharedElementInternalState sharedElementInternalStateM3079b = m3079b();
            if (sharedElementInternalStateM3079b != null) {
                return sharedElementInternalStateM3079b;
            }
            throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized.");
        }

        /* JADX INFO: renamed from: a */
        public final Path m3078a() {
            return m3077d().getClipPathInOverlay();
        }

        /* JADX INFO: renamed from: b */
        public final SharedElementInternalState m3079b() {
            return (SharedElementInternalState) this.internalState.getValue();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: e */
        public final SharedContentState m3081e() {
            SharedElementInternalState parentState = m3077d().getParentState();
            if (parentState != null) {
                return parentState.m3066t();
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m3082f() {
            SharedElement sharedElementM3063p;
            SharedElementInternalState sharedElementInternalStateM3079b = m3079b();
            if (sharedElementInternalStateM3079b == null || (sharedElementM3063p = sharedElementInternalStateM3079b.m3063p()) == null) {
                return false;
            }
            return sharedElementM3063p.m3029d();
        }

        /* JADX INFO: renamed from: g */
        public final void m3083g(SharedElementInternalState sharedElementInternalState) {
            this.internalState.setValue(sharedElementInternalState);
        }
    }

    /* JADX INFO: renamed from: m */
    boolean mo3074m();
}
