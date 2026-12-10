package ru.tinkoff.decoro.slots;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class SlotValidatorSet extends HashSet<Slot.SlotValidator> implements Slot.SlotValidator {
    public SlotValidatorSet() {
    }

    public SlotValidatorSet(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: a */
    public static SlotValidatorSet m165973a(Slot.SlotValidator... slotValidatorArr) {
        if (slotValidatorArr == null) {
            return new SlotValidatorSet();
        }
        SlotValidatorSet slotValidatorSet = new SlotValidatorSet(slotValidatorArr.length);
        for (Slot.SlotValidator slotValidator : slotValidatorArr) {
            if (slotValidator instanceof SlotValidatorSet) {
                slotValidatorSet.addAll((SlotValidatorSet) slotValidator);
            } else {
                slotValidatorSet.add(slotValidator);
            }
        }
        return slotValidatorSet;
    }

    @Override // ru.tinkoff.decoro.slots.Slot.SlotValidator
    /* JADX INFO: renamed from: B1 */
    public boolean mo165972B1(char c3) {
        Iterator<Slot.SlotValidator> it = iterator();
        while (it.hasNext()) {
            if (it.next().mo165972B1(c3)) {
                return true;
            }
        }
        return false;
    }
}
