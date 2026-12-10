package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public interface ComponentContainer {
    /* JADX INFO: renamed from: a */
    Object mo82471a(Class cls);

    /* JADX INFO: renamed from: b */
    Set mo82472b(Class cls);

    /* JADX INFO: renamed from: c */
    Provider mo82473c(Class cls);

    /* JADX INFO: renamed from: d */
    Deferred mo82474d(Qualified qualified);

    /* JADX INFO: renamed from: e */
    Provider mo82475e(Qualified qualified);

    /* JADX INFO: renamed from: f */
    Set mo82476f(Qualified qualified);

    /* JADX INFO: renamed from: g */
    Provider mo82477g(Qualified qualified);

    /* JADX INFO: renamed from: h */
    Object mo82478h(Qualified qualified);

    /* JADX INFO: renamed from: i */
    Deferred mo82479i(Class cls);
}
