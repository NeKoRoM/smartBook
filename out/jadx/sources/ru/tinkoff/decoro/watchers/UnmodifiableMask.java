package ru.tinkoff.decoro.watchers;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import ru.tinkoff.decoro.Mask;
import ru.tinkoff.decoro.slots.Slot;

/* JADX INFO: loaded from: classes8.dex */
class UnmodifiableMask implements Mask {
    public static final Parcelable.Creator<UnmodifiableMask> CREATOR = new Parcelable.Creator<UnmodifiableMask>() { // from class: ru.tinkoff.decoro.watchers.UnmodifiableMask.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnmodifiableMask createFromParcel(Parcel parcel) {
            return new UnmodifiableMask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnmodifiableMask[] newArray(int i3) {
            return new UnmodifiableMask[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final Mask f188122b;

    protected UnmodifiableMask(Parcel parcel) {
        this.f188122b = (Mask) parcel.readParcelable(Mask.class.getClassLoader());
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: B0 */
    public void mo165891B0(boolean z2) {
        Mask mask = this.f188122b;
        if (mask != null) {
            mask.mo165891B0(z2);
        }
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: H1 */
    public void mo165892H1(boolean z2) {
        Mask mask = this.f188122b;
        if (mask != null) {
            mask.mo165892H1(z2);
        }
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: K0 */
    public int mo165893K0(CharSequence charSequence) {
        throw new UnsupportedOperationException();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: i0 */
    public int mo165894i0() {
        Mask mask = this.f188122b;
        if (mask == null) {
            return -1;
        }
        return mask.mo165894i0();
    }

    @Override // java.lang.Iterable
    public Iterator<Slot> iterator() {
        Mask mask = this.f188122b;
        if (mask == null) {
            return null;
        }
        return mask.iterator();
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: l0 */
    public int mo165895l0(int i3, int i4) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        Mask mask = this.f188122b;
        return mask == null ? "" : mask.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f188122b, i3);
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: x1 */
    public int mo165896x1(int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException();
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: y1 */
    public int mo165897y1(int i3, int i4) {
        throw new UnsupportedOperationException();
    }
}
