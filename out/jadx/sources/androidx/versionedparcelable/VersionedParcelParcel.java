package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
class VersionedParcelParcel extends VersionedParcel {

    /* JADX INFO: renamed from: d */
    private final SparseIntArray f48052d;

    /* JADX INFO: renamed from: e */
    private final Parcel f48053e;

    /* JADX INFO: renamed from: f */
    private final int f48054f;

    /* JADX INFO: renamed from: g */
    private final int f48055g;

    /* JADX INFO: renamed from: h */
    private final String f48056h;

    /* JADX INFO: renamed from: i */
    private int f48057i;

    /* JADX INFO: renamed from: j */
    private int f48058j;

    /* JADX INFO: renamed from: k */
    private int f48059k;

    VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelParcel(Parcel parcel, int i3, int i4, String str, ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.f48052d = new SparseIntArray();
        this.f48057i = -1;
        this.f48059k = -1;
        this.f48053e = parcel;
        this.f48054f = i3;
        this.f48055g = i4;
        this.f48058j = i3;
        this.f48056h = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: A */
    public void mo41222A(byte[] bArr) {
        if (bArr == null) {
            this.f48053e.writeInt(-1);
        } else {
            this.f48053e.writeInt(bArr.length);
            this.f48053e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: C */
    protected void mo41224C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f48053e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: E */
    public void mo41226E(int i3) {
        this.f48053e.writeInt(i3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: G */
    public void mo41228G(Parcelable parcelable) {
        this.f48053e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: I */
    public void mo41230I(String str) {
        this.f48053e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: a */
    public void mo41235a() {
        int i3 = this.f48057i;
        if (i3 >= 0) {
            int i4 = this.f48052d.get(i3);
            int iDataPosition = this.f48053e.dataPosition();
            this.f48053e.setDataPosition(i4);
            this.f48053e.writeInt(iDataPosition - i4);
            this.f48053e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: b */
    protected VersionedParcel mo41236b() {
        Parcel parcel = this.f48053e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f48058j;
        if (i3 == this.f48054f) {
            i3 = this.f48055g;
        }
        return new VersionedParcelParcel(parcel, iDataPosition, i3, this.f48056h + "  ", this.f48049a, this.f48050b, this.f48051c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: g */
    public boolean mo41238g() {
        return this.f48053e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: i */
    public byte[] mo41240i() {
        int i3 = this.f48053e.readInt();
        if (i3 < 0) {
            return null;
        }
        byte[] bArr = new byte[i3];
        this.f48053e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: k */
    protected CharSequence mo41242k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f48053e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: m */
    public boolean mo41244m(int i3) {
        while (this.f48058j < this.f48055g) {
            int i4 = this.f48059k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            this.f48053e.setDataPosition(this.f48058j);
            int i5 = this.f48053e.readInt();
            this.f48059k = this.f48053e.readInt();
            this.f48058j += i5;
        }
        return this.f48059k == i3;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: o */
    public int mo41246o() {
        return this.f48053e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: q */
    public Parcelable mo41248q() {
        return this.f48053e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: s */
    public String mo41250s() {
        return this.f48053e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: w */
    public void mo41254w(int i3) {
        mo41235a();
        this.f48057i = i3;
        this.f48052d.put(i3, this.f48053e.dataPosition());
        mo41226E(0);
        mo41226E(i3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* JADX INFO: renamed from: y */
    public void mo41256y(boolean z2) {
        this.f48053e.writeInt(z2 ? 1 : 0);
    }
}
