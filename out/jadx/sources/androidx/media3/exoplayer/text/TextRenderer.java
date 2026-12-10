package androidx.media3.exoplayer.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.text.CueDecoder;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private SubtitleInputBuffer f43143A;

    /* JADX INFO: renamed from: B */
    private SubtitleOutputBuffer f43144B;

    /* JADX INFO: renamed from: C */
    private SubtitleOutputBuffer f43145C;

    /* JADX INFO: renamed from: D */
    private int f43146D;

    /* JADX INFO: renamed from: E */
    private final Handler f43147E;

    /* JADX INFO: renamed from: F */
    private final TextOutput f43148F;

    /* JADX INFO: renamed from: G */
    private final FormatHolder f43149G;

    /* JADX INFO: renamed from: H */
    private boolean f43150H;

    /* JADX INFO: renamed from: I */
    private boolean f43151I;

    /* JADX INFO: renamed from: J */
    private Format f43152J;

    /* JADX INFO: renamed from: K */
    private long f43153K;

    /* JADX INFO: renamed from: L */
    private long f43154L;

    /* JADX INFO: renamed from: M */
    private long f43155M;

    /* JADX INFO: renamed from: t */
    private final CueDecoder f43156t;

    /* JADX INFO: renamed from: u */
    private final DecoderInputBuffer f43157u;

    /* JADX INFO: renamed from: v */
    private CuesResolver f43158v;

    /* JADX INFO: renamed from: w */
    private final SubtitleDecoderFactory f43159w;

    /* JADX INFO: renamed from: x */
    private boolean f43160x;

    /* JADX INFO: renamed from: y */
    private int f43161y;

    /* JADX INFO: renamed from: z */
    private SubtitleDecoder f43162z;

    public TextRenderer(TextOutput textOutput, Looper looper) {
        this(textOutput, looper, SubtitleDecoderFactory.f43141a);
    }

    public TextRenderer(TextOutput textOutput, Looper looper, SubtitleDecoderFactory subtitleDecoderFactory) {
        super(3);
        this.f43148F = (TextOutput) Assertions.m32644e(textOutput);
        this.f43147E = looper == null ? null : Util.m33030u(looper, this);
        this.f43159w = subtitleDecoderFactory;
        this.f43156t = new CueDecoder();
        this.f43157u = new DecoderInputBuffer(1);
        this.f43149G = new FormatHolder();
        this.f43155M = C16907C.TIME_UNSET;
        this.f43153K = C16907C.TIME_UNSET;
        this.f43154L = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: M */
    private void m36432M() {
        m36446b0(new CueGroup(ImmutableList.m80208z(), m36435P(this.f43154L)));
    }

    /* JADX INFO: renamed from: N */
    private long m36433N(long j3) {
        int nextEventTimeIndex = this.f43144B.getNextEventTimeIndex(j3);
        if (nextEventTimeIndex == 0 || this.f43144B.getEventTimeCount() == 0) {
            return this.f43144B.f40333c;
        }
        if (nextEventTimeIndex != -1) {
            return this.f43144B.getEventTime(nextEventTimeIndex - 1);
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f43144B;
        return subtitleOutputBuffer.getEventTime(subtitleOutputBuffer.getEventTimeCount() - 1);
    }

    /* JADX INFO: renamed from: O */
    private long m36434O() {
        if (this.f43146D == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.m32644e(this.f43144B);
        if (this.f43146D >= this.f43144B.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f43144B.getEventTime(this.f43146D);
    }

    /* JADX INFO: renamed from: P */
    private long m36435P(long j3) {
        Assertions.m32646g(j3 != C16907C.TIME_UNSET);
        Assertions.m32646g(this.f43153K != C16907C.TIME_UNSET);
        return j3 - this.f43153K;
    }

    /* JADX INFO: renamed from: Q */
    private void m36436Q(SubtitleDecoderException subtitleDecoderException) {
        Log.m32762d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f43152J, subtitleDecoderException);
        m36432M();
        m36445Z();
    }

    /* JADX INFO: renamed from: R */
    private void m36437R() {
        this.f43160x = true;
        this.f43162z = this.f43159w.mo36431b((Format) Assertions.m32644e(this.f43152J));
    }

    /* JADX INFO: renamed from: S */
    private void m36438S(CueGroup cueGroup) {
        this.f43148F.onCues(cueGroup.f39826b);
        this.f43148F.onCues(cueGroup);
    }

    /* JADX INFO: renamed from: T */
    private static boolean m36439T(Format format) {
        return Objects.equals(format.f38947n, "application/x-media3-cues");
    }

    /* JADX INFO: renamed from: U */
    private boolean m36440U(long j3) {
        if (this.f43150H || m33441J(this.f43149G, this.f43157u, 0) != -4) {
            return false;
        }
        if (this.f43157u.m33355h()) {
            this.f43150H = true;
            return false;
        }
        this.f43157u.m33369p();
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(this.f43157u.f40325f);
        CuesWithTiming cuesWithTimingM37888a = this.f43156t.m37888a(this.f43157u.f40327h, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f43157u.mo33350b();
        return this.f43158v.mo36422d(cuesWithTimingM37888a, j3);
    }

    /* JADX INFO: renamed from: V */
    private void m36441V() {
        this.f43143A = null;
        this.f43146D = -1;
        SubtitleOutputBuffer subtitleOutputBuffer = this.f43144B;
        if (subtitleOutputBuffer != null) {
            subtitleOutputBuffer.mo33372m();
            this.f43144B = null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.f43145C;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.mo33372m();
            this.f43145C = null;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m36442W() {
        m36441V();
        ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).release();
        this.f43162z = null;
        this.f43161y = 0;
    }

    /* JADX INFO: renamed from: X */
    private void m36443X(long j3) {
        boolean zM36440U = m36440U(j3);
        long jMo36420b = this.f43158v.mo36420b(this.f43154L);
        if (jMo36420b == Long.MIN_VALUE && this.f43150H && !zM36440U) {
            this.f43151I = true;
        }
        if (jMo36420b != Long.MIN_VALUE && jMo36420b <= j3) {
            zM36440U = true;
        }
        if (zM36440U) {
            ImmutableList immutableListMo36419a = this.f43158v.mo36419a(j3);
            long jMo36423e = this.f43158v.mo36423e(j3);
            m36446b0(new CueGroup(immutableListMo36419a, m36435P(jMo36423e)));
            this.f43158v.mo36421c(jMo36423e);
        }
        this.f43154L = j3;
    }

    /* JADX INFO: renamed from: Y */
    private void m36444Y(long j3) {
        boolean z2;
        this.f43154L = j3;
        if (this.f43145C == null) {
            ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).setPositionUs(j3);
            try {
                this.f43145C = (SubtitleOutputBuffer) ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException e3) {
                m36436Q(e3);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f43144B != null) {
            long jM36434O = m36434O();
            z2 = false;
            while (jM36434O <= j3) {
                this.f43146D++;
                jM36434O = m36434O();
                z2 = true;
            }
        } else {
            z2 = false;
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f43145C;
        if (subtitleOutputBuffer != null) {
            if (subtitleOutputBuffer.m33355h()) {
                if (!z2 && m36434O() == Long.MAX_VALUE) {
                    if (this.f43161y == 2) {
                        m36445Z();
                    } else {
                        m36441V();
                        this.f43151I = true;
                    }
                }
            } else if (subtitleOutputBuffer.f40333c <= j3) {
                SubtitleOutputBuffer subtitleOutputBuffer2 = this.f43144B;
                if (subtitleOutputBuffer2 != null) {
                    subtitleOutputBuffer2.mo33372m();
                }
                this.f43146D = subtitleOutputBuffer.getNextEventTimeIndex(j3);
                this.f43144B = subtitleOutputBuffer;
                this.f43145C = null;
                z2 = true;
            }
        }
        if (z2) {
            Assertions.m32644e(this.f43144B);
            m36446b0(new CueGroup(this.f43144B.getCues(j3), m36435P(m36433N(j3))));
        }
        if (this.f43161y == 2) {
            return;
        }
        while (!this.f43150H) {
            try {
                SubtitleInputBuffer subtitleInputBuffer = this.f43143A;
                if (subtitleInputBuffer == null) {
                    subtitleInputBuffer = (SubtitleInputBuffer) ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).dequeueInputBuffer();
                    if (subtitleInputBuffer == null) {
                        return;
                    } else {
                        this.f43143A = subtitleInputBuffer;
                    }
                }
                if (this.f43161y == 1) {
                    subtitleInputBuffer.m33359l(4);
                    ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).queueInputBuffer(subtitleInputBuffer);
                    this.f43143A = null;
                    this.f43161y = 2;
                    return;
                }
                int iM33441J = m33441J(this.f43149G, subtitleInputBuffer, 0);
                if (iM33441J == -4) {
                    if (subtitleInputBuffer.m33355h()) {
                        this.f43150H = true;
                        this.f43160x = false;
                    } else {
                        Format format = this.f43149G.f40669b;
                        if (format == null) {
                            return;
                        }
                        subtitleInputBuffer.f44847l = format.f38951r;
                        subtitleInputBuffer.m33369p();
                        this.f43160x &= !subtitleInputBuffer.m33357j();
                    }
                    if (!this.f43160x) {
                        if (subtitleInputBuffer.f40327h < m33458v()) {
                            subtitleInputBuffer.m33349a(Integer.MIN_VALUE);
                        }
                        ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).queueInputBuffer(subtitleInputBuffer);
                        this.f43143A = null;
                    }
                } else if (iM33441J == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e4) {
                m36436Q(e4);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m36445Z() {
        m36442W();
        m36437R();
    }

    /* JADX INFO: renamed from: b0 */
    private void m36446b0(CueGroup cueGroup) {
        Handler handler = this.f43147E;
        if (handler != null) {
            handler.obtainMessage(0, cueGroup).sendToTarget();
        } else {
            m36438S(cueGroup);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) {
        this.f43154L = j3;
        CuesResolver cuesResolver = this.f43158v;
        if (cuesResolver != null) {
            cuesResolver.clear();
        }
        m36432M();
        this.f43150H = false;
        this.f43151I = false;
        this.f43155M = C16907C.TIME_UNSET;
        Format format = this.f43152J;
        if (format == null || m36439T(format)) {
            return;
        }
        if (this.f43161y != 0) {
            m36445Z();
        } else {
            m36441V();
            ((SubtitleDecoder) Assertions.m32644e(this.f43162z)).flush();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f43153K = j4;
        Format format = formatArr[0];
        this.f43152J = format;
        if (m36439T(format)) {
            this.f43158v = this.f43152J.f38931G == 1 ? new MergingCuesResolver() : new ReplacingCuesResolver();
        } else if (this.f43162z != null) {
            this.f43161y = 1;
        } else {
            m36437R();
        }
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo33987a(Format format) {
        if (m36439T(format) || this.f43159w.mo36430a(format)) {
            return AbstractC2909r1.m35802c(format.f38934J == 0 ? 4 : 2);
        }
        return MimeTypes.m32129q(format.f38947n) ? AbstractC2909r1.m35802c(1) : AbstractC2909r1.m35802c(0);
    }

    /* JADX INFO: renamed from: a0 */
    public void m36447a0(long j3) {
        Assertions.m32646g(isCurrentStreamFinal());
        this.f43155M = j3;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m36438S((CueGroup) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f43151I;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) {
        if (isCurrentStreamFinal()) {
            long j5 = this.f43155M;
            if (j5 != C16907C.TIME_UNSET && j3 >= j5) {
                m36441V();
                this.f43151I = true;
            }
        }
        if (this.f43151I) {
            return;
        }
        if (!m36439T((Format) Assertions.m32644e(this.f43152J))) {
            m36444Y(j3);
        } else {
            Assertions.m32644e(this.f43158v);
            m36443X(j3);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f43152J = null;
        this.f43155M = C16907C.TIME_UNSET;
        m36432M();
        this.f43153K = C16907C.TIME_UNSET;
        this.f43154L = C16907C.TIME_UNSET;
        if (this.f43162z != null) {
            m36442W();
        }
    }
}
