package com.google.firebase.sessions;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\r"}, m150671d2 = {"Lcom/google/firebase/sessions/InstallationId;", "", "", "fid", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "c", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class InstallationId {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String fid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String authToken;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lcom/google/firebase/sessions/InstallationId$Companion;", "", "<init>", "()V", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallations", "Lcom/google/firebase/sessions/InstallationId;", "a", "(Lcom/google/firebase/installations/FirebaseInstallationsApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [com.google.firebase.installations.FirebaseInstallationsApi] */
        /* JADX WARN: Type inference failed for: r9v0, types: [com.google.firebase.installations.FirebaseInstallationsApi, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX INFO: renamed from: a */
        public final Object m86698a(FirebaseInstallationsApi firebaseInstallationsApi, Continuation continuation) {
            InstallationId$Companion$create$1 installationId$Companion$create$1;
            ?? r10;
            String str;
            ?? r9;
            if (continuation instanceof InstallationId$Companion$create$1) {
                installationId$Companion$create$1 = (InstallationId$Companion$create$1) continuation;
                int i3 = installationId$Companion$create$1.f92162o;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    installationId$Companion$create$1.f92162o = i3 - Integer.MIN_VALUE;
                } else {
                    installationId$Companion$create$1 = new InstallationId$Companion$create$1(this, continuation);
                }
            } else {
                installationId$Companion$create$1 = new InstallationId$Companion$create$1(this, continuation);
            }
            Object objM159772a = installationId$Companion$create$1.f92160m;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = installationId$Companion$create$1.f92162o;
            String str2 = "";
            try {
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            FirebaseInstallationsApi firebaseInstallationsApi2 = (FirebaseInstallationsApi) installationId$Companion$create$1.f92159l;
                            ResultKt.m150695b(objM159772a);
                            firebaseInstallationsApi = firebaseInstallationsApi2;
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            String str3 = (String) installationId$Companion$create$1.f92159l;
                            ResultKt.m150695b(objM159772a);
                            firebaseInstallationsApi = str3;
                        }
                        Intrinsics.m151743i(objM159772a, "{\n          firebaseInst…ions.id.await()\n        }");
                        str2 = (String) objM159772a;
                        r9 = firebaseInstallationsApi;
                        return new InstallationId(str2, r9, null);
                    }
                    ResultKt.m150695b(objM159772a);
                    Task taskMo85109a = firebaseInstallationsApi.mo85109a(false);
                    Intrinsics.m151743i(taskMo85109a, "firebaseInstallations.getToken(false)");
                    installationId$Companion$create$1.f92159l = firebaseInstallationsApi;
                    installationId$Companion$create$1.f92162o = 1;
                    objM159772a = TasksKt.m159772a(taskMo85109a, installationId$Companion$create$1);
                    firebaseInstallationsApi = firebaseInstallationsApi;
                    if (objM159772a == objF) {
                        return objF;
                    }
                    String strMo85072b = ((InstallationTokenResult) objM159772a).mo85072b();
                    Intrinsics.m151743i(strMo85072b, "{\n          firebaseInst…).await().token\n        }");
                    r10 = firebaseInstallationsApi;
                    str = strMo85072b;
                } catch (Exception e3) {
                    Log.w("InstallationId", "Error getting authentication token.", e3);
                    r10 = firebaseInstallationsApi;
                    str = "";
                }
                Task id = r10.getId();
                Intrinsics.m151743i(id, "firebaseInstallations.id");
                installationId$Companion$create$1.f92159l = str;
                installationId$Companion$create$1.f92162o = 2;
                objM159772a = TasksKt.m159772a(id, installationId$Companion$create$1);
                firebaseInstallationsApi = str;
                if (objM159772a == objF) {
                    return objF;
                }
                Intrinsics.m151743i(objM159772a, "{\n          firebaseInst…ions.id.await()\n        }");
                str2 = (String) objM159772a;
                r9 = firebaseInstallationsApi;
            } catch (Exception e4) {
                Log.w("InstallationId", "Error getting Firebase installation id .", e4);
                r9 = firebaseInstallationsApi;
            }
            return new InstallationId(str2, r9, null);
        }
    }

    private InstallationId(String str, String str2) {
        this.fid = str;
        this.authToken = str2;
    }

    public /* synthetic */ InstallationId(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFid() {
        return this.fid;
    }
}
