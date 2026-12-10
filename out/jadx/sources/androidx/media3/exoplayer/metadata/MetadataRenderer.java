package androidx.media3.exoplayer.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.metadata.MetadataDecoder;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class MetadataRenderer extends BaseRenderer implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private boolean f42282A;

    /* JADX INFO: renamed from: B */
    private long f42283B;

    /* JADX INFO: renamed from: C */
    private Metadata f42284C;

    /* JADX INFO: renamed from: D */
    private long f42285D;

    /* JADX INFO: renamed from: t */
    private final MetadataDecoderFactory f42286t;

    /* JADX INFO: renamed from: u */
    private final MetadataOutput f42287u;

    /* JADX INFO: renamed from: v */
    private final Handler f42288v;

    /* JADX INFO: renamed from: w */
    private final MetadataInputBuffer f42289w;

    /* JADX INFO: renamed from: x */
    private final boolean f42290x;

    /* JADX INFO: renamed from: y */
    private MetadataDecoder f42291y;

    /* JADX INFO: renamed from: z */
    private boolean f42292z;

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper) {
        this(metadataOutput, looper, MetadataDecoderFactory.f42281a);
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory) {
        this(metadataOutput, looper, metadataDecoderFactory, false);
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory, boolean z2) {
        super(5);
        this.f42287u = (MetadataOutput) Assertions.m32644e(metadataOutput);
        this.f42288v = looper == null ? null : Util.m33030u(looper, this);
        this.f42286t = (MetadataDecoderFactory) Assertions.m32644e(metadataDecoderFactory);
        this.f42290x = z2;
        this.f42289w = new MetadataInputBuffer();
        this.f42285D = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: M */
    private void m35637M(Metadata metadata, List list) {
        for (int i3 = 0; i3 < metadata.m32107e(); i3++) {
            Format formatMo32112v = metadata.m32106d(i3).mo32112v();
            if (formatMo32112v == null || !this.f42286t.mo35635a(formatMo32112v)) {
                list.add(metadata.m32106d(i3));
            } else {
                MetadataDecoder metadataDecoderMo35636b = this.f42286t.mo35636b(formatMo32112v);
                byte[] bArr = (byte[]) Assertions.m32644e(metadata.m32106d(i3).mo32111u());
                this.f42289w.mo33350b();
                this.f42289w.m33368n(bArr.length);
                ((ByteBuffer) Util.m32999i(this.f42289w.f40325f)).put(bArr);
                this.f42289w.m33369p();
                Metadata metadataMo37466a = metadataDecoderMo35636b.mo37466a(this.f42289w);
                if (metadataMo37466a != null) {
                    m35637M(metadataMo37466a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private long m35638N(long j3) {
        Assertions.m32646g(j3 != C16907C.TIME_UNSET);
        Assertions.m32646g(this.f42285D != C16907C.TIME_UNSET);
        return j3 - this.f42285D;
    }

    /* JADX INFO: renamed from: O */
    private void m35639O(Metadata metadata) {
        Handler handler = this.f42288v;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m35640P(metadata);
        }
    }

    /* JADX INFO: renamed from: P */
    private void m35640P(Metadata metadata) {
        this.f42287u.onMetadata(metadata);
    }

    /* JADX INFO: renamed from: Q */
    private boolean m35641Q(long j3) {
        boolean z2;
        Metadata metadata = this.f42284C;
        if (metadata == null || (!this.f42290x && metadata.f39274c > m35638N(j3))) {
            z2 = false;
        } else {
            m35639O(this.f42284C);
            this.f42284C = null;
            z2 = true;
        }
        if (this.f42292z && this.f42284C == null) {
            this.f42282A = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: R */
    private void m35642R() {
        if (this.f42292z || this.f42284C != null) {
            return;
        }
        this.f42289w.mo33350b();
        FormatHolder formatHolderM33456t = m33456t();
        int iM33441J = m33441J(formatHolderM33456t, this.f42289w, 0);
        if (iM33441J != -4) {
            if (iM33441J == -5) {
                this.f42283B = ((Format) Assertions.m32644e(formatHolderM33456t.f40669b)).f38951r;
                return;
            }
            return;
        }
        if (this.f42289w.m33355h()) {
            this.f42292z = true;
            return;
        }
        if (this.f42289w.f40327h >= m33458v()) {
            MetadataInputBuffer metadataInputBuffer = this.f42289w;
            metadataInputBuffer.f44277l = this.f42283B;
            metadataInputBuffer.m33369p();
            Metadata metadataMo37466a = ((MetadataDecoder) Util.m32999i(this.f42291y)).mo37466a(this.f42289w);
            if (metadataMo37466a != null) {
                ArrayList arrayList = new ArrayList(metadataMo37466a.m32107e());
                m35637M(metadataMo37466a, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f42284C = new Metadata(m35638N(this.f42289w.f40327h), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) {
        this.f42284C = null;
        this.f42292z = false;
        this.f42282A = false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f42291y = this.f42286t.mo35636b(formatArr[0]);
        Metadata metadata = this.f42284C;
        if (metadata != null) {
            this.f42284C = metadata.m32105c((metadata.f39274c + this.f42285D) - j4);
        }
        this.f42285D = j4;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public int mo33987a(Format format) {
        if (this.f42286t.mo35635a(format)) {
            return AbstractC2909r1.m35802c(format.f38934J == 0 ? 4 : 2);
        }
        return AbstractC2909r1.m35802c(0);
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m35640P((Metadata) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f42282A;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) {
        boolean zM35641Q = true;
        while (zM35641Q) {
            m35642R();
            zM35641Q = m35641Q(j3);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f42284C = null;
        this.f42291y = null;
        this.f42285D = C16907C.TIME_UNSET;
    }
}
