package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.BufferedSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jl */
/* JADX INFO: loaded from: classes5.dex */
public final class C21874jl implements yk0 {

    /* JADX INFO: renamed from: a */
    private final boolean f154239a;

    public C21874jl(boolean z2) {
        this.f154239a = z2;
    }

    @Override // com.yandex.mobile.ads.impl.yk0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ik1 mo134983a(@NotNull sh1 chain) throws IOException {
        ik1.C21802a c21802aM138764a;
        boolean z2;
        Intrinsics.m151744j(chain, "chain");
        m20 m20VarM140736d = chain.m140736d();
        Intrinsics.m151741g(m20VarM140736d);
        lj1 lj1VarM140738f = chain.m140738f();
        oj1 oj1VarM138594a = lj1VarM140738f.m138594a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m20VarM140736d.m138771b(lj1VarM140738f);
        if (!vd0.m141986a(lj1VarM140738f.m138600f()) || oj1VarM138594a == null) {
            m20VarM140736d.m138781l();
            c21802aM138764a = null;
            z2 = true;
        } else {
            if (StringsKt.m157954A("100-continue", lj1VarM140738f.m138595a("Expect"), true)) {
                m20VarM140736d.m138773d();
                c21802aM138764a = m20VarM140736d.m138764a(true);
                m20VarM140736d.m138782m();
                z2 = false;
            } else {
                c21802aM138764a = null;
                z2 = true;
            }
            if (c21802aM138764a == null) {
                BufferedSink bufferedSinkBuffer = Okio.buffer(m20VarM140736d.m138767a(lj1VarM140738f));
                oj1VarM138594a.mo139171a(bufferedSinkBuffer);
                bufferedSinkBuffer.close();
            } else {
                m20VarM140736d.m138781l();
                if (!m20VarM140736d.m138775f().m139824h()) {
                    m20VarM140736d.m138780k();
                }
            }
        }
        m20VarM140736d.m138772c();
        if (c21802aM138764a == null) {
            c21802aM138764a = m20VarM140736d.m138764a(false);
            Intrinsics.m151741g(c21802aM138764a);
            if (z2) {
                m20VarM140736d.m138782m();
                z2 = false;
            }
        }
        ik1 ik1VarM137530a = c21802aM138764a.m137526a(lj1VarM140738f).m137523a(m20VarM140736d.m138775f().m139822f()).m137533b(jCurrentTimeMillis).m137522a(System.currentTimeMillis()).m137530a();
        int iM137507d = ik1VarM137530a.m137507d();
        if (iM137507d == 100) {
            ik1.C21802a c21802aM138764a2 = m20VarM140736d.m138764a(false);
            Intrinsics.m151741g(c21802aM138764a2);
            if (z2) {
                m20VarM140736d.m138782m();
            }
            ik1VarM137530a = c21802aM138764a2.m137526a(lj1VarM140738f).m137523a(m20VarM140736d.m138775f().m139822f()).m137533b(jCurrentTimeMillis).m137522a(System.currentTimeMillis()).m137530a();
            iM137507d = ik1VarM137530a.m137507d();
        }
        m20VarM140736d.m138770b(ik1VarM137530a);
        ik1 ik1VarM137530a2 = (this.f154239a && iM137507d == 101) ? ik1VarM137530a.m137514k().m137527a(v12.f159684c).m137530a() : ik1VarM137530a.m137514k().m137527a(m20VarM140736d.m138765a(ik1VarM137530a)).m137530a();
        if (StringsKt.m157954A(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, ik1VarM137530a2.m137518o().m138595a("Connection"), true) || StringsKt.m157954A(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, ik1.m137503a(ik1VarM137530a2, "Connection"), true)) {
            m20VarM140736d.m138780k();
        }
        if (iM137507d == 204 || iM137507d == 205) {
            mk1 mk1VarM137504a = ik1VarM137530a2.m137504a();
            if ((mk1VarM137504a != null ? mk1VarM137504a.mo138615a() : -1L) > 0) {
                mk1 mk1VarM137504a2 = ik1VarM137530a2.m137504a();
                throw new ProtocolException("HTTP " + iM137507d + " had non-zero Content-Length: " + (mk1VarM137504a2 != null ? Long.valueOf(mk1VarM137504a2.mo138615a()) : null));
            }
        }
        return ik1VarM137530a2;
    }
}
