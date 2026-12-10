package com.google.android.exoplayer2.text;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class TextRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private SubtitleDecoder f78832A;

    /* JADX INFO: renamed from: B */
    private SubtitleInputBuffer f78833B;

    /* JADX INFO: renamed from: C */
    private SubtitleOutputBuffer f78834C;

    /* JADX INFO: renamed from: D */
    private SubtitleOutputBuffer f78835D;

    /* JADX INFO: renamed from: E */
    private int f78836E;

    /* JADX INFO: renamed from: F */
    private long f78837F;

    /* JADX INFO: renamed from: G */
    private long f78838G;

    /* JADX INFO: renamed from: H */
    private long f78839H;

    /* JADX INFO: renamed from: r */
    private final Handler f78840r;

    /* JADX INFO: renamed from: s */
    private final TextOutput f78841s;

    /* JADX INFO: renamed from: t */
    private final SubtitleDecoderFactory f78842t;

    /* JADX INFO: renamed from: u */
    private final FormatHolder f78843u;

    /* JADX INFO: renamed from: v */
    private boolean f78844v;

    /* JADX INFO: renamed from: w */
    private boolean f78845w;

    /* JADX INFO: renamed from: x */
    private boolean f78846x;

    /* JADX INFO: renamed from: y */
    private int f78847y;

    /* JADX INFO: renamed from: z */
    private Format f78848z;

    /* JADX INFO: renamed from: B */
    private void m72251B() {
        m72261M(new CueGroup(ImmutableList.m80208z(), m72254E(this.f78839H)));
    }

    /* JADX INFO: renamed from: C */
    private long m72252C(long j3) {
        int nextEventTimeIndex = this.f78834C.getNextEventTimeIndex(j3);
        if (nextEventTimeIndex == 0 || this.f78834C.getEventTimeCount() == 0) {
            return this.f78834C.f75040c;
        }
        if (nextEventTimeIndex != -1) {
            return this.f78834C.getEventTime(nextEventTimeIndex - 1);
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f78834C;
        return subtitleOutputBuffer.getEventTime(subtitleOutputBuffer.getEventTimeCount() - 1);
    }

    /* JADX INFO: renamed from: D */
    private long m72253D() {
        if (this.f78836E == -1) {
            return Long.MAX_VALUE;
        }
        Assertions.m73586e(this.f78834C);
        if (this.f78836E >= this.f78834C.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f78834C.getEventTime(this.f78836E);
    }

    /* JADX INFO: renamed from: E */
    private long m72254E(long j3) {
        Assertions.m73588g(j3 != C16907C.TIME_UNSET);
        Assertions.m73588g(this.f78838G != C16907C.TIME_UNSET);
        return j3 - this.f78838G;
    }

    /* JADX INFO: renamed from: F */
    private void m72255F(SubtitleDecoderException subtitleDecoderException) {
        Log.m73737d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f78848z, subtitleDecoderException);
        m72251B();
        m72260K();
    }

    /* JADX INFO: renamed from: G */
    private void m72256G() {
        this.f78846x = true;
        this.f78832A = this.f78842t.mo72245b((Format) Assertions.m73586e(this.f78848z));
    }

    /* JADX INFO: renamed from: H */
    private void m72257H(CueGroup cueGroup) {
        this.f78841s.onCues(cueGroup.f78805b);
        this.f78841s.onCues(cueGroup);
    }

    /* JADX INFO: renamed from: I */
    private void m72258I() {
        this.f78833B = null;
        this.f78836E = -1;
        SubtitleOutputBuffer subtitleOutputBuffer = this.f78834C;
        if (subtitleOutputBuffer != null) {
            subtitleOutputBuffer.mo69066m();
            this.f78834C = null;
        }
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.f78835D;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.mo69066m();
            this.f78835D = null;
        }
    }

    /* JADX INFO: renamed from: J */
    private void m72259J() {
        m72258I();
        ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).release();
        this.f78832A = null;
        this.f78847y = 0;
    }

    /* JADX INFO: renamed from: K */
    private void m72260K() {
        m72259J();
        m72256G();
    }

    /* JADX INFO: renamed from: M */
    private void m72261M(CueGroup cueGroup) {
        Handler handler = this.f78840r;
        if (handler != null) {
            handler.obtainMessage(0, cueGroup).sendToTarget();
        } else {
            m72257H(cueGroup);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m72262L(long j3) {
        Assertions.m73588g(isCurrentStreamFinal());
        this.f78837F = j3;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo67966a(Format format) {
        if (this.f78842t.mo72244a(format)) {
            return AbstractC10020r1.m70603b(format.f73584I == 0 ? 4 : 2);
        }
        return MimeTypes.m73781r(format.f73597n) ? AbstractC10020r1.m70603b(1) : AbstractC10020r1.m70603b(0);
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m72257H((CueGroup) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f78845w;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f78848z = null;
        this.f78837F = C16907C.TIME_UNSET;
        m72251B();
        this.f78838G = C16907C.TIME_UNSET;
        this.f78839H = C16907C.TIME_UNSET;
        m72259J();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) {
        this.f78839H = j3;
        m72251B();
        this.f78844v = false;
        this.f78845w = false;
        this.f78837F = C16907C.TIME_UNSET;
        if (this.f78847y != 0) {
            m72260K();
        } else {
            m72258I();
            ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) {
        boolean z2;
        this.f78839H = j3;
        if (isCurrentStreamFinal()) {
            long j5 = this.f78837F;
            if (j5 != C16907C.TIME_UNSET && j3 >= j5) {
                m72258I();
                this.f78845w = true;
            }
        }
        if (this.f78845w) {
            return;
        }
        if (this.f78835D == null) {
            ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).setPositionUs(j3);
            try {
                this.f78835D = (SubtitleOutputBuffer) ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException e3) {
                m72255F(e3);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f78834C != null) {
            long jM72253D = m72253D();
            z2 = false;
            while (jM72253D <= j3) {
                this.f78836E++;
                jM72253D = m72253D();
                z2 = true;
            }
        } else {
            z2 = false;
        }
        SubtitleOutputBuffer subtitleOutputBuffer = this.f78835D;
        if (subtitleOutputBuffer != null) {
            if (subtitleOutputBuffer.m69048h()) {
                if (!z2 && m72253D() == Long.MAX_VALUE) {
                    if (this.f78847y == 2) {
                        m72260K();
                    } else {
                        m72258I();
                        this.f78845w = true;
                    }
                }
            } else if (subtitleOutputBuffer.f75040c <= j3) {
                SubtitleOutputBuffer subtitleOutputBuffer2 = this.f78834C;
                if (subtitleOutputBuffer2 != null) {
                    subtitleOutputBuffer2.mo69066m();
                }
                this.f78836E = subtitleOutputBuffer.getNextEventTimeIndex(j3);
                this.f78834C = subtitleOutputBuffer;
                this.f78835D = null;
                z2 = true;
            }
        }
        if (z2) {
            Assertions.m73586e(this.f78834C);
            m72261M(new CueGroup(this.f78834C.getCues(j3), m72254E(m72252C(j3))));
        }
        if (this.f78847y == 2) {
            return;
        }
        while (!this.f78844v) {
            try {
                SubtitleInputBuffer subtitleInputBuffer = this.f78833B;
                if (subtitleInputBuffer == null) {
                    subtitleInputBuffer = (SubtitleInputBuffer) ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).dequeueInputBuffer();
                    if (subtitleInputBuffer == null) {
                        return;
                    } else {
                        this.f78833B = subtitleInputBuffer;
                    }
                }
                if (this.f78847y == 1) {
                    subtitleInputBuffer.m69052l(4);
                    ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).queueInputBuffer(subtitleInputBuffer);
                    this.f78833B = null;
                    this.f78847y = 2;
                    return;
                }
                int iM67228y = m67228y(this.f78843u, subtitleInputBuffer, 0);
                if (iM67228y == -4) {
                    if (subtitleInputBuffer.m69048h()) {
                        this.f78844v = true;
                        this.f78846x = false;
                    } else {
                        Format format = this.f78843u.f73643b;
                        if (format == null) {
                            return;
                        }
                        subtitleInputBuffer.f78829l = format.f73601r;
                        subtitleInputBuffer.m69063p();
                        this.f78846x &= !subtitleInputBuffer.m69050j();
                    }
                    if (!this.f78846x) {
                        ((SubtitleDecoder) Assertions.m73586e(this.f78832A)).queueInputBuffer(subtitleInputBuffer);
                        this.f78833B = null;
                    }
                } else if (iM67228y == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e4) {
                m72255F(e4);
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        this.f78838G = j4;
        this.f78848z = formatArr[0];
        if (this.f78832A != null) {
            this.f78847y = 1;
        } else {
            m72256G();
        }
    }
}
