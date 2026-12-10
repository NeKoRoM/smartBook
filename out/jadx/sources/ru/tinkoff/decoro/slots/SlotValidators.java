package ru.tinkoff.decoro.slots;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class SlotValidators {

    /* JADX INFO: loaded from: classes10.dex */
    public static class DigitValidator implements Slot.SlotValidator {
        @Override // ru.tinkoff.decoro.slots.Slot.SlotValidator
        /* JADX INFO: renamed from: B1 */
        public boolean mo165972B1(char c3) {
            return Character.isDigit(c3);
        }

        public boolean equals(Object obj) {
            return obj != null && (obj instanceof DigitValidator);
        }

        public int hashCode() {
            return -56329;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class GenerousValidator implements Slot.SlotValidator {
        @Override // ru.tinkoff.decoro.slots.Slot.SlotValidator
        /* JADX INFO: renamed from: B1 */
        public boolean mo165972B1(char c3) {
            return true;
        }

        public boolean equals(Object obj) {
            return obj != null && (obj instanceof GenerousValidator);
        }

        public int hashCode() {
            return -56328;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class LetterValidator implements Slot.SlotValidator {

        /* JADX INFO: renamed from: b */
        private final boolean f188100b;

        /* JADX INFO: renamed from: c */
        private final boolean f188101c;

        /* JADX INFO: renamed from: a */
        private boolean m165974a(int i3) {
            return (65 <= i3 && i3 <= 90) || (97 <= i3 && i3 <= 122);
        }

        /* JADX INFO: renamed from: b */
        private boolean m165975b(int i3) {
            return 1040 <= i3 && i3 <= 1103;
        }

        /* JADX INFO: renamed from: c */
        private boolean m165976c(char c3) {
            return this.f188100b && m165974a(c3);
        }

        /* JADX INFO: renamed from: d */
        private boolean m165977d(char c3) {
            return this.f188101c && m165975b(c3);
        }

        @Override // ru.tinkoff.decoro.slots.Slot.SlotValidator
        /* JADX INFO: renamed from: B1 */
        public boolean mo165972B1(char c3) {
            return m165976c(c3) || m165977d(c3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LetterValidator letterValidator = (LetterValidator) obj;
            return this.f188100b == letterValidator.f188100b && this.f188101c == letterValidator.f188101c;
        }

        public int hashCode() {
            return ((this.f188100b ? 1 : 0) * 31) + (this.f188101c ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class MaskedDigitValidator extends DigitValidator {

        /* JADX INFO: renamed from: c */
        private static final char[] f188102c = {'X', 'x', '*'};

        /* JADX INFO: renamed from: b */
        private char[] f188103b = f188102c;

        @Override // ru.tinkoff.decoro.slots.SlotValidators.DigitValidator, ru.tinkoff.decoro.slots.Slot.SlotValidator
        /* JADX INFO: renamed from: B1 */
        public boolean mo165972B1(char c3) {
            if (super.mo165972B1(c3)) {
                return true;
            }
            for (char c4 : this.f188103b) {
                if (c4 == c3) {
                    return true;
                }
            }
            return false;
        }

        @Override // ru.tinkoff.decoro.slots.SlotValidators.DigitValidator
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f188103b, ((MaskedDigitValidator) obj).f188103b);
        }

        @Override // ru.tinkoff.decoro.slots.SlotValidators.DigitValidator
        public int hashCode() {
            return Arrays.hashCode(this.f188103b);
        }
    }
}
