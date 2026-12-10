package ru.tinkoff.decoro;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import ru.tinkoff.decoro.slots.Slot;

/* JADX INFO: loaded from: classes14.dex */
public class MaskImpl implements Mask {
    public static final Parcelable.Creator<MaskImpl> CREATOR = new Parcelable.Creator<MaskImpl>() { // from class: ru.tinkoff.decoro.MaskImpl.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MaskImpl createFromParcel(Parcel parcel) {
            return new MaskImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MaskImpl[] newArray(int i3) {
            return new MaskImpl[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private boolean f188025b;

    /* JADX INFO: renamed from: c */
    private Character f188026c;

    /* JADX INFO: renamed from: d */
    private boolean f188027d;

    /* JADX INFO: renamed from: f */
    private boolean f188028f;

    /* JADX INFO: renamed from: g */
    private boolean f188029g;

    /* JADX INFO: renamed from: h */
    private boolean f188030h;

    /* JADX INFO: renamed from: i */
    private SlotsList f188031i;

    /* JADX INFO: loaded from: classes12.dex */
    private static class SlotIndexOffset {

        /* JADX INFO: renamed from: a */
        int f188032a;

        /* JADX INFO: renamed from: b */
        boolean f188033b;

        private SlotIndexOffset() {
            this.f188032a = 0;
        }
    }

    protected MaskImpl(Parcel parcel) {
        this.f188025b = true;
        this.f188030h = true;
        this.f188025b = parcel.readByte() != 0;
        this.f188026c = (Character) parcel.readSerializable();
        this.f188027d = parcel.readByte() != 0;
        this.f188028f = parcel.readByte() != 0;
        this.f188029g = parcel.readByte() != 0;
        this.f188030h = parcel.readByte() != 0;
        this.f188031i = (SlotsList) parcel.readParcelable(SlotsList.class.getClassLoader());
    }

    public MaskImpl(MaskImpl maskImpl) {
        this(maskImpl, maskImpl.f188025b);
    }

    public MaskImpl(MaskImpl maskImpl, boolean z2) {
        this.f188030h = true;
        this.f188025b = z2;
        this.f188026c = maskImpl.f188026c;
        this.f188027d = maskImpl.f188027d;
        this.f188028f = maskImpl.f188028f;
        this.f188029g = maskImpl.f188029g;
        this.f188030h = maskImpl.f188030h;
        this.f188031i = new SlotsList(maskImpl.f188031i);
    }

    public MaskImpl(Slot[] slotArr, boolean z2) {
        this.f188030h = true;
        this.f188025b = z2;
        SlotsList slotsListM165927j = SlotsList.m165927j(slotArr);
        this.f188031i = slotsListM165927j;
        if (slotsListM165927j.size() != 1 || z2) {
            return;
        }
        m165913e(1);
    }

    /* JADX INFO: renamed from: A */
    private SlotIndexOffset m165909A(Slot slot, char c3) {
        SlotIndexOffset slotIndexOffset = new SlotIndexOffset();
        while (slot != null && !slot.m165961d(c3)) {
            if (!slotIndexOffset.f188033b && !slot.m165966k()) {
                slotIndexOffset.f188033b = true;
            }
            slot = slot.m165962f();
            slotIndexOffset.f188032a++;
        }
        return slotIndexOffset;
    }

    /* JADX INFO: renamed from: a */
    public static MaskImpl m165910a(Slot[] slotArr) {
        return new MaskImpl(slotArr, true);
    }

    /* JADX INFO: renamed from: b */
    private Deque m165911b(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque(charSequence.length());
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            arrayDeque.push(Character.valueOf(charSequence.charAt(length)));
        }
        return arrayDeque;
    }

    /* JADX INFO: renamed from: d */
    private int m165912d() {
        int i3 = 0;
        for (Slot slotM165930e = this.f188031i.m165930e(); slotM165930e != null && slotM165930e.m165965j() == null; slotM165930e = slotM165930e.m165963g()) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: e */
    private void m165913e(int i3) {
        if (this.f188025b || i3 < 1) {
            return;
        }
        while (true) {
            i3--;
            if (i3 < 0) {
                return;
            }
            SlotsList slotsList = this.f188031i;
            Slot slotM165932g = slotsList.m165932g(slotsList.size(), this.f188031i.m165930e());
            slotM165932g.m165957D(null);
            slotM165932g.m165959G(-149635);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m165914f(Slot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("first slot is null");
        }
        do {
            if (!slot.m165969r(-149635) && !slot.m165966k() && slot.m165965j() == null) {
                return false;
            }
            slot = slot.m165962f();
        } while (slot != null);
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m165915k(Slot slot, Slot slot2) {
        return slot.m165969r(-149635) && slot2.m165969r(-149635) && slot.m165965j() == null && slot2.m165965j() == null;
    }

    /* JADX INFO: renamed from: l */
    private int m165916l(int i3, int i4, boolean z2) {
        int i5;
        Slot slotM165931f;
        int iM165957D = i3;
        for (int i6 = 0; i6 < i4; i6++) {
            if (this.f188031i.m165928a(iM165957D) && (slotM165931f = this.f188031i.m165931f(iM165957D)) != null && (!slotM165931f.m165966k() || (z2 && i4 == 1))) {
                iM165957D += slotM165931f.m165957D(null);
            }
            iM165957D--;
        }
        int i7 = iM165957D + 1;
        m165919z();
        int i8 = i7;
        while (true) {
            i5 = i8 - 1;
            Slot slotM165931f2 = this.f188031i.m165931f(i5);
            if (slotM165931f2 == null || !slotM165931f2.m165966k() || i5 <= 0) {
                break;
            }
            i8 = i5;
        }
        this.f188030h = i5 <= 0 && !this.f188029g;
        if (i5 > 0) {
            i7 = (this.f188031i.m165928a(i3) && this.f188031i.m165931f(i3).m165966k() && i4 == 1) ? i5 : i8;
        }
        if (i7 < 0 || i7 > this.f188031i.size()) {
            return 0;
        }
        return i7;
    }

    /* JADX INFO: renamed from: o */
    private String m165917o(boolean z2) {
        return !this.f188031i.isEmpty() ? m165918y(this.f188031i.m165929d(), z2) : "";
    }

    /* JADX INFO: renamed from: y */
    private String m165918y(Slot slot, boolean z2) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (slot != null) {
            Character chM165965j = slot.m165965j();
            if (z2 || !slot.m165969r(14779)) {
                boolean zM165960c = slot.m165960c();
                if (!zM165960c && !this.f188027d && (!this.f188030h || !this.f188031i.m165928a((slot.m165967o() - 1) + i3))) {
                    break;
                }
                if (chM165965j != null || (!this.f188027d && !zM165960c)) {
                    if (chM165965j == null) {
                        break;
                    }
                } else {
                    chM165965j = m165920g();
                }
                sb.append(chM165965j);
            }
            slot = slot.m165962f();
            i3++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    private void m165919z() {
        if (this.f188025b || this.f188031i.isEmpty()) {
            return;
        }
        Slot slotM165930e = this.f188031i.m165930e();
        Slot slotM165963g = slotM165930e.m165963g();
        while (m165915k(slotM165930e, slotM165963g)) {
            SlotsList slotsList = this.f188031i;
            slotsList.m165934l(slotsList.size() - 1);
            Slot slot = slotM165963g;
            slotM165963g = slotM165963g.m165963g();
            slotM165930e = slot;
        }
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: B0 */
    public void mo165891B0(boolean z2) {
        this.f188029g = z2;
        if (m165921h()) {
            return;
        }
        this.f188030h = !this.f188029g;
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: H1 */
    public void mo165892H1(boolean z2) {
        this.f188028f = z2;
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: K0 */
    public int mo165893K0(CharSequence charSequence) {
        return m165922j(0, charSequence, true);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public Character m165920g() {
        Character ch = this.f188026c;
        return Character.valueOf(ch != null ? ch.charValue() : '_');
    }

    /* JADX INFO: renamed from: h */
    public boolean m165921h() {
        if (this.f188031i.isEmpty()) {
            return false;
        }
        return this.f188031i.m165929d().m165960c();
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: i0 */
    public int mo165894i0() {
        int i3 = 0;
        for (Slot slotM165931f = this.f188031i.m165931f(0); slotM165931f != null && slotM165931f.m165965j() != null; slotM165931f = slotM165931f.m165962f()) {
            i3++;
        }
        return i3;
    }

    @Override // java.lang.Iterable
    public Iterator<Slot> iterator() {
        return this.f188031i.iterator();
    }

    /* JADX INFO: renamed from: j */
    public int m165922j(int i3, CharSequence charSequence, boolean z2) {
        if (!this.f188031i.isEmpty() && this.f188031i.m165928a(i3) && charSequence != null && charSequence.length() != 0) {
            boolean z3 = true;
            this.f188030h = true;
            Slot slotM165931f = this.f188031i.m165931f(i3);
            if (this.f188028f && m165914f(slotM165931f)) {
                return i3;
            }
            Deque dequeM165911b = m165911b(charSequence);
            while (true) {
                if (dequeM165911b.isEmpty()) {
                    break;
                }
                Character ch = (Character) dequeM165911b.pop();
                SlotIndexOffset slotIndexOffsetM165909A = m165909A(slotM165931f, ch.charValue());
                if (this.f188027d || !slotIndexOffsetM165909A.f188033b) {
                    i3 += slotIndexOffsetM165909A.f188032a;
                    Slot slotM165931f2 = this.f188031i.m165931f(i3);
                    if (slotM165931f2 != null) {
                        i3 += slotM165931f2.m165958E(ch, slotIndexOffsetM165909A.f188032a > 0);
                        slotM165931f = this.f188031i.m165931f(i3);
                        if (!this.f188025b && m165912d() < 1) {
                            m165913e(1);
                        }
                    }
                }
            }
            if (z2) {
                int iM165967o = slotM165931f != null ? slotM165931f.m165967o() : 0;
                if (iM165967o > 0) {
                    i3 += iM165967o;
                }
            }
            Slot slotM165931f3 = this.f188031i.m165931f(i3);
            if (slotM165931f3 != null && slotM165931f3.m165960c()) {
                z3 = false;
            }
            this.f188030h = z3;
        }
        return i3;
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: l0 */
    public int mo165895l0(int i3, int i4) {
        return m165916l(i3, i4, false);
    }

    public String toString() {
        return m165917o(true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f188025b ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.f188026c);
        parcel.writeByte(this.f188027d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f188028f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f188029g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f188030h ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f188031i, i3);
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: x1 */
    public int mo165896x1(int i3, CharSequence charSequence) {
        return m165922j(i3, charSequence, true);
    }

    @Override // ru.tinkoff.decoro.Mask
    /* JADX INFO: renamed from: y1 */
    public int mo165897y1(int i3, int i4) {
        return m165916l(i3, i4, true);
    }
}
