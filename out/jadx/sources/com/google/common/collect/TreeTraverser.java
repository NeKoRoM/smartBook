package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
@Beta
@GwtCompatible
@Deprecated
@ElementTypesAreNonnullByDefault
public abstract class TreeTraverser<T> {

    /* JADX INFO: renamed from: com.google.common.collect.TreeTraverser$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C112621 extends TreeTraverser<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function f87456a;

        @Override // com.google.common.collect.TreeTraverser
        /* JADX INFO: renamed from: a */
        public Iterable mo81217a(Object obj) {
            return (Iterable) this.f87456a.apply(obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeTraverser$2 */
    /* JADX INFO: loaded from: classes9.dex */
    class C112632 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f87457c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TreeTraverser f87458d;

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return this.f87458d.m81219c(this.f87457c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeTraverser$3 */
    /* JADX INFO: loaded from: classes2.dex */
    class C112643 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f87459c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TreeTraverser f87460d;

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return this.f87460d.m81218b(this.f87459c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeTraverser$4 */
    /* JADX INFO: loaded from: classes4.dex */
    class C112654 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f87461c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TreeTraverser f87462d;

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return new BreadthFirstIterator(this.f87461c);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private final class BreadthFirstIterator extends UnmodifiableIterator<T> implements PeekingIterator<T> {

        /* JADX INFO: renamed from: b */
        private final Queue f87463b;

        BreadthFirstIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f87463b = arrayDeque;
            arrayDeque.add(obj);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f87463b.isEmpty();
        }

        @Override // java.util.Iterator, com.google.common.collect.PeekingIterator
        public Object next() {
            Object objRemove = this.f87463b.remove();
            Iterables.m80385a(this.f87463b, TreeTraverser.this.mo81217a(objRemove));
            return objRemove;
        }

        @Override // com.google.common.collect.PeekingIterator
        public Object peek() {
            return this.f87463b.element();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class PostOrderIterator extends AbstractIterator<T> {

        /* JADX INFO: renamed from: d */
        private final ArrayDeque f87465d;

        PostOrderIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f87465d = arrayDeque;
            arrayDeque.addLast(m81223d(obj));
        }

        /* JADX INFO: renamed from: d */
        private PostOrderNode m81223d(Object obj) {
            return new PostOrderNode(obj, TreeTraverser.this.mo81217a(obj).iterator());
        }

        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: a */
        protected Object mo79611a() {
            while (!this.f87465d.isEmpty()) {
                PostOrderNode postOrderNode = (PostOrderNode) this.f87465d.getLast();
                if (!postOrderNode.f87468b.hasNext()) {
                    this.f87465d.removeLast();
                    return postOrderNode.f87467a;
                }
                this.f87465d.addLast(m81223d(postOrderNode.f87468b.next()));
            }
            return m79612b();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PostOrderNode<T> {

        /* JADX INFO: renamed from: a */
        final Object f87467a;

        /* JADX INFO: renamed from: b */
        final Iterator f87468b;

        PostOrderNode(Object obj, Iterator it) {
            this.f87467a = Preconditions.m79303q(obj);
            this.f87468b = (Iterator) Preconditions.m79303q(it);
        }
    }

    private final class PreOrderIterator extends UnmodifiableIterator<T> {

        /* JADX INFO: renamed from: b */
        private final Deque f87469b;

        PreOrderIterator(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f87469b = arrayDeque;
            arrayDeque.addLast(Iterators.m80418J(Preconditions.m79303q(obj)));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f87469b.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            Iterator it = (Iterator) this.f87469b.getLast();
            Object objM79303q = Preconditions.m79303q(it.next());
            if (!it.hasNext()) {
                this.f87469b.removeLast();
            }
            Iterator<T> it2 = TreeTraverser.this.mo81217a(objM79303q).iterator();
            if (it2.hasNext()) {
                this.f87469b.addLast(it2);
            }
            return objM79303q;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Iterable mo81217a(Object obj);

    /* JADX INFO: renamed from: b */
    UnmodifiableIterator m81218b(Object obj) {
        return new PostOrderIterator(obj);
    }

    /* JADX INFO: renamed from: c */
    UnmodifiableIterator m81219c(Object obj) {
        return new PreOrderIterator(obj);
    }
}
