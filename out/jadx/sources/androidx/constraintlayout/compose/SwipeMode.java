package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&BW\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m150671d2 = {"Landroidx/constraintlayout/compose/SwipeMode;", "", "", "name", "", "springMass", "springStiffness", "springDamping", "springThreshold", "Landroidx/constraintlayout/compose/SpringBoundary;", "springBoundary", "maxVelocity", "maxAcceleration", "<init>", "(Ljava/lang/String;FFFFLandroidx/constraintlayout/compose/SpringBoundary;FF)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getSpringMass$constraintlayout_compose_release", "()F", "c", "getSpringStiffness$constraintlayout_compose_release", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getSpringDamping$constraintlayout_compose_release", "e", "getSpringThreshold$constraintlayout_compose_release", "f", "Landroidx/constraintlayout/compose/SpringBoundary;", "getSpringBoundary$constraintlayout_compose_release", "()Landroidx/constraintlayout/compose/SpringBoundary;", "g", "getMaxVelocity$constraintlayout_compose_release", "h", "getMaxAcceleration$constraintlayout_compose_release", "i", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwipeMode {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: j */
    private static final SwipeMode f31597j;

    /* JADX INFO: renamed from: k */
    private static final SwipeMode f31598k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float springMass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float springStiffness;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float springDamping;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float springThreshold;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final SpringBoundary springBoundary;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float maxVelocity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float maxAcceleration;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/constraintlayout/compose/SwipeMode$Companion;", "", "<init>", "()V", "", "maxVelocity", "maxAcceleration", "Landroidx/constraintlayout/compose/SwipeMode;", "c", "(FF)Landroidx/constraintlayout/compose/SwipeMode;", "mass", "stiffness", "damping", "threshold", "Landroidx/constraintlayout/compose/SpringBoundary;", "boundary", "a", "(FFFFLandroidx/constraintlayout/compose/SpringBoundary;)Landroidx/constraintlayout/compose/SwipeMode;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ SwipeMode m24261b(Companion companion, float f3, float f4, float f5, float f6, SpringBoundary springBoundary, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                f3 = 1.0f;
            }
            float f7 = (i3 & 2) != 0 ? 400.0f : f4;
            float f8 = (i3 & 4) != 0 ? 10.0f : f5;
            float f9 = (i3 & 8) != 0 ? 0.01f : f6;
            if ((i3 & 16) != 0) {
                springBoundary = SpringBoundary.INSTANCE.m24255a();
            }
            return companion.m24263a(f3, f7, f8, f9, springBoundary);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ SwipeMode m24262d(Companion companion, float f3, float f4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                f3 = 4.0f;
            }
            if ((i3 & 2) != 0) {
                f4 = 1.2f;
            }
            return companion.m24264c(f3, f4);
        }

        /* JADX INFO: renamed from: a */
        public final SwipeMode m24263a(float mass, float stiffness, float damping, float threshold, SpringBoundary boundary) {
            return new SwipeMode("spring", mass, stiffness, damping, threshold, boundary, 0.0f, 0.0f, PsExtractor.AUDIO_STREAM, null);
        }

        /* JADX INFO: renamed from: c */
        public final SwipeMode m24264c(float maxVelocity, float maxAcceleration) {
            return new SwipeMode("velocity", 0.0f, 0.0f, 0.0f, 0.0f, null, maxVelocity, maxAcceleration, 62, null);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f31597j = Companion.m24262d(companion, 0.0f, 0.0f, 3, null);
        f31598k = Companion.m24261b(companion, 0.0f, 0.0f, 0.0f, 0.0f, null, 31, null);
    }

    public SwipeMode(String str, float f3, float f4, float f5, float f6, SpringBoundary springBoundary, float f7, float f8) {
        this.name = str;
        this.springMass = f3;
        this.springStiffness = f4;
        this.springDamping = f5;
        this.springThreshold = f6;
        this.springBoundary = springBoundary;
        this.maxVelocity = f7;
        this.maxAcceleration = f8;
    }

    public /* synthetic */ SwipeMode(String str, float f3, float f4, float f5, float f6, SpringBoundary springBoundary, float f7, float f8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 1.0f : f3, (i3 & 4) != 0 ? 400.0f : f4, (i3 & 8) != 0 ? 10.0f : f5, (i3 & 16) != 0 ? 0.01f : f6, (i3 & 32) != 0 ? SpringBoundary.INSTANCE.m24255a() : springBoundary, (i3 & 64) != 0 ? 4.0f : f7, (i3 & 128) != 0 ? 1.2f : f8);
    }
}
