package com.google.firebase.database;

import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes6.dex */
public class Transaction {

    /* JADX INFO: loaded from: classes8.dex */
    public interface Handler {
        /* JADX INFO: renamed from: a */
        void m83743a(DatabaseError databaseError, boolean z2, DataSnapshot dataSnapshot);

        /* JADX INFO: renamed from: b */
        Result m83744b(MutableData mutableData);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Result {

        /* JADX INFO: renamed from: a */
        private boolean f90026a;

        /* JADX INFO: renamed from: b */
        private Node f90027b;

        private Result(boolean z2, Node node) {
            this.f90026a = z2;
            this.f90027b = node;
        }

        /* JADX INFO: renamed from: a */
        public Node m83745a() {
            return this.f90027b;
        }

        /* JADX INFO: renamed from: b */
        public boolean m83746b() {
            return this.f90026a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Result m83742a() {
        return new Result(false, null);
    }
}
