package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.redexgen.core.AbstractC8120Hf;
import com.facebook.ads.redexgen.core.AbstractC8161IK;
import com.facebook.ads.redexgen.core.C7903Dp;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class InternalFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04 = {"bYWrKv2GqG46pc3oh7WJWN46QVo1oXjE", "iMtWz5PmlDMWlWLOW0nxkOwK6tGFgXEC", "FAfgOs6oiEmG6wZbyRFeweQVagOJo3Y4", "OmyOn3Pn44e00I5SfZ7OYsne5yED7850", "OIOjzXQARMJ5yq3xnxWQ3lUWWFQfwIYZ", "DhDG4ysBCK9h1euDhOnTPnGquZLH8fbl", "Jc8KeWjQ33ib42rkyOBdn23kLiSJEQrD", "qgBIpvIKDT954te75MG3NzqCWR"};
    public static final Parcelable.Creator<InternalFrame> CREATOR;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-2, -14, 54, 55, 69, 53, 68, 59, 66, 70, 59, 65, 64, Ascii.f52489SI, -9, -9, -9, -9, -75, -101, -33, -22, -24, -36, -28, -23, -72};
    }

    static {
        A01();
        CREATOR = new C7903Dp();
    }

    public InternalFrame(Parcel parcel) {
        super(A00(14, 4, 94));
        this.A01 = (String) AbstractC8120Hf.A01(parcel.readString());
        this.A00 = (String) AbstractC8120Hf.A01(parcel.readString());
        this.A02 = (String) AbstractC8120Hf.A01(parcel.readString());
    }

    public InternalFrame(String str, String str2, String str3) {
        super(A00(14, 4, 94));
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        if (AbstractC8161IK.A0g(this.A00, internalFrame.A00) && AbstractC8161IK.A0g(this.A01, internalFrame.A01) && AbstractC8161IK.A0g(this.A02, internalFrame.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3 = 17 * 31;
        int result = this.A01 != null ? this.A01.hashCode() : 0;
        int result2 = (i3 + result) * 31;
        int result3 = this.A00 != null ? this.A00.hashCode() : 0;
        int i4 = (result2 + result3) * 31;
        if (A04[4].charAt(7) != 'A') {
            throw new RuntimeException();
        }
        A04[7] = "L";
        return i4 + (this.A02 != null ? this.A02.hashCode() : 0);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return super.A00 + A00(18, 9, 15) + this.A01 + A00(0, 14, 102) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(super.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
