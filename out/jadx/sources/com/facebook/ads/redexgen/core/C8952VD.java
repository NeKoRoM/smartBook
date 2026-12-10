package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8952VD implements InterfaceC8407MP {
    public static String[] A01 = {"dAENZa04S5kpLZ1505OVGzU", "BCWAX", "x4EBtM5L1", "d5mzvX7vdf5oGTbdkf23a85QS6J33UuP", "T3xMk8xyeuXfnP2cHDF22zgmf4sSWk7a", "D6RnJQb1nSkQk7teZoJG77p", "lMrZ8D5HcAsH09zpnUIM78ubrFXrhoz6", "r7D6OIPJDO7XxyVdFUwVLtQI1zZlrgYr"};
    public final /* synthetic */ C8949VA A00;

    public C8952VD(C8949VA c8949va) {
        this.A00 = c8949va;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8407MP
    public final void ABX() {
        if (this.A00.A0W() && !this.A00.A0V.get()) {
            this.A00.A0T.A07(this.A00);
            return;
        }
        if (!this.A00.A0X || this.A00.A0V.get() || !this.A00.A0V()) {
            C8216JF c8216jf = this.A00.A0N;
            EnumC8215JE enumC8215JE = EnumC8215JE.A07;
            String[] strArr = A01;
            if (strArr[3].charAt(15) != strArr[7].charAt(15)) {
                throw new RuntimeException();
            }
            A01[6] = "5WAARogjuXxHEWvmKD2XevOhgNSOEUJc";
            c8216jf.A04(enumC8215JE, null);
            this.A00.A0Q.A4P(this.A00.A0R.A7I());
            return;
        }
        this.A00.A0a.setToolbarActionMode(0);
        this.A00.A0L();
    }
}
