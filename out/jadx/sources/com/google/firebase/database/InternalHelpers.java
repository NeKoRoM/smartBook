package com.google.firebase.database;

import androidx.annotation.RestrictTo;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class InternalHelpers {
    /* JADX INFO: renamed from: a */
    public static DataSnapshot m83718a(DatabaseReference databaseReference, IndexedNode indexedNode) {
        return new DataSnapshot(databaseReference, indexedNode);
    }

    /* JADX INFO: renamed from: b */
    public static MutableData m83719b(Node node) {
        return new MutableData(node);
    }

    /* JADX INFO: renamed from: c */
    public static DatabaseReference m83720c(Repo repo, Path path) {
        return new DatabaseReference(repo, path);
    }
}
