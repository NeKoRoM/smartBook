package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "", "", "playTimeNanos", "", "initialValue", "initialVelocity", "e", "(JFF)F", "c", "(FF)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FF)F", "a", "()F", "absVelocityThreshold", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface FloatDecayAnimationSpec {
    /* JADX INFO: renamed from: a */
    float mo3162a();

    /* JADX INFO: renamed from: b */
    float mo3163b(long playTimeNanos, float initialValue, float initialVelocity);

    /* JADX INFO: renamed from: c */
    long mo3164c(float initialValue, float initialVelocity);

    /* JADX INFO: renamed from: d */
    float mo3165d(float initialValue, float initialVelocity);

    /* JADX INFO: renamed from: e */
    float mo3166e(long playTimeNanos, float initialValue, float initialVelocity);
}
