package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class SpeedChangingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: i */
    private final SpeedProvider f39720i;

    /* JADX INFO: renamed from: j */
    private final SonicAudioProcessor f39721j;

    /* JADX INFO: renamed from: k */
    private float f39722k;

    /* JADX INFO: renamed from: l */
    private long f39723l;

    /* JADX INFO: renamed from: m */
    private boolean f39724m;

    /* JADX INFO: renamed from: h */
    private boolean m32567h() {
        return this.f39722k != 1.0f;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: c */
    public AudioProcessor.AudioFormat mo32527c(AudioProcessor.AudioFormat audioFormat) {
        return this.f39721j.mo32523a(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: d */
    protected void mo32528d() {
        this.f39721j.flush();
        this.f39724m = false;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: e */
    protected void mo32529e() {
        if (this.f39724m) {
            return;
        }
        this.f39721j.queueEndOfStream();
        this.f39724m = true;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: f */
    protected void mo32530f() {
        this.f39722k = 1.0f;
        this.f39723l = 0L;
        this.f39721j.reset();
        this.f39724m = false;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        return m32567h() ? this.f39721j.getOutput() : super.getOutput();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f39721j.isEnded();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iM32960S0;
        long j3 = this.f39723l;
        AudioProcessor.AudioFormat audioFormat = this.f39669b;
        long jM32960S0 = Util.m32960S0(j3, 1000000L, ((long) audioFormat.f39664a) * ((long) audioFormat.f39667d));
        float fM32569b = this.f39720i.m32569b(jM32960S0);
        if (fM32569b != this.f39722k) {
            this.f39722k = fM32569b;
            if (m32567h()) {
                this.f39721j.m32566d(fM32569b);
                this.f39721j.m32565c(fM32569b);
            }
            flush();
        }
        int iLimit = byteBuffer.limit();
        long jM32568a = this.f39720i.m32568a(jM32960S0);
        if (jM32568a != C16907C.TIME_UNSET) {
            long j4 = jM32568a - jM32960S0;
            AudioProcessor.AudioFormat audioFormat2 = this.f39669b;
            iM32960S0 = (int) Util.m32960S0(j4, ((long) audioFormat2.f39664a) * ((long) audioFormat2.f39667d), 1000000L);
            int i3 = this.f39669b.f39667d;
            int i4 = i3 - (iM32960S0 % i3);
            if (i4 != i3) {
                iM32960S0 += i4;
            }
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + iM32960S0));
        } else {
            iM32960S0 = -1;
        }
        long jPosition = byteBuffer.position();
        if (m32567h()) {
            this.f39721j.queueInput(byteBuffer);
            if (iM32960S0 != -1 && ((long) byteBuffer.position()) - jPosition == iM32960S0) {
                this.f39721j.queueEndOfStream();
                this.f39724m = true;
            }
        } else {
            ByteBuffer byteBufferM32531g = m32531g(byteBuffer.remaining());
            if (byteBuffer.hasRemaining()) {
                byteBufferM32531g.put(byteBuffer);
            }
            byteBufferM32531g.flip();
        }
        this.f39723l += ((long) byteBuffer.position()) - jPosition;
        byteBuffer.limit(iLimit);
    }
}
