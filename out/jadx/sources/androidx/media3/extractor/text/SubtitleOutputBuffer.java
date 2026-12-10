package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderOutputBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {

    /* JADX INFO: renamed from: g */
    private Subtitle f44848g;

    /* JADX INFO: renamed from: h */
    private long f44849h;

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        super.mo33350b();
        this.f44848g = null;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List getCues(long j3) {
        return ((Subtitle) Assertions.m32644e(this.f44848g)).getCues(j3 - this.f44849h);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i3) {
        return ((Subtitle) Assertions.m32644e(this.f44848g)).getEventTime(i3) + this.f44849h;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return ((Subtitle) Assertions.m32644e(this.f44848g)).getEventTimeCount();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        return ((Subtitle) Assertions.m32644e(this.f44848g)).getNextEventTimeIndex(j3 - this.f44849h);
    }

    /* JADX INFO: renamed from: n */
    public void m37915n(long j3, Subtitle subtitle, long j4) {
        this.f40333c = j3;
        this.f44848g = subtitle;
        if (j4 != Long.MAX_VALUE) {
            j3 = j4;
        }
        this.f44849h = j3;
    }
}
