package com.kursx.smartbook.server;

import com.json.C14170v8;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a4\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lretrofit2/HttpException;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lretrofit2/HttpException;)Z", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encryptedPreferences", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lretrofit2/HttpException;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/UpdatesManager;Lcom/kursx/smartbook/shared/routing/Router;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "Lokhttp3/MultipartBody$Part;", "a", "(Ljava/io/File;)Lokhttp3/MultipartBody$Part;", "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ServerImplKt {
    /* JADX INFO: renamed from: a */
    public static final MultipartBody.Part m106104a(File file) {
        Intrinsics.m151744j(file, "<this>");
        MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData(C14170v8.h.f104164b, file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file));
        Intrinsics.m151743i(partCreateFormData, "createFormData(...)");
        return partCreateFormData;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m106105b(HttpException httpException, EncrDataImpl encrDataImpl, UpdatesManager updatesManager, Router router, Continuation continuation) {
        ServerImplKt$handleAppException$1 serverImplKt$handleAppException$1;
        if (continuation instanceof ServerImplKt$handleAppException$1) {
            serverImplKt$handleAppException$1 = (ServerImplKt$handleAppException$1) continuation;
            int i3 = serverImplKt$handleAppException$1.f114555p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                serverImplKt$handleAppException$1.f114555p = i3 - Integer.MIN_VALUE;
            } else {
                serverImplKt$handleAppException$1 = new ServerImplKt$handleAppException$1(continuation);
            }
        } else {
            serverImplKt$handleAppException$1 = new ServerImplKt$handleAppException$1(continuation);
        }
        Object objM108565i = serverImplKt$handleAppException$1.f114554o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = serverImplKt$handleAppException$1.f114555p;
        if (i4 == 0) {
            ResultKt.m150695b(objM108565i);
            if (router != null && httpException.m165455a() == 535) {
                MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                ServerImplKt$handleAppException$2 serverImplKt$handleAppException$2 = new ServerImplKt$handleAppException$2(router, null);
                serverImplKt$handleAppException$1.f114555p = 1;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, serverImplKt$handleAppException$2, serverImplKt$handleAppException$1) == objF) {
                    return objF;
                }
                return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117850r);
            }
            int iM165455a = httpException.m165455a();
            if (iM165455a == 230) {
                if (updatesManager == null) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117805m);
                }
                serverImplKt$handleAppException$1.f114551l = httpException;
                serverImplKt$handleAppException$1.f114552m = encrDataImpl;
                serverImplKt$handleAppException$1.f114553n = updatesManager;
                serverImplKt$handleAppException$1.f114555p = 2;
                objM108565i = updatesManager.m108564h(serverImplKt$handleAppException$1);
                if (objM108565i == objF) {
                    return objF;
                }
                if (((Boolean) objM108565i).booleanValue()) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117805m);
                }
                updatesManager.m108567l();
            } else if (iM165455a == 231) {
                if (updatesManager == null) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117584N7);
                }
                serverImplKt$handleAppException$1.f114551l = httpException;
                serverImplKt$handleAppException$1.f114552m = encrDataImpl;
                serverImplKt$handleAppException$1.f114553n = updatesManager;
                serverImplKt$handleAppException$1.f114555p = 3;
                objM108565i = updatesManager.m108565i(serverImplKt$handleAppException$1);
                if (objM108565i == objF) {
                    return objF;
                }
                if (((Boolean) objM108565i).booleanValue()) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117584N7);
                }
                UpdatesManager.m108559q(updatesManager, null, 1, null);
            } else if ((461 <= iM165455a && iM165455a < 471) || (261 <= iM165455a && iM165455a < 271)) {
                encrDataImpl.m108265u(httpException.m165455a());
            } else if (iM165455a != 529 && iM165455a != 534 && iM165455a != 535) {
                return null;
            }
        } else {
            if (i4 == 1) {
                ResultKt.m150695b(objM108565i);
                return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117850r);
            }
            if (i4 == 2) {
                updatesManager = (UpdatesManager) serverImplKt$handleAppException$1.f114553n;
                encrDataImpl = (EncrDataImpl) serverImplKt$handleAppException$1.f114552m;
                httpException = (HttpException) serverImplKt$handleAppException$1.f114551l;
                ResultKt.m150695b(objM108565i);
                if (((Boolean) objM108565i).booleanValue()) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117805m);
                }
                updatesManager.m108567l();
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                updatesManager = (UpdatesManager) serverImplKt$handleAppException$1.f114553n;
                encrDataImpl = (EncrDataImpl) serverImplKt$handleAppException$1.f114552m;
                httpException = (HttpException) serverImplKt$handleAppException$1.f114551l;
                ResultKt.m150695b(objM108565i);
                if (((Boolean) objM108565i).booleanValue()) {
                    encrDataImpl.m108248B();
                    return Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117584N7);
                }
                UpdatesManager.m108559q(updatesManager, null, 1, null);
            }
        }
        httpException.printStackTrace();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m106106c(HttpException httpException, EncrDataImpl encrDataImpl, UpdatesManager updatesManager, Router router, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            router = null;
        }
        return m106105b(httpException, encrDataImpl, updatesManager, router, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m106107d(HttpException httpException) {
        Intrinsics.m151744j(httpException, "<this>");
        int iM165455a = httpException.m165455a();
        if (230 <= iM165455a && iM165455a < 234) {
            return true;
        }
        int iM165455a2 = httpException.m165455a();
        if (261 <= iM165455a2 && iM165455a2 < 271) {
            return true;
        }
        int iM165455a3 = httpException.m165455a();
        return (461 <= iM165455a3 && iM165455a3 < 471) || ArraysKt.m150978h0(new Integer[]{529, 534, 535}, Integer.valueOf(httpException.m165455a()));
    }
}
