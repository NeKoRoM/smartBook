package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Utilities;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class CompoundHash {

    /* JADX INFO: renamed from: a */
    private final List f90819a;

    /* JADX INFO: renamed from: b */
    private final List f90820b;

    /* JADX INFO: loaded from: classes5.dex */
    static class CompoundHashBuilder {

        /* JADX INFO: renamed from: d */
        private int f90825d;

        /* JADX INFO: renamed from: h */
        private final SplitStrategy f90829h;

        /* JADX INFO: renamed from: a */
        private StringBuilder f90822a = null;

        /* JADX INFO: renamed from: b */
        private Stack f90823b = new Stack();

        /* JADX INFO: renamed from: c */
        private int f90824c = -1;

        /* JADX INFO: renamed from: e */
        private boolean f90826e = true;

        /* JADX INFO: renamed from: f */
        private final List f90827f = new ArrayList();

        /* JADX INFO: renamed from: g */
        private final List f90828g = new ArrayList();

        public CompoundHashBuilder(SplitStrategy splitStrategy) {
            this.f90829h = splitStrategy;
        }

        /* JADX INFO: renamed from: g */
        private void m84818g(StringBuilder sb, ChildKey childKey) {
            sb.append(Utilities.m84591j(childKey.m84779b()));
        }

        /* JADX INFO: renamed from: k */
        private Path m84819k(int i3) {
            ChildKey[] childKeyArr = new ChildKey[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                childKeyArr[i4] = (ChildKey) this.f90823b.get(i4);
            }
            return new Path(childKeyArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public void m84820l() {
            this.f90825d--;
            if (m84826h()) {
                this.f90822a.append(")");
            }
            this.f90826e = true;
        }

        /* JADX INFO: renamed from: m */
        private void m84821m() {
            Utilities.m84588g(m84826h(), "Can't end range without starting a range!");
            for (int i3 = 0; i3 < this.f90825d; i3++) {
                this.f90822a.append(")");
            }
            this.f90822a.append(")");
            Path pathM84819k = m84819k(this.f90824c);
            this.f90828g.add(Utilities.m84590i(this.f90822a.toString()));
            this.f90827f.add(pathM84819k);
            this.f90822a = null;
        }

        /* JADX INFO: renamed from: n */
        private void m84822n() {
            if (m84826h()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            this.f90822a = sb;
            sb.append("(");
            Iterator<ChildKey> it = m84819k(this.f90825d).iterator();
            while (it.hasNext()) {
                m84818g(this.f90822a, it.next());
                this.f90822a.append(":(");
            }
            this.f90826e = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m84823o() {
            Utilities.m84588g(this.f90825d == 0, "Can't finish hashing in the middle processing a child");
            if (m84826h()) {
                m84821m();
            }
            this.f90828g.add("");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m84824p(LeafNode leafNode) {
            m84822n();
            this.f90824c = this.f90825d;
            this.f90822a.append(leafNode.mo84769Y(Node.HashVersion.V2));
            this.f90826e = true;
            if (this.f90829h.mo84829a(this)) {
                m84821m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public void m84825q(ChildKey childKey) {
            m84822n();
            if (this.f90826e) {
                this.f90822a.append(StringUtils.COMMA);
            }
            m84818g(this.f90822a, childKey);
            this.f90822a.append(":(");
            if (this.f90825d == this.f90823b.size()) {
                this.f90823b.add(childKey);
            } else {
                this.f90823b.set(this.f90825d, childKey);
            }
            this.f90825d++;
            this.f90826e = false;
        }

        /* JADX INFO: renamed from: h */
        public boolean m84826h() {
            return this.f90822a != null;
        }

        /* JADX INFO: renamed from: i */
        public int m84827i() {
            return this.f90822a.length();
        }

        /* JADX INFO: renamed from: j */
        public Path m84828j() {
            return m84819k(this.f90825d);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class SimpleSizeSplitStrategy implements SplitStrategy {

        /* JADX INFO: renamed from: a */
        private final long f90830a;

        public SimpleSizeSplitStrategy(Node node) {
            this.f90830a = Math.max(512L, (long) Math.sqrt(NodeSizeEstimator.m84562b(node) * 100));
        }

        @Override // com.google.firebase.database.snapshot.CompoundHash.SplitStrategy
        /* JADX INFO: renamed from: a */
        public boolean mo84829a(CompoundHashBuilder compoundHashBuilder) {
            return ((long) compoundHashBuilder.m84827i()) > this.f90830a && (compoundHashBuilder.m84828j().isEmpty() || !compoundHashBuilder.m84828j().m84191l().equals(ChildKey.m84778h()));
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface SplitStrategy {
        /* JADX INFO: renamed from: a */
        boolean mo84829a(CompoundHashBuilder compoundHashBuilder);
    }

    private CompoundHash(List list, List list2) {
        if (list.size() != list2.size() - 1) {
            throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
        }
        this.f90819a = list;
        this.f90820b = list2;
    }

    /* JADX INFO: renamed from: b */
    public static CompoundHash m84807b(Node node) {
        return m84808c(node, new SimpleSizeSplitStrategy(node));
    }

    /* JADX INFO: renamed from: c */
    public static CompoundHash m84808c(Node node, SplitStrategy splitStrategy) {
        if (node.isEmpty()) {
            return new CompoundHash(Collections.emptyList(), Collections.singletonList(""));
        }
        CompoundHashBuilder compoundHashBuilder = new CompoundHashBuilder(splitStrategy);
        m84809f(node, compoundHashBuilder);
        compoundHashBuilder.m84823o();
        return new CompoundHash(compoundHashBuilder.f90827f, compoundHashBuilder.f90828g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static void m84809f(Node node, final CompoundHashBuilder compoundHashBuilder) {
        if (node.mo84786F0()) {
            compoundHashBuilder.m84824p((LeafNode) node);
            return;
        }
        if (node.isEmpty()) {
            throw new IllegalArgumentException("Can't calculate hash on empty node!");
        }
        if (node instanceof ChildrenNode) {
            ((ChildrenNode) node).m84795e(new ChildrenNode.ChildVisitor() { // from class: com.google.firebase.database.snapshot.CompoundHash.1
                @Override // com.google.firebase.database.snapshot.ChildrenNode.ChildVisitor
                /* JADX INFO: renamed from: b */
                public void mo84310b(ChildKey childKey, Node node2) {
                    compoundHashBuilder.m84825q(childKey);
                    CompoundHash.m84809f(node2, compoundHashBuilder);
                    compoundHashBuilder.m84820l();
                }
            }, true);
            return;
        }
        throw new IllegalStateException("Expected children node, but got: " + node);
    }

    /* JADX INFO: renamed from: d */
    public List m84810d() {
        return Collections.unmodifiableList(this.f90820b);
    }

    /* JADX INFO: renamed from: e */
    public List m84811e() {
        return Collections.unmodifiableList(this.f90819a);
    }
}
