package io.reactivex.internal.functions;

import io.reactivex.Notification;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public final class Functions {

    /* JADX INFO: renamed from: a */
    static final Function f170715a = new Identity();

    /* JADX INFO: renamed from: b */
    public static final Runnable f170716b = new EmptyRunnable();

    /* JADX INFO: renamed from: c */
    public static final Action f170717c = new EmptyAction();

    /* JADX INFO: renamed from: d */
    static final Consumer f170718d = new EmptyConsumer();

    /* JADX INFO: renamed from: e */
    public static final Consumer f170719e = new ErrorConsumer();

    /* JADX INFO: renamed from: f */
    public static final Consumer f170720f = new OnErrorMissingConsumer();

    /* JADX INFO: renamed from: g */
    public static final LongConsumer f170721g = new EmptyLongConsumer();

    /* JADX INFO: renamed from: h */
    static final Predicate f170722h = new TruePredicate();

    /* JADX INFO: renamed from: i */
    static final Predicate f170723i = new FalsePredicate();

    /* JADX INFO: renamed from: j */
    static final Callable f170724j = new NullCallable();

    /* JADX INFO: renamed from: k */
    static final Comparator f170725k = new NaturalObjectComparator();

    /* JADX INFO: renamed from: l */
    public static final Consumer f170726l = new MaxRequestSubscription();

    /* JADX INFO: loaded from: classes2.dex */
    static final class ActionConsumer<T> implements Consumer<T> {

        /* JADX INFO: renamed from: b */
        final Action f170727b;

        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
            this.f170727b.run();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Array2Func<T1, T2, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final BiFunction f170728b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.f170728b.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Array3Func<T1, T2, T3, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function3 f170729b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 3) {
                return this.f170729b.m149478a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class Array4Func<T1, T2, T3, T4, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function4 f170730b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 4) {
                return this.f170730b.m149479a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class Array5Func<T1, T2, T3, T4, T5, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        private final Function5 f170731b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 5) {
                return this.f170731b.m149480a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Array6Func<T1, T2, T3, T4, T5, T6, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function6 f170732b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 6) {
                return this.f170732b.m149481a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    static final class Array7Func<T1, T2, T3, T4, T5, T6, T7, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function7 f170733b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 7) {
                return this.f170733b.m149482a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class Array8Func<T1, T2, T3, T4, T5, T6, T7, T8, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function8 f170734b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 8) {
                return this.f170734b.m149483a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Array9Func<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements Function<Object[], R> {

        /* JADX INFO: renamed from: b */
        final Function9 f170735b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object[] objArr) {
            if (objArr.length == 9) {
                return this.f170735b.m149484a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class ArrayListCapacityCallable<T> implements Callable<List<T>> {

        /* JADX INFO: renamed from: b */
        final int f170736b;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            return new ArrayList(this.f170736b);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class BooleanSupplierPredicateReverse<T> implements Predicate<T> {

        /* JADX INFO: renamed from: b */
        final BooleanSupplier f170737b;

        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return !this.f170737b.mo149477a();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class BoundedConsumer implements Consumer<Subscription> {

        /* JADX INFO: renamed from: b */
        final int f170738b;

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) {
            subscription.request(this.f170738b);
        }
    }

    static final class CastToClass<T, U> implements Function<T, U> {

        /* JADX INFO: renamed from: b */
        final Class f170739b;

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return this.f170739b.cast(obj);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class ClassFilter<T, U> implements Predicate<T> {

        /* JADX INFO: renamed from: b */
        final Class f170740b;

        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return this.f170740b.isInstance(obj);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class EmptyAction implements Action {
        EmptyAction() {
        }

        @Override // io.reactivex.functions.Action
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class EmptyConsumer implements Consumer<Object> {
        EmptyConsumer() {
        }

        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class EmptyLongConsumer implements LongConsumer {
        EmptyLongConsumer() {
        }

        @Override // io.reactivex.functions.LongConsumer
        /* JADX INFO: renamed from: a */
        public void mo149485a(long j3) {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class EmptyRunnable implements Runnable {
        EmptyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class EqualsPredicate<T> implements Predicate<T> {

        /* JADX INFO: renamed from: b */
        final Object f170741b;

        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return ObjectHelper.m149531c(obj, this.f170741b);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class ErrorConsumer implements Consumer<Throwable> {
        ErrorConsumer() {
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m150538s(th);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class FalsePredicate implements Predicate<Object> {
        FalsePredicate() {
        }

        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class FutureAction implements Action {

        /* JADX INFO: renamed from: b */
        final Future f170742b;

        @Override // io.reactivex.functions.Action
        public void run() throws ExecutionException, InterruptedException {
            this.f170742b.get();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set call() {
            return new HashSet();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class Identity implements Function<Object, Object> {
        Identity() {
        }

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class JustValue<T, U> implements Callable<U>, Function<T, U> {

        /* JADX INFO: renamed from: b */
        final Object f170745b;

        JustValue(Object obj) {
            this.f170745b = obj;
        }

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return this.f170745b;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.f170745b;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class ListSorter<T> implements Function<List<T>, List<T>> {

        /* JADX INFO: renamed from: b */
        final Comparator f170746b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List apply(List list) {
            Collections.sort(list, this.f170746b);
            return list;
        }
    }

    static final class MaxRequestSubscription implements Consumer<Subscription> {
        MaxRequestSubscription() {
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class NaturalObjectComparator implements Comparator<Object> {
        NaturalObjectComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class NotificationOnComplete<T> implements Action {

        /* JADX INFO: renamed from: b */
        final Consumer f170749b;

        @Override // io.reactivex.functions.Action
        public void run() {
            this.f170749b.accept(Notification.m149390a());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class NotificationOnError<T> implements Consumer<Throwable> {

        /* JADX INFO: renamed from: b */
        final Consumer f170750b;

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            this.f170750b.accept(Notification.m149391b(th));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class NotificationOnNext<T> implements Consumer<T> {

        /* JADX INFO: renamed from: b */
        final Consumer f170751b;

        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
            this.f170751b.accept(Notification.m149392c(obj));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class NullCallable implements Callable<Object> {
        NullCallable() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class OnErrorMissingConsumer implements Consumer<Throwable> {
        OnErrorMissingConsumer() {
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            RxJavaPlugins.m150538s(new OnErrorNotImplementedException(th));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class TimestampFunction<T> implements Function<T, Timed<T>> {

        /* JADX INFO: renamed from: b */
        final TimeUnit f170752b;

        /* JADX INFO: renamed from: c */
        final Scheduler f170753c;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timed apply(Object obj) {
            return new Timed(obj, this.f170753c.mo149431e(this.f170752b), this.f170752b);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class ToMapKeySelector<K, T> implements BiConsumer<Map<K, T>, T> {

        /* JADX INFO: renamed from: a */
        private final Function f170754a;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.functions.BiConsumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map map, Object obj) {
            map.put(this.f170754a.apply(obj), obj);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ToMapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, V>, T> {

        /* JADX INFO: renamed from: a */
        private final Function f170755a;

        /* JADX INFO: renamed from: b */
        private final Function f170756b;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.functions.BiConsumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map map, Object obj) {
            map.put(this.f170756b.apply(obj), this.f170755a.apply(obj));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class ToMultimapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, Collection<V>>, T> {

        /* JADX INFO: renamed from: a */
        private final Function f170757a;

        /* JADX INFO: renamed from: b */
        private final Function f170758b;

        /* JADX INFO: renamed from: c */
        private final Function f170759c;

        @Override // io.reactivex.functions.BiConsumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map map, Object obj) {
            Object objApply = this.f170759c.apply(obj);
            Collection collection = (Collection) map.get(objApply);
            if (collection == null) {
                collection = (Collection) this.f170757a.apply(objApply);
                map.put(objApply, collection);
            }
            collection.add(this.f170758b.apply(obj));
        }
    }

    static final class TruePredicate implements Predicate<Object> {
        TruePredicate() {
        }

        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Consumer m149507a() {
        return f170718d;
    }

    /* JADX INFO: renamed from: b */
    public static Function m149508b(Object obj) {
        return new JustValue(obj);
    }
}
