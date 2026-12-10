package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.j1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C12554j1 extends AbstractC12595t0 {
    public C12554j1(MobileSdkService mobileSdkService) {
        super(mobileSdkService, 1, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        String str;
        String str2;
        String[] strArrM89049f = C12548i0.m89049f("getenforce");
        if (strArrM89049f == null || strArrM89049f.length < 1 || (str2 = strArrM89049f[0]) == null) {
            str = "unknown";
        } else {
            String lowerCase = str2.toLowerCase();
            str = "enforcing";
            if (!lowerCase.contains("enforcing")) {
                str = "permissive";
                if (!lowerCase.contains("permissive")) {
                    str = "disabled";
                    if (!lowerCase.contains("disabled")) {
                        str = "unknown";
                    }
                }
            }
        }
        c12568m1.put("SELinuxState", str);
    }
}
