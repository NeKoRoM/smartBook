package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Stable;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Stable
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00028\u0000¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/StableValue;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "value", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/String;", "", "c", "(Ljava/lang/Object;)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
final class StableValue<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object value;

    /* JADX INFO: renamed from: a */
    public static Object m6390a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6391b(Object obj, Object obj2) {
        return (obj2 instanceof StableValue) && Intrinsics.m151739e(obj, ((StableValue) obj2).getValue());
    }

    /* JADX INFO: renamed from: c */
    public static int m6392c(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static String m6393d(Object obj) {
        return "StableValue(value=" + obj + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ Object getValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return m6391b(this.value, obj);
    }

    public int hashCode() {
        return m6392c(this.value);
    }

    public String toString() {
        return m6393d(this.value);
    }
}
