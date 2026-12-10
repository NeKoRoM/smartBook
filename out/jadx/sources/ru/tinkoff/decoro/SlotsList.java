package ru.tinkoff.decoro;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.Array;
import java.util.Iterator;
import ru.tinkoff.decoro.slots.Slot;

/* JADX INFO: loaded from: classes4.dex */
class SlotsList implements Iterable<Slot>, Parcelable {
    public static final Parcelable.Creator<SlotsList> CREATOR = new Parcelable.Creator<SlotsList>() { // from class: ru.tinkoff.decoro.SlotsList.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SlotsList createFromParcel(Parcel parcel) {
            return new SlotsList(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SlotsList[] newArray(int i3) {
            return new SlotsList[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private int f188081b;

    /* JADX INFO: renamed from: c */
    private Slot f188082c;

    /* JADX INFO: renamed from: d */
    private Slot f188083d;

    /* JADX INFO: loaded from: classes12.dex */
    private static class SlotsIterator implements Iterator<Slot> {

        /* JADX INFO: renamed from: b */
        Slot f188084b;

        public SlotsIterator(Slot slot) {
            if (slot == null) {
                throw new IllegalArgumentException("Initial slot for iterator cannot be null");
            }
            this.f188084b = slot;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Slot next() {
            Slot slot = this.f188084b;
            this.f188084b = slot.m165962f();
            return slot;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f188084b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Mask cannot be modified from outside!");
        }
    }

    public SlotsList() {
        this.f188081b = 0;
    }

    protected SlotsList(Parcel parcel) {
        this.f188081b = 0;
        int i3 = parcel.readInt();
        this.f188081b = i3;
        if (i3 > 0) {
            Slot[] slotArr = new Slot[i3];
            parcel.readTypedArray(slotArr, Slot.CREATOR);
            m165926h(slotArr, this);
        }
    }

    public SlotsList(SlotsList slotsList) {
        this.f188081b = 0;
        if (slotsList.isEmpty()) {
            return;
        }
        Iterator<Slot> it = slotsList.iterator();
        Slot slot = null;
        while (it.hasNext()) {
            Slot slot2 = new Slot(it.next());
            if (this.f188081b == 0) {
                this.f188082c = slot2;
            } else {
                slot.m165955B(slot2);
                slot2.m165956C(slot);
            }
            this.f188081b++;
            slot = slot2;
        }
        this.f188083d = slot;
    }

    /* JADX INFO: renamed from: b */
    private boolean m165925b(Slot slot) {
        Iterator<Slot> it = iterator();
        while (it.hasNext()) {
            if (it.next() == slot) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static void m165926h(Slot[] slotArr, SlotsList slotsList) {
        Slot slot = new Slot(slotArr[0]);
        slotsList.f188082c = slot;
        if (slotsList.f188081b == 1) {
            slotsList.f188083d = slot;
        }
        int i3 = 1;
        while (i3 < slotArr.length) {
            Slot slot2 = new Slot(slotArr[i3]);
            slot.m165955B(slot2);
            slot2.m165956C(slot);
            if (i3 == slotArr.length - 1) {
                slotsList.f188083d = slot2;
            }
            i3++;
            slot = slot2;
        }
    }

    /* JADX INFO: renamed from: j */
    public static SlotsList m165927j(Slot[] slotArr) {
        SlotsList slotsList = new SlotsList();
        int length = slotArr.length;
        slotsList.f188081b = length;
        if (length == 0) {
            return slotsList;
        }
        m165926h(slotArr, slotsList);
        return slotsList;
    }

    /* JADX INFO: renamed from: a */
    public boolean m165928a(int i3) {
        return i3 >= 0 && i3 < this.f188081b;
    }

    /* JADX INFO: renamed from: d */
    public Slot m165929d() {
        return this.f188082c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public Slot m165930e() {
        return this.f188083d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SlotsList slotsList = (SlotsList) obj;
        if (slotsList.size() != size()) {
            return false;
        }
        Iterator<Slot> it = iterator();
        Iterator<Slot> it2 = slotsList.iterator();
        while (it2.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public Slot m165931f(int i3) {
        Slot slotM165962f;
        if (!m165928a(i3)) {
            return null;
        }
        int i4 = this.f188081b;
        if (i3 < (i4 >> 1)) {
            slotM165962f = this.f188082c;
            for (int i5 = 0; i5 < i3; i5++) {
                slotM165962f = slotM165962f.m165962f();
            }
        } else {
            Slot slotM165963g = this.f188083d;
            for (int i6 = i4 - 1; i6 > i3; i6--) {
                slotM165963g = slotM165963g.m165963g();
            }
            slotM165962f = slotM165963g;
        }
        if (slotM165962f != null) {
            return slotM165962f;
        }
        throw new IllegalStateException("Slot inside the mask should not be null. But it is.");
    }

    /* JADX INFO: renamed from: g */
    public Slot m165932g(int i3, Slot slot) {
        Slot slotM165963g;
        if (i3 < 0 || this.f188081b < i3) {
            throw new IndexOutOfBoundsException("New slot position should be inside the slots list. Or on the tail (position = size)");
        }
        Slot slot2 = new Slot(slot);
        Slot slotM165931f = m165931f(i3);
        if (slotM165931f == null) {
            slotM165963g = this.f188083d;
            slotM165931f = null;
        } else {
            slotM165963g = slotM165931f.m165963g();
        }
        slot2.m165955B(slotM165931f);
        slot2.m165956C(slotM165963g);
        if (slotM165931f != null) {
            slotM165931f.m165956C(slot2);
        }
        if (slotM165963g != null) {
            slotM165963g.m165955B(slot2);
        }
        if (i3 == 0) {
            this.f188082c = slot2;
        } else if (i3 == this.f188081b) {
            this.f188083d = slot2;
        }
        this.f188081b++;
        return slot2;
    }

    public boolean isEmpty() {
        return this.f188081b == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Slot> iterator() {
        return new SlotsIterator(this.f188082c);
    }

    /* JADX INFO: renamed from: k */
    public Slot m165933k(Slot slot) {
        if (slot == null || !m165925b(slot)) {
            return null;
        }
        Slot slotM165963g = slot.m165963g();
        Slot slotM165962f = slot.m165962f();
        if (slotM165963g != null) {
            slotM165963g.m165955B(slotM165962f);
        } else {
            this.f188082c = slotM165962f;
        }
        if (slotM165962f != null) {
            slotM165962f.m165956C(slotM165963g);
        } else {
            this.f188083d = slotM165963g;
        }
        this.f188081b--;
        return slot;
    }

    /* JADX INFO: renamed from: l */
    public Slot m165934l(int i3) {
        if (m165928a(i3)) {
            return m165933k(m165931f(i3));
        }
        throw new IndexOutOfBoundsException("Slot position should be inside the slots list");
    }

    /* JADX INFO: renamed from: o */
    public Slot[] m165935o() {
        return isEmpty() ? new Slot[0] : (Slot[]) toArray(new Slot[size()]);
    }

    public int size() {
        return this.f188081b;
    }

    public Object[] toArray(Object[] objArr) {
        if (objArr == null || objArr.length < this.f188081b) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f188081b);
        }
        Iterator<Slot> it = iterator();
        int i3 = 0;
        while (it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
        return objArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f188081b);
        if (this.f188081b > 0) {
            parcel.writeTypedArray(m165935o(), i3);
        }
    }
}
