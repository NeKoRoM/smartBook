package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0653f {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m4883a(TransformScope transformScope, float f3, long j3, float f4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        if ((i3 & 2) != 0) {
            j3 = Offset.INSTANCE.m17474c();
        }
        if ((i3 & 4) != 0) {
            f4 = 0.0f;
        }
        transformScope.mo4575a(f3, j3, f4);
    }
}
