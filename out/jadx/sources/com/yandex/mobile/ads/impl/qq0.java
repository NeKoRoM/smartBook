package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes11.dex */
public final class qq0 extends vq0 implements oq0 {

    /* JADX INFO: renamed from: S0 */
    private static final rq0 f157403S0 = gg1.m136692d();

    /* JADX INFO: renamed from: H0 */
    private final Context f157404H0;

    /* JADX INFO: renamed from: I0 */
    private final InterfaceC22830yf.a f157405I0;

    /* JADX INFO: renamed from: J0 */
    private final InterfaceC22887zf f157406J0;

    /* JADX INFO: renamed from: K0 */
    private int f157407K0;

    /* JADX INFO: renamed from: L0 */
    private boolean f157408L0;

    /* JADX INFO: renamed from: M0 */
    @Nullable
    private k80 f157409M0;

    /* JADX INFO: renamed from: N0 */
    private long f157410N0;

    /* JADX INFO: renamed from: O0 */
    private boolean f157411O0;

    /* JADX INFO: renamed from: P0 */
    private boolean f157412P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f157413Q0;

    /* JADX INFO: renamed from: R0 */
    @Nullable
    private ni1.InterfaceC22132a f157414R0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qq0$a */
    /* JADX INFO: loaded from: classes7.dex */
    final class C22336a implements InterfaceC22887zf.c {
        private C22336a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m140128a() {
            ni1.InterfaceC22132a interfaceC22132a = qq0.this.f157414R0;
            if (interfaceC22132a != null) {
                interfaceC22132a.mo139157b();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m140129a(int i3, long j3, long j4) {
            qq0.this.f157405I0.m143211b(i3, j3, j4);
        }

        /* JADX INFO: renamed from: a */
        public final void m140130a(long j3) {
            qq0.this.f157405I0.m143212b(j3);
        }

        /* JADX INFO: renamed from: a */
        public final void m140131a(Exception exc) {
            oo0.m139502a("MediaCodecAudioRenderer", "Audio sink error", exc);
            qq0.this.f157405I0.m143214b(exc);
        }

        /* JADX INFO: renamed from: a */
        public final void m140132a(boolean z2) {
            qq0.this.f157405I0.m143215b(z2);
        }

        /* JADX INFO: renamed from: b */
        public final void m140133b() {
            ni1.InterfaceC22132a interfaceC22132a = qq0.this.f157414R0;
            if (interfaceC22132a != null) {
                interfaceC22132a.mo139156a();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m140134c() {
            qq0.this.f157412P0 = true;
        }
    }

    public qq0(Context context, C22026lx c22026lx, xq0 xq0Var, @Nullable Handler handler, @Nullable InterfaceC22830yf interfaceC22830yf, C22410rw c22410rw) {
        super(1, c22026lx, xq0Var, 44100.0f);
        this.f157404H0 = context.getApplicationContext();
        this.f157406J0 = c22410rw;
        this.f157405I0 = new InterfaceC22830yf.a(handler, interfaceC22830yf);
        c22410rw.m140540a(new C22336a());
    }

    /* JADX INFO: renamed from: a */
    private int m140123a(k80 k80Var, tq0 tq0Var) {
        int i3;
        if (!f157403S0.m140438e().equals(tq0Var.f158901a) || (i3 = u12.f159069a) >= 24 || (i3 == 23 && u12.m141321d(this.f157404H0))) {
            return k80Var.f154456n;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static yf0 m140124a(xq0 xq0Var, k80 k80Var, boolean z2, InterfaceC22887zf interfaceC22887zf) throws br0.C21363b {
        String str = k80Var.f154455m;
        if (str == null) {
            return yf0.m143224h();
        }
        if (interfaceC22887zf.mo140542a(k80Var)) {
            List<tq0> listM134572a = br0.m134572a(MimeTypes.AUDIO_RAW, false, false);
            tq0 tq0Var = listM134572a.isEmpty() ? null : listM134572a.get(0);
            if (tq0Var != null) {
                return yf0.m143217a(tq0Var);
            }
        }
        List<tq0> listMo142817a = xq0Var.mo142817a(str, z2, false);
        String strM134569a = br0.m134569a(k80Var);
        if (strM134569a == null) {
            return yf0.m143219a((Collection) listMo142817a);
        }
        List<tq0> listMo142817a2 = xq0Var.mo142817a(strM134569a, z2, false);
        int i3 = yf0.f161414d;
        return new yf0.C22831a().m143228b((List) listMo142817a).m143228b((List) listMo142817a2).m143227a();
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: L */
    protected final void mo135919L() {
        this.f157406J0.mo140551g();
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: O */
    protected final void mo140126O() throws t20 {
        try {
            this.f157406J0.mo140548d();
        } catch (InterfaceC22887zf.e e3) {
            throw m140072a(IronSourceConstants.errorCode_isReadyException, e3.f161878d, e3, e3.f161877c);
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final float mo135921a(float f3, k80[] k80VarArr) {
        int iMax = -1;
        for (k80 k80Var : k80VarArr) {
            int i3 = k80Var.f154437A;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f3 * iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if ((r4.isEmpty() ? null : r4.get(0)) != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final int mo135922a(xq0 xq0Var, k80 k80Var) throws br0.C21363b {
        boolean z2;
        if (!xv0.m142844d(k80Var.f154455m)) {
            return yo2.m143305b(0, 0, 0);
        }
        int i3 = u12.f159069a >= 21 ? 32 : 0;
        int i4 = k80Var.f154442F;
        boolean z3 = true;
        boolean z4 = i4 != 0;
        boolean z5 = i4 == 0 || i4 == 2;
        int i5 = 8;
        if (z5 && this.f157406J0.mo140542a(k80Var)) {
            if (z4) {
                List<tq0> listM134572a = br0.m134572a(MimeTypes.AUDIO_RAW, false, false);
            }
            return yo2.m143305b(4, 8, i3);
        }
        if (MimeTypes.AUDIO_RAW.equals(k80Var.f154455m) && !this.f157406J0.mo140542a(k80Var)) {
            return yo2.m143305b(1, 0, 0);
        }
        if (!this.f157406J0.mo140542a(new k80.C21912a().m138037e(MimeTypes.AUDIO_RAW).m138032c(k80Var.f154468z).m138044l(k80Var.f154437A).m138041i(2).m138026a())) {
            return yo2.m143305b(1, 0, 0);
        }
        yf0 yf0VarM140124a = m140124a(xq0Var, k80Var, false, this.f157406J0);
        if (yf0VarM140124a.isEmpty()) {
            return yo2.m143305b(1, 0, 0);
        }
        if (!z5) {
            return yo2.m143305b(2, 0, 0);
        }
        tq0 tq0Var = (tq0) yf0VarM140124a.get(0);
        boolean zM141168a = tq0Var.m141168a(k80Var);
        if (!zM141168a) {
            int i6 = 1;
            while (true) {
                if (i6 >= yf0VarM140124a.size()) {
                    z3 = zM141168a;
                    z2 = true;
                    break;
                }
                tq0 tq0Var2 = (tq0) yf0VarM140124a.get(i6);
                if (tq0Var2.m141168a(k80Var)) {
                    tq0Var = tq0Var2;
                    z2 = false;
                    break;
                }
                i6++;
            }
        } else {
            z3 = zM141168a;
            z2 = true;
            break;
        }
        int i7 = z3 ? 4 : 3;
        if (z3 && tq0Var.m141169b(k80Var)) {
            i5 = 16;
        }
        return i7 | i5 | i3 | (tq0Var.f158907g ? 64 : 0) | (z2 ? 128 : 0);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final C21571ew mo135923a(l80 l80Var) throws t20 {
        C21571ew c21571ewMo135923a = super.mo135923a(l80Var);
        this.f157405I0.m143207a(l80Var.f155015b, c21571ewMo135923a);
        return c21571ewMo135923a;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final C21571ew mo135924a(tq0 tq0Var, k80 k80Var, k80 k80Var2) {
        C21571ew c21571ewM141165a = tq0Var.m141165a(k80Var, k80Var2);
        int i3 = c21571ewM141165a.f152159e;
        if (m140123a(k80Var2, tq0Var) > this.f157407K0) {
            i3 |= 64;
        }
        int i4 = i3;
        return new C21571ew(tq0Var.f158901a, k80Var, k80Var2, i4 != 0 ? 0 : c21571ewM141165a.f152158d, i4);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final pq0.C22262a mo135925a(tq0 tq0Var, k80 k80Var, @Nullable MediaCrypto mediaCrypto, float f3) {
        boolean z2;
        k80[] k80VarArrM140078s = m140078s();
        int iM140123a = m140123a(k80Var, tq0Var);
        if (k80VarArrM140078s.length != 1) {
            for (k80 k80Var2 : k80VarArrM140078s) {
                if (tq0Var.m141165a(k80Var, k80Var2).f152158d != 0) {
                    iM140123a = Math.max(iM140123a, m140123a(k80Var2, tq0Var));
                }
            }
        }
        this.f157407K0 = iM140123a;
        String str = tq0Var.f158901a;
        int i3 = u12.f159069a;
        if (i3 < 24) {
            rq0 rq0Var = f157403S0;
            if (rq0Var.m140437d().equals(str) && rq0Var.m140439f().equals(u12.f159071c)) {
                String str2 = u12.f159070b;
                if (str2.startsWith(rq0Var.m140441h()) || str2.startsWith(rq0Var.m140435b()) || str2.startsWith(rq0Var.m140436c())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f157408L0 = z2;
        String str3 = tq0Var.f158903c;
        int i4 = this.f157407K0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", k80Var.f154468z);
        mediaFormat.setInteger("sample-rate", k80Var.f154437A);
        List<byte[]> list = k80Var.f154457o;
        for (int i5 = 0; i5 < list.size(); i5++) {
            mediaFormat.setByteBuffer(C22550uc.m141386a("csd-", i5), ByteBuffer.wrap(list.get(i5)));
        }
        qr0.m140138a(mediaFormat, "max-input-size", i4);
        if (i3 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                if (i3 == 23) {
                    rq0 rq0Var2 = f157403S0;
                    String strM140440g = rq0Var2.m140440g();
                    String str4 = u12.f159072d;
                    if (!strM140440g.equals(str4) && !rq0Var2.m140434a().equals(str4)) {
                        mediaFormat.setFloat("operating-rate", f3);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f3);
                }
            }
        }
        if (i3 <= 28 && "audio/ac4".equals(k80Var.f154455m)) {
            f157403S0.getClass();
            byte[] bArrDecode = Base64.decode("YWM0LWlzLXN5bmM=", 0);
            Intrinsics.m151743i(bArrDecode, "decode(...)");
            mediaFormat.setInteger(new String(bArrDecode, Charsets.UTF_8), 1);
        }
        if (i3 >= 24) {
            if (this.f157406J0.mo140544b(new k80.C21912a().m138037e(MimeTypes.AUDIO_RAW).m138032c(k80Var.f154468z).m138044l(k80Var.f154437A).m138041i(4).m138026a()) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i3 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        this.f157409M0 = (!MimeTypes.AUDIO_RAW.equals(tq0Var.f158902b) || MimeTypes.AUDIO_RAW.equals(k80Var.f154455m)) ? null : k80Var;
        return pq0.C22262a.m139853a(tq0Var, mediaFormat, k80Var, mediaCrypto);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final ArrayList mo135927a(xq0 xq0Var, k80 k80Var, boolean z2) throws br0.C21363b {
        return br0.m134571a(m140124a(xq0Var, k80Var, z2, this.f157406J0), k80Var);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.mc1.InterfaceC22054b
    /* JADX INFO: renamed from: a */
    public final void mo135930a(int i3, @Nullable Object obj) throws t20 {
        if (i3 == 2) {
            this.f157406J0.setVolume(((Float) obj).floatValue());
        }
        if (i3 == 3) {
            this.f157406J0.mo140539a((C22443sf) obj);
            return;
        }
        if (i3 == 6) {
            this.f157406J0.mo140538a((C22068mg) obj);
            return;
        }
        switch (i3) {
            case 9:
                this.f157406J0.mo140546b(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f157406J0.mo140534a(((Integer) obj).intValue());
                break;
            case 11:
                this.f157414R0 = (ni1.InterfaceC22132a) obj;
                break;
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116253a(long j3, boolean z2) throws t20 {
        super.mo116253a(j3, z2);
        this.f157406J0.flush();
        this.f157410N0 = j3;
        this.f157411O0 = true;
        this.f157412P0 = true;
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: a */
    public final void mo138325a(ac1 ac1Var) {
        this.f157406J0.mo140535a(ac1Var);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135932a(k80 k80Var, @Nullable MediaFormat mediaFormat) throws t20 {
        int iM141306b;
        int i3;
        k80 k80Var2 = this.f157409M0;
        int[] iArr = null;
        if (k80Var2 != null) {
            k80Var = k80Var2;
        } else if (m142200E() != null) {
            if (MimeTypes.AUDIO_RAW.equals(k80Var.f154455m)) {
                iM141306b = k80Var.f154438B;
            } else if (u12.f159069a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM141306b = mediaFormat.containsKey("v-bits-per-sample") ? u12.m141306b(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iM141306b = mediaFormat.getInteger("pcm-encoding");
            }
            k80 k80VarM138026a = new k80.C21912a().m138037e(MimeTypes.AUDIO_RAW).m138041i(iM141306b).m138034d(k80Var.f154439C).m138036e(k80Var.f154440D).m138032c(mediaFormat.getInteger("channel-count")).m138044l(mediaFormat.getInteger("sample-rate")).m138026a();
            if (this.f157408L0 && k80VarM138026a.f154468z == 6 && (i3 = k80Var.f154468z) < 6) {
                iArr = new int[i3];
                for (int i4 = 0; i4 < k80Var.f154468z; i4++) {
                    iArr[i4] = i4;
                }
            }
            k80Var = k80VarM138026a;
        }
        try {
            this.f157406J0.mo140536a(k80Var, iArr);
        } catch (InterfaceC22887zf.a e3) {
            throw m140073a(e3, e3.f161872b, 5001);
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135935a(Exception exc) {
        oo0.m139502a("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f157405I0.m143208a(exc);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135936a(String str) {
        this.f157405I0.m143209a(str);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135937a(String str, long j3, long j4) {
        this.f157405I0.m143210a(str, j3, j4);
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo135938a(boolean z2, boolean z3) throws t20 {
        super.mo135938a(z2, z3);
        this.f157405I0.m143213b(this.f160159B0);
        if (m140075p().f156760a) {
            this.f157406J0.mo140547c();
        } else {
            this.f157406J0.mo140550f();
        }
        this.f157406J0.mo140537a(m140077r());
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final boolean mo116255a() {
        return super.mo116255a() && this.f157406J0.mo140541a();
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final boolean mo135939a(long j3, long j4, @Nullable pq0 pq0Var, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, k80 k80Var) throws t20 {
        byteBuffer.getClass();
        if (this.f157409M0 != null && (i4 & 2) != 0) {
            pq0Var.getClass();
            pq0Var.mo138191a(false, i3);
            return true;
        }
        if (z2) {
            if (pq0Var != null) {
                pq0Var.mo138191a(false, i3);
            }
            this.f160159B0.f150095f += i5;
            this.f157406J0.mo140551g();
            return true;
        }
        try {
            if (!this.f157406J0.mo140543a(byteBuffer, j5, i5)) {
                return false;
            }
            if (pq0Var != null) {
                pq0Var.mo138191a(false, i3);
            }
            this.f160159B0.f150094e += i5;
            return true;
        } catch (InterfaceC22887zf.b e3) {
            throw m140072a(5001, e3.f161875d, e3, e3.f161874c);
        } catch (InterfaceC22887zf.e e4) {
            throw m140072a(IronSourceConstants.errorCode_isReadyException, k80Var, e4, e4.f161877c);
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: b */
    protected final void mo135941b(C21434cw c21434cw) {
        if (!this.f157411O0 || c21434cw.m134518e()) {
            return;
        }
        if (Math.abs(c21434cw.f151163f - this.f157410N0) > 500000) {
            this.f157410N0 = c21434cw.f151163f;
        }
        this.f157411O0 = false;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: b */
    protected final boolean mo140127b(k80 k80Var) {
        return this.f157406J0.mo140542a(k80Var);
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public final boolean mo116256d() {
        return this.f157406J0.mo140549e() || super.mo116256d();
    }

    @Override // com.yandex.mobile.ads.impl.ni1, com.yandex.mobile.ads.impl.oi1
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    public final ac1 getPlaybackParameters() {
        return this.f157406J0.getPlaybackParameters();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    @Nullable
    /* JADX INFO: renamed from: l */
    public final oq0 mo139153l() {
        return this;
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: o */
    public final long mo138327o() {
        if (getState() == 2) {
            long jMo140533a = this.f157406J0.mo140533a(mo116255a());
            if (jMo140533a != Long.MIN_VALUE) {
                if (!this.f157412P0) {
                    jMo140533a = Math.max(this.f157410N0, jMo140533a);
                }
                this.f157410N0 = jMo140533a;
                this.f157412P0 = false;
            }
        }
        return this.f157410N0;
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected final void mo116257u() {
        this.f157413Q0 = true;
        try {
            this.f157406J0.flush();
            try {
                super.mo116257u();
            } finally {
                this.f157405I0.m143206a(this.f160159B0);
            }
        } catch (Throwable th) {
            try {
                super.mo116257u();
                throw th;
            } finally {
                this.f157405I0.m143206a(this.f160159B0);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: v */
    protected final void mo135946v() {
        try {
            super.mo135946v();
        } finally {
            if (this.f157413Q0) {
                this.f157413Q0 = false;
                this.f157406J0.mo140545b();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: w */
    protected final void mo135947w() {
        this.f157406J0.play();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: x */
    protected final void mo135948x() {
        long jMo140533a = this.f157406J0.mo140533a(mo116255a());
        if (jMo140533a != Long.MIN_VALUE) {
            if (!this.f157412P0) {
                jMo140533a = Math.max(this.f157410N0, jMo140533a);
            }
            this.f157410N0 = jMo140533a;
            this.f157412P0 = false;
        }
        this.f157406J0.pause();
    }
}
