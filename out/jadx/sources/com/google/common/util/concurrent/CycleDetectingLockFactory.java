package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@CanIgnoreReturnValue
public class CycleDetectingLockFactory {

    /* JADX INFO: renamed from: b */
    private static final ConcurrentMap f88431b = new MapMaker().m80540h().m80538f();

    /* JADX INFO: renamed from: c */
    private static final Logger f88432c = Logger.getLogger(CycleDetectingLockFactory.class.getName());

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f88433d = new ThreadLocal<ArrayList<LockGraphNode>>() { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList initialValue() {
            return Lists.m80516m(3);
        }
    };

    /* JADX INFO: renamed from: a */
    final Policy f88434a;

    /* JADX INFO: loaded from: classes6.dex */
    private interface CycleDetectingLock {
        /* JADX INFO: renamed from: a */
        LockGraphNode mo82098a();

        /* JADX INFO: renamed from: b */
        boolean mo82099b();
    }

    /* JADX INFO: loaded from: classes10.dex */
    final class CycleDetectingReentrantLock extends ReentrantLock implements CycleDetectingLock {

        /* JADX INFO: renamed from: b */
        private final LockGraphNode f88435b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CycleDetectingLockFactory f88436c;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* JADX INFO: renamed from: a */
        public LockGraphNode mo82098a() {
            return this.f88435b;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* JADX INFO: renamed from: b */
        public boolean mo82099b() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.f88436c.m82092a(this);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m82096e(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
            this.f88436c.m82092a(this);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m82096e(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.f88436c.m82092a(this);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m82096e(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j3, TimeUnit timeUnit) {
            this.f88436c.m82092a(this);
            try {
                return super.tryLock(j3, timeUnit);
            } finally {
                CycleDetectingLockFactory.m82096e(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m82096e(this);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class CycleDetectingReentrantReadLock extends ReentrantReadWriteLock.ReadLock {

        /* JADX INFO: renamed from: b */
        final CycleDetectingReentrantReadWriteLock f88437b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CycleDetectingLockFactory f88438c;

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.f88438c.m82092a(this.f88437b);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88437b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
            this.f88438c.m82092a(this.f88437b);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88437b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.f88438c.m82092a(this.f88437b);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88437b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j3, TimeUnit timeUnit) {
            this.f88438c.m82092a(this.f88437b);
            try {
                return super.tryLock(j3, timeUnit);
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88437b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88437b);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements CycleDetectingLock {

        /* JADX INFO: renamed from: b */
        private final CycleDetectingReentrantReadLock f88439b;

        /* JADX INFO: renamed from: c */
        private final CycleDetectingReentrantWriteLock f88440c;

        /* JADX INFO: renamed from: d */
        private final LockGraphNode f88441d;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* JADX INFO: renamed from: a */
        public LockGraphNode mo82098a() {
            return this.f88441d;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* JADX INFO: renamed from: b */
        public boolean mo82099b() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.f88439b;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.f88440c;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {

        /* JADX INFO: renamed from: b */
        final CycleDetectingReentrantReadWriteLock f88442b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CycleDetectingLockFactory f88443c;

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.f88443c.m82092a(this.f88442b);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88442b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
            this.f88443c.m82092a(this.f88442b);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88442b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.f88443c.m82092a(this.f88442b);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88442b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j3, TimeUnit timeUnit) {
            this.f88443c.m82092a(this.f88442b);
            try {
                return super.tryLock(j3, timeUnit);
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88442b);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m82096e(this.f88442b);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ExampleStackTrace extends IllegalStateException {

        /* JADX INFO: renamed from: b */
        static final StackTraceElement[] f88444b = new StackTraceElement[0];

        /* JADX INFO: renamed from: c */
        static final ImmutableSet f88445c = ImmutableSet.m80301D(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), LockGraphNode.class.getName());

        ExampleStackTrace(LockGraphNode lockGraphNode, LockGraphNode lockGraphNode2) {
            String strM82103d = lockGraphNode.m82103d();
            String strM82103d2 = lockGraphNode2.m82103d();
            StringBuilder sb = new StringBuilder(String.valueOf(strM82103d).length() + 4 + String.valueOf(strM82103d2).length());
            sb.append(strM82103d);
            sb.append(" -> ");
            sb.append(strM82103d2);
            super(sb.toString());
            StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (WithExplicitOrdering.class.getName().equals(stackTrace[i3].getClassName())) {
                    setStackTrace(f88444b);
                    return;
                } else {
                    if (!f88445c.contains(stackTrace[i3].getClassName())) {
                        setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i3, length));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class LockGraphNode {

        /* JADX INFO: renamed from: a */
        final Map f88446a;

        /* JADX INFO: renamed from: b */
        final Map f88447b;

        /* JADX INFO: renamed from: c */
        final String f88448c;

        /* JADX INFO: renamed from: c */
        private ExampleStackTrace m82100c(LockGraphNode lockGraphNode, Set set) {
            if (!set.add(this)) {
                return null;
            }
            ExampleStackTrace exampleStackTrace = (ExampleStackTrace) this.f88446a.get(lockGraphNode);
            if (exampleStackTrace != null) {
                return exampleStackTrace;
            }
            for (Map.Entry entry : this.f88446a.entrySet()) {
                LockGraphNode lockGraphNode2 = (LockGraphNode) entry.getKey();
                ExampleStackTrace exampleStackTraceM82100c = lockGraphNode2.m82100c(lockGraphNode, set);
                if (exampleStackTraceM82100c != null) {
                    ExampleStackTrace exampleStackTrace2 = new ExampleStackTrace(lockGraphNode2, this);
                    exampleStackTrace2.setStackTrace(((ExampleStackTrace) entry.getValue()).getStackTrace());
                    exampleStackTrace2.initCause(exampleStackTraceM82100c);
                    return exampleStackTrace2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        void m82101a(Policy policy, LockGraphNode lockGraphNode) {
            Preconditions.m79312z(this != lockGraphNode, "Attempted to acquire multiple locks with the same rank %s", lockGraphNode.m82103d());
            if (this.f88446a.containsKey(lockGraphNode)) {
                return;
            }
            PotentialDeadlockException potentialDeadlockException = (PotentialDeadlockException) this.f88447b.get(lockGraphNode);
            if (potentialDeadlockException != null) {
                policy.mo82105a(new PotentialDeadlockException(lockGraphNode, this, potentialDeadlockException.m82106a()));
                return;
            }
            ExampleStackTrace exampleStackTraceM82100c = lockGraphNode.m82100c(this, Sets.m80992j());
            if (exampleStackTraceM82100c == null) {
                this.f88446a.put(lockGraphNode, new ExampleStackTrace(lockGraphNode, this));
                return;
            }
            PotentialDeadlockException potentialDeadlockException2 = new PotentialDeadlockException(lockGraphNode, this, exampleStackTraceM82100c);
            this.f88447b.put(lockGraphNode, potentialDeadlockException2);
            policy.mo82105a(potentialDeadlockException2);
        }

        /* JADX INFO: renamed from: b */
        void m82102b(Policy policy, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m82101a(policy, (LockGraphNode) it.next());
            }
        }

        /* JADX INFO: renamed from: d */
        String m82103d() {
            return this.f88448c;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Beta
    public enum Policies implements Policy {
        THROW { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.1
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* JADX INFO: renamed from: a */
            public void mo82105a(PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        },
        WARN { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.2
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* JADX INFO: renamed from: a */
            public void mo82105a(PotentialDeadlockException potentialDeadlockException) {
                CycleDetectingLockFactory.f88432c.log(Level.SEVERE, "Detected potential deadlock", (Throwable) potentialDeadlockException);
            }
        },
        DISABLED { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.3
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* JADX INFO: renamed from: a */
            public void mo82105a(PotentialDeadlockException potentialDeadlockException) {
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Beta
    public interface Policy {
        /* JADX INFO: renamed from: a */
        void mo82105a(PotentialDeadlockException potentialDeadlockException);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Beta
    public static final class PotentialDeadlockException extends ExampleStackTrace {

        /* JADX INFO: renamed from: d */
        private final ExampleStackTrace f88453d;

        private PotentialDeadlockException(LockGraphNode lockGraphNode, LockGraphNode lockGraphNode2, ExampleStackTrace exampleStackTrace) {
            super(lockGraphNode, lockGraphNode2);
            this.f88453d = exampleStackTrace;
            initCause(exampleStackTrace);
        }

        /* JADX INFO: renamed from: a */
        public ExampleStackTrace m82106a() {
            return this.f88453d;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb = new StringBuilder(message);
            for (Throwable cause = this.f88453d; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Beta
    public static final class WithExplicitOrdering<E extends Enum<E>> extends CycleDetectingLockFactory {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m82092a(CycleDetectingLock cycleDetectingLock) {
        if (cycleDetectingLock.mo82099b()) {
            return;
        }
        ArrayList arrayList = (ArrayList) f88433d.get();
        LockGraphNode lockGraphNodeMo82098a = cycleDetectingLock.mo82098a();
        lockGraphNodeMo82098a.m82102b(this.f88434a, arrayList);
        arrayList.add(lockGraphNodeMo82098a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m82096e(CycleDetectingLock cycleDetectingLock) {
        if (cycleDetectingLock.mo82099b()) {
            return;
        }
        ArrayList arrayList = (ArrayList) f88433d.get();
        LockGraphNode lockGraphNodeMo82098a = cycleDetectingLock.mo82098a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == lockGraphNodeMo82098a) {
                arrayList.remove(size);
                return;
            }
        }
    }
}
