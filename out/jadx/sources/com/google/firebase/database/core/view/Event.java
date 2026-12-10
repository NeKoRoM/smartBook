package com.google.firebase.database.core.view;

/* JADX INFO: loaded from: classes3.dex */
public interface Event {

    /* JADX INFO: loaded from: classes8.dex */
    public enum EventType {
        CHILD_REMOVED,
        CHILD_ADDED,
        CHILD_MOVED,
        CHILD_CHANGED,
        VALUE
    }

    /* JADX INFO: renamed from: a */
    void mo84642a();

    String toString();
}
