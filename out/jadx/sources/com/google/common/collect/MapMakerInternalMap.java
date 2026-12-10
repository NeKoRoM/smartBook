package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap.InternalEntry;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
class MapMakerInternalMap<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: l */
    static final WeakValueReference f86934l = new WeakValueReference<Object, Object, DummyInternalEntry>() { // from class: com.google.common.collect.MapMakerInternalMap.1
        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public WeakValueReference mo80556a(ReferenceQueue referenceQueue, DummyInternalEntry dummyInternalEntry) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public DummyInternalEntry mo80557b() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public Object get() {
            return null;
        }
    };

    /* JADX INFO: renamed from: b */
    final transient int f86935b;

    /* JADX INFO: renamed from: c */
    final transient int f86936c;

    /* JADX INFO: renamed from: d */
    final transient Segment[] f86937d;

    /* JADX INFO: renamed from: f */
    final int f86938f;

    /* JADX INFO: renamed from: g */
    final Equivalence f86939g;

    /* JADX INFO: renamed from: h */
    final transient InternalEntryHelper f86940h;

    /* JADX INFO: renamed from: i */
    transient Set f86941i;

    /* JADX INFO: renamed from: j */
    transient Collection f86942j;

    /* JADX INFO: renamed from: k */
    transient Set f86943k;

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class AbstractSerializationProxy<K, V> extends ForwardingConcurrentMap<K, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        transient ConcurrentMap f86944b;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingConcurrentMap, com.google.common.collect.ForwardingMap
        /* JADX INFO: renamed from: G */
        public ConcurrentMap mo80088M() {
            return this.f86944b;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static abstract class AbstractStrongKeyEntry<K, V, E extends InternalEntry<K, V, E>> implements InternalEntry<K, V, E> {

        /* JADX INFO: renamed from: b */
        final Object f86945b;

        /* JADX INFO: renamed from: c */
        final int f86946c;

        /* JADX INFO: renamed from: d */
        final InternalEntry f86947d;

        AbstractStrongKeyEntry(Object obj, int i3, InternalEntry internalEntry) {
            this.f86945b = obj;
            this.f86946c = i3;
            this.f86947d = internalEntry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* JADX INFO: renamed from: a */
        public InternalEntry mo80560a() {
            return this.f86947d;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            return this.f86946c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getKey() {
            return this.f86945b;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class AbstractWeakKeyEntry<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<K> implements InternalEntry<K, V, E> {

        /* JADX INFO: renamed from: b */
        final int f86948b;

        /* JADX INFO: renamed from: c */
        final InternalEntry f86949c;

        AbstractWeakKeyEntry(ReferenceQueue referenceQueue, Object obj, int i3, InternalEntry internalEntry) {
            super(obj, referenceQueue);
            this.f86948b = i3;
            this.f86949c = internalEntry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* JADX INFO: renamed from: a */
        public InternalEntry mo80560a() {
            return this.f86949c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            return this.f86948b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getKey() {
            return get();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class CleanupMapTask implements Runnable {

        /* JADX INFO: renamed from: b */
        final WeakReference f86950b;

        @Override // java.lang.Runnable
        public void run() {
            MapMakerInternalMap mapMakerInternalMap = (MapMakerInternalMap) this.f86950b.get();
            if (mapMakerInternalMap == null) {
                throw new CancellationException();
            }
            for (Segment segment : mapMakerInternalMap.f86937d) {
                segment.m80577D();
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class DummyInternalEntry implements InternalEntry<Object, Object, DummyInternalEntry> {
        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DummyInternalEntry mo80560a() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    final class EntryIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<Map.Entry<K, V>> {
        EntryIterator(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return m80565c();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    final class EntrySet extends SafeToArraySet<Map.Entry<K, V>> {
        EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = MapMakerInternalMap.this.get(key)) != null && MapMakerInternalMap.this.m80555r().m79228d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    abstract class HashIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        int f86952b;

        /* JADX INFO: renamed from: c */
        int f86953c = -1;

        /* JADX INFO: renamed from: d */
        Segment f86954d;

        /* JADX INFO: renamed from: f */
        AtomicReferenceArray f86955f;

        /* JADX INFO: renamed from: g */
        InternalEntry f86956g;

        /* JADX INFO: renamed from: h */
        WriteThroughEntry f86957h;

        /* JADX INFO: renamed from: i */
        WriteThroughEntry f86958i;

        HashIterator() {
            this.f86952b = MapMakerInternalMap.this.f86937d.length - 1;
            m80563a();
        }

        /* JADX INFO: renamed from: a */
        final void m80563a() {
            this.f86957h = null;
            if (m80566d() || m80567e()) {
                return;
            }
            while (true) {
                int i3 = this.f86952b;
                if (i3 < 0) {
                    return;
                }
                Segment[] segmentArr = MapMakerInternalMap.this.f86937d;
                this.f86952b = i3 - 1;
                Segment segment = segmentArr[i3];
                this.f86954d = segment;
                if (segment.f86962c != 0) {
                    AtomicReferenceArray atomicReferenceArray = this.f86954d.f86965g;
                    this.f86955f = atomicReferenceArray;
                    this.f86953c = atomicReferenceArray.length() - 1;
                    if (m80567e()) {
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m80564b(InternalEntry internalEntry) {
            Segment segment;
            try {
                Object key = internalEntry.getKey();
                Object objM80549f = MapMakerInternalMap.this.m80549f(internalEntry);
                if (objM80549f == null) {
                    return false;
                }
                this.f86957h = new WriteThroughEntry(key, objM80549f);
                return true;
            } finally {
                this.f86954d.m80598t();
            }
        }

        /* JADX INFO: renamed from: c */
        WriteThroughEntry m80565c() {
            WriteThroughEntry writeThroughEntry = this.f86957h;
            if (writeThroughEntry == null) {
                throw new NoSuchElementException();
            }
            this.f86958i = writeThroughEntry;
            m80563a();
            return this.f86958i;
        }

        /* JADX INFO: renamed from: d */
        boolean m80566d() {
            InternalEntry internalEntry = this.f86956g;
            if (internalEntry == null) {
                return false;
            }
            while (true) {
                this.f86956g = internalEntry.mo80560a();
                InternalEntry internalEntry2 = this.f86956g;
                if (internalEntry2 == null) {
                    return false;
                }
                if (m80564b(internalEntry2)) {
                    return true;
                }
                internalEntry = this.f86956g;
            }
        }

        /* JADX INFO: renamed from: e */
        boolean m80567e() {
            while (true) {
                int i3 = this.f86953c;
                if (i3 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f86955f;
                this.f86953c = i3 - 1;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(i3);
                this.f86956g = internalEntry;
                if (internalEntry != null && (m80564b(internalEntry) || m80566d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86957h != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m79771e(this.f86958i != null);
            MapMakerInternalMap.this.remove(this.f86958i.getKey());
            this.f86958i = null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    interface InternalEntry<K, V, E extends InternalEntry<K, V, E>> {
        /* JADX INFO: renamed from: a */
        InternalEntry mo80560a();

        int getHash();

        Object getKey();

        Object getValue();
    }

    /* JADX INFO: loaded from: classes.dex */
    interface InternalEntryHelper<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> {
        /* JADX INFO: renamed from: a */
        void mo80568a(Segment segment, InternalEntry internalEntry, Object obj);

        /* JADX INFO: renamed from: b */
        InternalEntry mo80569b(Segment segment, InternalEntry internalEntry, InternalEntry internalEntry2);

        /* JADX INFO: renamed from: c */
        Strength mo80570c();

        /* JADX INFO: renamed from: d */
        InternalEntry mo80571d(Segment segment, Object obj, int i3, InternalEntry internalEntry);

        /* JADX INFO: renamed from: e */
        Segment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4);
    }

    /* JADX INFO: loaded from: classes10.dex */
    final class KeyIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<K> {
        KeyIterator(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m80565c().getKey();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    final class KeySet extends SafeToArraySet<K> {
        KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new KeyIterator(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class SafeToArraySet<E> extends AbstractSet<E> {
        private SafeToArraySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.m80545p(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return MapMakerInternalMap.m80545p(this).toArray(objArr);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static abstract class Segment<K, V, E extends InternalEntry<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: b */
        final MapMakerInternalMap f86961b;

        /* JADX INFO: renamed from: c */
        volatile int f86962c;

        /* JADX INFO: renamed from: d */
        int f86963d;

        /* JADX INFO: renamed from: f */
        int f86964f;

        /* JADX INFO: renamed from: g */
        volatile AtomicReferenceArray f86965g;

        /* JADX INFO: renamed from: h */
        final int f86966h;

        /* JADX INFO: renamed from: i */
        final AtomicInteger f86967i = new AtomicInteger();

        Segment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            this.f86961b = mapMakerInternalMap;
            this.f86966h = i4;
            m80594o(m80597s(i3));
        }

        /* JADX INFO: renamed from: p */
        static boolean m80573p(InternalEntry internalEntry) {
            return internalEntry.getValue() == null;
        }

        /* JADX INFO: renamed from: A */
        InternalEntry m80574A(InternalEntry internalEntry, InternalEntry internalEntry2) {
            int i3 = this.f86962c;
            InternalEntry internalEntryMo80560a = internalEntry2.mo80560a();
            while (internalEntry != internalEntry2) {
                InternalEntry internalEntryM80585d = m80585d(internalEntry, internalEntryMo80560a);
                if (internalEntryM80585d != null) {
                    internalEntryMo80560a = internalEntryM80585d;
                } else {
                    i3--;
                }
                internalEntry = internalEntry.mo80560a();
            }
            this.f86962c = i3;
            return internalEntryMo80560a;
        }

        /* JADX INFO: renamed from: B */
        Object m80575B(Object obj, int i3, Object obj2) {
            lock();
            try {
                m80599u();
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        Object value = internalEntryMo80560a.getValue();
                        if (value != null) {
                            this.f86963d++;
                            m80580G(internalEntryMo80560a, obj2);
                            return value;
                        }
                        if (m80573p(internalEntryMo80560a)) {
                            this.f86963d++;
                            InternalEntry internalEntryM80574A = m80574A(internalEntry, internalEntryMo80560a);
                            int i4 = this.f86962c - 1;
                            atomicReferenceArray.set(length, internalEntryM80574A);
                            this.f86962c = i4;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: C */
        boolean m80576C(Object obj, int i3, Object obj2, Object obj3) {
            lock();
            try {
                m80599u();
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        Object value = internalEntryMo80560a.getValue();
                        if (value != null) {
                            if (!this.f86961b.m80555r().m79228d(obj2, value)) {
                                return false;
                            }
                            this.f86963d++;
                            m80580G(internalEntryMo80560a, obj3);
                            return true;
                        }
                        if (m80573p(internalEntryMo80560a)) {
                            this.f86963d++;
                            InternalEntry internalEntryM80574A = m80574A(internalEntry, internalEntryMo80560a);
                            int i4 = this.f86962c - 1;
                            atomicReferenceArray.set(length, internalEntryM80574A);
                            this.f86962c = i4;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: D */
        void m80577D() {
            m80578E();
        }

        /* JADX INFO: renamed from: E */
        void m80578E() {
            if (tryLock()) {
                try {
                    mo80596r();
                    this.f86967i.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: F */
        abstract Segment mo80579F();

        /* JADX INFO: renamed from: G */
        void m80580G(InternalEntry internalEntry, Object obj) {
            this.f86961b.f86940h.mo80568a(mo80579F(), internalEntry, obj);
        }

        /* JADX INFO: renamed from: H */
        void m80581H() {
            if (tryLock()) {
                try {
                    mo80596r();
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m80582a() {
            if (this.f86962c != 0) {
                lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = this.f86965g;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        atomicReferenceArray.set(i3, null);
                    }
                    mo80595q();
                    this.f86967i.set(0);
                    this.f86963d++;
                    this.f86962c = 0;
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m80583b(ReferenceQueue referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m80584c(Object obj, int i3) {
            try {
                boolean z2 = false;
                if (this.f86962c == 0) {
                    return false;
                }
                InternalEntry internalEntryM80592m = m80592m(obj, i3);
                if (internalEntryM80592m != null && internalEntryM80592m.getValue() != null) {
                    z2 = true;
                }
                return z2;
            } finally {
                m80598t();
            }
        }

        /* JADX INFO: renamed from: d */
        InternalEntry m80585d(InternalEntry internalEntry, InternalEntry internalEntry2) {
            return this.f86961b.f86940h.mo80569b(mo80579F(), internalEntry, internalEntry2);
        }

        /* JADX INFO: renamed from: e */
        void m80586e(ReferenceQueue referenceQueue) {
            int i3 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.f86961b.m80552j((InternalEntry) objPoll);
                i3++;
            } while (i3 != 16);
        }

        /* JADX INFO: renamed from: f */
        void m80587f(ReferenceQueue referenceQueue) {
            int i3 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.f86961b.m80553k((WeakValueReference) objPoll);
                i3++;
            } while (i3 != 16);
        }

        /* JADX INFO: renamed from: g */
        void m80588g() {
            AtomicReferenceArray atomicReferenceArray = this.f86965g;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i3 = this.f86962c;
            AtomicReferenceArray atomicReferenceArrayM80597s = m80597s(length << 1);
            this.f86964f = (atomicReferenceArrayM80597s.length() * 3) / 4;
            int length2 = atomicReferenceArrayM80597s.length() - 1;
            for (int i4 = 0; i4 < length; i4++) {
                InternalEntry internalEntryMo80560a = (InternalEntry) atomicReferenceArray.get(i4);
                if (internalEntryMo80560a != null) {
                    InternalEntry internalEntryMo80560a2 = internalEntryMo80560a.mo80560a();
                    int hash = internalEntryMo80560a.getHash() & length2;
                    if (internalEntryMo80560a2 == null) {
                        atomicReferenceArrayM80597s.set(hash, internalEntryMo80560a);
                    } else {
                        InternalEntry internalEntry = internalEntryMo80560a;
                        while (internalEntryMo80560a2 != null) {
                            int hash2 = internalEntryMo80560a2.getHash() & length2;
                            if (hash2 != hash) {
                                internalEntry = internalEntryMo80560a2;
                                hash = hash2;
                            }
                            internalEntryMo80560a2 = internalEntryMo80560a2.mo80560a();
                        }
                        atomicReferenceArrayM80597s.set(hash, internalEntry);
                        while (internalEntryMo80560a != internalEntry) {
                            int hash3 = internalEntryMo80560a.getHash() & length2;
                            InternalEntry internalEntryM80585d = m80585d(internalEntryMo80560a, (InternalEntry) atomicReferenceArrayM80597s.get(hash3));
                            if (internalEntryM80585d != null) {
                                atomicReferenceArrayM80597s.set(hash3, internalEntryM80585d);
                            } else {
                                i3--;
                            }
                            internalEntryMo80560a = internalEntryMo80560a.mo80560a();
                        }
                    }
                }
            }
            this.f86965g = atomicReferenceArrayM80597s;
            this.f86962c = i3;
        }

        /* JADX INFO: renamed from: i */
        Object m80589i(Object obj, int i3) {
            try {
                InternalEntry internalEntryM80592m = m80592m(obj, i3);
                if (internalEntryM80592m == null) {
                    return null;
                }
                Object value = internalEntryM80592m.getValue();
                if (value == null) {
                    m80581H();
                }
                return value;
            } finally {
                m80598t();
            }
        }

        /* JADX INFO: renamed from: j */
        InternalEntry m80590j(Object obj, int i3) {
            if (this.f86962c == 0) {
                return null;
            }
            for (InternalEntry internalEntryM80591k = m80591k(i3); internalEntryM80591k != null; internalEntryM80591k = internalEntryM80591k.mo80560a()) {
                if (internalEntryM80591k.getHash() == i3) {
                    Object key = internalEntryM80591k.getKey();
                    if (key == null) {
                        m80581H();
                    } else if (this.f86961b.f86939g.m79228d(obj, key)) {
                        return internalEntryM80591k;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: k */
        InternalEntry m80591k(int i3) {
            AtomicReferenceArray atomicReferenceArray = this.f86965g;
            return (InternalEntry) atomicReferenceArray.get(i3 & (atomicReferenceArray.length() - 1));
        }

        /* JADX INFO: renamed from: m */
        InternalEntry m80592m(Object obj, int i3) {
            return m80590j(obj, i3);
        }

        /* JADX INFO: renamed from: n */
        Object m80593n(InternalEntry internalEntry) {
            if (internalEntry.getKey() == null) {
                m80581H();
                return null;
            }
            Object value = internalEntry.getValue();
            if (value != null) {
                return value;
            }
            m80581H();
            return null;
        }

        /* JADX INFO: renamed from: o */
        void m80594o(AtomicReferenceArray atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.f86964f = length;
            if (length == this.f86966h) {
                this.f86964f = length + 1;
            }
            this.f86965g = atomicReferenceArray;
        }

        /* JADX INFO: renamed from: q */
        void mo80595q() {
        }

        /* JADX INFO: renamed from: r */
        void mo80596r() {
        }

        /* JADX INFO: renamed from: s */
        AtomicReferenceArray m80597s(int i3) {
            return new AtomicReferenceArray(i3);
        }

        /* JADX INFO: renamed from: t */
        void m80598t() {
            if ((this.f86967i.incrementAndGet() & 63) == 0) {
                m80577D();
            }
        }

        /* JADX INFO: renamed from: u */
        void m80599u() {
            m80578E();
        }

        /* JADX INFO: renamed from: v */
        Object m80600v(Object obj, int i3, Object obj2, boolean z2) {
            lock();
            try {
                m80599u();
                int i4 = this.f86962c + 1;
                if (i4 > this.f86964f) {
                    m80588g();
                    i4 = this.f86962c + 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        Object value = internalEntryMo80560a.getValue();
                        if (value == null) {
                            this.f86963d++;
                            m80580G(internalEntryMo80560a, obj2);
                            this.f86962c = this.f86962c;
                            return null;
                        }
                        if (z2) {
                            return value;
                        }
                        this.f86963d++;
                        m80580G(internalEntryMo80560a, obj2);
                        return value;
                    }
                }
                this.f86963d++;
                InternalEntry internalEntryMo80571d = this.f86961b.f86940h.mo80571d(mo80579F(), obj, i3, internalEntry);
                m80580G(internalEntryMo80571d, obj2);
                atomicReferenceArray.set(length, internalEntryMo80571d);
                this.f86962c = i4;
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: w */
        boolean m80601w(InternalEntry internalEntry, int i3) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = i3 & (atomicReferenceArray.length() - 1);
                InternalEntry internalEntry2 = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry2; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    if (internalEntryMo80560a == internalEntry) {
                        this.f86963d++;
                        InternalEntry internalEntryM80574A = m80574A(internalEntry2, internalEntryMo80560a);
                        int i4 = this.f86962c - 1;
                        atomicReferenceArray.set(length, internalEntryM80574A);
                        this.f86962c = i4;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: x */
        boolean m80602x(Object obj, int i3, WeakValueReference weakValueReference) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        if (((WeakValueEntry) internalEntryMo80560a).mo80622b() != weakValueReference) {
                            return false;
                        }
                        this.f86963d++;
                        InternalEntry internalEntryM80574A = m80574A(internalEntry, internalEntryMo80560a);
                        int i4 = this.f86962c - 1;
                        atomicReferenceArray.set(length, internalEntryM80574A);
                        this.f86962c = i4;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: y */
        Object m80603y(Object obj, int i3) {
            lock();
            try {
                m80599u();
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                for (InternalEntry internalEntryMo80560a = internalEntry; internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        Object value = internalEntryMo80560a.getValue();
                        if (value == null && !m80573p(internalEntryMo80560a)) {
                            return null;
                        }
                        this.f86963d++;
                        InternalEntry internalEntryM80574A = m80574A(internalEntry, internalEntryMo80560a);
                        int i4 = this.f86962c - 1;
                        atomicReferenceArray.set(length, internalEntryM80574A);
                        this.f86962c = i4;
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: z */
        boolean m80604z(Object obj, int i3, Object obj2) {
            lock();
            try {
                m80599u();
                AtomicReferenceArray atomicReferenceArray = this.f86965g;
                int length = (atomicReferenceArray.length() - 1) & i3;
                InternalEntry internalEntry = (InternalEntry) atomicReferenceArray.get(length);
                InternalEntry internalEntryMo80560a = internalEntry;
                while (true) {
                    boolean z2 = false;
                    if (internalEntryMo80560a == null) {
                        return false;
                    }
                    Object key = internalEntryMo80560a.getKey();
                    if (internalEntryMo80560a.getHash() == i3 && key != null && this.f86961b.f86939g.m79228d(obj, key)) {
                        if (this.f86961b.m80555r().m79228d(obj2, internalEntryMo80560a.getValue())) {
                            z2 = true;
                        } else if (!m80573p(internalEntryMo80560a)) {
                            return false;
                        }
                        this.f86963d++;
                        InternalEntry internalEntryM80574A = m80574A(internalEntry, internalEntryMo80560a);
                        int i4 = this.f86962c - 1;
                        atomicReferenceArray.set(length, internalEntryM80574A);
                        this.f86962c = i4;
                        return z2;
                    }
                    internalEntryMo80560a = internalEntryMo80560a.mo80560a();
                }
            } finally {
                unlock();
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
    }

    /* JADX INFO: loaded from: classes14.dex */
    enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            /* JADX INFO: renamed from: b */
            Equivalence mo80606b() {
                return Equivalence.m79224c();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            /* JADX INFO: renamed from: b */
            Equivalence mo80606b() {
                return Equivalence.m79225f();
            }
        };

        /* JADX INFO: renamed from: b */
        abstract Equivalence mo80606b();
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class StrongKeyDummyValueEntry<K> extends AbstractStrongKeyEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>> {

        /* JADX INFO: loaded from: classes12.dex */
        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86971a = new Helper();

            Helper() {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public StrongKeyDummyValueEntry mo80569b(StrongKeyDummyValueSegment strongKeyDummyValueSegment, StrongKeyDummyValueEntry strongKeyDummyValueEntry, StrongKeyDummyValueEntry strongKeyDummyValueEntry2) {
                return strongKeyDummyValueEntry.m80607c(strongKeyDummyValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public StrongKeyDummyValueEntry mo80571d(StrongKeyDummyValueSegment strongKeyDummyValueSegment, Object obj, int i3, StrongKeyDummyValueEntry strongKeyDummyValueEntry) {
                return new StrongKeyDummyValueEntry(obj, i3, strongKeyDummyValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public StrongKeyDummyValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new StrongKeyDummyValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo80568a(StrongKeyDummyValueSegment strongKeyDummyValueSegment, StrongKeyDummyValueEntry strongKeyDummyValueEntry, MapMaker.Dummy dummy) {
            }
        }

        StrongKeyDummyValueEntry(Object obj, int i3, StrongKeyDummyValueEntry strongKeyDummyValueEntry) {
            super(obj, i3, strongKeyDummyValueEntry);
        }

        /* JADX INFO: renamed from: c */
        StrongKeyDummyValueEntry m80607c(StrongKeyDummyValueEntry strongKeyDummyValueEntry) {
            return new StrongKeyDummyValueEntry(this.f86945b, this.f86946c, strongKeyDummyValueEntry);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, StrongKeyDummyValueEntry<K>, StrongKeyDummyValueSegment<K>> {
        StrongKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public StrongKeyDummyValueSegment mo80579F() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class StrongKeyStrongValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, StrongKeyStrongValueEntry<K, V>> {

        /* JADX INFO: renamed from: f */
        private volatile Object f86972f;

        /* JADX INFO: loaded from: classes10.dex */
        static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86973a = new Helper();

            Helper() {
            }

            /* JADX INFO: renamed from: g */
            static Helper m80616g() {
                return f86973a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public StrongKeyStrongValueEntry mo80569b(StrongKeyStrongValueSegment strongKeyStrongValueSegment, StrongKeyStrongValueEntry strongKeyStrongValueEntry, StrongKeyStrongValueEntry strongKeyStrongValueEntry2) {
                return strongKeyStrongValueEntry.m80614c(strongKeyStrongValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public StrongKeyStrongValueEntry mo80571d(StrongKeyStrongValueSegment strongKeyStrongValueSegment, Object obj, int i3, StrongKeyStrongValueEntry strongKeyStrongValueEntry) {
                return new StrongKeyStrongValueEntry(obj, i3, strongKeyStrongValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public StrongKeyStrongValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new StrongKeyStrongValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void mo80568a(StrongKeyStrongValueSegment strongKeyStrongValueSegment, StrongKeyStrongValueEntry strongKeyStrongValueEntry, Object obj) {
                strongKeyStrongValueEntry.m80615d(obj);
            }
        }

        StrongKeyStrongValueEntry(Object obj, int i3, StrongKeyStrongValueEntry strongKeyStrongValueEntry) {
            super(obj, i3, strongKeyStrongValueEntry);
            this.f86972f = null;
        }

        /* JADX INFO: renamed from: c */
        StrongKeyStrongValueEntry m80614c(StrongKeyStrongValueEntry strongKeyStrongValueEntry) {
            StrongKeyStrongValueEntry strongKeyStrongValueEntry2 = new StrongKeyStrongValueEntry(this.f86945b, this.f86946c, strongKeyStrongValueEntry);
            strongKeyStrongValueEntry2.f86972f = this.f86972f;
            return strongKeyStrongValueEntry2;
        }

        /* JADX INFO: renamed from: d */
        void m80615d(Object obj) {
            this.f86972f = obj;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            return this.f86972f;
        }
    }

    static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, StrongKeyStrongValueEntry<K, V>, StrongKeyStrongValueSegment<K, V>> {
        StrongKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public StrongKeyStrongValueSegment mo80579F() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class StrongKeyWeakValueEntry<K, V> extends AbstractStrongKeyEntry<K, V, StrongKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, StrongKeyWeakValueEntry<K, V>> {

        /* JADX INFO: renamed from: f */
        private volatile WeakValueReference f86974f;

        /* JADX INFO: loaded from: classes4.dex */
        static final class Helper<K, V> implements InternalEntryHelper<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86975a = new Helper();

            Helper() {
            }

            /* JADX INFO: renamed from: g */
            static Helper m80625g() {
                return f86975a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public StrongKeyWeakValueEntry mo80569b(StrongKeyWeakValueSegment strongKeyWeakValueSegment, StrongKeyWeakValueEntry strongKeyWeakValueEntry, StrongKeyWeakValueEntry strongKeyWeakValueEntry2) {
                if (Segment.m80573p(strongKeyWeakValueEntry)) {
                    return null;
                }
                return strongKeyWeakValueEntry.m80623c(strongKeyWeakValueSegment.f86976j, strongKeyWeakValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public StrongKeyWeakValueEntry mo80571d(StrongKeyWeakValueSegment strongKeyWeakValueSegment, Object obj, int i3, StrongKeyWeakValueEntry strongKeyWeakValueEntry) {
                return new StrongKeyWeakValueEntry(obj, i3, strongKeyWeakValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public StrongKeyWeakValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new StrongKeyWeakValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void mo80568a(StrongKeyWeakValueSegment strongKeyWeakValueSegment, StrongKeyWeakValueEntry strongKeyWeakValueEntry, Object obj) {
                strongKeyWeakValueEntry.m80624d(obj, strongKeyWeakValueSegment.f86976j);
            }
        }

        StrongKeyWeakValueEntry(Object obj, int i3, StrongKeyWeakValueEntry strongKeyWeakValueEntry) {
            super(obj, i3, strongKeyWeakValueEntry);
            this.f86974f = MapMakerInternalMap.m80546q();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        /* JADX INFO: renamed from: b */
        public WeakValueReference mo80622b() {
            return this.f86974f;
        }

        /* JADX INFO: renamed from: c */
        StrongKeyWeakValueEntry m80623c(ReferenceQueue referenceQueue, StrongKeyWeakValueEntry strongKeyWeakValueEntry) {
            StrongKeyWeakValueEntry strongKeyWeakValueEntry2 = new StrongKeyWeakValueEntry(this.f86945b, this.f86946c, strongKeyWeakValueEntry);
            strongKeyWeakValueEntry2.f86974f = this.f86974f.mo80556a(referenceQueue, strongKeyWeakValueEntry2);
            return strongKeyWeakValueEntry2;
        }

        /* JADX INFO: renamed from: d */
        void m80624d(Object obj, ReferenceQueue referenceQueue) {
            WeakValueReference weakValueReference = this.f86974f;
            this.f86974f = new WeakValueReferenceImpl(referenceQueue, obj, this);
            weakValueReference.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            return this.f86974f.get();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, StrongKeyWeakValueEntry<K, V>, StrongKeyWeakValueSegment<K, V>> {

        /* JADX INFO: renamed from: j */
        private final ReferenceQueue f86976j;

        StrongKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
            this.f86976j = new ReferenceQueue();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public StrongKeyWeakValueSegment mo80579F() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: q */
        void mo80595q() {
            m80583b(this.f86976j);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: r */
        void mo80596r() {
            m80587f(this.f86976j);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface StrongValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class ValueIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<V> {
        ValueIterator(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m80565c().getValue();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    final class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.m80545p(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return MapMakerInternalMap.m80545p(this).toArray(objArr);
        }
    }

    static final class WeakKeyDummyValueEntry<K> extends AbstractWeakKeyEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> implements StrongValueEntry<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>> {

        /* JADX INFO: loaded from: classes14.dex */
        static final class Helper<K> implements InternalEntryHelper<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86978a = new Helper();

            Helper() {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public WeakKeyDummyValueEntry mo80569b(WeakKeyDummyValueSegment weakKeyDummyValueSegment, WeakKeyDummyValueEntry weakKeyDummyValueEntry, WeakKeyDummyValueEntry weakKeyDummyValueEntry2) {
                if (weakKeyDummyValueEntry.getKey() == null) {
                    return null;
                }
                return weakKeyDummyValueEntry.m80632c(weakKeyDummyValueSegment.f86979j, weakKeyDummyValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public WeakKeyDummyValueEntry mo80571d(WeakKeyDummyValueSegment weakKeyDummyValueSegment, Object obj, int i3, WeakKeyDummyValueEntry weakKeyDummyValueEntry) {
                return new WeakKeyDummyValueEntry(weakKeyDummyValueSegment.f86979j, obj, i3, weakKeyDummyValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public WeakKeyDummyValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new WeakKeyDummyValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo80568a(WeakKeyDummyValueSegment weakKeyDummyValueSegment, WeakKeyDummyValueEntry weakKeyDummyValueEntry, MapMaker.Dummy dummy) {
            }
        }

        WeakKeyDummyValueEntry(ReferenceQueue referenceQueue, Object obj, int i3, WeakKeyDummyValueEntry weakKeyDummyValueEntry) {
            super(referenceQueue, obj, i3, weakKeyDummyValueEntry);
        }

        /* JADX INFO: renamed from: c */
        WeakKeyDummyValueEntry m80632c(ReferenceQueue referenceQueue, WeakKeyDummyValueEntry weakKeyDummyValueEntry) {
            return new WeakKeyDummyValueEntry(referenceQueue, getKey(), this.f86948b, weakKeyDummyValueEntry);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, WeakKeyDummyValueEntry<K>, WeakKeyDummyValueSegment<K>> {

        /* JADX INFO: renamed from: j */
        private final ReferenceQueue f86979j;

        WeakKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
            this.f86979j = new ReferenceQueue();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public WeakKeyDummyValueSegment mo80579F() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: q */
        void mo80595q() {
            m80583b(this.f86979j);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: r */
        void mo80596r() {
            m80586e(this.f86979j);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WeakKeyStrongValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyStrongValueEntry<K, V>> implements StrongValueEntry<K, V, WeakKeyStrongValueEntry<K, V>> {

        /* JADX INFO: renamed from: d */
        private volatile Object f86980d;

        /* JADX INFO: loaded from: classes8.dex */
        static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86981a = new Helper();

            Helper() {
            }

            /* JADX INFO: renamed from: g */
            static Helper m80642g() {
                return f86981a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public WeakKeyStrongValueEntry mo80569b(WeakKeyStrongValueSegment weakKeyStrongValueSegment, WeakKeyStrongValueEntry weakKeyStrongValueEntry, WeakKeyStrongValueEntry weakKeyStrongValueEntry2) {
                if (weakKeyStrongValueEntry.getKey() == null) {
                    return null;
                }
                return weakKeyStrongValueEntry.m80640c(weakKeyStrongValueSegment.f86982j, weakKeyStrongValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public WeakKeyStrongValueEntry mo80571d(WeakKeyStrongValueSegment weakKeyStrongValueSegment, Object obj, int i3, WeakKeyStrongValueEntry weakKeyStrongValueEntry) {
                return new WeakKeyStrongValueEntry(weakKeyStrongValueSegment.f86982j, obj, i3, weakKeyStrongValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public WeakKeyStrongValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new WeakKeyStrongValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void mo80568a(WeakKeyStrongValueSegment weakKeyStrongValueSegment, WeakKeyStrongValueEntry weakKeyStrongValueEntry, Object obj) {
                weakKeyStrongValueEntry.m80641d(obj);
            }
        }

        WeakKeyStrongValueEntry(ReferenceQueue referenceQueue, Object obj, int i3, WeakKeyStrongValueEntry weakKeyStrongValueEntry) {
            super(referenceQueue, obj, i3, weakKeyStrongValueEntry);
            this.f86980d = null;
        }

        /* JADX INFO: renamed from: c */
        WeakKeyStrongValueEntry m80640c(ReferenceQueue referenceQueue, WeakKeyStrongValueEntry weakKeyStrongValueEntry) {
            WeakKeyStrongValueEntry weakKeyStrongValueEntry2 = new WeakKeyStrongValueEntry(referenceQueue, getKey(), this.f86948b, weakKeyStrongValueEntry);
            weakKeyStrongValueEntry2.m80641d(this.f86980d);
            return weakKeyStrongValueEntry2;
        }

        /* JADX INFO: renamed from: d */
        void m80641d(Object obj) {
            this.f86980d = obj;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            return this.f86980d;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, WeakKeyStrongValueEntry<K, V>, WeakKeyStrongValueSegment<K, V>> {

        /* JADX INFO: renamed from: j */
        private final ReferenceQueue f86982j;

        WeakKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
            this.f86982j = new ReferenceQueue();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public WeakKeyStrongValueSegment mo80579F() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: q */
        void mo80595q() {
            m80583b(this.f86982j);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: r */
        void mo80596r() {
            m80586e(this.f86982j);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class WeakKeyWeakValueEntry<K, V> extends AbstractWeakKeyEntry<K, V, WeakKeyWeakValueEntry<K, V>> implements WeakValueEntry<K, V, WeakKeyWeakValueEntry<K, V>> {

        /* JADX INFO: renamed from: d */
        private volatile WeakValueReference f86983d;

        /* JADX INFO: loaded from: classes12.dex */
        static final class Helper<K, V> implements InternalEntryHelper<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

            /* JADX INFO: renamed from: a */
            private static final Helper f86984a = new Helper();

            Helper() {
            }

            /* JADX INFO: renamed from: g */
            static Helper m80651g() {
                return f86984a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: c */
            public Strength mo80570c() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public WeakKeyWeakValueEntry mo80569b(WeakKeyWeakValueSegment weakKeyWeakValueSegment, WeakKeyWeakValueEntry weakKeyWeakValueEntry, WeakKeyWeakValueEntry weakKeyWeakValueEntry2) {
                if (weakKeyWeakValueEntry.getKey() == null || Segment.m80573p(weakKeyWeakValueEntry)) {
                    return null;
                }
                return weakKeyWeakValueEntry.m80649c(weakKeyWeakValueSegment.f86985j, weakKeyWeakValueSegment.f86986k, weakKeyWeakValueEntry2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public WeakKeyWeakValueEntry mo80571d(WeakKeyWeakValueSegment weakKeyWeakValueSegment, Object obj, int i3, WeakKeyWeakValueEntry weakKeyWeakValueEntry) {
                return new WeakKeyWeakValueEntry(weakKeyWeakValueSegment.f86985j, obj, i3, weakKeyWeakValueEntry);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public WeakKeyWeakValueSegment mo80572e(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
                return new WeakKeyWeakValueSegment(mapMakerInternalMap, i3, i4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void mo80568a(WeakKeyWeakValueSegment weakKeyWeakValueSegment, WeakKeyWeakValueEntry weakKeyWeakValueEntry, Object obj) {
                weakKeyWeakValueEntry.m80650d(obj, weakKeyWeakValueSegment.f86986k);
            }
        }

        WeakKeyWeakValueEntry(ReferenceQueue referenceQueue, Object obj, int i3, WeakKeyWeakValueEntry weakKeyWeakValueEntry) {
            super(referenceQueue, obj, i3, weakKeyWeakValueEntry);
            this.f86983d = MapMakerInternalMap.m80546q();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        /* JADX INFO: renamed from: b */
        public WeakValueReference mo80622b() {
            return this.f86983d;
        }

        /* JADX INFO: renamed from: c */
        WeakKeyWeakValueEntry m80649c(ReferenceQueue referenceQueue, ReferenceQueue referenceQueue2, WeakKeyWeakValueEntry weakKeyWeakValueEntry) {
            WeakKeyWeakValueEntry weakKeyWeakValueEntry2 = new WeakKeyWeakValueEntry(referenceQueue, getKey(), this.f86948b, weakKeyWeakValueEntry);
            weakKeyWeakValueEntry2.f86983d = this.f86983d.mo80556a(referenceQueue2, weakKeyWeakValueEntry2);
            return weakKeyWeakValueEntry2;
        }

        /* JADX INFO: renamed from: d */
        void m80650d(Object obj, ReferenceQueue referenceQueue) {
            WeakValueReference weakValueReference = this.f86983d;
            this.f86983d = new WeakValueReferenceImpl(referenceQueue, obj, this);
            weakValueReference.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public Object getValue() {
            return this.f86983d.get();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, WeakKeyWeakValueEntry<K, V>, WeakKeyWeakValueSegment<K, V>> {

        /* JADX INFO: renamed from: j */
        private final ReferenceQueue f86985j;

        /* JADX INFO: renamed from: k */
        private final ReferenceQueue f86986k;

        WeakKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap, int i3, int i4) {
            super(mapMakerInternalMap, i3, i4);
            this.f86985j = new ReferenceQueue();
            this.f86986k = new ReferenceQueue();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public WeakKeyWeakValueSegment mo80579F() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: q */
        void mo80595q() {
            m80583b(this.f86985j);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: r */
        void mo80596r() {
            m80586e(this.f86985j);
            m80587f(this.f86986k);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface WeakValueEntry<K, V, E extends InternalEntry<K, V, E>> extends InternalEntry<K, V, E> {
        /* JADX INFO: renamed from: b */
        WeakValueReference mo80622b();
    }

    /* JADX INFO: loaded from: classes7.dex */
    interface WeakValueReference<K, V, E extends InternalEntry<K, V, E>> {
        /* JADX INFO: renamed from: a */
        WeakValueReference mo80556a(ReferenceQueue referenceQueue, InternalEntry internalEntry);

        /* JADX INFO: renamed from: b */
        InternalEntry mo80557b();

        void clear();

        Object get();
    }

    static final class WeakValueReferenceImpl<K, V, E extends InternalEntry<K, V, E>> extends WeakReference<V> implements WeakValueReference<K, V, E> {

        /* JADX INFO: renamed from: b */
        final InternalEntry f86987b;

        WeakValueReferenceImpl(ReferenceQueue referenceQueue, Object obj, InternalEntry internalEntry) {
            super(obj, referenceQueue);
            this.f86987b = internalEntry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* JADX INFO: renamed from: a */
        public WeakValueReference mo80556a(ReferenceQueue referenceQueue, InternalEntry internalEntry) {
            return new WeakValueReferenceImpl(referenceQueue, get(), internalEntry);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        /* JADX INFO: renamed from: b */
        public InternalEntry mo80557b() {
            return this.f86987b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class WriteThroughEntry extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86988b;

        /* JADX INFO: renamed from: c */
        Object f86989c;

        WriteThroughEntry(Object obj, Object obj2) {
            this.f86988b = obj;
            this.f86989c = obj2;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f86988b.equals(entry.getKey()) && this.f86989c.equals(entry.getValue());
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f86988b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            return this.f86989c;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public int hashCode() {
            return this.f86988b.hashCode() ^ this.f86989c.hashCode();
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = MapMakerInternalMap.this.put(this.f86988b, obj);
            this.f86989c = obj;
            return objPut;
        }
    }

    private MapMakerInternalMap(MapMaker mapMaker, InternalEntryHelper internalEntryHelper) {
        this.f86938f = Math.min(mapMaker.m80533a(), 65536);
        this.f86939g = mapMaker.m80535c();
        this.f86940h = internalEntryHelper;
        int iMin = Math.min(mapMaker.m80534b(), 1073741824);
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.f86938f) {
            i6++;
            i5 <<= 1;
        }
        this.f86936c = 32 - i6;
        this.f86935b = i5 - 1;
        this.f86937d = m80551i(i5);
        int i7 = iMin / i5;
        while (i4 < (i5 * i7 < iMin ? i7 + 1 : i7)) {
            i4 <<= 1;
        }
        while (true) {
            Segment[] segmentArr = this.f86937d;
            if (i3 >= segmentArr.length) {
                return;
            }
            segmentArr[i3] = m80547c(i4, -1);
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    static MapMakerInternalMap m80543b(MapMaker mapMaker) {
        Strength strengthM80536d = mapMaker.m80536d();
        Strength strength = Strength.STRONG;
        if (strengthM80536d == strength && mapMaker.m80537e() == strength) {
            return new MapMakerInternalMap(mapMaker, StrongKeyStrongValueEntry.Helper.m80616g());
        }
        if (mapMaker.m80536d() == strength && mapMaker.m80537e() == Strength.WEAK) {
            return new MapMakerInternalMap(mapMaker, StrongKeyWeakValueEntry.Helper.m80625g());
        }
        Strength strengthM80536d2 = mapMaker.m80536d();
        Strength strength2 = Strength.WEAK;
        if (strengthM80536d2 == strength2 && mapMaker.m80537e() == strength) {
            return new MapMakerInternalMap(mapMaker, WeakKeyStrongValueEntry.Helper.m80642g());
        }
        if (mapMaker.m80536d() == strength2 && mapMaker.m80537e() == strength2) {
            return new MapMakerInternalMap(mapMaker, WeakKeyWeakValueEntry.Helper.m80651g());
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: m */
    static int m80544m(int i3) {
        int i4 = i3 + ((i3 << 15) ^ (-12931));
        int i5 = i4 ^ (i4 >>> 10);
        int i6 = i5 + (i5 << 3);
        int i7 = i6 ^ (i6 >>> 6);
        int i8 = i7 + (i7 << 2) + (i7 << 14);
        return i8 ^ (i8 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static ArrayList m80545p(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterators.m80423a(arrayList, collection.iterator());
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    static WeakValueReference m80546q() {
        return f86934l;
    }

    /* JADX INFO: renamed from: c */
    Segment m80547c(int i3, int i4) {
        return this.f86940h.mo80572e(this, i3, i4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment segment : this.f86937d) {
            segment.m80582a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80584c(obj, iM80550g);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        Segment[] segmentArr = this.f86937d;
        long j3 = -1;
        int i3 = 0;
        while (i3 < 3) {
            long j4 = 0;
            for (Segment segment : segmentArr) {
                int i4 = segment.f86962c;
                AtomicReferenceArray atomicReferenceArray = segment.f86965g;
                for (int i5 = 0; i5 < atomicReferenceArray.length(); i5++) {
                    for (InternalEntry internalEntryMo80560a = (InternalEntry) atomicReferenceArray.get(i5); internalEntryMo80560a != null; internalEntryMo80560a = internalEntryMo80560a.mo80560a()) {
                        Object objM80593n = segment.m80593n(internalEntryMo80560a);
                        if (objM80593n != null && m80555r().m79228d(obj, objM80593n)) {
                            return true;
                        }
                    }
                }
                j4 += (long) segment.f86963d;
            }
            if (j4 == j3) {
                return false;
            }
            i3++;
            j3 = j4;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    InternalEntry m80548d(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80590j(obj, iM80550g);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f86943k;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f86943k = entrySet;
        return entrySet;
    }

    /* JADX INFO: renamed from: f */
    Object m80549f(InternalEntry internalEntry) {
        if (internalEntry.getKey() == null) {
            return null;
        }
        return internalEntry.getValue();
    }

    /* JADX INFO: renamed from: g */
    int m80550g(Object obj) {
        return m80544m(this.f86939g.m79229e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80589i(obj, iM80550g);
    }

    /* JADX INFO: renamed from: i */
    final Segment[] m80551i(int i3) {
        return new Segment[i3];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.f86937d;
        long j3 = 0;
        for (int i3 = 0; i3 < segmentArr.length; i3++) {
            if (segmentArr[i3].f86962c != 0) {
                return false;
            }
            j3 += (long) segmentArr[i3].f86963d;
        }
        if (j3 == 0) {
            return true;
        }
        for (int i4 = 0; i4 < segmentArr.length; i4++) {
            if (segmentArr[i4].f86962c != 0) {
                return false;
            }
            j3 -= (long) segmentArr[i4].f86963d;
        }
        return j3 == 0;
    }

    /* JADX INFO: renamed from: j */
    void m80552j(InternalEntry internalEntry) {
        int hash = internalEntry.getHash();
        m80554o(hash).m80601w(internalEntry, hash);
    }

    /* JADX INFO: renamed from: k */
    void m80553k(WeakValueReference weakValueReference) {
        InternalEntry internalEntryMo80557b = weakValueReference.mo80557b();
        int hash = internalEntryMo80557b.getHash();
        m80554o(hash).m80602x(internalEntryMo80557b.getKey(), hash, weakValueReference);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f86941i;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f86941i = keySet;
        return keySet;
    }

    /* JADX INFO: renamed from: o */
    Segment m80554o(int i3) {
        return this.f86937d[(i3 >>> this.f86936c) & this.f86935b];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80600v(obj, iM80550g, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80600v(obj, iM80550g, obj2, true);
    }

    /* JADX INFO: renamed from: r */
    Equivalence m80555r() {
        return this.f86940h.mo80570c().mo80606b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80603y(obj, iM80550g);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80604z(obj, iM80550g, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80575B(obj, iM80550g, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj3);
        if (obj2 == null) {
            return false;
        }
        int iM80550g = m80550g(obj);
        return m80554o(iM80550g).m80576C(obj, iM80550g, obj2, obj3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j3 = 0;
        for (Segment segment : this.f86937d) {
            j3 += (long) segment.f86962c;
        }
        return Ints.m81719m(j3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f86942j;
        if (collection != null) {
            return collection;
        }
        Values values = new Values();
        this.f86942j = values;
        return values;
    }
}
