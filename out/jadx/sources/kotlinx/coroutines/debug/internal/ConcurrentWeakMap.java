package kotlinx.coroutines.debug.internal;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.pool.AbstractC24756a;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0003'()B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001dR&\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001f0\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u000b\u0010#\u001a\u00020\"8\u0002X\u0082\u0004R!\u0010&\u001a\u0018\u0012\u0014\u0012\u00120%R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000$8\u0002X\u0082\u0004¨\u0006*"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "K", "V", "Lkotlin/collections/AbstractMutableMap;", "", "weakRefQueue", "<init>", "(Z)V", "", "o", "()V", C14170v8.h.f104159W, "value", "r", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "remove", "clear", "Ljava/lang/ref/ReferenceQueue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/ref/ReferenceQueue;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "size", "", "()Ljava/util/Set;", "keys", "", "a", "entries", "Lkotlinx/atomicfu/AtomicInt;", "_size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "core", "Core", "Entry", "KeyValueSet", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConcurrentWeakMap<K, V> extends AbstractMutableMap<K, V> {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f181192c = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f181193d = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReferenceQueue weakRefQueue;
    private volatile /* synthetic */ Object core$volatile;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00120\u0000R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00020\u001b\"\u0004\b\u0002\u0010\u00182\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u000b\u0010%\u001a\u00020$8\u0002X\u0082\u0004R\u0019\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00110&8\u0002X\u0082\u0004R\u0013\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&8\u0002X\u0082\u0004¨\u0006*"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "", "", "allocated", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;I)V", "hash", "h", "(I)I", "index", "", "m", "(I)V", C14170v8.h.f104159W, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "Lkotlinx/coroutines/debug/internal/HashedWeakRef;", "weakKey0", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/debug/internal/HashedWeakRef;)Ljava/lang/Object;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "l", "()Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;", "E", "Lkotlin/Function2;", "factory", "", "i", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shift", "c", "threshold", "Lkotlinx/atomicfu/AtomicInt;", "load", "Lkotlinx/atomicfu/AtomicArray;", "keys", "values", "KeyValueIterator", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private final class Core {

        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f181195g = AtomicIntegerFieldUpdater.newUpdater(Core.class, "load$volatile");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int allocated;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int shift;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int threshold;

        /* JADX INFO: renamed from: d */
        private final /* synthetic */ AtomicReferenceArray f181199d;

        /* JADX INFO: renamed from: e */
        private final /* synthetic */ AtomicReferenceArray f181200e;
        private volatile /* synthetic */ int load$volatile;

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00028\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator;", "E", "", "Lkotlin/Function2;", "factory", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core;Lkotlin/jvm/functions/Function2;)V", "", "a", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Void;", "Lkotlin/jvm/functions/Function2;", "", "c", "I", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Object;", C14170v8.h.f104159W, "f", "value", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        @SourceDebugExtension
        private final class KeyValueIterator<E> implements Iterator<E>, KMutableIterator {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Function2 factory;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private int index = -1;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private Object key;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            private Object value;

            public KeyValueIterator(Function2 function2) {
                this.factory = function2;
                m159020a();
            }

            /* JADX INFO: renamed from: a */
            private final void m159020a() {
                T t2;
                while (true) {
                    int i3 = this.index + 1;
                    this.index = i3;
                    if (i3 >= Core.this.allocated) {
                        return;
                    }
                    HashedWeakRef hashedWeakRef = (HashedWeakRef) Core.this.getF181199d().get(this.index);
                    if (hashedWeakRef != null && (t2 = hashedWeakRef.get()) != 0) {
                        this.key = t2;
                        Object obj = Core.this.getF181200e().get(this.index);
                        if (obj instanceof Marked) {
                            obj = ((Marked) obj).ref;
                        }
                        if (obj != null) {
                            this.value = obj;
                            return;
                        }
                    }
                }
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void remove() {
                ConcurrentWeakMapKt.m159026e();
                throw new KotlinNothingValueException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < Core.this.allocated;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.index >= Core.this.allocated) {
                    throw new NoSuchElementException();
                }
                Function2 function2 = this.factory;
                Object obj = this.key;
                if (obj == null) {
                    Intrinsics.m151734B(C14170v8.h.f104159W);
                    obj = Unit.f175455a;
                }
                Object obj2 = this.value;
                if (obj2 == null) {
                    Intrinsics.m151734B("value");
                    obj2 = Unit.f175455a;
                }
                Object objInvoke = function2.invoke(obj, obj2);
                m159020a();
                return objInvoke;
            }
        }

        public Core(int i3) {
            this.allocated = i3;
            this.shift = Integer.numberOfLeadingZeros(i3) + 1;
            this.threshold = (i3 * 2) / 3;
            this.f181199d = new AtomicReferenceArray(i3);
            this.f181200e = new AtomicReferenceArray(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e, reason: from getter */
        public final /* synthetic */ AtomicReferenceArray getF181199d() {
            return this.f181199d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g, reason: from getter */
        public final /* synthetic */ AtomicReferenceArray getF181200e() {
            return this.f181200e;
        }

        /* JADX INFO: renamed from: h */
        private final int m159013h(int hash) {
            return (hash * (-1640531527)) >>> this.shift;
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ Object m159014k(Core core, Object obj, Object obj2, HashedWeakRef hashedWeakRef, int i3, Object obj3) {
            if ((i3 & 4) != 0) {
                hashedWeakRef = null;
            }
            return core.m159018j(obj, obj2, hashedWeakRef);
        }

        /* JADX INFO: renamed from: m */
        private final void m159015m(int index) {
            Object obj;
            do {
                obj = getF181200e().get(index);
                if (obj == null || (obj instanceof Marked)) {
                    return;
                }
            } while (!AbstractC24756a.m149191a(getF181200e(), index, obj, null));
            ConcurrentWeakMap.this.m159003o();
        }

        /* JADX INFO: renamed from: d */
        public final Object m159016d(Object key) {
            int iM159013h = m159013h(key.hashCode());
            while (true) {
                HashedWeakRef hashedWeakRef = (HashedWeakRef) getF181199d().get(iM159013h);
                if (hashedWeakRef == null) {
                    return null;
                }
                T t2 = hashedWeakRef.get();
                if (Intrinsics.m151739e(key, t2)) {
                    Object obj = getF181200e().get(iM159013h);
                    return obj instanceof Marked ? ((Marked) obj).ref : obj;
                }
                if (t2 == 0) {
                    m159015m(iM159013h);
                }
                if (iM159013h == 0) {
                    iM159013h = this.allocated;
                }
                iM159013h--;
            }
        }

        /* JADX INFO: renamed from: i */
        public final Iterator m159017i(Function2 factory) {
            return new KeyValueIterator(factory);
        }

        /* JADX INFO: renamed from: j */
        public final Object m159018j(Object key, Object value, HashedWeakRef weakKey0) {
            int i3;
            Object obj;
            int iM159013h = m159013h(key.hashCode());
            boolean z2 = false;
            while (true) {
                HashedWeakRef hashedWeakRef = (HashedWeakRef) getF181199d().get(iM159013h);
                if (hashedWeakRef != null) {
                    T t2 = hashedWeakRef.get();
                    if (Intrinsics.m151739e(key, t2)) {
                        if (!z2) {
                            break;
                        }
                        f181195g.decrementAndGet(this);
                        break;
                    }
                    if (t2 == 0) {
                        m159015m(iM159013h);
                    }
                    if (iM159013h == 0) {
                        iM159013h = this.allocated;
                    }
                    iM159013h--;
                } else if (value != null) {
                    if (!z2) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f181195g;
                        do {
                            i3 = atomicIntegerFieldUpdater.get(this);
                            if (i3 >= this.threshold) {
                                return ConcurrentWeakMapKt.f181211a;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 + 1));
                        z2 = true;
                    }
                    if (weakKey0 == null) {
                        weakKey0 = new HashedWeakRef(key, ConcurrentWeakMap.this.weakRefQueue);
                    }
                    if (AbstractC24756a.m149191a(getF181199d(), iM159013h, null, weakKey0)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = getF181200e().get(iM159013h);
                if (obj instanceof Marked) {
                    return ConcurrentWeakMapKt.f181211a;
                }
            } while (!AbstractC24756a.m149191a(getF181200e(), iM159013h, obj, value));
            return obj;
        }

        /* JADX INFO: renamed from: l */
        public final Core m159019l() {
            Object obj;
            while (true) {
                Core core = new Core(Integer.highestOneBit(RangesKt.m151903d(ConcurrentWeakMap.this.size(), 4)) * 4);
                int i3 = this.allocated;
                for (int i4 = 0; i4 < i3; i4++) {
                    HashedWeakRef hashedWeakRef = (HashedWeakRef) getF181199d().get(i4);
                    Object obj2 = hashedWeakRef != null ? hashedWeakRef.get() : null;
                    if (hashedWeakRef != null && obj2 == null) {
                        m159015m(i4);
                    }
                    do {
                        obj = getF181200e().get(i4);
                        if (obj instanceof Marked) {
                            obj = ((Marked) obj).ref;
                            break;
                        }
                    } while (!AbstractC24756a.m149191a(getF181200e(), i4, obj, ConcurrentWeakMapKt.m159025d(obj)));
                    if (obj2 == null || obj == null || core.m159018j(obj2, obj, hashedWeakRef) != ConcurrentWeakMapKt.f181211a) {
                    }
                }
                return core;
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Entry;", "K", "V", "", C14170v8.h.f104159W, "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "c", "getValue", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class Entry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Object key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Object value;

        public Entry(Object obj, Object obj2) {
            this.key = obj;
            this.value = obj2;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object newValue) {
            ConcurrentWeakMapKt.m159026e();
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap$KeyValueSet;", "E", "Lkotlin/collections/AbstractMutableSet;", "Lkotlin/Function2;", "factory", "<init>", "(Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;Lkotlin/jvm/functions/Function2;)V", "element", "", "add", "(Ljava/lang/Object;)Z", "", "iterator", "()Ljava/util/Iterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "", "()I", "size", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private final class KeyValueSet<E> extends AbstractMutableSet<E> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function2 factory;

        public KeyValueSet(Function2 function2) {
            this.factory = function2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object element) {
            ConcurrentWeakMapKt.m159026e();
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.collections.AbstractMutableSet
        /* JADX INFO: renamed from: b */
        public int getSize() {
            return ConcurrentWeakMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return ((Core) ConcurrentWeakMap.m159004p().get(ConcurrentWeakMap.this)).m159017i(this.factory);
        }
    }

    public ConcurrentWeakMap(boolean z2) {
        this.core$volatile = new Core(16);
        this.weakRefQueue = z2 ? new ReferenceQueue() : null;
    }

    public /* synthetic */ ConcurrentWeakMap(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Map.Entry m158998i(Object obj, Object obj2) {
        return new Entry(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Object m158999j(Object obj, Object obj2) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m159003o() {
        f181192c.decrementAndGet(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m159004p() {
        return f181193d;
    }

    /* JADX INFO: renamed from: r */
    private final synchronized Object m159006r(Object key, Object value) {
        Object objM159014k;
        Core coreM159019l = (Core) f181193d.get(this);
        while (true) {
            objM159014k = Core.m159014k(coreM159019l, key, value, null, 4, null);
            if (objM159014k == ConcurrentWeakMapKt.f181211a) {
                coreM159019l = coreM159019l.m159019l();
                f181193d.set(this, coreM159019l);
            }
        }
        return objM159014k;
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: a */
    public Set mo16230a() {
        return new KeyValueSet(new Function2() { // from class: kotlinx.coroutines.debug.internal.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ConcurrentWeakMap.m158998i(obj, obj2);
            }
        });
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: b */
    public Set mo16231b() {
        return new KeyValueSet(new Function2() { // from class: kotlinx.coroutines.debug.internal.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ConcurrentWeakMap.m158999j(obj, obj2);
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator it = keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: d */
    public int getSize() {
        return f181192c.get(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        if (key == null) {
            return null;
        }
        return ((Core) f181193d.get(this)).m159016d(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Object objM159014k = Core.m159014k((Core) f181193d.get(this), key, value, null, 4, null);
        if (objM159014k == ConcurrentWeakMapKt.f181211a) {
            objM159014k = m159006r(key, value);
        }
        if (objM159014k == null) {
            f181192c.incrementAndGet(this);
        }
        return objM159014k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        if (key == null) {
            return null;
        }
        Object objM159014k = Core.m159014k((Core) f181193d.get(this), key, null, null, 4, null);
        if (objM159014k == ConcurrentWeakMapKt.f181211a) {
            objM159014k = m159006r(key, null);
        }
        if (objM159014k != null) {
            f181192c.decrementAndGet(this);
        }
        return objM159014k;
    }
}
