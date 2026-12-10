package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.collect.AbstractSequentialIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import com.json.C14170v8;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {

    /* JADX INFO: renamed from: b */
    final int f86208b;

    /* JADX INFO: renamed from: c */
    final int f86209c;

    /* JADX INFO: renamed from: d */
    final Segment[] f86210d;

    /* JADX INFO: renamed from: f */
    final int f86211f;

    /* JADX INFO: renamed from: g */
    final Equivalence f86212g;

    /* JADX INFO: renamed from: h */
    final Equivalence f86213h;

    /* JADX INFO: renamed from: i */
    final Strength f86214i;

    /* JADX INFO: renamed from: j */
    final Strength f86215j;

    /* JADX INFO: renamed from: k */
    final long f86216k;

    /* JADX INFO: renamed from: l */
    final Weigher f86217l;

    /* JADX INFO: renamed from: m */
    final long f86218m;

    /* JADX INFO: renamed from: n */
    final long f86219n;

    /* JADX INFO: renamed from: o */
    final long f86220o;

    /* JADX INFO: renamed from: p */
    final Queue f86221p;

    /* JADX INFO: renamed from: q */
    final RemovalListener f86222q;

    /* JADX INFO: renamed from: r */
    final Ticker f86223r;

    /* JADX INFO: renamed from: s */
    final EntryFactory f86224s;

    /* JADX INFO: renamed from: t */
    final AbstractCache.StatsCounter f86225t;

    /* JADX INFO: renamed from: u */
    final CacheLoader f86226u;

    /* JADX INFO: renamed from: v */
    Set f86227v;

    /* JADX INFO: renamed from: w */
    Collection f86228w;

    /* JADX INFO: renamed from: x */
    Set f86229x;

    /* JADX INFO: renamed from: y */
    static final Logger f86206y = Logger.getLogger(LocalCache.class.getName());

    /* JADX INFO: renamed from: z */
    static final ValueReference f86207z = new ValueReference<Object, Object>() { // from class: com.google.common.cache.LocalCache.1
        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: b */
        public ReferenceEntry mo79468b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: c */
        public void mo79469c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: d */
        public Object mo79470d() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    };

    /* JADX INFO: renamed from: A */
    static final Queue f86205A = new AbstractQueue<Object>() { // from class: com.google.common.cache.LocalCache.2
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return ImmutableSet.m80298A().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    abstract class AbstractCacheSet<T> extends AbstractSet<T> {
        AbstractCacheSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.m79432G(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return LocalCache.m79432G(this).toArray(objArr);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class AbstractReferenceEntry<K, V> implements ReferenceEntry<K, V> {
        AbstractReferenceEntry() {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: a */
        public ReferenceEntry mo79472a() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: b */
        public ValueReference mo79473b() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: e */
        public void mo79476e(ValueReference valueReference) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class AccessQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {

        /* JADX INFO: renamed from: b */
        final ReferenceEntry f86231b = new AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.AccessQueue.1

            /* JADX INFO: renamed from: b */
            ReferenceEntry f86232b = this;

            /* JADX INFO: renamed from: c */
            ReferenceEntry f86233c = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: c */
            public void mo79474c(ReferenceEntry referenceEntry) {
                this.f86233c = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: i */
            public void mo79478i(long j3) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: k */
            public ReferenceEntry mo79480k() {
                return this.f86233c;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: n */
            public ReferenceEntry mo79482n() {
                return this.f86232b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: p */
            public long mo79483p() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: q */
            public void mo79484q(ReferenceEntry referenceEntry) {
                this.f86232b = referenceEntry;
            }
        };

        AccessQueue() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(ReferenceEntry referenceEntry) {
            LocalCache.m79435b(referenceEntry.mo79480k(), referenceEntry.mo79482n());
            LocalCache.m79435b(this.f86231b.mo79480k(), referenceEntry);
            LocalCache.m79435b(referenceEntry, this.f86231b);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry peek() {
            ReferenceEntry referenceEntryMo79482n = this.f86231b.mo79482n();
            if (referenceEntryMo79482n == this.f86231b) {
                return null;
            }
            return referenceEntryMo79482n;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry referenceEntryMo79482n = this.f86231b.mo79482n();
            while (true) {
                ReferenceEntry referenceEntry = this.f86231b;
                if (referenceEntryMo79482n == referenceEntry) {
                    referenceEntry.mo79484q(referenceEntry);
                    ReferenceEntry referenceEntry2 = this.f86231b;
                    referenceEntry2.mo79474c(referenceEntry2);
                    return;
                } else {
                    ReferenceEntry referenceEntryMo79482n2 = referenceEntryMo79482n.mo79482n();
                    LocalCache.m79439u(referenceEntryMo79482n);
                    referenceEntryMo79482n = referenceEntryMo79482n2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).mo79482n() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry poll() {
            ReferenceEntry referenceEntryMo79482n = this.f86231b.mo79482n();
            if (referenceEntryMo79482n == this.f86231b) {
                return null;
            }
            remove(referenceEntryMo79482n);
            return referenceEntryMo79482n;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f86231b.mo79482n() == this.f86231b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.AccessQueue.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public ReferenceEntry mo79490a(ReferenceEntry referenceEntry) {
                    ReferenceEntry referenceEntryMo79482n = referenceEntry.mo79482n();
                    if (referenceEntryMo79482n == AccessQueue.this.f86231b) {
                        return null;
                    }
                    return referenceEntryMo79482n;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryMo79480k = referenceEntry.mo79480k();
            ReferenceEntry referenceEntryMo79482n = referenceEntry.mo79482n();
            LocalCache.m79435b(referenceEntryMo79480k, referenceEntryMo79482n);
            LocalCache.m79439u(referenceEntry);
            return referenceEntryMo79482n != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i3 = 0;
            for (ReferenceEntry referenceEntryMo79482n = this.f86231b.mo79482n(); referenceEntryMo79482n != this.f86231b; referenceEntryMo79482n = referenceEntryMo79482n.mo79482n()) {
                i3++;
            }
            return i3;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
      (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
      (r0v0 com.google.common.cache.LocalCache$EntryFactory)
      (r1v1 com.google.common.cache.LocalCache$EntryFactory)
      (r3v1 com.google.common.cache.LocalCache$EntryFactory)
      (r5v1 com.google.common.cache.LocalCache$EntryFactory)
      (r7v1 com.google.common.cache.LocalCache$EntryFactory)
      (r9v1 com.google.common.cache.LocalCache$EntryFactory)
      (r11v1 com.google.common.cache.LocalCache$EntryFactory)
      (r13v1 com.google.common.cache.LocalCache$EntryFactory)
     A[WRAPPED] elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes12.dex */
    static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongEntry(obj, i3, referenceEntry);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongAccessEntry(obj, i3, referenceEntry);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongWriteEntry(obj, i3, referenceEntry);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongAccessWriteEntry(obj, i3, referenceEntry);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakAccessEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakWriteEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakAccessWriteEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        };


        /* JADX INFO: renamed from: k */
        static final EntryFactory[] f86243k = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongEntry(obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongAccessEntry(obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongWriteEntry(obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new StrongAccessWriteEntry(obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakAccessEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakWriteEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: c */
            ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
                ReferenceEntry referenceEntryMo79495c = super.mo79495c(segment, referenceEntry, referenceEntry2);
                m79494b(referenceEntry, referenceEntryMo79495c);
                m79496d(referenceEntry, referenceEntryMo79495c);
                return referenceEntryMo79495c;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            /* JADX INFO: renamed from: g */
            ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry) {
                return new WeakAccessWriteEntry(segment.f86272j, obj, i3, referenceEntry);
            }
        }};

        static {
        }

        private EntryFactory(String str, int i3) {
            super(str, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        static EntryFactory m79493e(Strength strength, boolean z2, boolean z3) {
            return f86243k[((strength == Strength.WEAK ? (char) 4 : (char) 0) | (z2 ? 1 : 0) ? 1 : 0) | (z3 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) f86244l.clone();
        }

        /* JADX INFO: renamed from: b */
        void m79494b(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.mo79478i(referenceEntry.mo79483p());
            LocalCache.m79435b(referenceEntry.mo79480k(), referenceEntry2);
            LocalCache.m79435b(referenceEntry2, referenceEntry.mo79482n());
            LocalCache.m79439u(referenceEntry);
        }

        /* JADX INFO: renamed from: c */
        ReferenceEntry mo79495c(Segment segment, ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            return mo79497g(segment, referenceEntry.getKey(), referenceEntry.getHash(), referenceEntry2);
        }

        /* JADX INFO: renamed from: d */
        void m79496d(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            referenceEntry2.mo79479j(referenceEntry.mo79477g());
            LocalCache.m79436c(referenceEntry.mo79475d(), referenceEntry2);
            LocalCache.m79436c(referenceEntry2, referenceEntry.mo79481m());
            LocalCache.m79440w(referenceEntry);
        }

        /* JADX INFO: renamed from: g */
        abstract ReferenceEntry mo79497g(Segment segment, Object obj, int i3, ReferenceEntry referenceEntry);
    }

    /* JADX INFO: loaded from: classes.dex */
    final class EntryIterator extends LocalCache<K, V>.HashIterator<Map.Entry<K, V>> {
        EntryIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return m79501c();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    final class EntrySet extends LocalCache<K, V>.AbstractCacheSet<Map.Entry<K, V>> {
        EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f86213h.m79228d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    abstract class HashIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        int f86246b;

        /* JADX INFO: renamed from: c */
        int f86247c = -1;

        /* JADX INFO: renamed from: d */
        Segment f86248d;

        /* JADX INFO: renamed from: f */
        AtomicReferenceArray f86249f;

        /* JADX INFO: renamed from: g */
        ReferenceEntry f86250g;

        /* JADX INFO: renamed from: h */
        WriteThroughEntry f86251h;

        /* JADX INFO: renamed from: i */
        WriteThroughEntry f86252i;

        HashIterator() {
            this.f86246b = LocalCache.this.f86210d.length - 1;
            m79499a();
        }

        /* JADX INFO: renamed from: a */
        final void m79499a() {
            this.f86251h = null;
            if (m79502d() || m79503e()) {
                return;
            }
            while (true) {
                int i3 = this.f86246b;
                if (i3 < 0) {
                    return;
                }
                Segment[] segmentArr = LocalCache.this.f86210d;
                this.f86246b = i3 - 1;
                Segment segment = segmentArr[i3];
                this.f86248d = segment;
                if (segment.f86266c != 0) {
                    AtomicReferenceArray atomicReferenceArray = this.f86248d.f86270h;
                    this.f86249f = atomicReferenceArray;
                    this.f86247c = atomicReferenceArray.length() - 1;
                    if (m79503e()) {
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m79500b(ReferenceEntry referenceEntry) {
            Segment segment;
            try {
                long jMo79390a = LocalCache.this.f86223r.mo79390a();
                Object key = referenceEntry.getKey();
                Object objM79458l = LocalCache.this.m79458l(referenceEntry, jMo79390a);
                if (objM79458l == null) {
                    return false;
                }
                this.f86251h = new WriteThroughEntry(key, objM79458l);
                return true;
            } finally {
                this.f86248d.m79518G();
            }
        }

        /* JADX INFO: renamed from: c */
        WriteThroughEntry m79501c() {
            WriteThroughEntry writeThroughEntry = this.f86251h;
            if (writeThroughEntry == null) {
                throw new NoSuchElementException();
            }
            this.f86252i = writeThroughEntry;
            m79499a();
            return this.f86252i;
        }

        /* JADX INFO: renamed from: d */
        boolean m79502d() {
            ReferenceEntry referenceEntry = this.f86250g;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.f86250g = referenceEntry.mo79472a();
                ReferenceEntry referenceEntry2 = this.f86250g;
                if (referenceEntry2 == null) {
                    return false;
                }
                if (m79500b(referenceEntry2)) {
                    return true;
                }
                referenceEntry = this.f86250g;
            }
        }

        /* JADX INFO: renamed from: e */
        boolean m79503e() {
            while (true) {
                int i3 = this.f86247c;
                if (i3 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f86249f;
                this.f86247c = i3 - 1;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(i3);
                this.f86250g = referenceEntry;
                if (referenceEntry != null && (m79500b(referenceEntry) || m79502d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86251h != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.m79309w(this.f86252i != null);
            LocalCache.this.remove(this.f86252i.getKey());
            this.f86252i = null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    final class KeyIterator extends LocalCache<K, V>.HashIterator<K> {
        KeyIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m79501c().getKey();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    final class KeySet extends LocalCache<K, V>.AbstractCacheSet<K> {
        KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new KeyIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements LoadingCache<K, V>, Serializable {

        /* JADX INFO: renamed from: c */
        transient LoadingCache f86255c;

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final Object apply(Object obj) {
            return this.f86255c.apply(obj);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class LoadingValueReference<K, V> implements ValueReference<K, V> {

        /* JADX INFO: renamed from: b */
        volatile ValueReference f86256b;

        /* JADX INFO: renamed from: c */
        final SettableFuture f86257c;

        /* JADX INFO: renamed from: d */
        final Stopwatch f86258d;

        public LoadingValueReference() {
            this(LocalCache.m79433H());
        }

        public LoadingValueReference(ValueReference valueReference) {
            this.f86257c = SettableFuture.m82212F();
            this.f86258d = Stopwatch.m79359d();
            this.f86256b = valueReference;
        }

        /* JADX INFO: renamed from: g */
        private ListenableFuture m79504g(Throwable th) {
            return Futures.m82128d(th);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return this.f86256b.mo79467a();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: b */
        public ReferenceEntry mo79468b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: c */
        public void mo79469c(Object obj) {
            if (obj != null) {
                m79508j(obj);
            } else {
                this.f86256b = LocalCache.m79433H();
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: d */
        public Object mo79470d() {
            return Uninterruptibles.m82233a(this.f86257c);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        /* JADX INFO: renamed from: f */
        public long m79505f() {
            return this.f86258d.m79361e(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.f86256b.get();
        }

        /* JADX INFO: renamed from: h */
        public ValueReference m79506h() {
            return this.f86256b;
        }

        /* JADX INFO: renamed from: i */
        public ListenableFuture m79507i(Object obj, CacheLoader cacheLoader) {
            try {
                this.f86258d.m79363h();
                Object obj2 = this.f86256b.get();
                if (obj2 == null) {
                    Object objMo79427a = cacheLoader.mo79427a(obj);
                    return m79508j(objMo79427a) ? this.f86257c : Futures.m82129e(objMo79427a);
                }
                ListenableFuture listenableFutureMo79428b = cacheLoader.mo79428b(obj, obj2);
                return listenableFutureMo79428b == null ? Futures.m82129e(null) : Futures.m82130f(listenableFutureMo79428b, new Function<V, V>() { // from class: com.google.common.cache.LocalCache.LoadingValueReference.1
                    @Override // com.google.common.base.Function
                    public Object apply(Object obj3) {
                        LoadingValueReference.this.m79508j(obj3);
                        return obj3;
                    }
                }, MoreExecutors.m82163a());
            } catch (Throwable th) {
                ListenableFuture listenableFutureM79504g = m79509k(th) ? this.f86257c : m79504g(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return listenableFutureM79504g;
            }
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return this.f86256b.isActive();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return true;
        }

        /* JADX INFO: renamed from: j */
        public boolean m79508j(Object obj) {
            return this.f86257c.mo81938B(obj);
        }

        /* JADX INFO: renamed from: k */
        public boolean m79509k(Throwable th) {
            return this.f86257c.mo81939C(th);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements LoadingCache<K, V> {
        LocalLoadingCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
            super();
        }

        /* JADX INFO: renamed from: a */
        public Object m79510a(Object obj) {
            try {
                return get(obj);
            } catch (ExecutionException e3) {
                throw new UncheckedExecutionException(e3.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final Object apply(Object obj) {
            return m79510a(obj);
        }

        @Override // com.google.common.cache.LoadingCache
        public Object get(Object obj) {
            return this.f86260b.m79459m(obj);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {

        /* JADX INFO: renamed from: b */
        final LocalCache f86260b;

        /* JADX INFO: renamed from: com.google.common.cache.LocalCache$LocalManualCache$1 */
        /* JADX INFO: loaded from: classes3.dex */
        class C110541 extends CacheLoader<Object, Object> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Callable f86261b;

            @Override // com.google.common.cache.CacheLoader
            /* JADX INFO: renamed from: a */
            public Object mo79427a(Object obj) {
                return this.f86261b.call();
            }
        }

        private LocalManualCache(LocalCache localCache) {
            this.f86260b = localCache;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ManualSerializationProxy<K, V> extends ForwardingCache<K, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        transient Cache f86262b;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Cache mo80088M() {
            return this.f86262b;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum NullEntry implements ReferenceEntry<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: a */
        public ReferenceEntry mo79472a() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: b */
        public ValueReference mo79473b() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: e */
        public void mo79476e(ValueReference valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class Segment<K, V> extends ReentrantLock {

        /* JADX INFO: renamed from: b */
        final LocalCache f86265b;

        /* JADX INFO: renamed from: c */
        volatile int f86266c;

        /* JADX INFO: renamed from: d */
        long f86267d;

        /* JADX INFO: renamed from: f */
        int f86268f;

        /* JADX INFO: renamed from: g */
        int f86269g;

        /* JADX INFO: renamed from: h */
        volatile AtomicReferenceArray f86270h;

        /* JADX INFO: renamed from: i */
        final long f86271i;

        /* JADX INFO: renamed from: j */
        final ReferenceQueue f86272j;

        /* JADX INFO: renamed from: k */
        final ReferenceQueue f86273k;

        /* JADX INFO: renamed from: l */
        final Queue f86274l;

        /* JADX INFO: renamed from: m */
        final AtomicInteger f86275m = new AtomicInteger();

        /* JADX INFO: renamed from: n */
        final Queue f86276n;

        /* JADX INFO: renamed from: o */
        final Queue f86277o;

        /* JADX INFO: renamed from: p */
        final AbstractCache.StatsCounter f86278p;

        Segment(LocalCache localCache, int i3, long j3, AbstractCache.StatsCounter statsCounter) {
            this.f86265b = localCache;
            this.f86271i = j3;
            this.f86278p = (AbstractCache.StatsCounter) Preconditions.m79303q(statsCounter);
            m79568z(m79517F(i3));
            this.f86272j = localCache.m79448K() ? new ReferenceQueue() : null;
            this.f86273k = localCache.m79449L() ? new ReferenceQueue() : null;
            this.f86274l = localCache.m79447J() ? new ConcurrentLinkedQueue() : LocalCache.m79437g();
            this.f86276n = localCache.m79451N() ? new WriteQueue() : LocalCache.m79437g();
            this.f86277o = localCache.m79447J() ? new AccessQueue() : LocalCache.m79437g();
        }

        /* JADX INFO: renamed from: A */
        LoadingValueReference m79512A(Object obj, int i3, boolean z2) {
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                        if (!valueReferenceMo79473b.isLoading() && (!z2 || jMo79390a - referenceEntryMo79472a.mo79477g() >= this.f86265b.f86220o)) {
                            this.f86268f++;
                            LoadingValueReference loadingValueReference = new LoadingValueReference(valueReferenceMo79473b);
                            referenceEntryMo79472a.mo79476e(loadingValueReference);
                            return loadingValueReference;
                        }
                        return null;
                    }
                }
                this.f86268f++;
                LoadingValueReference loadingValueReference2 = new LoadingValueReference();
                ReferenceEntry referenceEntryM79516E = m79516E(obj, i3, referenceEntry);
                referenceEntryM79516E.mo79476e(loadingValueReference2);
                atomicReferenceArray.set(length, referenceEntryM79516E);
                return loadingValueReference2;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: B */
        ListenableFuture m79513B(final Object obj, final int i3, final LoadingValueReference loadingValueReference, CacheLoader cacheLoader) {
            final ListenableFuture listenableFutureM79507i = loadingValueReference.m79507i(obj, cacheLoader);
            listenableFutureM79507i.addListener(new Runnable() { // from class: com.google.common.cache.LocalCache.Segment.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Segment.this.m79562t(obj, i3, loadingValueReference, listenableFutureM79507i);
                    } catch (Throwable th) {
                        LocalCache.f86206y.log(Level.WARNING, "Exception thrown during refresh", th);
                        loadingValueReference.m79509k(th);
                    }
                }
            }, MoreExecutors.m82163a());
            return listenableFutureM79507i;
        }

        /* JADX INFO: renamed from: C */
        Object m79514C(Object obj, int i3, LoadingValueReference loadingValueReference, CacheLoader cacheLoader) {
            return m79562t(obj, i3, loadingValueReference, loadingValueReference.m79507i(obj, cacheLoader));
        }

        /* JADX INFO: renamed from: D */
        Object m79515D(Object obj, int i3, CacheLoader cacheLoader) {
            LoadingValueReference loadingValueReference;
            ValueReference valueReference;
            boolean z2;
            Object objM79514C;
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                int i4 = this.f86266c - 1;
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = i3 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                ReferenceEntry referenceEntryM79516E = referenceEntry;
                while (true) {
                    loadingValueReference = null;
                    if (referenceEntryM79516E != null) {
                        Object key = referenceEntryM79516E.getKey();
                        if (referenceEntryM79516E.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                            ValueReference valueReferenceMo79473b = referenceEntryM79516E.mo79473b();
                            if (valueReferenceMo79473b.isLoading()) {
                                z2 = false;
                                valueReference = valueReferenceMo79473b;
                                break;
                            }
                            Object obj2 = valueReferenceMo79473b.get();
                            if (obj2 == null) {
                                m79556n(key, i3, obj2, valueReferenceMo79473b.mo79467a(), RemovalCause.COLLECTED);
                            } else {
                                if (!this.f86265b.m79461p(referenceEntryM79516E, jMo79390a)) {
                                    m79524M(referenceEntryM79516E, jMo79390a);
                                    this.f86278p.mo79395a(1);
                                    unlock();
                                    m79519H();
                                    return obj2;
                                }
                                m79556n(key, i3, obj2, valueReferenceMo79473b.mo79467a(), RemovalCause.EXPIRED);
                            }
                            this.f86276n.remove(referenceEntryM79516E);
                            this.f86277o.remove(referenceEntryM79516E);
                            this.f86266c = i4;
                            valueReference = valueReferenceMo79473b;
                        } else {
                            referenceEntryM79516E = referenceEntryM79516E.mo79472a();
                        }
                    } else {
                        valueReference = null;
                    }
                    z2 = true;
                    break;
                }
                if (z2) {
                    loadingValueReference = new LoadingValueReference();
                    if (referenceEntryM79516E == null) {
                        referenceEntryM79516E = m79516E(obj, i3, referenceEntry);
                        referenceEntryM79516E.mo79476e(loadingValueReference);
                        atomicReferenceArray.set(length, referenceEntryM79516E);
                    } else {
                        referenceEntryM79516E.mo79476e(loadingValueReference);
                    }
                }
                unlock();
                m79519H();
                if (!z2) {
                    return m79551g0(referenceEntryM79516E, obj, valueReference);
                }
                try {
                    synchronized (referenceEntryM79516E) {
                        objM79514C = m79514C(obj, i3, loadingValueReference, cacheLoader);
                    }
                    this.f86278p.mo79398d(1);
                    return objM79514C;
                } catch (Throwable th) {
                    this.f86278p.mo79398d(1);
                    throw th;
                }
            } catch (Throwable th2) {
                unlock();
                m79519H();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: E */
        ReferenceEntry m79516E(Object obj, int i3, ReferenceEntry referenceEntry) {
            return this.f86265b.f86224s.mo79497g(this, Preconditions.m79303q(obj), i3, referenceEntry);
        }

        /* JADX INFO: renamed from: F */
        AtomicReferenceArray m79517F(int i3) {
            return new AtomicReferenceArray(i3);
        }

        /* JADX INFO: renamed from: G */
        void m79518G() {
            if ((this.f86275m.incrementAndGet() & 63) == 0) {
                m79538a();
            }
        }

        /* JADX INFO: renamed from: H */
        void m79519H() {
            m79539a0();
        }

        /* JADX INFO: renamed from: I */
        void m79520I(long j3) {
            m79537Z(j3);
        }

        /* JADX INFO: renamed from: J */
        Object m79521J(Object obj, int i3, Object obj2, boolean z2) {
            int i4;
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                if (this.f86266c + 1 > this.f86269g) {
                    m79558p();
                }
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = i3 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                        Object obj3 = valueReferenceMo79473b.get();
                        if (obj3 != null) {
                            if (z2) {
                                m79524M(referenceEntryMo79472a, jMo79390a);
                            } else {
                                this.f86268f++;
                                m79556n(obj, i3, obj3, valueReferenceMo79473b.mo79467a(), RemovalCause.REPLACED);
                                m79543c0(referenceEntryMo79472a, obj, obj2, jMo79390a);
                                m79557o(referenceEntryMo79472a);
                            }
                            return obj3;
                        }
                        this.f86268f++;
                        if (valueReferenceMo79473b.isActive()) {
                            m79556n(obj, i3, obj3, valueReferenceMo79473b.mo79467a(), RemovalCause.COLLECTED);
                            m79543c0(referenceEntryMo79472a, obj, obj2, jMo79390a);
                            i4 = this.f86266c;
                        } else {
                            m79543c0(referenceEntryMo79472a, obj, obj2, jMo79390a);
                            i4 = this.f86266c + 1;
                        }
                        this.f86266c = i4;
                        m79557o(referenceEntryMo79472a);
                        return null;
                    }
                }
                this.f86268f++;
                ReferenceEntry referenceEntryM79516E = m79516E(obj, i3, referenceEntry);
                m79543c0(referenceEntryM79516E, obj, obj2, jMo79390a);
                atomicReferenceArray.set(length, referenceEntryM79516E);
                this.f86266c++;
                m79557o(referenceEntryM79516E);
                return null;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: K */
        boolean m79522K(ReferenceEntry referenceEntry, int i3) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry2; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    if (referenceEntryMo79472a == referenceEntry) {
                        this.f86268f++;
                        ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry2, referenceEntryMo79472a, referenceEntryMo79472a.getKey(), i3, referenceEntryMo79472a.mo79473b().get(), referenceEntryMo79472a.mo79473b(), RemovalCause.COLLECTED);
                        int i4 = this.f86266c - 1;
                        atomicReferenceArray.set(length, referenceEntryM79534W);
                        this.f86266c = i4;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: L */
        boolean m79523L(Object obj, int i3, ValueReference valueReference) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        if (referenceEntryMo79472a.mo79473b() != valueReference) {
                            return false;
                        }
                        this.f86268f++;
                        ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry, referenceEntryMo79472a, key, i3, valueReference.get(), valueReference, RemovalCause.COLLECTED);
                        int i4 = this.f86266c - 1;
                        atomicReferenceArray.set(length, referenceEntryM79534W);
                        this.f86266c = i4;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                if (!isHeldByCurrentThread()) {
                    m79519H();
                }
            }
        }

        /* JADX INFO: renamed from: M */
        void m79524M(ReferenceEntry referenceEntry, long j3) {
            if (this.f86265b.m79441A()) {
                referenceEntry.mo79478i(j3);
            }
            this.f86277o.add(referenceEntry);
        }

        /* JADX INFO: renamed from: N */
        void m79525N(ReferenceEntry referenceEntry, long j3) {
            if (this.f86265b.m79441A()) {
                referenceEntry.mo79478i(j3);
            }
            this.f86274l.add(referenceEntry);
        }

        /* JADX INFO: renamed from: O */
        void m79526O(ReferenceEntry referenceEntry, int i3, long j3) {
            m79553j();
            this.f86267d += (long) i3;
            if (this.f86265b.m79441A()) {
                referenceEntry.mo79478i(j3);
            }
            if (this.f86265b.m79443C()) {
                referenceEntry.mo79479j(j3);
            }
            this.f86277o.add(referenceEntry);
            this.f86276n.add(referenceEntry);
        }

        /* JADX INFO: renamed from: P */
        Object m79527P(Object obj, int i3, CacheLoader cacheLoader, boolean z2) {
            LoadingValueReference loadingValueReferenceM79512A = m79512A(obj, i3, z2);
            if (loadingValueReferenceM79512A == null) {
                return null;
            }
            ListenableFuture listenableFutureM79513B = m79513B(obj, i3, loadingValueReferenceM79512A, cacheLoader);
            if (listenableFutureM79513B.isDone()) {
                try {
                    return Uninterruptibles.m82233a(listenableFutureM79513B);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: Q */
        Object m79528Q(Object obj, int i3) {
            RemovalCause removalCause;
            lock();
            try {
                m79520I(this.f86265b.f86223r.mo79390a());
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                        Object obj2 = valueReferenceMo79473b.get();
                        if (obj2 == null) {
                            if (!valueReferenceMo79473b.isActive()) {
                                break;
                            }
                            removalCause = RemovalCause.COLLECTED;
                        } else {
                            removalCause = RemovalCause.EXPLICIT;
                        }
                        RemovalCause removalCause2 = removalCause;
                        this.f86268f++;
                        ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry, referenceEntryMo79472a, key, i3, obj2, valueReferenceMo79473b, removalCause2);
                        int i4 = this.f86266c - 1;
                        atomicReferenceArray.set(length, referenceEntryM79534W);
                        this.f86266c = i4;
                        return obj2;
                    }
                }
                return null;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: R */
        boolean m79529R(Object obj, int i3, Object obj2) {
            RemovalCause removalCause;
            lock();
            try {
                m79520I(this.f86265b.f86223r.mo79390a());
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                        Object obj3 = valueReferenceMo79473b.get();
                        if (!this.f86265b.f86213h.m79228d(obj2, obj3)) {
                            if (obj3 != null || !valueReferenceMo79473b.isActive()) {
                                break;
                                break;
                            }
                            removalCause = RemovalCause.COLLECTED;
                        } else {
                            removalCause = RemovalCause.EXPLICIT;
                        }
                        this.f86268f++;
                        ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry, referenceEntryMo79472a, key, i3, obj3, valueReferenceMo79473b, removalCause);
                        int i4 = this.f86266c - 1;
                        atomicReferenceArray.set(length, referenceEntryM79534W);
                        this.f86266c = i4;
                        return removalCause == RemovalCause.EXPLICIT;
                    }
                }
                return false;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: S */
        void m79530S(ReferenceEntry referenceEntry) {
            m79556n(referenceEntry.getKey(), referenceEntry.getHash(), referenceEntry.mo79473b().get(), referenceEntry.mo79473b().mo79467a(), RemovalCause.COLLECTED);
            this.f86276n.remove(referenceEntry);
            this.f86277o.remove(referenceEntry);
        }

        /* JADX INFO: renamed from: T */
        boolean m79531T(ReferenceEntry referenceEntry, int i3, RemovalCause removalCause) {
            AtomicReferenceArray atomicReferenceArray = this.f86270h;
            int length = (atomicReferenceArray.length() - 1) & i3;
            ReferenceEntry referenceEntry2 = (ReferenceEntry) atomicReferenceArray.get(length);
            for (ReferenceEntry referenceEntryMo79472a = referenceEntry2; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                if (referenceEntryMo79472a == referenceEntry) {
                    this.f86268f++;
                    ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry2, referenceEntryMo79472a, referenceEntryMo79472a.getKey(), i3, referenceEntryMo79472a.mo79473b().get(), referenceEntryMo79472a.mo79473b(), removalCause);
                    int i4 = this.f86266c - 1;
                    atomicReferenceArray.set(length, referenceEntryM79534W);
                    this.f86266c = i4;
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: U */
        ReferenceEntry m79532U(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            int i3 = this.f86266c;
            ReferenceEntry referenceEntryMo79472a = referenceEntry2.mo79472a();
            while (referenceEntry != referenceEntry2) {
                ReferenceEntry referenceEntryM79550g = m79550g(referenceEntry, referenceEntryMo79472a);
                if (referenceEntryM79550g != null) {
                    referenceEntryMo79472a = referenceEntryM79550g;
                } else {
                    m79530S(referenceEntry);
                    i3--;
                }
                referenceEntry = referenceEntry.mo79472a();
            }
            this.f86266c = i3;
            return referenceEntryMo79472a;
        }

        /* JADX INFO: renamed from: V */
        boolean m79533V(Object obj, int i3, LoadingValueReference loadingValueReference) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = (atomicReferenceArray.length() - 1) & i3;
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        if (referenceEntryMo79472a.mo79473b() != loadingValueReference) {
                            break;
                        }
                        if (loadingValueReference.isActive()) {
                            referenceEntryMo79472a.mo79476e(loadingValueReference.m79506h());
                        } else {
                            atomicReferenceArray.set(length, m79532U(referenceEntry, referenceEntryMo79472a));
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: W */
        ReferenceEntry m79534W(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2, Object obj, int i3, Object obj2, ValueReference valueReference, RemovalCause removalCause) {
            m79556n(obj, i3, obj2, valueReference.mo79467a(), removalCause);
            this.f86276n.remove(referenceEntry2);
            this.f86277o.remove(referenceEntry2);
            if (!valueReference.isLoading()) {
                return m79532U(referenceEntry, referenceEntry2);
            }
            valueReference.mo79469c(null);
            return referenceEntry;
        }

        /* JADX INFO: renamed from: X */
        Object m79535X(Object obj, int i3, Object obj2) {
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = i3 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null) {
                        if (this.f86265b.f86212g.m79228d(obj, key)) {
                            ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                            Object obj3 = valueReferenceMo79473b.get();
                            if (obj3 != null) {
                                this.f86268f++;
                                m79556n(obj, i3, obj3, valueReferenceMo79473b.mo79467a(), RemovalCause.REPLACED);
                                m79543c0(referenceEntryMo79472a, obj, obj2, jMo79390a);
                                m79557o(referenceEntryMo79472a);
                                return obj3;
                            }
                            if (!valueReferenceMo79473b.isActive()) {
                                break;
                            }
                            this.f86268f++;
                            ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry, referenceEntryMo79472a, key, i3, obj3, valueReferenceMo79473b, RemovalCause.COLLECTED);
                            int i4 = this.f86266c - 1;
                            atomicReferenceArray.set(length, referenceEntryM79534W);
                            this.f86266c = i4;
                            break;
                        }
                    }
                }
                return null;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: Y */
        boolean m79536Y(Object obj, int i3, Object obj2, Object obj3) {
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = i3 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null) {
                        if (this.f86265b.f86212g.m79228d(obj, key)) {
                            ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                            Object obj4 = valueReferenceMo79473b.get();
                            if (obj4 != null) {
                                if (!this.f86265b.f86213h.m79228d(obj2, obj4)) {
                                    m79524M(referenceEntryMo79472a, jMo79390a);
                                    break;
                                }
                                this.f86268f++;
                                m79556n(obj, i3, obj4, valueReferenceMo79473b.mo79467a(), RemovalCause.REPLACED);
                                m79543c0(referenceEntryMo79472a, obj, obj3, jMo79390a);
                                m79557o(referenceEntryMo79472a);
                                return true;
                            }
                            if (!valueReferenceMo79473b.isActive()) {
                                break;
                            }
                            this.f86268f++;
                            ReferenceEntry referenceEntryM79534W = m79534W(referenceEntry, referenceEntryMo79472a, key, i3, obj4, valueReferenceMo79473b, RemovalCause.COLLECTED);
                            int i4 = this.f86266c - 1;
                            atomicReferenceArray.set(length, referenceEntryM79534W);
                            this.f86266c = i4;
                            break;
                        }
                    }
                }
                return false;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: Z */
        void m79537Z(long j3) {
            if (tryLock()) {
                try {
                    m79554k();
                    m79559q(j3);
                    this.f86275m.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m79538a() {
            m79537Z(this.f86265b.f86223r.mo79390a());
            m79539a0();
        }

        /* JADX INFO: renamed from: a0 */
        void m79539a0() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.f86265b.m79464x();
        }

        /* JADX INFO: renamed from: b */
        void m79540b() {
            if (this.f86266c != 0) {
                lock();
                try {
                    m79520I(this.f86265b.f86223r.mo79390a());
                    AtomicReferenceArray atomicReferenceArray = this.f86270h;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        for (ReferenceEntry referenceEntryMo79472a = (ReferenceEntry) atomicReferenceArray.get(i3); referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                            if (referenceEntryMo79472a.mo79473b().isActive()) {
                                Object key = referenceEntryMo79472a.getKey();
                                Object obj = referenceEntryMo79472a.mo79473b().get();
                                m79556n(key, referenceEntryMo79472a.getHash(), obj, referenceEntryMo79472a.mo79473b().mo79467a(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            }
                        }
                    }
                    for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                        atomicReferenceArray.set(i4, null);
                    }
                    m79544d();
                    this.f86276n.clear();
                    this.f86277o.clear();
                    this.f86275m.set(0);
                    this.f86268f++;
                    this.f86266c = 0;
                } finally {
                    unlock();
                    m79519H();
                }
            }
        }

        /* JADX INFO: renamed from: b0 */
        Object m79541b0(ReferenceEntry referenceEntry, Object obj, int i3, Object obj2, long j3, CacheLoader cacheLoader) {
            Object objM79527P;
            return (!this.f86265b.m79444D() || j3 - referenceEntry.mo79477g() <= this.f86265b.f86220o || referenceEntry.mo79473b().isLoading() || (objM79527P = m79527P(obj, i3, cacheLoader, true)) == null) ? obj2 : objM79527P;
        }

        /* JADX INFO: renamed from: c */
        void m79542c() {
            while (this.f86272j.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: c0 */
        void m79543c0(ReferenceEntry referenceEntry, Object obj, Object obj2, long j3) {
            ValueReference valueReferenceMo79473b = referenceEntry.mo79473b();
            int iMo79424a = this.f86265b.f86217l.mo79424a(obj, obj2);
            Preconditions.m79310x(iMo79424a >= 0, "Weights must be non-negative");
            referenceEntry.mo79476e(this.f86265b.f86215j.mo79571c(this, referenceEntry, obj2, iMo79424a));
            m79526O(referenceEntry, iMo79424a, j3);
            valueReferenceMo79473b.mo79469c(obj2);
        }

        /* JADX INFO: renamed from: d */
        void m79544d() {
            if (this.f86265b.m79448K()) {
                m79542c();
            }
            if (this.f86265b.m79449L()) {
                m79546e();
            }
        }

        /* JADX INFO: renamed from: d0 */
        boolean m79545d0(Object obj, int i3, LoadingValueReference loadingValueReference, Object obj2) {
            lock();
            try {
                long jMo79390a = this.f86265b.f86223r.mo79390a();
                m79520I(jMo79390a);
                int i4 = this.f86266c + 1;
                if (i4 > this.f86269g) {
                    m79558p();
                    i4 = this.f86266c + 1;
                }
                int i5 = i4;
                AtomicReferenceArray atomicReferenceArray = this.f86270h;
                int length = i3 & (atomicReferenceArray.length() - 1);
                ReferenceEntry referenceEntry = (ReferenceEntry) atomicReferenceArray.get(length);
                for (ReferenceEntry referenceEntryMo79472a = referenceEntry; referenceEntryMo79472a != null; referenceEntryMo79472a = referenceEntryMo79472a.mo79472a()) {
                    Object key = referenceEntryMo79472a.getKey();
                    if (referenceEntryMo79472a.getHash() == i3 && key != null && this.f86265b.f86212g.m79228d(obj, key)) {
                        ValueReference valueReferenceMo79473b = referenceEntryMo79472a.mo79473b();
                        Object obj3 = valueReferenceMo79473b.get();
                        if (loadingValueReference != valueReferenceMo79473b && (obj3 != null || valueReferenceMo79473b == LocalCache.f86207z)) {
                            m79556n(obj, i3, obj2, 0, RemovalCause.REPLACED);
                            return false;
                        }
                        this.f86268f++;
                        if (loadingValueReference.isActive()) {
                            m79556n(obj, i3, obj3, loadingValueReference.mo79467a(), obj3 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i5--;
                        }
                        m79543c0(referenceEntryMo79472a, obj, obj2, jMo79390a);
                        this.f86266c = i5;
                        m79557o(referenceEntryMo79472a);
                        return true;
                    }
                }
                this.f86268f++;
                ReferenceEntry referenceEntryM79516E = m79516E(obj, i3, referenceEntry);
                m79543c0(referenceEntryM79516E, obj, obj2, jMo79390a);
                atomicReferenceArray.set(length, referenceEntryM79516E);
                this.f86266c = i5;
                m79557o(referenceEntryM79516E);
                return true;
            } finally {
                unlock();
                m79519H();
            }
        }

        /* JADX INFO: renamed from: e */
        void m79546e() {
            while (this.f86273k.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: e0 */
        void m79547e0() {
            if (tryLock()) {
                try {
                    m79554k();
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        boolean m79548f(Object obj, int i3) {
            try {
                if (this.f86266c == 0) {
                    return false;
                }
                ReferenceEntry referenceEntryM79565w = m79565w(obj, i3, this.f86265b.f86223r.mo79390a());
                if (referenceEntryM79565w == null) {
                    return false;
                }
                return referenceEntryM79565w.mo79473b().get() != null;
            } finally {
                m79518G();
            }
        }

        /* JADX INFO: renamed from: f0 */
        void m79549f0(long j3) {
            if (tryLock()) {
                try {
                    m79559q(j3);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: g */
        ReferenceEntry m79550g(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
            if (referenceEntry.getKey() == null) {
                return null;
            }
            ValueReference valueReferenceMo79473b = referenceEntry.mo79473b();
            Object obj = valueReferenceMo79473b.get();
            if (obj == null && valueReferenceMo79473b.isActive()) {
                return null;
            }
            ReferenceEntry referenceEntryMo79495c = this.f86265b.f86224s.mo79495c(this, referenceEntry, referenceEntry2);
            referenceEntryMo79495c.mo79476e(valueReferenceMo79473b.mo79471e(this.f86273k, obj, referenceEntryMo79495c));
            return referenceEntryMo79495c;
        }

        /* JADX INFO: renamed from: g0 */
        Object m79551g0(ReferenceEntry referenceEntry, Object obj, ValueReference valueReference) {
            if (!valueReference.isLoading()) {
                throw new AssertionError();
            }
            Preconditions.m79312z(!Thread.holdsLock(referenceEntry), "Recursive load of: %s", obj);
            try {
                Object objMo79470d = valueReference.mo79470d();
                if (objMo79470d != null) {
                    m79525N(referenceEntry, this.f86265b.f86223r.mo79390a());
                    this.f86278p.mo79398d(1);
                    return objMo79470d;
                }
                String strValueOf = String.valueOf(obj);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
                sb.append("CacheLoader returned null for key ");
                sb.append(strValueOf);
                sb.append(".");
                throw new CacheLoader.InvalidCacheLoadException(sb.toString());
            } catch (Throwable th) {
                this.f86278p.mo79398d(1);
                throw th;
            }
        }

        /* JADX INFO: renamed from: i */
        void m79552i() {
            int i3 = 0;
            do {
                Object objPoll = this.f86272j.poll();
                if (objPoll == null) {
                    return;
                }
                this.f86265b.m79465y((ReferenceEntry) objPoll);
                i3++;
            } while (i3 != 16);
        }

        /* JADX INFO: renamed from: j */
        void m79553j() {
            while (true) {
                ReferenceEntry referenceEntry = (ReferenceEntry) this.f86274l.poll();
                if (referenceEntry == null) {
                    return;
                }
                if (this.f86277o.contains(referenceEntry)) {
                    this.f86277o.add(referenceEntry);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        void m79554k() {
            if (this.f86265b.m79448K()) {
                m79552i();
            }
            if (this.f86265b.m79449L()) {
                m79555m();
            }
        }

        /* JADX INFO: renamed from: m */
        void m79555m() {
            int i3 = 0;
            do {
                Object objPoll = this.f86273k.poll();
                if (objPoll == null) {
                    return;
                }
                this.f86265b.m79466z((ValueReference) objPoll);
                i3++;
            } while (i3 != 16);
        }

        /* JADX INFO: renamed from: n */
        void m79556n(Object obj, int i3, Object obj2, int i4, RemovalCause removalCause) {
            this.f86267d -= (long) i4;
            if (removalCause.mo79584b()) {
                this.f86278p.mo79396b();
            }
            if (this.f86265b.f86221p != LocalCache.f86205A) {
                this.f86265b.f86221p.offer(RemovalNotification.m79585a(obj, obj2, removalCause));
            }
        }

        /* JADX INFO: renamed from: o */
        void m79557o(ReferenceEntry referenceEntry) {
            if (this.f86265b.m79454h()) {
                m79553j();
                if (referenceEntry.mo79473b().mo79467a() > this.f86271i && !m79531T(referenceEntry, referenceEntry.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.f86267d > this.f86271i) {
                    ReferenceEntry referenceEntryM79567y = m79567y();
                    if (!m79531T(referenceEntryM79567y, referenceEntryM79567y.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: p */
        void m79558p() {
            AtomicReferenceArray atomicReferenceArray = this.f86270h;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i3 = this.f86266c;
            AtomicReferenceArray atomicReferenceArrayM79517F = m79517F(length << 1);
            this.f86269g = (atomicReferenceArrayM79517F.length() * 3) / 4;
            int length2 = atomicReferenceArrayM79517F.length() - 1;
            for (int i4 = 0; i4 < length; i4++) {
                ReferenceEntry referenceEntryMo79472a = (ReferenceEntry) atomicReferenceArray.get(i4);
                if (referenceEntryMo79472a != null) {
                    ReferenceEntry referenceEntryMo79472a2 = referenceEntryMo79472a.mo79472a();
                    int hash = referenceEntryMo79472a.getHash() & length2;
                    if (referenceEntryMo79472a2 == null) {
                        atomicReferenceArrayM79517F.set(hash, referenceEntryMo79472a);
                    } else {
                        ReferenceEntry referenceEntry = referenceEntryMo79472a;
                        while (referenceEntryMo79472a2 != null) {
                            int hash2 = referenceEntryMo79472a2.getHash() & length2;
                            if (hash2 != hash) {
                                referenceEntry = referenceEntryMo79472a2;
                                hash = hash2;
                            }
                            referenceEntryMo79472a2 = referenceEntryMo79472a2.mo79472a();
                        }
                        atomicReferenceArrayM79517F.set(hash, referenceEntry);
                        while (referenceEntryMo79472a != referenceEntry) {
                            int hash3 = referenceEntryMo79472a.getHash() & length2;
                            ReferenceEntry referenceEntryM79550g = m79550g(referenceEntryMo79472a, (ReferenceEntry) atomicReferenceArrayM79517F.get(hash3));
                            if (referenceEntryM79550g != null) {
                                atomicReferenceArrayM79517F.set(hash3, referenceEntryM79550g);
                            } else {
                                m79530S(referenceEntryMo79472a);
                                i3--;
                            }
                            referenceEntryMo79472a = referenceEntryMo79472a.mo79472a();
                        }
                    }
                }
            }
            this.f86270h = atomicReferenceArrayM79517F;
            this.f86266c = i3;
        }

        /* JADX INFO: renamed from: q */
        void m79559q(long j3) {
            ReferenceEntry referenceEntry;
            ReferenceEntry referenceEntry2;
            m79553j();
            do {
                referenceEntry = (ReferenceEntry) this.f86276n.peek();
                if (referenceEntry == null || !this.f86265b.m79461p(referenceEntry, j3)) {
                    do {
                        referenceEntry2 = (ReferenceEntry) this.f86277o.peek();
                        if (referenceEntry2 == null || !this.f86265b.m79461p(referenceEntry2, j3)) {
                            return;
                        }
                    } while (m79531T(referenceEntry2, referenceEntry2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (m79531T(referenceEntry, referenceEntry.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: r */
        Object m79560r(Object obj, int i3) {
            try {
                if (this.f86266c != 0) {
                    long jMo79390a = this.f86265b.f86223r.mo79390a();
                    ReferenceEntry referenceEntryM79565w = m79565w(obj, i3, jMo79390a);
                    if (referenceEntryM79565w == null) {
                        return null;
                    }
                    Object obj2 = referenceEntryM79565w.mo79473b().get();
                    if (obj2 != null) {
                        m79525N(referenceEntryM79565w, jMo79390a);
                        return m79541b0(referenceEntryM79565w, referenceEntryM79565w.getKey(), i3, obj2, jMo79390a, this.f86265b.f86226u);
                    }
                    m79547e0();
                }
                return null;
            } finally {
                m79518G();
            }
        }

        /* JADX INFO: renamed from: s */
        Object m79561s(Object obj, int i3, CacheLoader cacheLoader) {
            ReferenceEntry referenceEntryM79563u;
            Preconditions.m79303q(obj);
            Preconditions.m79303q(cacheLoader);
            try {
                try {
                    if (this.f86266c != 0 && (referenceEntryM79563u = m79563u(obj, i3)) != null) {
                        long jMo79390a = this.f86265b.f86223r.mo79390a();
                        Object objM79566x = m79566x(referenceEntryM79563u, jMo79390a);
                        if (objM79566x != null) {
                            m79525N(referenceEntryM79563u, jMo79390a);
                            this.f86278p.mo79395a(1);
                            Object objM79541b0 = m79541b0(referenceEntryM79563u, obj, i3, objM79566x, jMo79390a, cacheLoader);
                            m79518G();
                            return objM79541b0;
                        }
                        ValueReference valueReferenceMo79473b = referenceEntryM79563u.mo79473b();
                        if (valueReferenceMo79473b.isLoading()) {
                            Object objM79551g0 = m79551g0(referenceEntryM79563u, obj, valueReferenceMo79473b);
                            m79518G();
                            return objM79551g0;
                        }
                    }
                    Object objM79515D = m79515D(obj, i3, cacheLoader);
                    m79518G();
                    return objM79515D;
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw e3;
                }
            } catch (Throwable th) {
                m79518G();
                throw th;
            }
        }

        /* JADX INFO: renamed from: t */
        Object m79562t(Object obj, int i3, LoadingValueReference loadingValueReference, ListenableFuture listenableFuture) throws Throwable {
            Object objM82233a;
            try {
                objM82233a = Uninterruptibles.m82233a(listenableFuture);
                try {
                    if (objM82233a != null) {
                        this.f86278p.mo79397c(loadingValueReference.m79505f());
                        m79545d0(obj, i3, loadingValueReference, objM82233a);
                        return objM82233a;
                    }
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
                    sb.append("CacheLoader returned null for key ");
                    sb.append(strValueOf);
                    sb.append(".");
                    throw new CacheLoader.InvalidCacheLoadException(sb.toString());
                } catch (Throwable th) {
                    th = th;
                    if (objM82233a == null) {
                        this.f86278p.mo79399e(loadingValueReference.m79505f());
                        m79533V(obj, i3, loadingValueReference);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                objM82233a = null;
            }
        }

        /* JADX INFO: renamed from: u */
        ReferenceEntry m79563u(Object obj, int i3) {
            for (ReferenceEntry referenceEntryM79564v = m79564v(i3); referenceEntryM79564v != null; referenceEntryM79564v = referenceEntryM79564v.mo79472a()) {
                if (referenceEntryM79564v.getHash() == i3) {
                    Object key = referenceEntryM79564v.getKey();
                    if (key == null) {
                        m79547e0();
                    } else if (this.f86265b.f86212g.m79228d(obj, key)) {
                        return referenceEntryM79564v;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: v */
        ReferenceEntry m79564v(int i3) {
            AtomicReferenceArray atomicReferenceArray = this.f86270h;
            return (ReferenceEntry) atomicReferenceArray.get(i3 & (atomicReferenceArray.length() - 1));
        }

        /* JADX INFO: renamed from: w */
        ReferenceEntry m79565w(Object obj, int i3, long j3) {
            ReferenceEntry referenceEntryM79563u = m79563u(obj, i3);
            if (referenceEntryM79563u == null) {
                return null;
            }
            if (!this.f86265b.m79461p(referenceEntryM79563u, j3)) {
                return referenceEntryM79563u;
            }
            m79549f0(j3);
            return null;
        }

        /* JADX INFO: renamed from: x */
        Object m79566x(ReferenceEntry referenceEntry, long j3) {
            if (referenceEntry.getKey() == null) {
                m79547e0();
                return null;
            }
            Object obj = referenceEntry.mo79473b().get();
            if (obj == null) {
                m79547e0();
                return null;
            }
            if (!this.f86265b.m79461p(referenceEntry, j3)) {
                return obj;
            }
            m79549f0(j3);
            return null;
        }

        /* JADX INFO: renamed from: y */
        ReferenceEntry m79567y() {
            for (ReferenceEntry referenceEntry : this.f86277o) {
                if (referenceEntry.mo79473b().mo79467a() > 0) {
                    return referenceEntry;
                }
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: z */
        void m79568z(AtomicReferenceArray atomicReferenceArray) {
            this.f86269g = (atomicReferenceArray.length() * 3) / 4;
            if (!this.f86265b.m79453f()) {
                int i3 = this.f86269g;
                if (i3 == this.f86271i) {
                    this.f86269g = i3 + 1;
                }
            }
            this.f86270h = atomicReferenceArray;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class SoftValueReference<K, V> extends SoftReference<V> implements ValueReference<K, V> {

        /* JADX INFO: renamed from: b */
        final ReferenceEntry f86284b;

        SoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.f86284b = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: b */
        public ReferenceEntry mo79468b() {
            return this.f86284b;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: c */
        public void mo79469c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: d */
        public Object mo79470d() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new SoftValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: b */
            Equivalence mo79570b() {
                return Equivalence.m79224c();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: c */
            ValueReference mo79571c(Segment segment, ReferenceEntry referenceEntry, Object obj, int i3) {
                return i3 == 1 ? new StrongValueReference(obj) : new WeightedStrongValueReference(obj, i3);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: b */
            Equivalence mo79570b() {
                return Equivalence.m79225f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: c */
            ValueReference mo79571c(Segment segment, ReferenceEntry referenceEntry, Object obj, int i3) {
                return i3 == 1 ? new SoftValueReference(segment.f86273k, obj, referenceEntry) : new WeightedSoftValueReference(segment.f86273k, obj, referenceEntry, i3);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: b */
            Equivalence mo79570b() {
                return Equivalence.m79225f();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            /* JADX INFO: renamed from: c */
            ValueReference mo79571c(Segment segment, ReferenceEntry referenceEntry, Object obj, int i3) {
                return i3 == 1 ? new WeakValueReference(segment.f86273k, obj, referenceEntry) : new WeightedWeakValueReference(segment.f86273k, obj, referenceEntry, i3);
            }
        };

        /* JADX INFO: renamed from: b */
        abstract Equivalence mo79570b();

        /* JADX INFO: renamed from: c */
        abstract ValueReference mo79571c(Segment segment, ReferenceEntry referenceEntry, Object obj, int i3);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class StrongAccessEntry<K, V> extends StrongEntry<K, V> {

        /* JADX INFO: renamed from: g */
        volatile long f86289g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86290h;

        /* JADX INFO: renamed from: i */
        ReferenceEntry f86291i;

        StrongAccessEntry(Object obj, int i3, ReferenceEntry referenceEntry) {
            super(obj, i3, referenceEntry);
            this.f86289g = Long.MAX_VALUE;
            this.f86290h = LocalCache.m79438t();
            this.f86291i = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            this.f86291i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            this.f86289g = j3;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            return this.f86291i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            return this.f86290h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            return this.f86289g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            this.f86290h = referenceEntry;
        }
    }

    static final class StrongAccessWriteEntry<K, V> extends StrongEntry<K, V> {

        /* JADX INFO: renamed from: g */
        volatile long f86292g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86293h;

        /* JADX INFO: renamed from: i */
        ReferenceEntry f86294i;

        /* JADX INFO: renamed from: j */
        volatile long f86295j;

        /* JADX INFO: renamed from: k */
        ReferenceEntry f86296k;

        /* JADX INFO: renamed from: l */
        ReferenceEntry f86297l;

        StrongAccessWriteEntry(Object obj, int i3, ReferenceEntry referenceEntry) {
            super(obj, i3, referenceEntry);
            this.f86292g = Long.MAX_VALUE;
            this.f86293h = LocalCache.m79438t();
            this.f86294i = LocalCache.m79438t();
            this.f86295j = Long.MAX_VALUE;
            this.f86296k = LocalCache.m79438t();
            this.f86297l = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            this.f86294i = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            return this.f86297l;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            return this.f86295j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            this.f86292g = j3;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            this.f86295j = j3;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            return this.f86294i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            return this.f86296k;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            return this.f86293h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            return this.f86292g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            this.f86293h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            this.f86296k = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            this.f86297l = referenceEntry;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class StrongEntry<K, V> extends AbstractReferenceEntry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86298b;

        /* JADX INFO: renamed from: c */
        final int f86299c;

        /* JADX INFO: renamed from: d */
        final ReferenceEntry f86300d;

        /* JADX INFO: renamed from: f */
        volatile ValueReference f86301f = LocalCache.m79433H();

        StrongEntry(Object obj, int i3, ReferenceEntry referenceEntry) {
            this.f86298b = obj;
            this.f86299c = i3;
            this.f86300d = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: a */
        public ReferenceEntry mo79472a() {
            return this.f86300d;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: b */
        public ValueReference mo79473b() {
            return this.f86301f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: e */
        public void mo79476e(ValueReference valueReference) {
            this.f86301f = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.f86299c;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return this.f86298b;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class StrongValueReference<K, V> implements ValueReference<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86302b;

        StrongValueReference(Object obj) {
            this.f86302b = obj;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: b */
        public ReferenceEntry mo79468b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: c */
        public void mo79469c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: d */
        public Object mo79470d() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public Object get() {
            return this.f86302b;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class StrongWriteEntry<K, V> extends StrongEntry<K, V> {

        /* JADX INFO: renamed from: g */
        volatile long f86303g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86304h;

        /* JADX INFO: renamed from: i */
        ReferenceEntry f86305i;

        StrongWriteEntry(Object obj, int i3, ReferenceEntry referenceEntry) {
            super(obj, i3, referenceEntry);
            this.f86303g = Long.MAX_VALUE;
            this.f86304h = LocalCache.m79438t();
            this.f86305i = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            return this.f86305i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            return this.f86303g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            this.f86303g = j3;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            return this.f86304h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            this.f86304h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            this.f86305i = referenceEntry;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    final class ValueIterator extends LocalCache<K, V>.HashIterator<V> {
        ValueIterator(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m79501c().getValue();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    interface ValueReference<K, V> {
        /* JADX INFO: renamed from: a */
        int mo79467a();

        /* JADX INFO: renamed from: b */
        ReferenceEntry mo79468b();

        /* JADX INFO: renamed from: c */
        void mo79469c(Object obj);

        /* JADX INFO: renamed from: d */
        Object mo79470d();

        /* JADX INFO: renamed from: e */
        ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry);

        Object get();

        boolean isActive();

        boolean isLoading();
    }

    /* JADX INFO: loaded from: classes13.dex */
    final class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.m79432G(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return LocalCache.m79432G(this).toArray(objArr);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WeakAccessEntry<K, V> extends WeakEntry<K, V> {

        /* JADX INFO: renamed from: f */
        volatile long f86307f;

        /* JADX INFO: renamed from: g */
        ReferenceEntry f86308g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86309h;

        WeakAccessEntry(ReferenceQueue referenceQueue, Object obj, int i3, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i3, referenceEntry);
            this.f86307f = Long.MAX_VALUE;
            this.f86308g = LocalCache.m79438t();
            this.f86309h = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            this.f86309h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            this.f86307f = j3;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            return this.f86309h;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            return this.f86308g;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            return this.f86307f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            this.f86308g = referenceEntry;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class WeakAccessWriteEntry<K, V> extends WeakEntry<K, V> {

        /* JADX INFO: renamed from: f */
        volatile long f86310f;

        /* JADX INFO: renamed from: g */
        ReferenceEntry f86311g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86312h;

        /* JADX INFO: renamed from: i */
        volatile long f86313i;

        /* JADX INFO: renamed from: j */
        ReferenceEntry f86314j;

        /* JADX INFO: renamed from: k */
        ReferenceEntry f86315k;

        WeakAccessWriteEntry(ReferenceQueue referenceQueue, Object obj, int i3, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i3, referenceEntry);
            this.f86310f = Long.MAX_VALUE;
            this.f86311g = LocalCache.m79438t();
            this.f86312h = LocalCache.m79438t();
            this.f86313i = Long.MAX_VALUE;
            this.f86314j = LocalCache.m79438t();
            this.f86315k = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            this.f86312h = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            return this.f86315k;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            return this.f86313i;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            this.f86310f = j3;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            this.f86313i = j3;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            return this.f86312h;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            return this.f86314j;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            return this.f86311g;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            return this.f86310f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            this.f86311g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            this.f86314j = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            this.f86315k = referenceEntry;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class WeakEntry<K, V> extends WeakReference<K> implements ReferenceEntry<K, V> {

        /* JADX INFO: renamed from: b */
        final int f86316b;

        /* JADX INFO: renamed from: c */
        final ReferenceEntry f86317c;

        /* JADX INFO: renamed from: d */
        volatile ValueReference f86318d;

        WeakEntry(ReferenceQueue referenceQueue, Object obj, int i3, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.f86318d = LocalCache.m79433H();
            this.f86316b = i3;
            this.f86317c = referenceEntry;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: a */
        public ReferenceEntry mo79472a() {
            return this.f86317c;
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: b */
        public ValueReference mo79473b() {
            return this.f86318d;
        }

        /* JADX INFO: renamed from: c */
        public void mo79474c(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: e */
        public void mo79476e(ValueReference valueReference) {
            this.f86318d = valueReference;
        }

        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.f86316b;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public Object getKey() {
            return get();
        }

        /* JADX INFO: renamed from: i */
        public void mo79478i(long j3) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: k */
        public ReferenceEntry mo79480k() {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: n */
        public ReferenceEntry mo79482n() {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: p */
        public long mo79483p() {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: q */
        public void mo79484q(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class WeakValueReference<K, V> extends WeakReference<V> implements ValueReference<K, V> {

        /* JADX INFO: renamed from: b */
        final ReferenceEntry f86319b;

        WeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            super(obj, referenceQueue);
            this.f86319b = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: b */
        public ReferenceEntry mo79468b() {
            return this.f86319b;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: c */
        public void mo79469c(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: d */
        public Object mo79470d() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeakValueReference(referenceQueue, obj, referenceEntry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class WeakWriteEntry<K, V> extends WeakEntry<K, V> {

        /* JADX INFO: renamed from: f */
        volatile long f86320f;

        /* JADX INFO: renamed from: g */
        ReferenceEntry f86321g;

        /* JADX INFO: renamed from: h */
        ReferenceEntry f86322h;

        WeakWriteEntry(ReferenceQueue referenceQueue, Object obj, int i3, ReferenceEntry referenceEntry) {
            super(referenceQueue, obj, i3, referenceEntry);
            this.f86320f = Long.MAX_VALUE;
            this.f86321g = LocalCache.m79438t();
            this.f86322h = LocalCache.m79438t();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: d */
        public ReferenceEntry mo79475d() {
            return this.f86322h;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: g */
        public long mo79477g() {
            return this.f86320f;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: j */
        public void mo79479j(long j3) {
            this.f86320f = j3;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: m */
        public ReferenceEntry mo79481m() {
            return this.f86321g;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: r */
        public void mo79485r(ReferenceEntry referenceEntry) {
            this.f86321g = referenceEntry;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        /* JADX INFO: renamed from: s */
        public void mo79486s(ReferenceEntry referenceEntry) {
            this.f86322h = referenceEntry;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class WeightedSoftValueReference<K, V> extends SoftValueReference<K, V> {

        /* JADX INFO: renamed from: c */
        final int f86323c;

        WeightedSoftValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry, int i3) {
            super(referenceQueue, obj, referenceEntry);
            this.f86323c = i3;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return this.f86323c;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedSoftValueReference(referenceQueue, obj, referenceEntry, this.f86323c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class WeightedStrongValueReference<K, V> extends StrongValueReference<K, V> {

        /* JADX INFO: renamed from: c */
        final int f86324c;

        WeightedStrongValueReference(Object obj, int i3) {
            super(obj);
            this.f86324c = i3;
        }

        @Override // com.google.common.cache.LocalCache.StrongValueReference, com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return this.f86324c;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class WeightedWeakValueReference<K, V> extends WeakValueReference<K, V> {

        /* JADX INFO: renamed from: c */
        final int f86325c;

        WeightedWeakValueReference(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry, int i3) {
            super(referenceQueue, obj, referenceEntry);
            this.f86325c = i3;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: a */
        public int mo79467a() {
            return this.f86325c;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        /* JADX INFO: renamed from: e */
        public ValueReference mo79471e(ReferenceQueue referenceQueue, Object obj, ReferenceEntry referenceEntry) {
            return new WeightedWeakValueReference(referenceQueue, obj, referenceEntry, this.f86325c);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WriteQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {

        /* JADX INFO: renamed from: b */
        final ReferenceEntry f86326b = new AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.WriteQueue.1

            /* JADX INFO: renamed from: b */
            ReferenceEntry f86327b = this;

            /* JADX INFO: renamed from: c */
            ReferenceEntry f86328c = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: d */
            public ReferenceEntry mo79475d() {
                return this.f86328c;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: g */
            public long mo79477g() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: j */
            public void mo79479j(long j3) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: m */
            public ReferenceEntry mo79481m() {
                return this.f86327b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: r */
            public void mo79485r(ReferenceEntry referenceEntry) {
                this.f86327b = referenceEntry;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            /* JADX INFO: renamed from: s */
            public void mo79486s(ReferenceEntry referenceEntry) {
                this.f86328c = referenceEntry;
            }
        };

        WriteQueue() {
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(ReferenceEntry referenceEntry) {
            LocalCache.m79436c(referenceEntry.mo79475d(), referenceEntry.mo79481m());
            LocalCache.m79436c(this.f86326b.mo79475d(), referenceEntry);
            LocalCache.m79436c(referenceEntry, this.f86326b);
            return true;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry peek() {
            ReferenceEntry referenceEntryMo79481m = this.f86326b.mo79481m();
            if (referenceEntryMo79481m == this.f86326b) {
                return null;
            }
            return referenceEntryMo79481m;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ReferenceEntry referenceEntryMo79481m = this.f86326b.mo79481m();
            while (true) {
                ReferenceEntry referenceEntry = this.f86326b;
                if (referenceEntryMo79481m == referenceEntry) {
                    referenceEntry.mo79485r(referenceEntry);
                    ReferenceEntry referenceEntry2 = this.f86326b;
                    referenceEntry2.mo79486s(referenceEntry2);
                    return;
                } else {
                    ReferenceEntry referenceEntryMo79481m2 = referenceEntryMo79481m.mo79481m();
                    LocalCache.m79440w(referenceEntryMo79481m);
                    referenceEntryMo79481m = referenceEntryMo79481m2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((ReferenceEntry) obj).mo79481m() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReferenceEntry poll() {
            ReferenceEntry referenceEntryMo79481m = this.f86326b.mo79481m();
            if (referenceEntryMo79481m == this.f86326b) {
                return null;
            }
            remove(referenceEntryMo79481m);
            return referenceEntryMo79481m;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f86326b.mo79481m() == this.f86326b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new AbstractSequentialIterator<ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.WriteQueue.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractSequentialIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public ReferenceEntry mo79490a(ReferenceEntry referenceEntry) {
                    ReferenceEntry referenceEntryMo79481m = referenceEntry.mo79481m();
                    if (referenceEntryMo79481m == WriteQueue.this.f86326b) {
                        return null;
                    }
                    return referenceEntryMo79481m;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            ReferenceEntry referenceEntry = (ReferenceEntry) obj;
            ReferenceEntry referenceEntryMo79475d = referenceEntry.mo79475d();
            ReferenceEntry referenceEntryMo79481m = referenceEntry.mo79481m();
            LocalCache.m79436c(referenceEntryMo79475d, referenceEntryMo79481m);
            LocalCache.m79440w(referenceEntry);
            return referenceEntryMo79481m != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i3 = 0;
            for (ReferenceEntry referenceEntryMo79481m = this.f86326b.mo79481m(); referenceEntryMo79481m != this.f86326b; referenceEntryMo79481m = referenceEntryMo79481m.mo79481m()) {
                i3++;
            }
            return i3;
        }
    }

    final class WriteThroughEntry implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86330b;

        /* JADX INFO: renamed from: c */
        Object f86331c;

        WriteThroughEntry(Object obj, Object obj2) {
            this.f86330b = obj;
            this.f86331c = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f86330b.equals(entry.getKey()) && this.f86331c.equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f86330b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f86331c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f86330b.hashCode() ^ this.f86331c.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = LocalCache.this.put(this.f86330b, obj);
            this.f86331c = obj;
            return objPut;
        }

        public String toString() {
            String strValueOf = String.valueOf(getKey());
            String strValueOf2 = String.valueOf(getValue());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(C14170v8.i.f104242b);
            sb.append(strValueOf2);
            return sb.toString();
        }
    }

    LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        this.f86211f = Math.min(cacheBuilder.m79404c(), 65536);
        Strength strengthM79409h = cacheBuilder.m79409h();
        this.f86214i = strengthM79409h;
        this.f86215j = cacheBuilder.m79416o();
        this.f86212g = cacheBuilder.m79408g();
        this.f86213h = cacheBuilder.m79415n();
        long jM79410i = cacheBuilder.m79410i();
        this.f86216k = jM79410i;
        this.f86217l = cacheBuilder.m79417p();
        this.f86218m = cacheBuilder.m79405d();
        this.f86219n = cacheBuilder.m79406e();
        this.f86220o = cacheBuilder.m79411j();
        RemovalListener removalListenerM79412k = cacheBuilder.m79412k();
        this.f86222q = removalListenerM79412k;
        this.f86221p = removalListenerM79412k == CacheBuilder.NullListener.INSTANCE ? m79437g() : new ConcurrentLinkedQueue();
        this.f86223r = cacheBuilder.m79414m(m79442B());
        this.f86224s = EntryFactory.m79493e(strengthM79409h, m79446I(), m79450M());
        this.f86225t = (AbstractCache.StatsCounter) cacheBuilder.m79413l().get();
        this.f86226u = cacheLoader;
        int iMin = Math.min(cacheBuilder.m79407f(), 1073741824);
        if (m79454h() && !m79453f()) {
            iMin = (int) Math.min(iMin, jM79410i);
        }
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.f86211f && (!m79454h() || i5 * 20 <= this.f86216k)) {
            i6++;
            i5 <<= 1;
        }
        this.f86209c = 32 - i6;
        this.f86208b = i5 - 1;
        this.f86210d = m79463r(i5);
        int i7 = iMin / i5;
        while (i4 < (i7 * i5 < iMin ? i7 + 1 : i7)) {
            i4 <<= 1;
        }
        if (m79454h()) {
            long j3 = this.f86216k;
            long j4 = i5;
            long j5 = (j3 / j4) + 1;
            long j6 = j3 % j4;
            while (true) {
                Segment[] segmentArr = this.f86210d;
                if (i3 >= segmentArr.length) {
                    return;
                }
                if (i3 == j6) {
                    j5--;
                }
                segmentArr[i3] = m79452d(i4, j5, (AbstractCache.StatsCounter) cacheBuilder.m79413l().get());
                i3++;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.f86210d;
                if (i3 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i3] = m79452d(i4, -1L, (AbstractCache.StatsCounter) cacheBuilder.m79413l().get());
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    static int m79431E(int i3) {
        int i4 = i3 + ((i3 << 15) ^ (-12931));
        int i5 = i4 ^ (i4 >>> 10);
        int i6 = i5 + (i5 << 3);
        int i7 = i6 ^ (i6 >>> 6);
        int i8 = i7 + (i7 << 2) + (i7 << 14);
        return i8 ^ (i8 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static ArrayList m79432G(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterators.m80423a(arrayList, collection.iterator());
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    static ValueReference m79433H() {
        return f86207z;
    }

    /* JADX INFO: renamed from: b */
    static void m79435b(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
        referenceEntry.mo79484q(referenceEntry2);
        referenceEntry2.mo79474c(referenceEntry);
    }

    /* JADX INFO: renamed from: c */
    static void m79436c(ReferenceEntry referenceEntry, ReferenceEntry referenceEntry2) {
        referenceEntry.mo79485r(referenceEntry2);
        referenceEntry2.mo79486s(referenceEntry);
    }

    /* JADX INFO: renamed from: g */
    static Queue m79437g() {
        return f86205A;
    }

    /* JADX INFO: renamed from: t */
    static ReferenceEntry m79438t() {
        return NullEntry.INSTANCE;
    }

    /* JADX INFO: renamed from: u */
    static void m79439u(ReferenceEntry referenceEntry) {
        ReferenceEntry referenceEntryM79438t = m79438t();
        referenceEntry.mo79484q(referenceEntryM79438t);
        referenceEntry.mo79474c(referenceEntryM79438t);
    }

    /* JADX INFO: renamed from: w */
    static void m79440w(ReferenceEntry referenceEntry) {
        ReferenceEntry referenceEntryM79438t = m79438t();
        referenceEntry.mo79485r(referenceEntryM79438t);
        referenceEntry.mo79486s(referenceEntryM79438t);
    }

    /* JADX INFO: renamed from: A */
    boolean m79441A() {
        return m79455i();
    }

    /* JADX INFO: renamed from: B */
    boolean m79442B() {
        return m79443C() || m79441A();
    }

    /* JADX INFO: renamed from: C */
    boolean m79443C() {
        return m79456j() || m79444D();
    }

    /* JADX INFO: renamed from: D */
    boolean m79444D() {
        return this.f86220o > 0;
    }

    /* JADX INFO: renamed from: F */
    Segment m79445F(int i3) {
        return this.f86210d[(i3 >>> this.f86209c) & this.f86208b];
    }

    /* JADX INFO: renamed from: I */
    boolean m79446I() {
        return m79447J() || m79441A();
    }

    /* JADX INFO: renamed from: J */
    boolean m79447J() {
        return m79455i() || m79454h();
    }

    /* JADX INFO: renamed from: K */
    boolean m79448K() {
        return this.f86214i != Strength.STRONG;
    }

    /* JADX INFO: renamed from: L */
    boolean m79449L() {
        return this.f86215j != Strength.STRONG;
    }

    /* JADX INFO: renamed from: M */
    boolean m79450M() {
        return m79451N() || m79443C();
    }

    /* JADX INFO: renamed from: N */
    boolean m79451N() {
        return m79456j();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment segment : this.f86210d) {
            segment.m79540b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79548f(obj, iM79460o);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        long jMo79390a = this.f86223r.mo79390a();
        Segment[] segmentArr = this.f86210d;
        long j3 = -1;
        int i3 = 0;
        while (i3 < 3) {
            int length = segmentArr.length;
            long j4 = 0;
            int i4 = 0;
            while (i4 < length) {
                Segment segment = segmentArr[i4];
                int i5 = segment.f86266c;
                AtomicReferenceArray atomicReferenceArray = segment.f86270h;
                for (int i6 = 0; i6 < atomicReferenceArray.length(); i6++) {
                    ReferenceEntry referenceEntryMo79472a = (ReferenceEntry) atomicReferenceArray.get(i6);
                    while (referenceEntryMo79472a != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object objM79566x = segment.m79566x(referenceEntryMo79472a, jMo79390a);
                        long j5 = jMo79390a;
                        if (objM79566x != null && this.f86213h.m79228d(obj, objM79566x)) {
                            return true;
                        }
                        referenceEntryMo79472a = referenceEntryMo79472a.mo79472a();
                        segmentArr = segmentArr2;
                        jMo79390a = j5;
                    }
                }
                j4 += (long) segment.f86268f;
                i4++;
                jMo79390a = jMo79390a;
            }
            long j6 = jMo79390a;
            Segment[] segmentArr3 = segmentArr;
            if (j4 == j3) {
                return false;
            }
            i3++;
            j3 = j4;
            segmentArr = segmentArr3;
            jMo79390a = j6;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    Segment m79452d(int i3, long j3, AbstractCache.StatsCounter statsCounter) {
        return new Segment(this, i3, j3, statsCounter);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f86229x;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f86229x = entrySet;
        return entrySet;
    }

    /* JADX INFO: renamed from: f */
    boolean m79453f() {
        return this.f86217l != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79560r(obj, iM79460o);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    /* JADX INFO: renamed from: h */
    boolean m79454h() {
        return this.f86216k >= 0;
    }

    /* JADX INFO: renamed from: i */
    boolean m79455i() {
        return this.f86218m > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.f86210d;
        long j3 = 0;
        for (int i3 = 0; i3 < segmentArr.length; i3++) {
            if (segmentArr[i3].f86266c != 0) {
                return false;
            }
            j3 += (long) segmentArr[i3].f86268f;
        }
        if (j3 == 0) {
            return true;
        }
        for (int i4 = 0; i4 < segmentArr.length; i4++) {
            if (segmentArr[i4].f86266c != 0) {
                return false;
            }
            j3 -= (long) segmentArr[i4].f86268f;
        }
        return j3 == 0;
    }

    /* JADX INFO: renamed from: j */
    boolean m79456j() {
        return this.f86219n > 0;
    }

    /* JADX INFO: renamed from: k */
    Object m79457k(Object obj, CacheLoader cacheLoader) {
        int iM79460o = m79460o(Preconditions.m79303q(obj));
        return m79445F(iM79460o).m79561s(obj, iM79460o, cacheLoader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f86227v;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f86227v = keySet;
        return keySet;
    }

    /* JADX INFO: renamed from: l */
    Object m79458l(ReferenceEntry referenceEntry, long j3) {
        Object obj;
        if (referenceEntry.getKey() == null || (obj = referenceEntry.mo79473b().get()) == null || m79461p(referenceEntry, j3)) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: m */
    Object m79459m(Object obj) {
        return m79457k(obj, this.f86226u);
    }

    /* JADX INFO: renamed from: o */
    int m79460o(Object obj) {
        return m79431E(this.f86212g.m79229e(obj));
    }

    /* JADX INFO: renamed from: p */
    boolean m79461p(ReferenceEntry referenceEntry, long j3) {
        Preconditions.m79303q(referenceEntry);
        if (!m79455i() || j3 - referenceEntry.mo79483p() < this.f86218m) {
            return m79456j() && j3 - referenceEntry.mo79477g() >= this.f86219n;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79521J(obj, iM79460o, obj2, false);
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
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79521J(obj, iM79460o, obj2, true);
    }

    /* JADX INFO: renamed from: q */
    long m79462q() {
        long jMax = 0;
        for (Segment segment : this.f86210d) {
            jMax += (long) Math.max(0, segment.f86266c);
        }
        return jMax;
    }

    /* JADX INFO: renamed from: r */
    final Segment[] m79463r(int i3) {
        return new Segment[i3];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79528Q(obj, iM79460o);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79529R(obj, iM79460o, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79535X(obj, iM79460o, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj3);
        if (obj2 == null) {
            return false;
        }
        int iM79460o = m79460o(obj);
        return m79445F(iM79460o).m79536Y(obj, iM79460o, obj2, obj3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.m81719m(m79462q());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f86228w;
        if (collection != null) {
            return collection;
        }
        Values values = new Values();
        this.f86228w = values;
        return values;
    }

    /* JADX INFO: renamed from: x */
    void m79464x() {
        while (true) {
            RemovalNotification removalNotification = (RemovalNotification) this.f86221p.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                this.f86222q.mo79422a(removalNotification);
            } catch (Throwable th) {
                f86206y.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    void m79465y(ReferenceEntry referenceEntry) {
        int hash = referenceEntry.getHash();
        m79445F(hash).m79522K(referenceEntry, hash);
    }

    /* JADX INFO: renamed from: z */
    void m79466z(ValueReference valueReference) {
        ReferenceEntry referenceEntryMo79468b = valueReference.mo79468b();
        int hash = referenceEntryMo79468b.getHash();
        m79445F(hash).m79523L(referenceEntryMo79468b.getKey(), hash, valueReference);
    }
}
