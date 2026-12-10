package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.metadata.scte35.C17643a;

/* JADX INFO: loaded from: classes13.dex */
public interface lv0 {

    /* JADX INFO: renamed from: a */
    public static final lv0 f155239a = new C22023a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lv0$a */
    /* JADX INFO: loaded from: classes.dex */
    final class C22023a implements lv0 {
        C22023a() {
        }

        @Override // com.yandex.mobile.ads.impl.lv0
        /* JADX INFO: renamed from: a */
        public final boolean mo138659a(k80 k80Var) {
            String str = k80Var.f154455m;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // com.yandex.mobile.ads.impl.lv0
        /* JADX INFO: renamed from: b */
        public final yr1 mo138660b(k80 k80Var) {
            String str = k80Var.f154455m;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C22739xc();
                    case "application/x-icy":
                        return new ke0();
                    case "application/id3":
                        return new le0(null);
                    case "application/x-emsg":
                        return new k20();
                    case "application/x-scte35":
                        return new C17643a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo138659a(k80 k80Var);

    /* JADX INFO: renamed from: b */
    yr1 mo138660b(k80 k80Var);
}
