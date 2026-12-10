package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.zn */
/* JADX INFO: loaded from: classes3.dex */
public final class C5360zn extends AbstractC5273xa {
    public static final Parcelable.Creator<C5360zn> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f60938b;

    /* JADX INFO: renamed from: c */
    public final String f60939c;

    /* JADX INFO: renamed from: com.applovin.impl.zn$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5360zn createFromParcel(Parcel parcel) {
            return new C5360zn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5360zn[] newArray(int i3) {
            return new C5360zn[i3];
        }
    }

    C5360zn(Parcel parcel) {
        super((String) AbstractC5288xp.m53932a((Object) parcel.readString()));
        this.f60938b = parcel.readString();
        this.f60939c = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
    }

    public C5360zn(String str, String str2, String str3) {
        super(str);
        this.f60938b = str2;
        this.f60939c = str3;
    }

    /* JADX INFO: renamed from: a */
    private static List m54522a(String str) {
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
    @Override // com.applovin.impl.AbstractC5273xa, com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public void mo46064a(C5165ud.b bVar) {
        String str = this.f60293a;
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
                    bVar.m52974b(this.f60939c);
                    break;
                case 1:
                case 11:
                    bVar.m52980e(this.f60939c);
                    break;
                case 2:
                case 12:
                    bVar.m52979d(Integer.valueOf(Integer.parseInt(this.f60939c.substring(2, 4)))).m52977c(Integer.valueOf(Integer.parseInt(this.f60939c.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    bVar.m52976c(this.f60939c);
                    break;
                case 4:
                case 18:
                    bVar.m52966a(this.f60939c);
                    break;
                case 5:
                case 19:
                    bVar.m52982f(this.f60939c);
                    break;
                case 6:
                case 20:
                    String[] strArrM53956a = AbstractC5288xp.m53956a(this.f60939c, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    bVar.m52993k(Integer.valueOf(Integer.parseInt(strArrM53956a[0]))).m52991j(strArrM53956a.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM53956a[1])) : null);
                    break;
                case 7:
                case 16:
                    bVar.m52992k(this.f60939c);
                    break;
                case 8:
                case 15:
                    bVar.m52994l(this.f60939c);
                    break;
                case 9:
                case 21:
                    bVar.m52981e(Integer.valueOf(Integer.parseInt(this.f60939c)));
                    break;
                case 13:
                    List listM54522a = m54522a(this.f60939c);
                    int size = listM54522a.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.m52977c((Integer) listM54522a.get(2));
                            }
                        }
                        bVar.m52979d((Integer) listM54522a.get(1));
                    }
                    bVar.m52981e((Integer) listM54522a.get(0));
                    break;
                case 14:
                    List listM54522a2 = m54522a(this.f60939c);
                    int size2 = listM54522a2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.m52983f((Integer) listM54522a2.get(2));
                            }
                        }
                        bVar.m52985g((Integer) listM54522a2.get(1));
                    }
                    bVar.m52987h((Integer) listM54522a2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5360zn.class != obj.getClass()) {
            return false;
        }
        C5360zn c5360zn = (C5360zn) obj;
        return AbstractC5288xp.m53949a((Object) this.f60293a, (Object) c5360zn.f60293a) && AbstractC5288xp.m53949a((Object) this.f60938b, (Object) c5360zn.f60938b) && AbstractC5288xp.m53949a((Object) this.f60939c, (Object) c5360zn.f60939c);
    }

    public int hashCode() {
        int iHashCode = (this.f60293a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f60938b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f60939c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.applovin.impl.AbstractC5273xa
    public String toString() {
        return this.f60293a + ": description=" + this.f60938b + ": value=" + this.f60939c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f60293a);
        parcel.writeString(this.f60938b);
        parcel.writeString(this.f60939c);
    }
}
