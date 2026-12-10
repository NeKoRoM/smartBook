package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new Parcelable.Creator<TextInformationFrame>() { // from class: com.google.android.exoplayer2.metadata.id3.TextInformationFrame.1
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
    public final String f76631c;

    /* JADX INFO: renamed from: d */
    public final String f76632d;

    /* JADX INFO: renamed from: f */
    public final ImmutableList f76633f;

    private TextInformationFrame(Parcel parcel) {
        this((String) Assertions.m73586e(parcel.readString()), parcel.readString(), ImmutableList.m80207w((String[]) Assertions.m73586e(parcel.createStringArray())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextInformationFrame(String str, String str2, List list) {
        super(str);
        Assertions.m73582a(!list.isEmpty());
        this.f76631c = str2;
        ImmutableList immutableListM80205u = ImmutableList.m80205u(list);
        this.f76633f = immutableListM80205u;
        this.f76632d = (String) immutableListM80205u.get(0);
    }

    /* JADX INFO: renamed from: a */
    private static List m70355a(String str) {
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return Util.m74015c(this.f76620b, textInformationFrame.f76620b) && Util.m74015c(this.f76631c, textInformationFrame.f76631c) && this.f76633f.equals(textInformationFrame.f76633f);
    }

    public int hashCode() {
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f76620b.hashCode()) * 31;
        String str = this.f76631c;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f76633f.hashCode();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public void mo69028p(MediaMetadata.Builder builder) {
        String str = this.f76620b;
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
                    builder.m67790N((CharSequence) this.f76633f.get(0));
                    break;
                case 1:
                case 11:
                    builder.m67795S((CharSequence) this.f76633f.get(0));
                    break;
                case 2:
                case 12:
                    String str2 = (String) this.f76633f.get(0);
                    builder.m67808f0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m67807e0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    builder.m67791O((CharSequence) this.f76633f.get(0));
                    break;
                case 4:
                case 18:
                    builder.m67789M((CharSequence) this.f76633f.get(0));
                    break;
                case 5:
                case 19:
                    builder.m67796T((CharSequence) this.f76633f.get(0));
                    break;
                case 6:
                case 20:
                    String[] strArrM73998U0 = Util.m73998U0((String) this.f76633f.get(0), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    builder.m67818p0(Integer.valueOf(Integer.parseInt(strArrM73998U0[0]))).m67817o0(strArrM73998U0.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM73998U0[1])) : null);
                    break;
                case 7:
                case 16:
                    builder.m67815m0((CharSequence) this.f76633f.get(0));
                    break;
                case 8:
                case 15:
                    builder.m67820r0((CharSequence) this.f76633f.get(0));
                    break;
                case 9:
                case 21:
                    builder.m67809g0(Integer.valueOf(Integer.parseInt((String) this.f76633f.get(0))));
                    break;
                case 13:
                    List listM70355a = m70355a((String) this.f76633f.get(0));
                    int size = listM70355a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                builder.m67807e0((Integer) listM70355a.get(2));
                            }
                        }
                        builder.m67808f0((Integer) listM70355a.get(1));
                    }
                    builder.m67809g0((Integer) listM70355a.get(0));
                    break;
                case 14:
                    List listM70355a2 = m70355a((String) this.f76633f.get(0));
                    int size2 = listM70355a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                builder.m67810h0((Integer) listM70355a2.get(2));
                            }
                        }
                        builder.m67811i0((Integer) listM70355a2.get(1));
                    }
                    builder.m67812j0((Integer) listM70355a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f76620b + ": description=" + this.f76631c + ": values=" + this.f76633f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f76620b);
        parcel.writeString(this.f76631c);
        parcel.writeStringArray((String[]) this.f76633f.toArray(new String[0]));
    }
}
