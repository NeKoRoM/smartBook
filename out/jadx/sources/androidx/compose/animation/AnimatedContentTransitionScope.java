package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\bJ\u001e\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H¦\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/ContentTransform;", "Landroidx/compose/animation/SizeTransform;", "sizeTransform", "c", "(Landroidx/compose/animation/ContentTransform;Landroidx/compose/animation/SizeTransform;)Landroidx/compose/animation/ContentTransform;", "SlideDirection", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface AnimatedContentTransitionScope<S> extends Transition.Segment<S> {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \f2\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "", "", "value", "a", "(I)I", "", "e", "(I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "Companion", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Immutable
    @JvmInline
    public static final class SlideDirection {

        /* JADX INFO: renamed from: c */
        private static final int f4271c = m2702a(0);

        /* JADX INFO: renamed from: d */
        private static final int f4272d = m2702a(1);

        /* JADX INFO: renamed from: e */
        private static final int f4273e = m2702a(2);

        /* JADX INFO: renamed from: f */
        private static final int f4274f = m2702a(3);

        /* JADX INFO: renamed from: g */
        private static final int f4275g = m2702a(4);

        /* JADX INFO: renamed from: h */
        private static final int f4276h = m2702a(5);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int value;

        /* JADX INFO: renamed from: a */
        public static int m2702a(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m2703b(int i3, Object obj) {
            return (obj instanceof SlideDirection) && i3 == ((SlideDirection) obj).getValue();
        }

        /* JADX INFO: renamed from: c */
        public static final boolean m2704c(int i3, int i4) {
            return i3 == i4;
        }

        /* JADX INFO: renamed from: d */
        public static int m2705d(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: e */
        public static String m2706e(int i3) {
            if (m2704c(i3, f4271c)) {
                return "Left";
            }
            if (m2704c(i3, f4272d)) {
                return "Right";
            }
            if (m2704c(i3, f4273e)) {
                return "Up";
            }
            if (m2704c(i3, f4274f)) {
                return "Down";
            }
            if (m2704c(i3, f4275g)) {
                return "Start";
            }
            return m2704c(i3, f4276h) ? "End" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m2703b(this.value, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ int getValue() {
            return this.value;
        }

        public int hashCode() {
            return m2705d(this.value);
        }

        public String toString() {
            return m2706e(this.value);
        }
    }

    /* JADX INFO: renamed from: c */
    ContentTransform mo2701c(ContentTransform contentTransform, SizeTransform sizeTransform);
}
