package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4349f3 extends AbstractC5273xa {
    public static final Parcelable.Creator<C4349f3> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final String f54367b;

    /* JADX INFO: renamed from: c */
    public final boolean f54368c;

    /* JADX INFO: renamed from: d */
    public final boolean f54369d;

    /* JADX INFO: renamed from: f */
    public final String[] f54370f;

    /* JADX INFO: renamed from: g */
    private final AbstractC5273xa[] f54371g;

    /* JADX INFO: renamed from: com.applovin.impl.f3$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4349f3 createFromParcel(Parcel parcel) {
            return new C4349f3(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4349f3[] newArray(int i3) {
            return new C4349f3[i3];
        }
    }

    C4349f3(Parcel parcel) {
        super(ChapterTocFrame.f124980ID);
        this.f54367b = (String) AbstractC5288xp.m53932a((Object) parcel.readString());
        this.f54368c = parcel.readByte() != 0;
        this.f54369d = parcel.readByte() != 0;
        this.f54370f = (String[]) AbstractC5288xp.m53932a((Object) parcel.createStringArray());
        int i3 = parcel.readInt();
        this.f54371g = new AbstractC5273xa[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.f54371g[i4] = (AbstractC5273xa) parcel.readParcelable(AbstractC5273xa.class.getClassLoader());
        }
    }

    public C4349f3(String str, boolean z2, boolean z3, String[] strArr, AbstractC5273xa[] abstractC5273xaArr) {
        super(ChapterTocFrame.f124980ID);
        this.f54367b = str;
        this.f54368c = z2;
        this.f54369d = z3;
        this.f54370f = strArr;
        this.f54371g = abstractC5273xaArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4349f3.class != obj.getClass()) {
            return false;
        }
        C4349f3 c4349f3 = (C4349f3) obj;
        return this.f54368c == c4349f3.f54368c && this.f54369d == c4349f3.f54369d && AbstractC5288xp.m53949a((Object) this.f54367b, (Object) c4349f3.f54367b) && Arrays.equals(this.f54370f, c4349f3.f54370f) && Arrays.equals(this.f54371g, c4349f3.f54371g);
    }

    public int hashCode() {
        int i3 = ((((this.f54368c ? 1 : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (this.f54369d ? 1 : 0)) * 31;
        String str = this.f54367b;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f54367b);
        parcel.writeByte(this.f54368c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f54369d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f54370f);
        parcel.writeInt(this.f54371g.length);
        for (AbstractC5273xa abstractC5273xa : this.f54371g) {
            parcel.writeParcelable(abstractC5273xa, 0);
        }
    }
}
