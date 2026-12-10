package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionGenerator;", "", "Lcom/google/firebase/sessions/TimeProvider;", "timeProvider", "Lkotlin/Function0;", "Ljava/util/UUID;", "uuidGenerator", "<init>", "(Lcom/google/firebase/sessions/TimeProvider;Lkotlin/jvm/functions/Function0;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Lcom/google/firebase/sessions/SessionDetails;", "a", "()Lcom/google/firebase/sessions/SessionDetails;", "Lcom/google/firebase/sessions/TimeProvider;", "Lkotlin/jvm/functions/Function0;", "c", "Ljava/lang/String;", "firstSessionId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "sessionIndex", "<set-?>", "e", "Lcom/google/firebase/sessions/SessionDetails;", "currentSession", "f", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SessionGenerator {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TimeProvider timeProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 uuidGenerator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String firstSessionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int sessionIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private SessionDetails currentSession;

    /* JADX INFO: renamed from: com.google.firebase.sessions.SessionGenerator$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class C122221 extends FunctionReferenceImpl implements Function0<UUID> {

        /* JADX INFO: renamed from: b */
        public static final C122221 f92246b = new C122221();

        C122221() {
            super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/google/firebase/sessions/SessionGenerator$Companion;", "", "<init>", "()V", "Lcom/google/firebase/sessions/SessionGenerator;", "a", "()Lcom/google/firebase/sessions/SessionGenerator;", C13467f5.f100128o, "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SessionGenerator m86752a() {
            Object objM82278j = FirebaseKt.m82303a(Firebase.f88751a).m82278j(SessionGenerator.class);
            Intrinsics.m151743i(objM82278j, "Firebase.app[SessionGenerator::class.java]");
            return (SessionGenerator) objM82278j;
        }
    }

    public SessionGenerator(TimeProvider timeProvider, Function0 uuidGenerator) {
        Intrinsics.m151744j(timeProvider, "timeProvider");
        Intrinsics.m151744j(uuidGenerator, "uuidGenerator");
        this.timeProvider = timeProvider;
        this.uuidGenerator = uuidGenerator;
        this.firstSessionId = m86748b();
        this.sessionIndex = -1;
    }

    public /* synthetic */ SessionGenerator(TimeProvider timeProvider, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(timeProvider, (i3 & 2) != 0 ? C122221.f92246b : function0);
    }

    /* JADX INFO: renamed from: b */
    private final String m86748b() {
        String string = ((UUID) this.uuidGenerator.invoke()).toString();
        Intrinsics.m151743i(string, "uuidGenerator().toString()");
        String lowerCase = StringsKt.m157963J(string, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: a */
    public final SessionDetails m86749a() {
        int i3 = this.sessionIndex + 1;
        this.sessionIndex = i3;
        this.currentSession = new SessionDetails(i3 == 0 ? this.firstSessionId : m86748b(), this.firstSessionId, this.sessionIndex, this.timeProvider.mo86789a());
        return m86750c();
    }

    /* JADX INFO: renamed from: c */
    public final SessionDetails m86750c() {
        SessionDetails sessionDetails = this.currentSession;
        if (sessionDetails != null) {
            return sessionDetails;
        }
        Intrinsics.m151734B("currentSession");
        return null;
    }
}
