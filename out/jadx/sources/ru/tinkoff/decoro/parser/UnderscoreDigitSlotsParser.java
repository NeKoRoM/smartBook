package ru.tinkoff.decoro.parser;

import ru.tinkoff.decoro.TextUtils;
import ru.tinkoff.decoro.slots.PredefinedSlots;
import ru.tinkoff.decoro.slots.Slot;

/* JADX INFO: loaded from: classes.dex */
public class UnderscoreDigitSlotsParser implements SlotsParser {
    @Override // ru.tinkoff.decoro.parser.SlotsParser
    /* JADX INFO: renamed from: a */
    public Slot[] mo165940a(CharSequence charSequence) {
        if (TextUtils.m165939a(charSequence)) {
            throw new IllegalArgumentException("String representation of the mask's slots is empty");
        }
        Slot[] slotArr = new Slot[charSequence.length()];
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            slotArr[i3] = m165942b(charSequence.charAt(i3));
        }
        return slotArr;
    }

    /* JADX INFO: renamed from: b */
    protected Slot m165942b(char c3) {
        return c3 == '_' ? m165943d() : mo165941c(c3);
    }

    /* JADX INFO: renamed from: c */
    protected Slot mo165941c(char c3) {
        return PredefinedSlots.m165946c(c3);
    }

    /* JADX INFO: renamed from: d */
    protected Slot m165943d() {
        return PredefinedSlots.m165945b();
    }
}
