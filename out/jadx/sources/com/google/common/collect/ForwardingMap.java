package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {

    /* JADX INFO: loaded from: classes9.dex */
    @Beta
    protected abstract class StandardEntrySet extends Maps.EntrySet<K, V> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ForwardingMap f86622b;

        @Override // com.google.common.collect.Maps.EntrySet
        /* JADX INFO: renamed from: g */
        Map mo79648g() {
            return this.f86622b;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Beta
    protected class StandardKeySet extends Maps.KeySet<K, V> {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Beta
    protected class StandardValues extends Maps.Values<K, V> {
    }

    protected ForwardingMap() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B */
    public abstract Map mo80088M();

    /* JADX INFO: renamed from: C */
    protected boolean m80080C(Object obj) {
        return Maps.m80701o(this, obj);
    }

    /* JADX INFO: renamed from: D */
    protected boolean m80081D(Object obj) {
        return Maps.m80702p(this, obj);
    }

    /* JADX INFO: renamed from: E */
    protected int m80082E() {
        return Sets.m80988f(entrySet());
    }

    /* JADX INFO: renamed from: F */
    protected String m80083F() {
        return Maps.m80671M(this);
    }

    public void clear() {
        mo80088M().clear();
    }

    public boolean containsKey(Object obj) {
        return mo80088M().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return mo80088M().containsValue(obj);
    }

    public Set entrySet() {
        return mo80088M().entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || mo80088M().equals(obj);
    }

    public Object get(Object obj) {
        return mo80088M().get(obj);
    }

    public int hashCode() {
        return mo80088M().hashCode();
    }

    public boolean isEmpty() {
        return mo80088M().isEmpty();
    }

    public Set keySet() {
        return mo80088M().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return mo80088M().put(obj, obj2);
    }

    public void putAll(Map map) {
        mo80088M().putAll(map);
    }

    public Object remove(Object obj) {
        return mo80088M().remove(obj);
    }

    public int size() {
        return mo80088M().size();
    }

    public Collection values() {
        return mo80088M().values();
    }
}
