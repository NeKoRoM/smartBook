package com.kursx.smartbook.server.exception;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/SmartBookHttpException;", "Ljava/io/IOException;", "e", "Lretrofit2/HttpException;", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Lretrofit2/HttpException;Ljava/lang/String;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SmartBookHttpException extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public SmartBookHttpException(HttpException e3, String message) {
        String str;
        ResponseBody responseBodyM165520d;
        String strString;
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(message, "message");
        Response responseM165457d = e3.m165457d();
        if (responseM165457d == null || (responseBodyM165520d = responseM165457d.m165520d()) == null || (strString = responseBodyM165520d.string()) == null) {
            str = null;
        } else {
            str = "|" + strString;
        }
        super(message + str, e3);
    }
}
