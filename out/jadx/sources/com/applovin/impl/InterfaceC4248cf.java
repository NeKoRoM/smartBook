package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: com.applovin.impl.cf */
/* JADX INFO: loaded from: classes12.dex */
public interface InterfaceC4248cf {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4248cf f53616a = new a();

    /* JADX INFO: renamed from: com.applovin.impl.cf$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements InterfaceC4248cf {
        a() {
        }

        @Override // com.applovin.impl.InterfaceC4248cf
        /* JADX INFO: renamed from: a */
        public boolean mo46844a(C4318e9 c4318e9) {
            String str = c4318e9.f54146m;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // com.applovin.impl.InterfaceC4248cf
        /* JADX INFO: renamed from: b */
        public InterfaceC4212bf mo46845b(C4318e9 c4318e9) {
            String str = c4318e9.f54146m;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C4120a1();
                    case "application/x-icy":
                        return new C5125ta();
                    case "application/id3":
                        return new C5236wa();
                    case "application/x-emsg":
                        return new C5233w7();
                    case "application/x-scte35":
                        return new C5135tk();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo46844a(C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    InterfaceC4212bf mo46845b(C4318e9 c4318e9);
}
