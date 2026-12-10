package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ad */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7709Ad extends AbstractC8799Sj {
    public static String[] A01 = {"wKs2F0CoKZ83CrYftessGgwUooVDkZ8i", "2Ibb583RxwN39nWjhOn5WWPQj1VmynHE", "A0Qs557f", "DKPVxx7rRSfdfe4bDqdhQ5dEhLiH9LON", "bebhf1UP90kEJwgsUj64UnMMPskca", "Y97MwE7h44FvVbPafIuJT7XHPF7ToAyu", "yGLwGxqGR6Hkk5b2IyfusTMojDv2e", "vJPYkkaf"};
    public final /* synthetic */ C7707Ab A00;

    public C7709Ad(C7707Ab c7707Ab) {
        this.A00 = c7707Ab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C76369R c76369r) {
        this.A00.A0F.ABi(this.A00.A0I.getDuration());
        if (this.A00.A15()) {
            this.A00.A11();
            return;
        }
        C7707Ab c7707Ab = this.A00;
        String[] strArr = A01;
        if (strArr[3].charAt(6) != strArr[5].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "gUju5w26hU6oOlSn7mf4ATVXJhH4p8zJ";
        strArr2[1] = "33WeYKtkMTovDIRRTCZ4bD6vTYI44Qru";
        c7707Ab.A0F.ABK();
    }
}
