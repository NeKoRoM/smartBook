package com.fingerprintjs.android.fingerprint.signal_providers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\u0006j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "", "<init>", "(Ljava/lang/String;I)V", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Z", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public enum StabilityLevel {
    STABLE,
    OPTIMAL,
    UNIQUE;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72229a;

        static {
            int[] iArr = new int[StabilityLevel.values().length];
            iArr[StabilityLevel.STABLE.ordinal()] = 1;
            iArr[StabilityLevel.OPTIMAL.ordinal()] = 2;
            iArr[StabilityLevel.UNIQUE.ordinal()] = 3;
            f72229a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m66323b(StabilityLevel other) {
        Intrinsics.m151744j(other, "other");
        int[] iArr = WhenMappings.f72229a;
        int i3 = iArr[ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            int i4 = iArr[other.ordinal()];
            if (i4 != 1) {
                if (i4 == 2 || i4 == 3) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = iArr[other.ordinal()];
            if (i5 != 1 && i5 != 2) {
                if (i5 == 3) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }
}
