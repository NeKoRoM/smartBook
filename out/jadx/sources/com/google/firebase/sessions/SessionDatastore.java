package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b`\u0018\u0000 \u00052\u00020\u0001:\u0001\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionDatastore;", "", "", JsonStorageKeyNames.SESSION_ID_KEY, "", "a", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SessionDatastore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f92179a;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionDatastore$Companion;", "", "<init>", "()V", "Lcom/google/firebase/sessions/SessionDatastore;", "a", "()Lcom/google/firebase/sessions/SessionDatastore;", C13467f5.f100128o, "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f92179a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SessionDatastore m86713a() {
            Object objM82278j = FirebaseKt.m82303a(Firebase.f88751a).m82278j(SessionDatastore.class);
            Intrinsics.m151743i(objM82278j, "Firebase.app[SessionDatastore::class.java]");
            return (SessionDatastore) objM82278j;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo86711a(String sessionId);

    /* JADX INFO: renamed from: b */
    String mo86712b();
}
