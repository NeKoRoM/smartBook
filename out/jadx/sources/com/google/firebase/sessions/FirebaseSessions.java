package com.google.firebase.sessions;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseAppLifecycleListener;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/google/firebase/sessions/FirebaseSessions;", "", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "settings", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lcom/google/firebase/sessions/SessionLifecycleServiceBinder;", "lifecycleServiceBinder", "<init>", "(Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/sessions/settings/SessionsSettings;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/sessions/SessionLifecycleServiceBinder;)V", "a", "Lcom/google/firebase/FirebaseApp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/firebase/sessions/settings/SessionsSettings;", "c", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FirebaseSessions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FirebaseApp firebaseApp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SessionsSettings settings;

    /* JADX INFO: renamed from: com.google.firebase.sessions.FirebaseSessions$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.google.firebase.sessions.FirebaseSessions$1", m151441f = "FirebaseSessions.kt", m151442l = {45, 49}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C122181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f92151l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ CoroutineContext f92153n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ SessionLifecycleServiceBinder f92154o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C122181(CoroutineContext coroutineContext, SessionLifecycleServiceBinder sessionLifecycleServiceBinder, Continuation continuation) {
            super(2, continuation);
            this.f92153n = coroutineContext;
            this.f92154o = sessionLifecycleServiceBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FirebaseSessions.this.new C122181(this.f92153n, this.f92154o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C122181) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0075  */
        /* JADX WARN: Code duplicated, block: B:29:0x007b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f92151l;
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                if (FirebaseSessions.this.settings.m86824d()) {
                    SessionLifecycleClient sessionLifecycleClient = new SessionLifecycleClient(this.f92153n);
                    sessionLifecycleClient.m86774i(this.f92154o);
                    SessionsActivityLifecycleCallbacks.f92276b.m86788a(sessionLifecycleClient);
                    FirebaseSessions.this.firebaseApp.m82277h(new FirebaseAppLifecycleListener() { // from class: com.google.firebase.sessions.b
                    });
                } else {
                    Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events.");
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            FirebaseSessionsDependencies firebaseSessionsDependencies = FirebaseSessionsDependencies.f92281a;
            this.f92151l = 1;
            obj = firebaseSessionsDependencies.m86793c(this);
            if (obj == objF) {
                return objF;
            }
            Collection collectionValues = ((Map) obj).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((SessionSubscriber) it.next()).mo82789a()) {
                            SessionsSettings sessionsSettings = FirebaseSessions.this.settings;
                            this.f92151l = 2;
                            if (sessionsSettings.m86825g(this) == objF) {
                                return objF;
                            }
                            if (FirebaseSessions.this.settings.m86824d()) {
                                Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events.");
                            } else {
                                SessionLifecycleClient sessionLifecycleClient2 = new SessionLifecycleClient(this.f92153n);
                                sessionLifecycleClient2.m86774i(this.f92154o);
                                SessionsActivityLifecycleCallbacks.f92276b.m86788a(sessionLifecycleClient2);
                                FirebaseSessions.this.firebaseApp.m82277h(new FirebaseAppLifecycleListener() { // from class: com.google.firebase.sessions.b
                                });
                            }
                            return Unit.f175455a;
                        }
                    }
                }
            }
            Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events.");
            return Unit.f175455a;
        }
    }

    public FirebaseSessions(FirebaseApp firebaseApp, SessionsSettings settings, CoroutineContext backgroundDispatcher, SessionLifecycleServiceBinder lifecycleServiceBinder) {
        Intrinsics.m151744j(firebaseApp, "firebaseApp");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.m151744j(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.firebaseApp = firebaseApp;
        this.settings = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        Context applicationContext = firebaseApp.m82279k().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(SessionsActivityLifecycleCallbacks.f92276b);
            BuildersKt__Builders_commonKt.m158294d(CoroutineScopeKt.m158407a(backgroundDispatcher), null, null, new C122181(backgroundDispatcher, lifecycleServiceBinder, null), 3, null);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
