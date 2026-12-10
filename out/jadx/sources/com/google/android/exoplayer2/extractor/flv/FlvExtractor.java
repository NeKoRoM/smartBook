package com.google.android.exoplayer2.extractor.flv;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.IndexSeekMap;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class FlvExtractor implements Extractor {

    /* JADX INFO: renamed from: q */
    public static final ExtractorsFactory f75444q = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.flv.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FlvExtractor.m69478g();
        }
    };

    /* JADX INFO: renamed from: f */
    private ExtractorOutput f75450f;

    /* JADX INFO: renamed from: h */
    private boolean f75452h;

    /* JADX INFO: renamed from: i */
    private long f75453i;

    /* JADX INFO: renamed from: j */
    private int f75454j;

    /* JADX INFO: renamed from: k */
    private int f75455k;

    /* JADX INFO: renamed from: l */
    private int f75456l;

    /* JADX INFO: renamed from: m */
    private long f75457m;

    /* JADX INFO: renamed from: n */
    private boolean f75458n;

    /* JADX INFO: renamed from: o */
    private AudioTagPayloadReader f75459o;

    /* JADX INFO: renamed from: p */
    private VideoTagPayloadReader f75460p;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75445a = new ParsableByteArray(4);

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75446b = new ParsableByteArray(9);

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75447c = new ParsableByteArray(11);

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f75448d = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private final ScriptTagPayloadReader f75449e = new ScriptTagPayloadReader();

    /* JADX INFO: renamed from: g */
    private int f75451g = 1;

    /* JADX INFO: renamed from: b */
    private void m69476b() {
        if (this.f75458n) {
            return;
        }
        this.f75450f.mo69328e(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        this.f75458n = true;
    }

    /* JADX INFO: renamed from: f */
    private long m69477f() {
        if (this.f75452h) {
            return this.f75453i + this.f75457m;
        }
        if (this.f75449e.m69493d() == C16907C.TIME_UNSET) {
            return 0L;
        }
        return this.f75457m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Extractor[] m69478g() {
        return new Extractor[]{new FlvExtractor()};
    }

    /* JADX INFO: renamed from: h */
    private ParsableByteArray m69479h(ExtractorInput extractorInput) {
        if (this.f75456l > this.f75448d.m73856b()) {
            ParsableByteArray parsableByteArray = this.f75448d;
            parsableByteArray.m73851S(new byte[Math.max(parsableByteArray.m73856b() * 2, this.f75456l)], 0);
        } else {
            this.f75448d.m73853U(0);
        }
        this.f75448d.m73852T(this.f75456l);
        extractorInput.readFully(this.f75448d.m73858e(), 0, this.f75456l);
        return this.f75448d;
    }

    /* JADX INFO: renamed from: i */
    private boolean m69480i(ExtractorInput extractorInput) {
        if (!extractorInput.readFully(this.f75446b.m73858e(), 0, 9, true)) {
            return false;
        }
        this.f75446b.m73853U(0);
        this.f75446b.m73854V(4);
        int iM73840H = this.f75446b.m73840H();
        boolean z2 = (iM73840H & 4) != 0;
        boolean z3 = (iM73840H & 1) != 0;
        if (z2 && this.f75459o == null) {
            this.f75459o = new AudioTagPayloadReader(this.f75450f.track(8, 1));
        }
        if (z3 && this.f75460p == null) {
            this.f75460p = new VideoTagPayloadReader(this.f75450f.track(9, 2));
        }
        this.f75450f.endTracks();
        this.f75454j = this.f75446b.m73868q() - 5;
        this.f75451g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: j */
    private boolean m69481j(ExtractorInput extractorInput) {
        boolean zM69496a;
        boolean z2;
        long j3;
        long jM69477f = m69477f();
        int i3 = this.f75455k;
        if (i3 == 8 && this.f75459o != null) {
            m69476b();
            zM69496a = this.f75459o.m69496a(m69479h(extractorInput), jM69477f);
        } else {
            if (i3 != 9 || this.f75460p == null) {
                if (i3 != 18 || this.f75458n) {
                    extractorInput.skipFully(this.f75456l);
                    zM69496a = false;
                    z2 = false;
                } else {
                    zM69496a = this.f75449e.m69496a(m69479h(extractorInput), jM69477f);
                    long jM69493d = this.f75449e.m69493d();
                    if (jM69493d != C16907C.TIME_UNSET) {
                        this.f75450f.mo69328e(new IndexSeekMap(this.f75449e.m69494e(), this.f75449e.m69495f(), jM69493d));
                        this.f75458n = true;
                    }
                }
                if (!this.f75452h && zM69496a) {
                    this.f75452h = true;
                    if (this.f75449e.m69493d() == C16907C.TIME_UNSET) {
                        j3 = -this.f75457m;
                    } else {
                        j3 = 0;
                    }
                    this.f75453i = j3;
                }
                this.f75454j = 4;
                this.f75451g = 2;
                return z2;
            }
            m69476b();
            zM69496a = this.f75460p.m69496a(m69479h(extractorInput), jM69477f);
        }
        z2 = true;
        if (!this.f75452h) {
            this.f75452h = true;
            if (this.f75449e.m69493d() == C16907C.TIME_UNSET) {
                j3 = -this.f75457m;
            } else {
                j3 = 0;
            }
            this.f75453i = j3;
        }
        this.f75454j = 4;
        this.f75451g = 2;
        return z2;
    }

    /* JADX INFO: renamed from: k */
    private boolean m69482k(ExtractorInput extractorInput) {
        if (!extractorInput.readFully(this.f75447c.m73858e(), 0, 11, true)) {
            return false;
        }
        this.f75447c.m73853U(0);
        this.f75455k = this.f75447c.m73840H();
        this.f75456l = this.f75447c.m73843K();
        this.f75457m = this.f75447c.m73843K();
        this.f75457m = (((long) (this.f75447c.m73840H() << 24)) | this.f75457m) * 1000;
        this.f75447c.m73854V(3);
        this.f75451g = 4;
        return true;
    }

    /* JADX INFO: renamed from: l */
    private void m69483l(ExtractorInput extractorInput) {
        extractorInput.skipFully(this.f75454j);
        this.f75454j = 0;
        this.f75451g = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75450f = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f75445a.m73858e(), 0, 3);
        this.f75445a.m73853U(0);
        if (this.f75445a.m73843K() != 4607062) {
            return false;
        }
        extractorInput.peekFully(this.f75445a.m73858e(), 0, 2);
        this.f75445a.m73853U(0);
        if ((this.f75445a.m73846N() & IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) != 0) {
            return false;
        }
        extractorInput.peekFully(this.f75445a.m73858e(), 0, 4);
        this.f75445a.m73853U(0);
        int iM73868q = this.f75445a.m73868q();
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(iM73868q);
        extractorInput.peekFully(this.f75445a.m73858e(), 0, 4);
        this.f75445a.m73853U(0);
        return this.f75445a.m73868q() == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        Assertions.m73590i(this.f75450f);
        while (true) {
            int i3 = this.f75451g;
            if (i3 != 1) {
                if (i3 == 2) {
                    m69483l(extractorInput);
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m69481j(extractorInput)) {
                        return 0;
                    }
                } else if (!m69482k(extractorInput)) {
                    return -1;
                }
            } else if (!m69480i(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f75451g = 1;
            this.f75452h = false;
        } else {
            this.f75451g = 3;
        }
        this.f75454j = 0;
    }
}
