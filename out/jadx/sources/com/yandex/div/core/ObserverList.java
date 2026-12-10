package com.yandex.div.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class ObserverList<E> implements Iterable<E> {

    /* JADX INFO: renamed from: b */
    private final List f131821b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private int f131822c;

    /* JADX INFO: renamed from: d */
    private int f131823d;

    /* JADX INFO: renamed from: f */
    private boolean f131824f;

    /* JADX INFO: loaded from: classes8.dex */
    private class ObserverListIterator implements RewindableIterator<E> {

        /* JADX INFO: renamed from: b */
        private int f131825b;

        /* JADX INFO: renamed from: c */
        private int f131826c;

        /* JADX INFO: renamed from: d */
        private boolean f131827d;

        private ObserverListIterator() {
            ObserverList.this.m120097l();
            this.f131825b = ObserverList.this.m120093g();
        }

        /* JADX INFO: renamed from: a */
        private void m120100a() {
            if (this.f131827d) {
                return;
            }
            this.f131827d = true;
            ObserverList.this.m120095j();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i3 = this.f131826c;
            while (i3 < this.f131825b && ObserverList.this.m120096k(i3) == null) {
                i3++;
            }
            if (i3 < this.f131825b) {
                return true;
            }
            m120100a();
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            while (true) {
                int i3 = this.f131826c;
                if (i3 >= this.f131825b || ObserverList.this.m120096k(i3) != null) {
                    break;
                }
                this.f131826c++;
            }
            int i4 = this.f131826c;
            if (i4 >= this.f131825b) {
                m120100a();
                throw new NoSuchElementException();
            }
            ObserverList observerList = ObserverList.this;
            this.f131826c = i4 + 1;
            return observerList.m120096k(i4);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class ObserverListReversedIterator implements RewindableIterator<E> {

        /* JADX INFO: renamed from: b */
        private int f131829b;

        /* JADX INFO: renamed from: c */
        private boolean f131830c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ObserverList f131831d;

        /* JADX INFO: renamed from: a */
        private void m120101a() {
            if (this.f131830c) {
                return;
            }
            this.f131830c = true;
            this.f131831d.m120095j();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i3 = this.f131829b;
            while (i3 >= 0 && this.f131831d.m120096k(i3) == null) {
                i3--;
            }
            if (i3 >= 0) {
                return true;
            }
            m120101a();
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            while (true) {
                int i3 = this.f131829b;
                if (i3 < 0 || this.f131831d.m120096k(i3) != null) {
                    break;
                }
                this.f131829b--;
            }
            int i4 = this.f131829b;
            if (i4 < 0) {
                m120101a();
                throw new NoSuchElementException();
            }
            ObserverList observerList = this.f131831d;
            this.f131829b = i4 - 1;
            return observerList.m120096k(i4);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface RewindableIterator<E> extends Iterator<E> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public int m120093g() {
        return this.f131821b.size();
    }

    /* JADX INFO: renamed from: h */
    private void m120094h() {
        for (int size = this.f131821b.size() - 1; size >= 0; size--) {
            if (this.f131821b.get(size) == null) {
                this.f131821b.remove(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m120095j() {
        int i3 = this.f131822c - 1;
        this.f131822c = i3;
        if (i3 <= 0 && this.f131824f) {
            this.f131824f = false;
            m120094h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public Object m120096k(int i3) {
        return this.f131821b.get(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m120097l() {
        this.f131822c++;
    }

    public void clear() {
        this.f131823d = 0;
        if (this.f131822c == 0) {
            this.f131821b.clear();
            return;
        }
        int size = this.f131821b.size();
        this.f131824f |= size != 0;
        for (int i3 = 0; i3 < size; i3++) {
            this.f131821b.set(i3, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m120098f(Object obj) {
        if (obj == null || this.f131821b.contains(obj)) {
            return false;
        }
        this.f131821b.add(obj);
        this.f131823d++;
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new ObserverListIterator();
    }

    /* JADX INFO: renamed from: m */
    public boolean m120099m(Object obj) {
        int iIndexOf;
        if (obj == null || (iIndexOf = this.f131821b.indexOf(obj)) == -1) {
            return false;
        }
        if (this.f131822c == 0) {
            this.f131821b.remove(iIndexOf);
        } else {
            this.f131824f = true;
            this.f131821b.set(iIndexOf, null);
        }
        this.f131823d--;
        return true;
    }
}
