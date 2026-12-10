package com.yandex.div.core.view2.errors;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\rJB\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorViewModel;", "", "", "showDetails", "", "errorCount", "warningCount", "", "errorDetails", "warningDetails", "<init>", "(ZIILjava/lang/String;Ljava/lang/String;)V", "e", "()Ljava/lang/String;", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "(ZIILjava/lang/String;Ljava/lang/String;)Lcom/yandex/div/core/view2/errors/ErrorViewModel;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Ljava/lang/String;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final /* data */ class ErrorViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean showDetails;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int errorCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int warningCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String errorDetails;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String warningDetails;

    public ErrorViewModel(boolean z2, int i3, int i4, String errorDetails, String warningDetails) {
        Intrinsics.m151744j(errorDetails, "errorDetails");
        Intrinsics.m151744j(warningDetails, "warningDetails");
        this.showDetails = z2;
        this.errorCount = i3;
        this.warningCount = i4;
        this.errorDetails = errorDetails;
        this.warningDetails = warningDetails;
    }

    public /* synthetic */ ErrorViewModel(boolean z2, int i3, int i4, String str, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) == 0 ? i4 : 0, (i5 & 8) != 0 ? "" : str, (i5 & 16) != 0 ? "" : str2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ErrorViewModel m122419b(ErrorViewModel errorViewModel, boolean z2, int i3, int i4, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = errorViewModel.showDetails;
        }
        if ((i5 & 2) != 0) {
            i3 = errorViewModel.errorCount;
        }
        int i6 = i3;
        if ((i5 & 4) != 0) {
            i4 = errorViewModel.warningCount;
        }
        int i7 = i4;
        if ((i5 & 8) != 0) {
            str = errorViewModel.errorDetails;
        }
        String str3 = str;
        if ((i5 & 16) != 0) {
            str2 = errorViewModel.warningDetails;
        }
        return errorViewModel.m122420a(z2, i6, i7, str3, str2);
    }

    /* JADX INFO: renamed from: a */
    public final ErrorViewModel m122420a(boolean showDetails, int errorCount, int warningCount, String errorDetails, String warningDetails) {
        Intrinsics.m151744j(errorDetails, "errorDetails");
        Intrinsics.m151744j(warningDetails, "warningDetails");
        return new ErrorViewModel(showDetails, errorCount, warningCount, errorDetails, warningDetails);
    }

    /* JADX INFO: renamed from: c */
    public final int m122421c() {
        int i3 = this.warningCount;
        if (i3 <= 0 || this.errorCount <= 0) {
            return i3 > 0 ? R.drawable.f131612d : R.drawable.f131609a;
        }
        return R.drawable.f131613e;
    }

    /* JADX INFO: renamed from: d */
    public final String m122422d() {
        int i3 = this.errorCount;
        if (i3 <= 0 || this.warningCount <= 0) {
            int i4 = this.warningCount;
            if (i4 > 0) {
                return String.valueOf(i4);
            }
            return i3 > 0 ? String.valueOf(i3) : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.errorCount);
        sb.append('/');
        sb.append(this.warningCount);
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public final String m122423e() {
        if (this.errorCount <= 0 || this.warningCount <= 0) {
            return this.warningCount > 0 ? this.warningDetails : this.errorDetails;
        }
        return this.errorDetails + "\n\n" + this.warningDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorViewModel)) {
            return false;
        }
        ErrorViewModel errorViewModel = (ErrorViewModel) other;
        return this.showDetails == errorViewModel.showDetails && this.errorCount == errorViewModel.errorCount && this.warningCount == errorViewModel.warningCount && Intrinsics.m151739e(this.errorDetails, errorViewModel.errorDetails) && Intrinsics.m151739e(this.warningDetails, errorViewModel.warningDetails);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowDetails() {
        return this.showDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z2 = this.showDetails;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return (((((((r2 * 31) + this.errorCount) * 31) + this.warningCount) * 31) + this.errorDetails.hashCode()) * 31) + this.warningDetails.hashCode();
    }

    public String toString() {
        return "ErrorViewModel(showDetails=" + this.showDetails + ", errorCount=" + this.errorCount + ", warningCount=" + this.warningCount + ", errorDetails=" + this.errorDetails + ", warningDetails=" + this.warningDetails + ')';
    }
}
