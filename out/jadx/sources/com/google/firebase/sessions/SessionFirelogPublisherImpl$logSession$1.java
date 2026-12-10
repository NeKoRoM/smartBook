package com.google.firebase.sessions;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", m151441f = "SessionFirelogPublisher.kt", m151442l = {63, 64, IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
final class SessionFirelogPublisherImpl$logSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f92227l;

    /* JADX INFO: renamed from: m */
    Object f92228m;

    /* JADX INFO: renamed from: n */
    Object f92229n;

    /* JADX INFO: renamed from: o */
    Object f92230o;

    /* JADX INFO: renamed from: p */
    Object f92231p;

    /* JADX INFO: renamed from: q */
    Object f92232q;

    /* JADX INFO: renamed from: r */
    int f92233r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ SessionFirelogPublisherImpl f92234s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ SessionDetails f92235t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionFirelogPublisherImpl$logSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, SessionDetails sessionDetails, Continuation continuation) {
        super(2, continuation);
        this.f92234s = sessionFirelogPublisherImpl;
        this.f92235t = sessionDetails;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SessionFirelogPublisherImpl$logSession$1(this.f92234s, this.f92235t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SessionFirelogPublisherImpl$logSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstallationId installationId;
        SessionFirelogPublisherImpl sessionFirelogPublisherImpl;
        SessionEvents sessionEvents;
        FirebaseApp firebaseApp;
        SessionDetails sessionDetails;
        SessionsSettings sessionsSettings;
        Object objM86793c;
        SessionEvents sessionEvents2;
        SessionFirelogPublisherImpl sessionFirelogPublisherImpl2;
        SessionsSettings sessionsSettings2;
        FirebaseApp firebaseApp2;
        SessionDetails sessionDetails2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f92233r;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                ResultKt.m150695b(obj);
                installationId = (InstallationId) obj;
                sessionFirelogPublisherImpl = this.f92234s;
                sessionEvents = SessionEvents.f92216a;
                firebaseApp = sessionFirelogPublisherImpl.firebaseApp;
                sessionDetails = this.f92235t;
                sessionsSettings = this.f92234s.sessionSettings;
                FirebaseSessionsDependencies firebaseSessionsDependencies = FirebaseSessionsDependencies.f92281a;
                this.f92227l = installationId;
                this.f92228m = sessionFirelogPublisherImpl;
                this.f92229n = sessionEvents;
                this.f92230o = firebaseApp;
                this.f92231p = sessionDetails;
                this.f92232q = sessionsSettings;
                this.f92233r = 3;
                objM86793c = firebaseSessionsDependencies.m86793c(this);
                if (objM86793c == objF) {
                    return objF;
                }
                sessionEvents2 = sessionEvents;
                sessionFirelogPublisherImpl2 = sessionFirelogPublisherImpl;
                sessionsSettings2 = sessionsSettings;
                firebaseApp2 = firebaseApp;
                obj = objM86793c;
                sessionDetails2 = sessionDetails;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SessionsSettings sessionsSettings3 = (SessionsSettings) this.f92232q;
                SessionDetails sessionDetails3 = (SessionDetails) this.f92231p;
                FirebaseApp firebaseApp3 = (FirebaseApp) this.f92230o;
                SessionEvents sessionEvents3 = (SessionEvents) this.f92229n;
                SessionFirelogPublisherImpl sessionFirelogPublisherImpl3 = (SessionFirelogPublisherImpl) this.f92228m;
                installationId = (InstallationId) this.f92227l;
                ResultKt.m150695b(obj);
                sessionFirelogPublisherImpl2 = sessionFirelogPublisherImpl3;
                sessionsSettings2 = sessionsSettings3;
                sessionEvents2 = sessionEvents3;
                sessionDetails2 = sessionDetails3;
                firebaseApp2 = firebaseApp3;
            }
            sessionFirelogPublisherImpl2.m86745g(sessionEvents2.m86735a(firebaseApp2, sessionDetails2, sessionsSettings2, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        SessionFirelogPublisherImpl sessionFirelogPublisherImpl4 = this.f92234s;
        this.f92233r = 1;
        obj = sessionFirelogPublisherImpl4.m86747i(this);
        if (obj == objF) {
            return objF;
        }
        if (((Boolean) obj).booleanValue()) {
            InstallationId.Companion companion = InstallationId.INSTANCE;
            FirebaseInstallationsApi firebaseInstallationsApi = this.f92234s.firebaseInstallations;
            this.f92233r = 2;
            obj = companion.m86698a(firebaseInstallationsApi, this);
            if (obj == objF) {
                return objF;
            }
            installationId = (InstallationId) obj;
            sessionFirelogPublisherImpl = this.f92234s;
            sessionEvents = SessionEvents.f92216a;
            firebaseApp = sessionFirelogPublisherImpl.firebaseApp;
            sessionDetails = this.f92235t;
            sessionsSettings = this.f92234s.sessionSettings;
            FirebaseSessionsDependencies firebaseSessionsDependencies2 = FirebaseSessionsDependencies.f92281a;
            this.f92227l = installationId;
            this.f92228m = sessionFirelogPublisherImpl;
            this.f92229n = sessionEvents;
            this.f92230o = firebaseApp;
            this.f92231p = sessionDetails;
            this.f92232q = sessionsSettings;
            this.f92233r = 3;
            objM86793c = firebaseSessionsDependencies2.m86793c(this);
            if (objM86793c == objF) {
                return objF;
            }
            sessionEvents2 = sessionEvents;
            sessionFirelogPublisherImpl2 = sessionFirelogPublisherImpl;
            sessionsSettings2 = sessionsSettings;
            firebaseApp2 = firebaseApp;
            obj = objM86793c;
            sessionDetails2 = sessionDetails;
            sessionFirelogPublisherImpl2.m86745g(sessionEvents2.m86735a(firebaseApp2, sessionDetails2, sessionsSettings2, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
        }
        return Unit.f175455a;
    }
}
