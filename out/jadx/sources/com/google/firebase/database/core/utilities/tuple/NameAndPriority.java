package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;

/* JADX INFO: loaded from: classes8.dex */
public class NameAndPriority implements Comparable<NameAndPriority> {

    /* JADX INFO: renamed from: b */
    private ChildKey f90673b;

    /* JADX INFO: renamed from: c */
    private Node f90674c;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(NameAndPriority nameAndPriority) {
        return NodeUtilities.m84871c(this.f90673b, this.f90674c, nameAndPriority.f90673b, nameAndPriority.f90674c);
    }
}
