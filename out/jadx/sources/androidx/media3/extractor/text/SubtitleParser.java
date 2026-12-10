package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface SubtitleParser {

    public interface Factory {
        /* JADX INFO: renamed from: a */
        boolean mo37894a(Format format);

        /* JADX INFO: renamed from: b */
        int mo37895b(Format format);

        /* JADX INFO: renamed from: c */
        SubtitleParser mo37896c(Format format);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class OutputOptions {

        /* JADX INFO: renamed from: c */
        private static final OutputOptions f44850c = new OutputOptions(C16907C.TIME_UNSET, false);

        /* JADX INFO: renamed from: a */
        public final long f44851a;

        /* JADX INFO: renamed from: b */
        public final boolean f44852b;

        private OutputOptions(long j3, boolean z2) {
            this.f44851a = j3;
            this.f44852b = z2;
        }

        /* JADX INFO: renamed from: b */
        public static OutputOptions m37920b() {
            return f44850c;
        }

        /* JADX INFO: renamed from: c */
        public static OutputOptions m37921c(long j3) {
            return new OutputOptions(j3, true);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo37916a(byte[] bArr, int i3, int i4, OutputOptions outputOptions, Consumer consumer);

    /* JADX INFO: renamed from: b */
    void mo37917b(byte[] bArr, OutputOptions outputOptions, Consumer consumer);

    /* JADX INFO: renamed from: c */
    Subtitle mo37918c(byte[] bArr, int i3, int i4);

    void reset();
}
