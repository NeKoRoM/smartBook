package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new Parcelable.Creator<TextInformationFrame>() { // from class: androidx.media3.extractor.metadata.id3.TextInformationFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i3) {
            return new TextInformationFrame[i3];
        }
    };

    /* JADX INFO: renamed from: c */
    public final String f44351c;

    /* JADX INFO: renamed from: d */
    public final String f44352d;

    /* JADX INFO: renamed from: f */
    public final ImmutableList f44353f;

    private TextInformationFrame(Parcel parcel) {
        this((String) Assertions.m32644e(parcel.readString()), parcel.readString(), ImmutableList.m80207w((String[]) Assertions.m32644e(parcel.createStringArray())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextInformationFrame(String str, String str2, List list) {
        super(str);
        Assertions.m32640a(!list.isEmpty());
        this.f44351c = str2;
        ImmutableList immutableListM80205u = ImmutableList.m80205u(list);
        this.f44353f = immutableListM80205u;
        this.f44352d = (String) immutableListM80205u.get(0);
    }

    /* JADX INFO: renamed from: a */
    private static List m37535a(String str) {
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: K1 */
    public void mo32110K1(MediaMetadata.Builder builder) {
        String str = this.f44340b;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b3 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b3 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b3 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b3 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b3 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b3 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b3 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b3 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b3 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b3 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b3 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b3 = 17;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b3 = 19;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b3 = Ascii.NAK;
                }
                break;
        }
        try {
            switch (b3) {
                case 0:
                case 10:
                    builder.m32072N((CharSequence) this.f44353f.get(0));
                    break;
                case 1:
                case 11:
                    builder.m32077S((CharSequence) this.f44353f.get(0));
                    break;
                case 2:
                case 12:
                    String str2 = (String) this.f44353f.get(0);
                    builder.m32090f0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m32089e0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    builder.m32073O((CharSequence) this.f44353f.get(0));
                    break;
                case 4:
                case 18:
                    builder.m32071M((CharSequence) this.f44353f.get(0));
                    break;
                case 5:
                case 19:
                    builder.m32078T((CharSequence) this.f44353f.get(0));
                    break;
                case 6:
                case 20:
                    String[] strArrM32977a1 = Util.m32977a1((String) this.f44353f.get(0), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    builder.m32100p0(Integer.valueOf(Integer.parseInt(strArrM32977a1[0]))).m32099o0(strArrM32977a1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM32977a1[1])) : null);
                    break;
                case 7:
                case 16:
                    builder.m32097m0((CharSequence) this.f44353f.get(0));
                    break;
                case 8:
                case 15:
                    builder.m32102r0((CharSequence) this.f44353f.get(0));
                    break;
                case 9:
                case 21:
                    builder.m32091g0(Integer.valueOf(Integer.parseInt((String) this.f44353f.get(0))));
                    break;
                case 13:
                    List listM37535a = m37535a((String) this.f44353f.get(0));
                    int size = listM37535a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.m32089e0((Integer) listM37535a.get(2));
                            }
                        }
                        builder.m32090f0((Integer) listM37535a.get(1));
                    }
                    builder.m32091g0((Integer) listM37535a.get(0));
                    break;
                case 14:
                    List listM37535a2 = m37535a((String) this.f44353f.get(0));
                    int size2 = listM37535a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.m32092h0((Integer) listM37535a2.get(2));
                            }
                        }
                        builder.m32093i0((Integer) listM37535a2.get(1));
                    }
                    builder.m32094j0((Integer) listM37535a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return Util.m32981c(this.f44340b, textInformationFrame.f44340b) && Util.m32981c(this.f44351c, textInformationFrame.f44351c) && this.f44353f.equals(textInformationFrame.f44353f);
    }

    public int hashCode() {
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f44340b.hashCode()) * 31;
        String str = this.f44351c;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f44353f.hashCode();
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f44340b + ": description=" + this.f44351c + ": values=" + this.f44353f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f44340b);
        parcel.writeString(this.f44351c);
        parcel.writeStringArray((String[]) this.f44353f.toArray(new String[0]));
    }
}
