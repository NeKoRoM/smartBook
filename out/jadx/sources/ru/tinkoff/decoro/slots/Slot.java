package ru.tinkoff.decoro.slots;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class Slot implements Serializable, Parcelable {
    public static final Parcelable.Creator<Slot> CREATOR = new Parcelable.Creator<Slot>() { // from class: ru.tinkoff.decoro.slots.Slot.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Slot createFromParcel(Parcel parcel) {
            return new Slot(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Slot[] newArray(int i3) {
            return new Slot[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private int f188093b;

    /* JADX INFO: renamed from: c */
    private Character f188094c;

    /* JADX INFO: renamed from: d */
    private ValueInterpreter f188095d;

    /* JADX INFO: renamed from: f */
    private final Set f188096f;

    /* JADX INFO: renamed from: g */
    private SlotValidatorSet f188097g;

    /* JADX INFO: renamed from: h */
    private transient Slot f188098h;

    /* JADX INFO: renamed from: i */
    private transient Slot f188099i;

    public interface SlotValidator extends Serializable {
        /* JADX INFO: renamed from: B1 */
        boolean mo165972B1(char c3);
    }

    public Slot(int i3, Character ch, SlotValidatorSet slotValidatorSet) {
        this.f188093b = 0;
        this.f188096f = new HashSet();
        this.f188093b = i3;
        this.f188094c = ch;
        this.f188097g = slotValidatorSet == null ? new SlotValidatorSet() : slotValidatorSet;
    }

    protected Slot(Parcel parcel) {
        this.f188093b = 0;
        this.f188096f = new HashSet();
        this.f188093b = parcel.readInt();
        this.f188094c = (Character) parcel.readSerializable();
        this.f188097g = (SlotValidatorSet) parcel.readSerializable();
        this.f188095d = (ValueInterpreter) parcel.readSerializable();
        int i3 = parcel.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f188096f.add(Integer.valueOf(parcel.readInt()));
        }
    }

    public Slot(Character ch, SlotValidator... slotValidatorArr) {
        this(0, ch, SlotValidatorSet.m165973a(slotValidatorArr));
    }

    public Slot(Slot slot) {
        this(slot.f188093b, slot.f188094c, slot.m165964i());
        this.f188095d = slot.f188095d;
        this.f188096f.addAll(slot.f188096f);
    }

    /* JADX INFO: renamed from: A */
    private int m165948A(int i3, Character ch, boolean z2) {
        int iM165953y;
        boolean z3 = true;
        boolean z4 = z2 && m165951e(2) && !m165951e(1);
        if (m165966k() && !z4 && this.f188094c.equals(ch)) {
            return m165951e(8) ? i3 : i3 + 1;
        }
        if (m165951e(2) || z4) {
            iM165953y = m165953y(i3 + 1, ch, this.f188098h);
            z3 = false;
        } else {
            iM165953y = 0;
        }
        Character ch2 = this.f188094c;
        if (ch2 != null && (this.f188093b & 3) == 0) {
            m165953y(0, ch2, this.f188098h);
        }
        if (!z3) {
            return iM165953y;
        }
        this.f188094c = ch;
        if (!m165951e(8)) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: B1 */
    private boolean m165949B1(char c3) {
        SlotValidatorSet slotValidatorSet = this.f188097g;
        return slotValidatorSet == null || slotValidatorSet.mo165972B1(c3);
    }

    /* JADX INFO: renamed from: F */
    private int m165950F(int i3, Character ch, boolean z2) {
        ValueInterpreter valueInterpreter = this.f188095d;
        if (valueInterpreter != null) {
            ch = valueInterpreter.m165978h0(ch);
        }
        if (ch != null) {
            return m165948A(i3, ch, z2);
        }
        m165954z();
        return m165951e(4) ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    private boolean m165951e(int i3) {
        return (this.f188093b & i3) == i3;
    }

    /* JADX INFO: renamed from: t */
    private Character m165952t(Slot slot) {
        if (slot == null) {
            return null;
        }
        if (slot.m165966k()) {
            if (slot.m165962f() != null) {
                return m165952t(slot.m165962f());
            }
            return null;
        }
        Character chM165965j = slot.m165965j();
        if (chM165965j != null && !m165949B1(chM165965j.charValue())) {
            return null;
        }
        slot.m165954z();
        return chM165965j;
    }

    /* JADX INFO: renamed from: y */
    private int m165953y(int i3, Character ch, Slot slot) {
        if (slot == null) {
            return 0;
        }
        return this.f188098h.m165950F(i3, ch, true);
    }

    /* JADX INFO: renamed from: z */
    private void m165954z() {
        if (!m165966k()) {
            this.f188094c = m165952t(this.f188098h);
            return;
        }
        Slot slot = this.f188099i;
        if (slot != null) {
            slot.m165954z();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m165955B(Slot slot) {
        this.f188098h = slot;
    }

    /* JADX INFO: renamed from: C */
    public void m165956C(Slot slot) {
        this.f188099i = slot;
    }

    /* JADX INFO: renamed from: D */
    public int m165957D(Character ch) {
        return m165958E(ch, false);
    }

    /* JADX INFO: renamed from: E */
    public int m165958E(Character ch, boolean z2) {
        return m165950F(0, ch, z2);
    }

    /* JADX INFO: renamed from: G */
    public Slot m165959G(Integer... numArr) {
        if (numArr == null) {
            return this;
        }
        for (Integer num : numArr) {
            if (num != null) {
                this.f188096f.add(num);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m165960c() {
        if (this.f188094c != null && !m165966k()) {
            return true;
        }
        Slot slot = this.f188098h;
        if (slot != null) {
            return slot.m165960c();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m165961d(char c3) {
        ValueInterpreter valueInterpreter = this.f188095d;
        if (valueInterpreter != null) {
            c3 = valueInterpreter.m165978h0(Character.valueOf(c3)).charValue();
        }
        return m165966k() ? this.f188094c.equals(Character.valueOf(c3)) : m165949B1(c3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Slot.class != obj.getClass()) {
            return false;
        }
        Slot slot = (Slot) obj;
        if (this.f188093b != slot.f188093b) {
            return false;
        }
        Character ch = this.f188094c;
        if (ch == null ? slot.f188094c != null : !ch.equals(slot.f188094c)) {
            return false;
        }
        Set set = this.f188096f;
        if (set == null ? slot.f188096f != null : !set.equals(slot.f188096f)) {
            return false;
        }
        SlotValidatorSet slotValidatorSet = this.f188097g;
        SlotValidatorSet slotValidatorSet2 = slot.f188097g;
        if (slotValidatorSet != null) {
            return slotValidatorSet.equals(slotValidatorSet2);
        }
        return slotValidatorSet2 == null;
    }

    /* JADX INFO: renamed from: f */
    public Slot m165962f() {
        return this.f188098h;
    }

    /* JADX INFO: renamed from: g */
    public Slot m165963g() {
        return this.f188099i;
    }

    public int hashCode() {
        int i3 = this.f188093b * 31;
        Character ch = this.f188094c;
        int iHashCode = (i3 + (ch != null ? ch.hashCode() : 0)) * 31;
        Set set = this.f188096f;
        int iHashCode2 = (iHashCode + (set != null ? set.hashCode() : 0)) * 31;
        SlotValidatorSet slotValidatorSet = this.f188097g;
        return iHashCode2 + (slotValidatorSet != null ? slotValidatorSet.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public SlotValidatorSet m165964i() {
        return this.f188097g;
    }

    /* JADX INFO: renamed from: j */
    public Character m165965j() {
        return this.f188094c;
    }

    /* JADX INFO: renamed from: k */
    public boolean m165966k() {
        return this.f188094c != null && m165951e(2);
    }

    /* JADX INFO: renamed from: o */
    public int m165967o() {
        return m165968q(0);
    }

    /* JADX INFO: renamed from: q */
    public int m165968q(int i3) {
        Slot slot;
        if (m165966k() && ((slot = this.f188098h) == null || !slot.m165966k())) {
            return i3 + 1;
        }
        if (m165966k() && this.f188098h.m165966k()) {
            return this.f188098h.m165968q(i3 + 1);
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public boolean m165969r(Integer num) {
        if (num == null) {
            return false;
        }
        return this.f188096f.contains(num);
    }

    public String toString() {
        return "Slot{value=" + this.f188094c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f188093b);
        parcel.writeSerializable(this.f188094c);
        parcel.writeSerializable(this.f188097g);
        parcel.writeSerializable(this.f188095d);
        parcel.writeInt(this.f188096f.size());
        Iterator it = this.f188096f.iterator();
        while (it.hasNext()) {
            parcel.writeInt(((Integer) it.next()).intValue());
        }
    }
}
