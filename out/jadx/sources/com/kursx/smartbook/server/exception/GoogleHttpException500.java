package com.kursx.smartbook.server.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/exception/GoogleHttpException500;", "Lcom/kursx/smartbook/server/exception/GoogleHttpException;", "e", "Lretrofit2/HttpException;", "data", "", "<init>", "(Lretrofit2/HttpException;Ljava/lang/String;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleHttpException500 extends GoogleHttpException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleHttpException500(HttpException e3, String data) {
        super(e3, data);
        Intrinsics.m151744j(e3, "e");
        Intrinsics.m151744j(data, "data");
    }
}
