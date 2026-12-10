package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.redexgen.core.AbstractC8161IK;
import com.facebook.ads.redexgen.core.C7899Dl;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CommentFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04 = {"DUn7", "DRjBJdg6i5DjaqZT9xtKW9OtehwlvUrA", "sLyx3xsvCq1vrvDIOYc9pqL1bJ6C1jBj", "54TYRanHXsZ6kGDBcRIxVBGHBRHjWieI", "PsznUfBovfWVPTPTeXeHOSrkMPYOlziD", "O1tIaafDMGp1i0", "7qjDKaDRQc0Nql42std83YrFyKnWrUw", "hlvVSUP428eV4RdTvjr"};
    public static final Parcelable.Creator<CommentFrame> CREATOR;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{73, 69, 1, 0, Ascii.SYN, 6, Ascii.ETB, Ascii.f52482FF, Ascii.NAK, 17, Ascii.f52482FF, 10, Ascii.f52493VT, 88, 86, 76, 0, Ascii.f52480CR, 2, Ascii.f52493VT, Ascii.f52481EM, Ascii.f52480CR, Ascii.f52493VT, 9, 81, 8, 4, 6, 6};
    }

    static {
        A01();
        CREATOR = new C7899Dl();
    }

    public CommentFrame(Parcel parcel) {
        super(A00(25, 4, 125));
        this.A01 = parcel.readString();
        this.A00 = parcel.readString();
        this.A02 = parcel.readString();
    }

    public CommentFrame(String str, String str2, String str3) {
        super(A00(25, 4, 125));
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
        CommentFrame commentFrame = (CommentFrame) obj;
        if (AbstractC8161IK.A0g(this.A00, commentFrame.A00) && AbstractC8161IK.A0g(this.A01, commentFrame.A01) && AbstractC8161IK.A0g(this.A02, commentFrame.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3 = 17 * 31;
        int result = this.A01 != null ? this.A01.hashCode() : 0;
        int iHashCode = ((i3 + result) * 31) + (this.A00 != null ? this.A00.hashCode() : 0);
        String[] strArr = A04;
        String str = strArr[6];
        String str2 = strArr[7];
        int result2 = str.length();
        if (result2 == str2.length()) {
            throw new RuntimeException();
        }
        A04[0] = "BRvGxta5fbsybelplClSK";
        int result3 = (iHashCode * 31) + (this.A02 != null ? this.A02.hashCode() : 0);
        return result3;
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return super.A00 + A00(14, 11, 90) + this.A01 + A00(0, 14, 83) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(super.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
