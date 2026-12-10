package androidx.constraintlayout.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Landroidx/constraintlayout/compose/SpringBoundary;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SpringBoundary {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final SpringBoundary f31578c = new SpringBoundary("overshoot");

    /* JADX INFO: renamed from: d */
    private static final SpringBoundary f31579d = new SpringBoundary("bounceStart");

    /* JADX INFO: renamed from: e */
    private static final SpringBoundary f31580e = new SpringBoundary("bounceEnd");

    /* JADX INFO: renamed from: f */
    private static final SpringBoundary f31581f = new SpringBoundary("bounceBoth");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/constraintlayout/compose/SpringBoundary$Companion;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/SpringBoundary;", "Overshoot", "Landroidx/constraintlayout/compose/SpringBoundary;", "a", "()Landroidx/constraintlayout/compose/SpringBoundary;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SpringBoundary m24255a() {
            return SpringBoundary.f31578c;
        }
    }

    public SpringBoundary(String str) {
        this.name = str;
    }
}
