package androidx.media3.extractor.flv;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class FlvExtractor implements Extractor {

    /* JADX INFO: renamed from: q */
    public static final ExtractorsFactory f44223q = new ExtractorsFactory() { // from class: androidx.media3.extractor.flv.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FlvExtractor.m37426h();
        }
    };

    /* JADX INFO: renamed from: f */
    private ExtractorOutput f44229f;

    /* JADX INFO: renamed from: h */
    private boolean f44231h;

    /* JADX INFO: renamed from: i */
    private long f44232i;

    /* JADX INFO: renamed from: j */
    private int f44233j;

    /* JADX INFO: renamed from: k */
    private int f44234k;

    /* JADX INFO: renamed from: l */
    private int f44235l;

    /* JADX INFO: renamed from: m */
    private long f44236m;

    /* JADX INFO: renamed from: n */
    private boolean f44237n;

    /* JADX INFO: renamed from: o */
    private AudioTagPayloadReader f44238o;

    /* JADX INFO: renamed from: p */
    private VideoTagPayloadReader f44239p;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f44224a = new ParsableByteArray(4);

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f44225b = new ParsableByteArray(9);

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f44226c = new ParsableByteArray(11);

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f44227d = new ParsableByteArray();

    /* JADX INFO: renamed from: e */
    private final ScriptTagPayloadReader f44228e = new ScriptTagPayloadReader();

    /* JADX INFO: renamed from: g */
    private int f44230g = 1;

    /* JADX INFO: renamed from: f */
    private void m37424f() {
        if (this.f44237n) {
            return;
        }
        this.f44229f.mo35208c(new SeekMap.Unseekable(C16907C.TIME_UNSET));
        this.f44237n = true;
    }

    /* JADX INFO: renamed from: g */
    private long m37425g() {
        if (this.f44231h) {
            return this.f44232i + this.f44236m;
        }
        if (this.f44228e.m37441d() == C16907C.TIME_UNSET) {
            return 0L;
        }
        return this.f44236m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Extractor[] m37426h() {
        return new Extractor[]{new FlvExtractor()};
    }

    /* JADX INFO: renamed from: i */
    private ParsableByteArray m37427i(ExtractorInput extractorInput) {
        if (this.f44235l > this.f44227d.m32855b()) {
            ParsableByteArray parsableByteArray = this.f44227d;
            parsableByteArray.m32850S(new byte[Math.max(parsableByteArray.m32855b() * 2, this.f44235l)], 0);
        } else {
            this.f44227d.m32852U(0);
        }
        this.f44227d.m32851T(this.f44235l);
        extractorInput.readFully(this.f44227d.m32857e(), 0, this.f44235l);
        return this.f44227d;
    }

    /* JADX INFO: renamed from: j */
    private boolean m37428j(ExtractorInput extractorInput) {
        if (!extractorInput.readFully(this.f44225b.m32857e(), 0, 9, true)) {
            return false;
        }
        this.f44225b.m32852U(0);
        this.f44225b.m32853V(4);
        int iM32839H = this.f44225b.m32839H();
        boolean z2 = (iM32839H & 4) != 0;
        boolean z3 = (iM32839H & 1) != 0;
        if (z2 && this.f44238o == null) {
            this.f44238o = new AudioTagPayloadReader(this.f44229f.track(8, 1));
        }
        if (z3 && this.f44239p == null) {
            this.f44239p = new VideoTagPayloadReader(this.f44229f.track(9, 2));
        }
        this.f44229f.endTracks();
        this.f44233j = this.f44225b.m32867q() - 5;
        this.f44230g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: k */
    private boolean m37429k(ExtractorInput extractorInput) {
        boolean zM37444a;
        boolean z2;
        long j3;
        long jM37425g = m37425g();
        int i3 = this.f44234k;
        if (i3 == 8 && this.f44238o != null) {
            m37424f();
            zM37444a = this.f44238o.m37444a(m37427i(extractorInput), jM37425g);
        } else {
            if (i3 != 9 || this.f44239p == null) {
                if (i3 != 18 || this.f44237n) {
                    extractorInput.skipFully(this.f44235l);
                    zM37444a = false;
                    z2 = false;
                } else {
                    zM37444a = this.f44228e.m37444a(m37427i(extractorInput), jM37425g);
                    long jM37441d = this.f44228e.m37441d();
                    if (jM37441d != C16907C.TIME_UNSET) {
                        this.f44229f.mo35208c(new IndexSeekMap(this.f44228e.m37442e(), this.f44228e.m37443f(), jM37441d));
                        this.f44237n = true;
                    }
                }
                if (!this.f44231h && zM37444a) {
                    this.f44231h = true;
                    if (this.f44228e.m37441d() == C16907C.TIME_UNSET) {
                        j3 = -this.f44236m;
                    } else {
                        j3 = 0;
                    }
                    this.f44232i = j3;
                }
                this.f44233j = 4;
                this.f44230g = 2;
                return z2;
            }
            m37424f();
            zM37444a = this.f44239p.m37444a(m37427i(extractorInput), jM37425g);
        }
        z2 = true;
        if (!this.f44231h) {
            this.f44231h = true;
            if (this.f44228e.m37441d() == C16907C.TIME_UNSET) {
                j3 = -this.f44236m;
            } else {
                j3 = 0;
            }
            this.f44232i = j3;
        }
        this.f44233j = 4;
        this.f44230g = 2;
        return z2;
    }

    /* JADX INFO: renamed from: l */
    private boolean m37430l(ExtractorInput extractorInput) {
        if (!extractorInput.readFully(this.f44226c.m32857e(), 0, 11, true)) {
            return false;
        }
        this.f44226c.m32852U(0);
        this.f44234k = this.f44226c.m32839H();
        this.f44235l = this.f44226c.m32842K();
        this.f44236m = this.f44226c.m32842K();
        this.f44236m = (((long) (this.f44226c.m32839H() << 24)) | this.f44236m) * 1000;
        this.f44226c.m32853V(3);
        this.f44230g = 4;
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m37431m(ExtractorInput extractorInput) {
        extractorInput.skipFully(this.f44233j);
        this.f44233j = 0;
        this.f44230g = 3;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        Assertions.m32648i(this.f44229f);
        while (true) {
            int i3 = this.f44230g;
            if (i3 != 1) {
                if (i3 == 2) {
                    m37431m(extractorInput);
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m37429k(extractorInput)) {
                        return 0;
                    }
                } else if (!m37430l(extractorInput)) {
                    return -1;
                }
            } else if (!m37428j(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        extractorInput.peekFully(this.f44224a.m32857e(), 0, 3);
        this.f44224a.m32852U(0);
        if (this.f44224a.m32842K() != 4607062) {
            return false;
        }
        extractorInput.peekFully(this.f44224a.m32857e(), 0, 2);
        this.f44224a.m32852U(0);
        if ((this.f44224a.m32845N() & IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) != 0) {
            return false;
        }
        extractorInput.peekFully(this.f44224a.m32857e(), 0, 4);
        this.f44224a.m32852U(0);
        int iM32867q = this.f44224a.m32867q();
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(iM32867q);
        extractorInput.peekFully(this.f44224a.m32857e(), 0, 4);
        this.f44224a.m32852U(0);
        return this.f44224a.m32867q() == 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44229f = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0) {
            this.f44230g = 1;
            this.f44231h = false;
        } else {
            this.f44230g = 3;
        }
        this.f44233j = 0;
    }
}
