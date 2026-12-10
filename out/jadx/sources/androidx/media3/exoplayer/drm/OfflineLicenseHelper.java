package androidx.media3.exoplayer.drm;

import android.os.ConditionVariable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
@UnstableApi
public final class OfflineLicenseHelper {

    /* JADX INFO: renamed from: b */
    private static final Format f41640b = new Format.Builder().m31891Q(new DrmInitData(new DrmInitData.SchemeData[0])).m31882H();

    /* JADX INFO: renamed from: a */
    private final ConditionVariable f41641a;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.OfflineLicenseHelper$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C27741 implements DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ OfflineLicenseHelper f41642b;

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2785j.m35037c(this, i3, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
            AbstractC2785j.m35036b(this, i3, mediaPeriodId, i4);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo33971N(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2785j.m35035a(this, i3, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: Q */
        public void mo33972Q(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f41642b.f41641a.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: R */
        public void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            this.f41642b.f41641a.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f41642b.f41641a.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: u */
        public void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f41642b.f41641a.open();
        }
    }
}
