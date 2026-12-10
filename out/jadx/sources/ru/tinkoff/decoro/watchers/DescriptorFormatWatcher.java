package ru.tinkoff.decoro.watchers;

import ru.tinkoff.decoro.Mask;
import ru.tinkoff.decoro.MaskDescriptor;
import ru.tinkoff.decoro.MaskFactoryImpl;
import ru.tinkoff.decoro.parser.SlotsParser;

/* JADX INFO: loaded from: classes5.dex */
public class DescriptorFormatWatcher extends FormatWatcher {

    /* JADX INFO: renamed from: l */
    private SlotsParser f188104l;

    /* JADX INFO: renamed from: m */
    private MaskDescriptor f188105m;

    @Override // ru.tinkoff.decoro.MaskFactory
    /* JADX INFO: renamed from: b */
    public Mask mo165908b() {
        return new MaskFactoryImpl(this.f188104l, this.f188105m).mo165908b();
    }
}
