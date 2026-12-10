package androidx.constraintlayout.compose;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Landroidx/constraintlayout/compose/ChainStyle;", "", "", "name", "", "bias", "<init>", "(Ljava/lang/String;Ljava/lang/Float;)V", "a", "Ljava/lang/String;", "getName$constraintlayout_compose_release", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Float;", "getBias$constraintlayout_compose_release", "()Ljava/lang/Float;", "c", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ChainStyle {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: d */
    private static final ChainStyle f31013d;

    /* JADX INFO: renamed from: e */
    private static final ChainStyle f31014e;

    /* JADX INFO: renamed from: f */
    private static final ChainStyle f31015f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Float bias;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/constraintlayout/compose/ChainStyle$Companion;", "", "<init>", "()V", "", "bias", "Landroidx/constraintlayout/compose/ChainStyle;", "a", "(F)Landroidx/constraintlayout/compose/ChainStyle;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ChainStyle m23960a(float bias) {
            return new ChainStyle("packed", Float.valueOf(bias));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        int i3 = 2;
        f31013d = new ChainStyle("spread", 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
        f31014e = new ChainStyle("spread_inside", 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
        f31015f = companion.m23960a(0.5f);
    }

    public ChainStyle(String str, Float f3) {
        this.name = str;
        this.bias = f3;
    }

    public /* synthetic */ ChainStyle(String str, Float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : f3);
    }
}
