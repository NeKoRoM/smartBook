package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes7.dex */
public class BasicMDCAdapter implements MDCAdapter {

    /* JADX INFO: renamed from: a */
    private InheritableThreadLocal f187542a;

    /* JADX INFO: renamed from: org.slf4j.helpers.BasicMDCAdapter$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C259541 extends InheritableThreadLocal<Map<String, String>> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.InheritableThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map childValue(Map map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    /* JADX INFO: renamed from: a */
    public Map mo165293a() {
        Map map = (Map) this.f187542a.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    /* JADX INFO: renamed from: b */
    public void mo165294b(Map map) {
        this.f187542a.set(new HashMap(map));
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void clear() {
        Map map = (Map) this.f187542a.get();
        if (map != null) {
            map.clear();
            this.f187542a.remove();
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void remove(String str) {
        Map map = (Map) this.f187542a.get();
        if (map != null) {
            map.remove(str);
        }
    }
}
