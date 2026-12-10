package com.applovin.impl;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.hd */
/* JADX INFO: loaded from: classes3.dex */
public class C4433hd extends AbstractC4543kd implements InterfaceC4359fd {

    /* JADX INFO: renamed from: J0 */
    private final Context f54928J0;

    /* JADX INFO: renamed from: K0 */
    private final InterfaceC4860q1.a f54929K0;

    /* JADX INFO: renamed from: L0 */
    private final InterfaceC4897r1 f54930L0;

    /* JADX INFO: renamed from: M0 */
    private int f54931M0;

    /* JADX INFO: renamed from: N0 */
    private boolean f54932N0;

    /* JADX INFO: renamed from: O0 */
    private C4318e9 f54933O0;

    /* JADX INFO: renamed from: P0 */
    private long f54934P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f54935Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f54936R0;

    /* JADX INFO: renamed from: S0 */
    private boolean f54937S0;

    /* JADX INFO: renamed from: T0 */
    private boolean f54938T0;

    /* JADX INFO: renamed from: U0 */
    private InterfaceC4877qi.a f54939U0;

    /* JADX INFO: renamed from: com.applovin.impl.hd$b */
    /* JADX INFO: loaded from: classes12.dex */
    private final class b implements InterfaceC4897r1.c {
        private b() {
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: a */
        public void mo48507a() {
            if (C4433hd.this.f54939U0 != null) {
                C4433hd.this.f54939U0.mo47233a();
            }
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: a */
        public void mo48508a(int i3, long j3, long j4) {
            C4433hd.this.f54929K0.m50796b(i3, j3, j4);
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: a */
        public void mo48509a(long j3) {
            C4433hd.this.f54929K0.m50797b(j3);
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: a */
        public void mo48510a(Exception exc) {
            AbstractC4791oc.m50446a("MediaCodecAudioRenderer", "Audio sink error", exc);
            C4433hd.this.f54929K0.m50799b(exc);
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: a */
        public void mo48511a(boolean z2) {
            C4433hd.this.f54929K0.m50800b(z2);
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: b */
        public void mo48512b() {
            C4433hd.this.m48505d0();
        }

        @Override // com.applovin.impl.InterfaceC4897r1.c
        /* JADX INFO: renamed from: b */
        public void mo48513b(long j3) {
            if (C4433hd.this.f54939U0 != null) {
                C4433hd.this.f54939U0.mo47234a(j3);
            }
        }
    }

    public C4433hd(Context context, InterfaceC4396gd.b bVar, InterfaceC4580ld interfaceC4580ld, boolean z2, Handler handler, InterfaceC4860q1 interfaceC4860q1, InterfaceC4897r1 interfaceC4897r1) {
        super(1, bVar, interfaceC4580ld, z2, 44100.0f);
        this.f54928J0 = context.getApplicationContext();
        this.f54930L0 = interfaceC4897r1;
        this.f54929K0 = new InterfaceC4860q1.a(handler, interfaceC4860q1);
        interfaceC4897r1.mo51084a(new b());
    }

    public C4433hd(Context context, InterfaceC4580ld interfaceC4580ld, boolean z2, Handler handler, InterfaceC4860q1 interfaceC4860q1, InterfaceC4897r1 interfaceC4897r1) {
        this(context, InterfaceC4396gd.b.f54721a, interfaceC4580ld, z2, handler, interfaceC4860q1, interfaceC4897r1);
    }

    /* JADX INFO: renamed from: a */
    private int m48483a(C4506jd c4506jd, C4318e9 c4318e9) {
        int i3;
        if (!"OMX.google.raw.decoder".equals(c4506jd.f55459a) || (i3 = AbstractC5288xp.f60487a) >= 24 || (i3 == 23 && AbstractC5288xp.m53987d(this.f54928J0))) {
            return c4318e9.f54147n;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c0 */
    private static boolean m48486c0() {
        if (AbstractC5288xp.f60487a == 23) {
            String str = AbstractC5288xp.f60490d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    private void m48487e0() {
        long jMo51077a = this.f54930L0.mo51077a(mo46708c());
        if (jMo51077a != Long.MIN_VALUE) {
            if (!this.f54936R0) {
                jMo51077a = Math.max(this.f54934P0, jMo51077a);
            }
            this.f54934P0 = jMo51077a;
            this.f54936R0 = false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m48488h(String str) {
        if (AbstractC5288xp.f60487a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(AbstractC5288xp.f60489c)) {
            String str2 = AbstractC5288xp.f60488b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: Q */
    protected void mo48489Q() {
        super.mo48489Q();
        this.f54930L0.mo51097i();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: V */
    protected void mo48490V() throws C5344z7 {
        try {
            this.f54930L0.mo51094f();
        } catch (InterfaceC4897r1.e e3) {
            throw m47426a(e3, e3.f57654c, e3.f57653b, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected float mo48491a(float f3, C4318e9 c4318e9, C4318e9[] c4318e9Arr) {
        int iMax = -1;
        for (C4318e9 c4318e10 : c4318e9Arr) {
            int i3 = c4318e10.f54128A;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f3 * iMax;
    }

    /* JADX INFO: renamed from: a */
    protected int m48492a(C4506jd c4506jd, C4318e9 c4318e9, C4318e9[] c4318e9Arr) {
        int iM48483a = m48483a(c4506jd, c4318e9);
        if (c4318e9Arr.length == 1) {
            return iM48483a;
        }
        for (C4318e9 c4318e10 : c4318e9Arr) {
            if (c4506jd.m49002a(c4318e9, c4318e10).f57346d != 0) {
                iM48483a = Math.max(iM48483a, m48483a(c4506jd, c4318e10));
            }
        }
        return iM48483a;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected int mo48493a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9) {
        if (!AbstractC4435hf.m48541g(c4318e9.f54146m)) {
            return d50.m47099a(0);
        }
        int i3 = AbstractC5288xp.f60487a >= 21 ? 32 : 0;
        boolean z2 = c4318e9.f54133F != 0;
        boolean zM49277d = AbstractC4543kd.m49277d(c4318e9);
        int i4 = 8;
        if (zM49277d && this.f54930L0.mo51086a(c4318e9) && (!z2 || AbstractC4617md.m49695a() != null)) {
            return d50.m47100b(4, 8, i3);
        }
        if ((!MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m) || this.f54930L0.mo51086a(c4318e9)) && this.f54930L0.mo51086a(AbstractC5288xp.m53967b(2, c4318e9.f54159z, c4318e9.f54128A))) {
            List listMo48498a = mo48498a(interfaceC4580ld, c4318e9, false);
            if (listMo48498a.isEmpty()) {
                return d50.m47099a(1);
            }
            if (!zM49277d) {
                return d50.m47099a(2);
            }
            C4506jd c4506jd = (C4506jd) listMo48498a.get(0);
            boolean zM49009b = c4506jd.m49009b(c4318e9);
            if (zM49009b && c4506jd.m49010c(c4318e9)) {
                i4 = 16;
            }
            return d50.m47100b(zM49009b ? 4 : 3, i4, i3);
        }
        return d50.m47099a(1);
    }

    /* JADX INFO: renamed from: a */
    protected MediaFormat m48494a(C4318e9 c4318e9, String str, int i3, float f3) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c4318e9.f54159z);
        mediaFormat.setInteger("sample-rate", c4318e9.f54128A);
        AbstractC4909rd.m51221a(mediaFormat, c4318e9.f54148o);
        AbstractC4909rd.m51219a(mediaFormat, "max-input-size", i3);
        int i4 = AbstractC5288xp.f60487a;
        if (i4 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f && !m48486c0()) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (i4 <= 28 && "audio/ac4".equals(c4318e9.f54146m)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i4 >= 24 && this.f54930L0.mo51088b(AbstractC5288xp.m53967b(4, c4318e9.f54159z, c4318e9.f54128A)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected InterfaceC4396gd.a mo48495a(C4506jd c4506jd, C4318e9 c4318e9, MediaCrypto mediaCrypto, float f3) {
        this.f54931M0 = m48492a(c4506jd, c4318e9, m47449t());
        this.f54932N0 = m48488h(c4506jd.f55459a);
        MediaFormat mediaFormatM48494a = m48494a(c4318e9, c4506jd.f55461c, this.f54931M0, f3);
        this.f54933O0 = (!MimeTypes.AUDIO_RAW.equals(c4506jd.f55460b) || MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m)) ? null : c4318e9;
        return InterfaceC4396gd.a.m48260a(c4506jd, mediaFormatM48494a, c4318e9, mediaCrypto);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected C4821p5 mo48496a(C4355f9 c4355f9) throws C5344z7 {
        C4821p5 c4821p5Mo48496a = super.mo48496a(c4355f9);
        this.f54929K0.m50791a(c4355f9.f54389b, c4821p5Mo48496a);
        return c4821p5Mo48496a;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected C4821p5 mo48497a(C4506jd c4506jd, C4318e9 c4318e9, C4318e9 c4318e10) {
        C4821p5 c4821p5M49002a = c4506jd.m49002a(c4318e9, c4318e10);
        int i3 = c4821p5M49002a.f57347e;
        if (m48483a(c4506jd, c4318e10) > this.f54931M0) {
            i3 |= 64;
        }
        int i4 = i3;
        return new C4821p5(c4506jd.f55459a, c4318e9, c4318e10, i4 != 0 ? 0 : c4821p5M49002a.f57346d, i4);
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public C4833ph mo46657a() {
        return this.f54930L0.mo51078a();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected List mo48498a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9, boolean z2) {
        C4506jd c4506jdM49695a;
        String str = c4318e9.f54146m;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f54930L0.mo51086a(c4318e9) && (c4506jdM49695a = AbstractC4617md.m49695a()) != null) {
            return Collections.singletonList(c4506jdM49695a);
        }
        List listM49700a = AbstractC4617md.m49700a(interfaceC4580ld.mo49521a(str, z2, false), c4318e9);
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            ArrayList arrayList = new ArrayList(listM49700a);
            arrayList.addAll(interfaceC4580ld.mo49521a(MimeTypes.AUDIO_E_AC3, z2, false));
            listM49700a = arrayList;
        }
        return Collections.unmodifiableList(listM49700a);
    }

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.C4913rh.b
    /* JADX INFO: renamed from: a */
    public void mo46964a(int i3, Object obj) {
        if (i3 == 2) {
            this.f54930L0.mo51079a(((Float) obj).floatValue());
        }
        if (i3 == 3) {
            this.f54930L0.mo51082a((C4568l1) obj);
            return;
        }
        if (i3 == 6) {
            this.f54930L0.mo51085a((C5190v1) obj);
            return;
        }
        switch (i3) {
            case 9:
                this.f54930L0.mo51090b(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f54930L0.mo51080a(((Integer) obj).intValue());
                break;
            case 11:
                this.f54939U0 = (InterfaceC4877qi.a) obj;
                break;
            default:
                super.mo46964a(i3, obj);
                break;
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) throws C5344z7 {
        super.mo46705a(j3, z2);
        if (this.f54938T0) {
            this.f54930L0.mo51096h();
        } else {
            this.f54930L0.mo51089b();
        }
        this.f54934P0 = j3;
        this.f54935Q0 = true;
        this.f54936R0 = true;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48499a(C4318e9 c4318e9, MediaFormat mediaFormat) throws C5344z7 {
        int iM53983d;
        int i3;
        C4318e9 c4318e10 = this.f54933O0;
        int[] iArr = null;
        if (c4318e10 != null) {
            c4318e9 = c4318e10;
        } else if (m49287I() != null) {
            if (MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m)) {
                iM53983d = c4318e9.f54129B;
            } else if (AbstractC5288xp.f60487a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                iM53983d = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                iM53983d = AbstractC5288xp.m53983d(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                iM53983d = MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m) ? c4318e9.f54129B : 2;
            }
            C4318e9 c4318e9M47549a = new C4318e9.b().m47560f(MimeTypes.AUDIO_RAW).m47564j(iM53983d).m47557e(c4318e9.f54130C).m47559f(c4318e9.f54131D).m47553c(mediaFormat.getInteger("channel-count")).m47568n(mediaFormat.getInteger("sample-rate")).m47549a();
            if (this.f54932N0 && c4318e9M47549a.f54159z == 6 && (i3 = c4318e9.f54159z) < 6) {
                iArr = new int[i3];
                for (int i4 = 0; i4 < c4318e9.f54159z; i4++) {
                    iArr[i4] = i4;
                }
            }
            c4318e9 = c4318e9M47549a;
        }
        try {
            this.f54930L0.mo51081a(c4318e9, 0, iArr);
        } catch (InterfaceC4897r1.a e3) {
            throw m47425a(e3, e3.f57646a, 5001);
        }
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: a */
    public void mo46659a(C4833ph c4833ph) {
        this.f54930L0.mo51083a(c4833ph);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48500a(Exception exc) {
        AbstractC4791oc.m50446a("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f54929K0.m50793a(exc);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48501a(String str, long j3, long j4) {
        this.f54929K0.m50795a(str, j3, j4);
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo47430a(boolean z2, boolean z3) {
        super.mo47430a(z2, z3);
        this.f54929K0.m50798b(this.f55806E0);
        if (m47446q().f58719a) {
            this.f54930L0.mo51093e();
        } else {
            this.f54930L0.mo51092d();
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected boolean mo48502a(long j3, long j4, InterfaceC4396gd interfaceC4396gd, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, C4318e9 c4318e9) throws C5344z7 {
        AbstractC4198b1.m46363a(byteBuffer);
        if (this.f54933O0 != null && (i4 & 2) != 0) {
            ((InterfaceC4396gd) AbstractC4198b1.m46363a(interfaceC4396gd)).mo48171a(i3, false);
            return true;
        }
        if (z2) {
            if (interfaceC4396gd != null) {
                interfaceC4396gd.mo48171a(i3, false);
            }
            this.f55806E0.f56254f += i5;
            this.f54930L0.mo51097i();
            return true;
        }
        try {
            if (!this.f54930L0.mo51087a(byteBuffer, j5, i5)) {
                return false;
            }
            if (interfaceC4396gd != null) {
                interfaceC4396gd.mo48171a(i3, false);
            }
            this.f55806E0.f56253e += i5;
            return true;
        } catch (InterfaceC4897r1.b e3) {
            throw m47426a(e3, e3.f57649c, e3.f57648b, 5001);
        } catch (InterfaceC4897r1.e e4) {
            throw m47426a(e4, c4318e9, e4.f57653b, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: b */
    protected void mo48503b(C4784o5 c4784o5) {
        if (!this.f54935Q0 || c4784o5.m49368d()) {
            return;
        }
        if (Math.abs(c4784o5.f57080f - this.f54934P0) > 500000) {
            this.f54934P0 = c4784o5.f57080f;
        }
        this.f54935Q0 = false;
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: c */
    public boolean mo46708c() {
        return super.mo46708c() && this.f54930L0.mo51091c();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: c */
    protected boolean mo48504c(C4318e9 c4318e9) {
        return this.f54930L0.mo51086a(c4318e9);
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        return this.f54930L0.mo51095g() || super.mo46709d();
    }

    /* JADX INFO: renamed from: d0 */
    protected void m48505d0() {
        this.f54936R0 = true;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: g */
    protected void mo48506g(String str) {
        this.f54929K0.m50794a(str);
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: l */
    public InterfaceC4359fd mo47442l() {
        return this;
    }

    @Override // com.applovin.impl.InterfaceC4359fd
    /* JADX INFO: renamed from: p */
    public long mo46662p() {
        if (mo47432b() == 2) {
            m48487e0();
        }
        return this.f54934P0;
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        this.f54937S0 = true;
        try {
            this.f54930L0.mo51089b();
            try {
                super.mo46710v();
            } finally {
                this.f54929K0.m50792a(this.f55806E0);
            }
        } catch (Throwable th) {
            try {
                super.mo46710v();
                throw th;
            } finally {
                this.f54929K0.m50792a(this.f55806E0);
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: w */
    protected void mo47451w() {
        try {
            super.mo47451w();
        } finally {
            if (this.f54937S0) {
                this.f54937S0 = false;
                this.f54930L0.reset();
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: x */
    protected void mo47452x() {
        super.mo47452x();
        this.f54930L0.mo51098j();
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: y */
    protected void mo47453y() {
        m48487e0();
        this.f54930L0.pause();
        super.mo47453y();
    }
}
