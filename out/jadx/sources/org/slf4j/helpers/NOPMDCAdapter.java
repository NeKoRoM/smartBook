package org.slf4j.helpers;

import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes11.dex */
public class NOPMDCAdapter implements MDCAdapter {
    @Override // org.slf4j.spi.MDCAdapter
    /* JADX INFO: renamed from: a */
    public Map mo165293a() {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    /* JADX INFO: renamed from: b */
    public void mo165294b(Map map) {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void clear() {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void remove(String str) {
    }
}
