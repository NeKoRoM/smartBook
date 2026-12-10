package ru.tinkoff.decoro.watchers;

import ru.tinkoff.decoro.Mask;
import ru.tinkoff.decoro.MaskImpl;

/* JADX INFO: loaded from: classes12.dex */
public class MaskFormatWatcher extends FormatWatcher {

    /* JADX INFO: renamed from: l */
    private MaskImpl f188121l;

    public MaskFormatWatcher(MaskImpl maskImpl) {
        m165997k(maskImpl);
    }

    @Override // ru.tinkoff.decoro.MaskFactory
    /* JADX INFO: renamed from: b */
    public Mask mo165908b() {
        return new MaskImpl(this.f188121l);
    }

    /* JADX INFO: renamed from: k */
    public void m165997k(MaskImpl maskImpl) {
        this.f188121l = maskImpl;
        m165995h();
    }
}
