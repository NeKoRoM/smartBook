package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes14.dex */
public interface Predicate<T> {

    /* JADX INFO: renamed from: a */
    public static final Predicate f90648a = new Predicate<Object>() { // from class: com.google.firebase.database.core.utilities.Predicate.1
        @Override // com.google.firebase.database.core.utilities.Predicate
        public boolean evaluate(Object obj) {
            return true;
        }
    };

    boolean evaluate(Object obj);
}
