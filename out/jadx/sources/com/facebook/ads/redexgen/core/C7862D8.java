package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.D8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7862D8 {
    public static String[] A0D = {"noL", "G1jHhVyg98ySaI4z53KV1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fvCE7VWYYz7k3T7kDHLiEZoK7CGAkaBB", "ZtfNba1ZWzV3M3XLiIRFTuzciE54fxB9", "uHtea0jMeQZ2HH8", "", "Y4q"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final InterfaceC7801C9 A0C;

    public C7862D8(InterfaceC7801C9 interfaceC7801C9) {
        this.A0C = interfaceC7801C9;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A00(int i3) {
        boolean z2 = this.A0A;
        this.A0C.AFw(this.A04, z2 ? 1 : 0, (int) (this.A01 - this.A03), i3, null);
    }

    public final void A01() {
        this.A07 = false;
        this.A06 = false;
        this.A05 = false;
        this.A09 = false;
        this.A0B = false;
    }

    public final void A02(long j3, int i3) {
        if (this.A0B && this.A06) {
            this.A0A = this.A08;
            this.A0B = false;
        } else {
            if (!this.A05 && !this.A06) {
                return;
            }
            if (this.A09) {
                A00(i3 + ((int) (j3 - this.A01)));
            }
            this.A03 = this.A01;
            this.A04 = this.A02;
            this.A09 = true;
            this.A0A = this.A08;
        }
    }

    public final void A03(long j3, int i3, int i4, long j4) {
        this.A06 = false;
        this.A05 = false;
        this.A02 = j4;
        this.A00 = 0;
        this.A01 = j3;
        if (i4 >= 32) {
            if (!this.A0B && this.A09) {
                A00(i3);
                this.A09 = false;
            }
            if (i4 <= 34) {
                this.A05 = !this.A0B;
                this.A0B = true;
            }
        }
        this.A08 = i4 >= 16 && i4 <= 21;
        this.A07 = this.A08 || i4 <= 9;
        String[] strArr = A0D;
        if (strArr[7].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        A0D[4] = "m7KNvRLlG2HGx5CxJtjuXbqCPolwiEk2";
    }

    public final void A04(byte[] bArr, int i3, int i4) {
        if (this.A07) {
            int i5 = (i3 + 2) - this.A00;
            if (A0D[3].charAt(21) == '7') {
                throw new RuntimeException();
            }
            A0D[6] = "4fmXv5sAMrrm0rmwROK6LVqun";
            if (i5 < i4) {
                int headerOffset = bArr[i5];
                this.A06 = (headerOffset & 128) != 0;
                this.A07 = false;
                return;
            }
            this.A00 += i4 - i3;
        }
    }
}
