package androidx.compose.runtime;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/runtime/SkippableUpdater;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/compose/runtime/Composer;", "composer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "", "e", "(Landroidx/compose/runtime/Composer;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;)I", "other", "", "c", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/Composer;", "getComposer$annotations", "()V", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class SkippableUpdater<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Composer composer;

    private /* synthetic */ SkippableUpdater(Composer composer) {
        this.composer = composer;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ SkippableUpdater m15529a(Composer composer) {
        return new SkippableUpdater(composer);
    }

    /* JADX INFO: renamed from: b */
    public static Composer m15530b(Composer composer) {
        return composer;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m15531c(Composer composer, Object obj) {
        return (obj instanceof SkippableUpdater) && Intrinsics.m151739e(composer, ((SkippableUpdater) obj).getComposer());
    }

    /* JADX INFO: renamed from: d */
    public static int m15532d(Composer composer) {
        return composer.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static String m15533e(Composer composer) {
        return "SkippableUpdater(composer=" + composer + ')';
    }

    public boolean equals(Object obj) {
        return m15531c(this.composer, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ Composer getComposer() {
        return this.composer;
    }

    public int hashCode() {
        return m15532d(this.composer);
    }

    public String toString() {
        return m15533e(this.composer);
    }
}
