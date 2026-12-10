package ru.tinkoff.decoro.slots;

/* JADX INFO: loaded from: classes8.dex */
public final class PredefinedSlots {

    /* JADX INFO: renamed from: a */
    public static final Slot[] f188086a = {m165944a()};

    /* JADX INFO: renamed from: b */
    public static final Slot[] f188087b = {m165946c('+'), m165946c('7'), m165946c(' ').m165959G(14779), m165946c('(').m165959G(14779), m165945b(), m165945b(), m165945b(), m165946c(')').m165959G(14779), m165946c(' ').m165959G(14779), m165945b(), m165945b(), m165945b(), m165946c('-').m165959G(14779), m165945b(), m165945b(), m165946c('-').m165959G(14779), m165945b(), m165945b()};

    /* JADX INFO: renamed from: c */
    public static final Slot[] f188088c = {m165945b(), m165945b(), m165945b(), m165945b(), m165946c(' '), m165945b(), m165945b(), m165945b(), m165945b(), m165945b(), m165945b()};

    /* JADX INFO: renamed from: d */
    public static final Slot[] f188089d = {m165945b(), m165945b(), m165945b(), m165945b(), m165946c(' ').m165959G(14779), m165945b(), m165945b(), m165945b(), m165945b(), m165946c(' ').m165959G(14779), m165945b(), m165945b(), m165945b(), m165945b(), m165946c(' ').m165959G(14779), m165945b(), m165945b(), m165945b(), m165945b()};

    /* JADX INFO: renamed from: e */
    public static final Slot[] f188090e = {m165945b(), m165945b(), m165945b(), m165945b(), m165945b(), m165945b(), m165945b(), m165945b(), m165946c(' ').m165959G(14779), m165945b(), m165945b(), m165945b(), m165945b()};

    /* JADX INFO: renamed from: f */
    public static final Slot[] f188091f = {m165945b(), m165947d(), m165947d(), m165947d(), m165946c(' ').m165959G(14779), m165947d(), m165947d(), m165947d(), m165947d(), m165946c(' ').m165959G(14779), m165947d(), m165947d(), m165947d(), m165947d(), m165946c(' ').m165959G(14779), m165947d(), m165947d(), m165947d(), m165947d()};

    /* JADX INFO: renamed from: g */
    public static final Slot[] f188092g = {m165945b(), m165947d(), m165947d(), m165947d(), m165947d(), m165947d(), m165947d(), m165947d(), m165946c(' ').m165959G(14779), m165947d(), m165947d(), m165947d(), m165947d()};

    /* JADX INFO: renamed from: a */
    public static Slot m165944a() {
        return new Slot(null, new SlotValidators.GenerousValidator());
    }

    /* JADX INFO: renamed from: b */
    public static Slot m165945b() {
        return new Slot(null, new SlotValidators.DigitValidator());
    }

    /* JADX INFO: renamed from: c */
    public static Slot m165946c(char c3) {
        return new Slot(3, Character.valueOf(c3), null);
    }

    /* JADX INFO: renamed from: d */
    public static Slot m165947d() {
        return new Slot(null, new SlotValidators.MaskedDigitValidator());
    }
}
