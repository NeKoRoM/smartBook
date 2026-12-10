package com.facebook.ads.redexgen.core;

import com.facebook.ads.redexgen.core.AbstractC76068x;
import com.facebook.ads.redexgen.core.C76048v;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8w */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76058w<T extends AbstractC76068x, E extends C76048v> {
    public final Map<Class<E>, List<WeakReference<T>>> A00 = new HashMap();
    public final Queue<E> A01 = new ArrayDeque();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A00(E e3) {
        List<WeakReference<T>> list;
        if (this.A00 == null || (list = this.A00.get(e3.getClass())) == null) {
            return;
        }
        A01(list);
        if (list.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            AbstractC76068x abstractC76068x = (AbstractC76068x) ((WeakReference) it.next()).get();
            if (abstractC76068x != null && abstractC76068x.A00(e3)) {
                abstractC76068x.A03(e3);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A02(E e3) {
        if (this.A01.isEmpty()) {
            this.A01.add(e3);
            while (!this.A01.isEmpty()) {
                A00(this.A01.peek());
                this.A01.remove();
            }
        } else {
            this.A01.add(e3);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized boolean A05(T t2) {
        if (t2 == null) {
            return false;
        }
        Class<E> clsA01 = t2.A01();
        if (this.A00.get(clsA01) == null) {
            this.A00.put(clsA01, new ArrayList());
        }
        List<WeakReference<T>> list = this.A00.get(clsA01);
        A01(list);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (list.get(i3).get() == t2) {
                return false;
            }
        }
        return list.add(new WeakReference<>(t2));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8w != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.8x, E extends com.facebook.ads.redexgen.X.8v> */
    private void A01(List<WeakReference<T>> subscribers) {
        if (subscribers != null) {
            int writePtr = 0;
            for (int i3 = 0; i3 < writePtr; i3++) {
                WeakReference<T> weakReference = subscribers.get(i3);
                if (weakReference.get() != null) {
                    subscribers.set(writePtr, weakReference);
                    writePtr++;
                }
            }
            int writePtr2 = subscribers.size();
            for (int writePtr3 = writePtr2 - 1; writePtr3 >= writePtr; writePtr3--) {
                subscribers.remove(writePtr3);
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8w != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.8x, E extends com.facebook.ads.redexgen.X.8v> */
    public final synchronized void A03(T... subscribers) {
        if (subscribers == null) {
            return;
        }
        for (T t2 : subscribers) {
            A05(t2);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8w != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.8x, E extends com.facebook.ads.redexgen.X.8v> */
    public final synchronized void A04(T... subscribers) {
        if (subscribers == null) {
            return;
        }
        for (T t2 : subscribers) {
            A06(t2);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8w != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.8x, E extends com.facebook.ads.redexgen.X.8v> */
    public final synchronized boolean A06(T subscriber) {
        if (subscriber == null) {
            return false;
        }
        List<WeakReference<T>> list = this.A00.get(subscriber.A01());
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (list.get(i3).get() == subscriber) {
                list.get(i3).clear();
                return true;
            }
        }
        return false;
    }
}
