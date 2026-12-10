package com.monetization.ads.exo.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import com.yandex.mobile.ads.impl.C22159o3;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ur0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new C17624a();

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f127556c;

    /* JADX INFO: renamed from: d */
    public final String f127557d;

    /* JADX INFO: renamed from: com.monetization.ads.exo.metadata.id3.TextInformationFrame$a */
    /* JADX INFO: loaded from: classes11.dex */
    final class C17624a implements Parcelable.Creator<TextInformationFrame> {
        C17624a() {
        }

        @Override // android.os.Parcelable.Creator
        public final TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final TextInformationFrame[] newArray(int i3) {
            return new TextInformationFrame[i3];
        }
    }

    TextInformationFrame(Parcel parcel) {
        super((String) u12.m141291a(parcel.readString()));
        this.f127556c = parcel.readString();
        this.f127557d = (String) u12.m141291a(parcel.readString());
    }

    public TextInformationFrame(String str, @Nullable String str2, String str3) {
        super(str);
        this.f127556c = str2;
        this.f127557d = str3;
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList m116262a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0012  */
    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame, com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public final void mo116248a(ur0.C22579a c22579a) {
        byte b3;
        String str = this.f127545b;
        str.getClass();
        switch (str) {
            case "TAL":
                b3 = 0;
                break;
            case "TCM":
                b3 = 1;
                break;
            case "TDA":
                b3 = 2;
                break;
            case "TP1":
                b3 = 3;
                break;
            case "TP2":
                b3 = 4;
                break;
            case "TP3":
                b3 = 5;
                break;
            case "TRK":
                b3 = 6;
                break;
            case "TT2":
                b3 = 7;
                break;
            case "TXT":
                b3 = 8;
                break;
            case "TYE":
                b3 = 9;
                break;
            case "TALB":
                b3 = 10;
                break;
            case "TCOM":
                b3 = Ascii.f52493VT;
                break;
            case "TDAT":
                b3 = Ascii.f52482FF;
                break;
            case "TDRC":
                b3 = Ascii.f52480CR;
                break;
            case "TDRL":
                b3 = Ascii.f52490SO;
                break;
            case "TEXT":
                b3 = Ascii.f52489SI;
                break;
            case "TIT2":
                b3 = Ascii.DLE;
                break;
            case "TPE1":
                b3 = 17;
                break;
            case "TPE2":
                b3 = Ascii.DC2;
                break;
            case "TPE3":
                b3 = 19;
                break;
            case "TRCK":
                b3 = Ascii.DC4;
                break;
            case "TYER":
                b3 = Ascii.NAK;
                break;
            default:
                b3 = -1;
                break;
        }
        try {
            switch (b3) {
                case 0:
                case 10:
                    c22579a.m141739b(this.f127557d);
                    break;
                case 1:
                case 11:
                    c22579a.m141743d(this.f127557d);
                    break;
                case 2:
                case 12:
                    c22579a.m141738b(Integer.valueOf(Integer.parseInt(this.f127557d.substring(2, 4)))).m141736a(Integer.valueOf(Integer.parseInt(this.f127557d.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    c22579a.m141741c(this.f127557d);
                    break;
                case 4:
                case 18:
                    c22579a.m141737a(this.f127557d);
                    break;
                case 5:
                case 19:
                    c22579a.m141745e(this.f127557d);
                    break;
                case 6:
                case 20:
                    String str2 = this.f127557d;
                    int i3 = u12.f159069a;
                    String[] strArrSplit = str2.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1);
                    c22579a.m141750h(Integer.valueOf(Integer.parseInt(strArrSplit[0]))).m141748g(strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null);
                    break;
                case 7:
                case 16:
                    c22579a.m141752i(this.f127557d);
                    break;
                case 8:
                case 15:
                    c22579a.m141753j(this.f127557d);
                    break;
                case 9:
                case 21:
                    c22579a.m141740c(Integer.valueOf(Integer.parseInt(this.f127557d)));
                    break;
                case 13:
                    ArrayList arrayListM116262a = m116262a(this.f127557d);
                    int size = arrayListM116262a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c22579a.m141736a((Integer) arrayListM116262a.get(2));
                            }
                        }
                        c22579a.m141738b((Integer) arrayListM116262a.get(1));
                    }
                    c22579a.m141740c((Integer) arrayListM116262a.get(0));
                    break;
                case 14:
                    ArrayList arrayListM116262a2 = m116262a(this.f127557d);
                    int size2 = arrayListM116262a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c22579a.m141742d((Integer) arrayListM116262a2.get(2));
                            }
                        }
                        c22579a.m141744e((Integer) arrayListM116262a2.get(1));
                    }
                    c22579a.m141746f((Integer) arrayListM116262a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return u12.m141302a(this.f127545b, textInformationFrame.f127545b) && u12.m141302a(this.f127556c, textInformationFrame.f127556c) && u12.m141302a(this.f127557d, textInformationFrame.f127557d);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f127545b, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31);
        String str = this.f127556c;
        int iHashCode = (iM139341a + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f127557d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.monetization.ads.exo.metadata.id3.Id3Frame
    public final String toString() {
        return this.f127545b + ": description=" + this.f127556c + ": value=" + this.f127557d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f127545b);
        parcel.writeString(this.f127556c);
        parcel.writeString(this.f127557d);
    }
}
