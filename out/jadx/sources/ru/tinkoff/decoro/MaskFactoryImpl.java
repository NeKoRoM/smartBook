package ru.tinkoff.decoro;

import ru.tinkoff.decoro.parser.SlotsParser;

/* JADX INFO: loaded from: classes2.dex */
public class MaskFactoryImpl implements MaskFactory {

    /* JADX INFO: renamed from: b */
    private final SlotsParser f188023b;

    /* JADX INFO: renamed from: c */
    private final MaskDescriptor f188024c;

    public MaskFactoryImpl(SlotsParser slotsParser, MaskDescriptor maskDescriptor) {
        this.f188023b = slotsParser;
        this.f188024c = maskDescriptor;
    }

    @Override // ru.tinkoff.decoro.MaskFactory
    /* JADX INFO: renamed from: b */
    public Mask mo165908b() {
        MaskDescriptor maskDescriptor = this.f188024c;
        if (maskDescriptor == null) {
            throw new IllegalArgumentException("MaskDescriptor cannot be null");
        }
        maskDescriptor.m165905k();
        if (this.f188024c.m165900d() == null && this.f188023b == null) {
            throw new IllegalStateException("Cannot create mask: neither slots nor slots parser and raw-mask are set");
        }
        MaskImpl maskImpl = new MaskImpl(this.f188024c.m165900d() != null ? this.f188024c.m165900d() : this.f188023b.mo165940a(this.f188024c.m165899c()), this.f188024c.m165903g());
        maskImpl.mo165892H1(this.f188024c.m165901e());
        maskImpl.mo165891B0(this.f188024c.m165902f());
        return maskImpl;
    }
}
