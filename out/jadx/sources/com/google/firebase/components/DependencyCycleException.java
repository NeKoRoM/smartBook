package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class DependencyCycleException extends DependencyException {

    /* JADX INFO: renamed from: b */
    private final List f88962b;

    public DependencyCycleException(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f88962b = list;
    }
}
