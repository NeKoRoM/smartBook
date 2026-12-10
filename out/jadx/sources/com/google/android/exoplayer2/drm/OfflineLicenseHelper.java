package com.google.android.exoplayer2.drm;

import android.os.ConditionVariable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
@Deprecated
public final class OfflineLicenseHelper {

    /* JADX INFO: renamed from: b */
    private static final Format f75192b = new Format.Builder().m67616O(new DrmInitData(new DrmInitData.SchemeData[0])).m67608G();

    /* JADX INFO: renamed from: a */
    private final ConditionVariable f75193a;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.OfflineLicenseHelper$1 */
    /* JADX INFO: loaded from: classes7.dex */
    class C98351 implements DrmSessionEventListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ OfflineLicenseHelper f75194b;

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4) {
            AbstractC9845j.m69256b(this, i3, mediaPeriodId, i4);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: C */
        public void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f75194b.f75193a.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: L */
        public void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f75194b.f75193a.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC9845j.m69255a(this, i3, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: Q */
        public void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            this.f75194b.f75193a.open();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: W */
        public /* synthetic */ void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC9845j.m69257c(this, i3, mediaPeriodId);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: z */
        public void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f75194b.f75193a.open();
        }
    }
}
