package androidx.p507navigation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@NavDestinationDsl
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001c\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR*\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0003\u0010\u0010R*\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\f\u0010\u0010R,\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00062\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/navigation/NavArgumentBuilder;", "", "Landroidx/navigation/NavArgument$Builder;", "a", "Landroidx/navigation/NavArgument$Builder;", "builder", "Landroidx/navigation/NavType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/navigation/NavType;", "_type", "", "value", "c", "Z", "getNullable", "()Z", "(Z)V", "nullable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getUnknownDefaultValuePresent$navigation_common_release", "unknownDefaultValuePresent", "getType", "()Landroidx/navigation/NavType;", "(Landroidx/navigation/NavType;)V", "type", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NavArgumentBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NavArgument.Builder builder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private NavType _type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean nullable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean unknownDefaultValuePresent;

    /* JADX INFO: renamed from: a */
    public final void m38549a(boolean z2) {
        this.nullable = z2;
        this.builder.m38546c(z2);
    }

    /* JADX INFO: renamed from: b */
    public final void m38550b(NavType value) {
        Intrinsics.m151744j(value, "value");
        this._type = value;
        this.builder.m38547d(value);
    }

    /* JADX INFO: renamed from: c */
    public final void m38551c(boolean z2) {
        this.unknownDefaultValuePresent = z2;
        this.builder.m38548e(z2);
    }
}
