package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Network<N, E> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    @Override // com.google.common.graph.SuccessorsFunction
    /* JADX INFO: renamed from: a */
    Set mo81254a(Object obj);

    /* JADX INFO: renamed from: b */
    boolean mo81333b();

    /* JADX INFO: renamed from: c */
    Set mo81334c();

    /* JADX INFO: renamed from: d */
    Set mo81335d();

    /* JADX INFO: renamed from: e */
    Set mo81336e(Object obj);

    /* JADX INFO: renamed from: f */
    boolean mo81337f();

    /* JADX INFO: renamed from: g */
    Set mo81338g(Object obj);

    /* JADX INFO: renamed from: l */
    boolean mo81339l();

    /* JADX INFO: renamed from: n */
    EndpointPair mo81340n(Object obj);
}
