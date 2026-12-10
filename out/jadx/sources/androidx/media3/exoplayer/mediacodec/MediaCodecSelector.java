package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface MediaCodecSelector {

    /* JADX INFO: renamed from: a */
    public static final MediaCodecSelector f42260a = new MediaCodecSelector() { // from class: androidx.media3.exoplayer.mediacodec.p
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
        /* JADX INFO: renamed from: a */
        public final List mo35566a(String str, boolean z2, boolean z3) {
            return MediaCodecUtil.m35606t(str, z2, z3);
        }
    };

    /* JADX INFO: renamed from: a */
    List mo35566a(String str, boolean z2, boolean z3);
}
