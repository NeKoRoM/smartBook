package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import com.json.C13467f5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionFirelogPublisher;", "", "Lcom/google/firebase/sessions/SessionDetails;", "sessionDetails", "", "a", "(Lcom/google/firebase/sessions/SessionDetails;)V", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SessionFirelogPublisher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f92219a;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionFirelogPublisher$Companion;", "", "<init>", "()V", "Lcom/google/firebase/sessions/SessionFirelogPublisher;", "a", "()Lcom/google/firebase/sessions/SessionFirelogPublisher;", C13467f5.f100128o, "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f92219a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SessionFirelogPublisher m86739a() {
            Object objM82278j = FirebaseKt.m82303a(Firebase.f88751a).m82278j(SessionFirelogPublisher.class);
            Intrinsics.m151743i(objM82278j, "Firebase.app[SessionFirelogPublisher::class.java]");
            return (SessionFirelogPublisher) objM82278j;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo86738a(SessionDetails sessionDetails);
}
