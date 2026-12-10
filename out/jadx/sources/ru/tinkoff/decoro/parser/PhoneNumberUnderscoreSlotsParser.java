package ru.tinkoff.decoro.parser;

import ru.tinkoff.decoro.slots.PredefinedSlots;
import ru.tinkoff.decoro.slots.Slot;
import ru.tinkoff.decoro.slots.SlotValidatorSet;
import ru.tinkoff.decoro.slots.SlotValidators;

/* JADX INFO: loaded from: classes11.dex */
public class PhoneNumberUnderscoreSlotsParser extends UnderscoreDigitSlotsParser {

    /* JADX INFO: renamed from: a */
    private int f188085a;

    @Override // ru.tinkoff.decoro.parser.UnderscoreDigitSlotsParser, ru.tinkoff.decoro.parser.SlotsParser
    /* JADX INFO: renamed from: a */
    public Slot[] mo165940a(CharSequence charSequence) {
        this.f188085a = 3;
        return super.mo165940a(charSequence);
    }

    @Override // ru.tinkoff.decoro.parser.UnderscoreDigitSlotsParser
    /* JADX INFO: renamed from: c */
    protected Slot mo165941c(char c3) {
        if (Character.isDigit(c3)) {
            Slot slot = new Slot(this.f188085a, Character.valueOf(c3), SlotValidatorSet.m165973a(new SlotValidators.DigitValidator()));
            this.f188085a = 2;
            return slot;
        }
        this.f188085a = 3;
        Slot slotM165946c = PredefinedSlots.m165946c(c3);
        return c3 == '+' ? slotM165946c : slotM165946c.m165959G(14779);
    }
}
