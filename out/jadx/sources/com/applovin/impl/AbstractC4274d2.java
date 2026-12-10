package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.d2 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC4274d2 implements InterfaceC4876qh {

    /* JADX INFO: renamed from: a */
    protected final AbstractC4370fo.d f53781a = new AbstractC4370fo.d();

    protected AbstractC4274d2() {
    }

    /* JADX INFO: renamed from: J */
    private int m47040J() {
        int iMo46505m = mo46505m();
        if (iMo46505m == 1) {
            return 0;
        }
        return iMo46505m;
    }

    /* JADX INFO: renamed from: b */
    private void m47041b(long j3) {
        long currentPosition = getCurrentPosition() + j3;
        long duration = getDuration();
        if (duration != C16907C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        mo47055a(Math.max(currentPosition, 0L));
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: B */
    public final void mo47042B() {
        m47041b(-mo46467F());
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: D */
    public final void mo47043D() {
        if (mo46506n().m48074c() || mo46495d()) {
            return;
        }
        boolean zM47048L = m47048L();
        if (m47050N() && !mo47060y()) {
            if (zM47048L) {
                m47053Q();
            }
        } else if (!zM47048L || getCurrentPosition() > mo46509q()) {
            mo47055a(0L);
        } else {
            m47053Q();
        }
    }

    /* JADX INFO: renamed from: G */
    public final long m47044G() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        return abstractC4370foMo46506n.m48074c() ? C16907C.TIME_UNSET : abstractC4370foMo46506n.m48071a(mo46512t(), this.f53781a).m48104d();
    }

    /* JADX INFO: renamed from: H */
    public final int m47045H() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        if (abstractC4370foMo46506n.m48074c()) {
            return -1;
        }
        return abstractC4370foMo46506n.mo46325a(mo46512t(), m47040J(), mo46510r());
    }

    /* JADX INFO: renamed from: I */
    public final int m47046I() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        if (abstractC4370foMo46506n.m48074c()) {
            return -1;
        }
        return abstractC4370foMo46506n.mo46331b(mo46512t(), m47040J(), mo46510r());
    }

    /* JADX INFO: renamed from: K */
    public final boolean m47047K() {
        return m47045H() != -1;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m47048L() {
        return m47046I() != -1;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m47049M() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        return !abstractC4370foMo46506n.m48074c() && abstractC4370foMo46506n.m48071a(mo46512t(), this.f53781a).f54507j;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m47050N() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        return !abstractC4370foMo46506n.m48074c() && abstractC4370foMo46506n.m48071a(mo46512t(), this.f53781a).m48105e();
    }

    /* JADX INFO: renamed from: O */
    public final void m47051O() {
        m47057c(mo46512t());
    }

    /* JADX INFO: renamed from: P */
    public final void m47052P() {
        int iM47045H = m47045H();
        if (iM47045H != -1) {
            m47057c(iM47045H);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m47053Q() {
        int iM47046I = m47046I();
        if (iM47046I != -1) {
            m47057c(iM47046I);
        }
    }

    /* JADX INFO: renamed from: a */
    protected InterfaceC4876qh.b m47054a(InterfaceC4876qh.b bVar) {
        return new InterfaceC4876qh.b.a().m50865a(bVar).m50864a(3, !mo46495d()).m50864a(4, mo47060y() && !mo46495d()).m50864a(5, m47048L() && !mo46495d()).m50864a(6, !mo46506n().m48074c() && (m47048L() || !m47050N() || mo47060y()) && !mo46495d()).m50864a(7, m47047K() && !mo46495d()).m50864a(8, !mo46506n().m48074c() && (m47047K() || (m47050N() && m47049M())) && !mo46495d()).m50864a(9, !mo46495d()).m50864a(10, mo47060y() && !mo46495d()).m50864a(11, mo47060y() && !mo46495d()).m50867a();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public final void mo47055a(long j3) {
        mo46475a(mo46512t(), j3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public final boolean mo47056b(int i3) {
        return mo46501i().m50862a(i3);
    }

    /* JADX INFO: renamed from: c */
    public final void m47057c(int i3) {
        mo46475a(i3, C16907C.TIME_UNSET);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    public final boolean isPlaying() {
        return mo46507o() == 3 && mo46504l() && mo46502j() == 0;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: u */
    public final void mo47058u() {
        if (mo46506n().m48074c() || mo46495d()) {
            return;
        }
        if (m47047K()) {
            m47052P();
        } else if (m47050N() && m47049M()) {
            m47051O();
        }
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: w */
    public final void mo47059w() {
        m47041b(mo46496e());
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: y */
    public final boolean mo47060y() {
        AbstractC4370fo abstractC4370foMo46506n = mo46506n();
        return !abstractC4370foMo46506n.m48074c() && abstractC4370foMo46506n.m48071a(mo46512t(), this.f53781a).f54506i;
    }
}
