package com.kursx.smartbook.server.usecase;

import com.applovin.sdk.AppLovinEventTypes;
import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002,\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B!\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/BookLevelUseCase;", "Lkotlin/Function4;", "", "Lkotlin/coroutines/Continuation;", "", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encryptedPreferences", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "name", "author", "language", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/Api;", "c", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookLevelUseCase implements Function4<String, String, String, Continuation<? super String>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EncrDataImpl encryptedPreferences;

    public BookLevelUseCase(Api api, AnalyticsImpl analytics, EncrDataImpl encryptedPreferences) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(encryptedPreferences, "encryptedPreferences");
        this.api = api;
        this.analytics = analytics;
        this.encryptedPreferences = encryptedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo2346z(String str, String str2, String str3, Continuation continuation) {
        BookLevelUseCase$invoke$1 bookLevelUseCase$invoke$1;
        BookLevelUseCase bookLevelUseCase;
        EncrDataImpl encrDataImpl;
        String str4;
        String str5;
        String str6;
        Object objM106200d;
        IllegalStateException illegalStateException;
        String str7 = str;
        String str8 = str2;
        String str9 = str3;
        if (continuation instanceof BookLevelUseCase$invoke$1) {
            bookLevelUseCase$invoke$1 = (BookLevelUseCase$invoke$1) continuation;
            int i3 = bookLevelUseCase$invoke$1.f115145r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bookLevelUseCase$invoke$1.f115145r = i3 - Integer.MIN_VALUE;
            } else {
                bookLevelUseCase$invoke$1 = new BookLevelUseCase$invoke$1(this, continuation);
            }
        } else {
            bookLevelUseCase$invoke$1 = new BookLevelUseCase$invoke$1(this, continuation);
        }
        Object objM106198b = bookLevelUseCase$invoke$1.f115143p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bookLevelUseCase$invoke$1.f115145r;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106198b);
                try {
                    this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "books/level"));
                    Api api = this.api;
                    bookLevelUseCase$invoke$1.f115139l = this;
                    bookLevelUseCase$invoke$1.f115140m = str7;
                    bookLevelUseCase$invoke$1.f115141n = str8;
                    bookLevelUseCase$invoke$1.f115142o = str9;
                    bookLevelUseCase$invoke$1.f115145r = 1;
                    objM106198b = api.m106198b(str7, str8, str9, bookLevelUseCase$invoke$1);
                    if (objM106198b == objF) {
                        return objF;
                    }
                    bookLevelUseCase = this;
                    return ((Map) objM106198b).get(AppLovinEventTypes.USER_COMPLETED_LEVEL);
                } catch (IllegalStateException e3) {
                    e = e3;
                    bookLevelUseCase = this;
                    Api api2 = bookLevelUseCase.api;
                    bookLevelUseCase$invoke$1.f115139l = str7;
                    bookLevelUseCase$invoke$1.f115140m = str8;
                    bookLevelUseCase$invoke$1.f115141n = str9;
                    bookLevelUseCase$invoke$1.f115142o = e;
                    bookLevelUseCase$invoke$1.f115145r = 3;
                    objM106200d = api2.m106200d(str7, str8, str9, bookLevelUseCase$invoke$1);
                    if (objM106200d == objF) {
                        return objF;
                    }
                    String str10 = str7;
                    illegalStateException = e;
                    objM106198b = objM106200d;
                    str4 = str10;
                    String str11 = str9;
                    str5 = str8;
                    str6 = str11;
                    Expects_androidKt.m101040b(illegalStateException, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6 + " (" + ((String) objM106198b) + ")");
                    return null;
                } catch (HttpException e4) {
                    e = e4;
                    bookLevelUseCase = this;
                    if (ServerImplKt.m106107d(e)) {
                        encrDataImpl = bookLevelUseCase.encryptedPreferences;
                        bookLevelUseCase$invoke$1.f115139l = null;
                        bookLevelUseCase$invoke$1.f115140m = null;
                        bookLevelUseCase$invoke$1.f115141n = null;
                        bookLevelUseCase$invoke$1.f115142o = null;
                        bookLevelUseCase$invoke$1.f115145r = 2;
                        if (ServerImplKt.m106105b(e, encrDataImpl, null, null, bookLevelUseCase$invoke$1) == objF) {
                            return objF;
                        }
                    } else if (e.m165455a() != 403) {
                        e.printStackTrace();
                        Unit unit = Unit.f175455a;
                    } else {
                        e.printStackTrace();
                        Unit unit2 = Unit.f175455a;
                    }
                    return null;
                }
            }
            if (i4 == 1) {
                String str12 = (String) bookLevelUseCase$invoke$1.f115142o;
                str8 = (String) bookLevelUseCase$invoke$1.f115141n;
                String str13 = (String) bookLevelUseCase$invoke$1.f115140m;
                bookLevelUseCase = (BookLevelUseCase) bookLevelUseCase$invoke$1.f115139l;
                try {
                    try {
                        ResultKt.m150695b(objM106198b);
                        str9 = str12;
                        str7 = str13;
                        try {
                            return ((Map) objM106198b).get(AppLovinEventTypes.USER_COMPLETED_LEVEL);
                        } catch (IllegalStateException e5) {
                            e = e5;
                            try {
                                Api api3 = bookLevelUseCase.api;
                                bookLevelUseCase$invoke$1.f115139l = str7;
                                bookLevelUseCase$invoke$1.f115140m = str8;
                                bookLevelUseCase$invoke$1.f115141n = str9;
                                bookLevelUseCase$invoke$1.f115142o = e;
                                bookLevelUseCase$invoke$1.f115145r = 3;
                                objM106200d = api3.m106200d(str7, str8, str9, bookLevelUseCase$invoke$1);
                                if (objM106200d == objF) {
                                    return objF;
                                }
                                String str14 = str7;
                                illegalStateException = e;
                                objM106198b = objM106200d;
                                str4 = str14;
                                String str15 = str9;
                                str5 = str8;
                                str6 = str15;
                                Expects_androidKt.m101040b(illegalStateException, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6 + " (" + ((String) objM106198b) + ")");
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                str4 = str7;
                                String str16 = str9;
                                str5 = str8;
                                str6 = str16;
                                Expects_androidKt.m101040b(th, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6);
                            }
                        }
                    } catch (HttpException e6) {
                        e = e6;
                        if (ServerImplKt.m106107d(e)) {
                            encrDataImpl = bookLevelUseCase.encryptedPreferences;
                            bookLevelUseCase$invoke$1.f115139l = null;
                            bookLevelUseCase$invoke$1.f115140m = null;
                            bookLevelUseCase$invoke$1.f115141n = null;
                            bookLevelUseCase$invoke$1.f115142o = null;
                            bookLevelUseCase$invoke$1.f115145r = 2;
                            if (ServerImplKt.m106105b(e, encrDataImpl, null, null, bookLevelUseCase$invoke$1) == objF) {
                                return objF;
                            }
                        } else if (e.m165455a() != 403 || e.m165455a() == 404) {
                            e.printStackTrace();
                            Unit unit3 = Unit.f175455a;
                        } else {
                            Expects_androidKt.m101041c(new SmartBookHttpException(e, "BookLevelUseCase"), null, 2, null);
                            Unit unit4 = Unit.f175455a;
                        }
                        return null;
                    }
                } catch (IllegalStateException e7) {
                    e = e7;
                    str9 = str12;
                    str7 = str13;
                    Api api4 = bookLevelUseCase.api;
                    bookLevelUseCase$invoke$1.f115139l = str7;
                    bookLevelUseCase$invoke$1.f115140m = str8;
                    bookLevelUseCase$invoke$1.f115141n = str9;
                    bookLevelUseCase$invoke$1.f115142o = e;
                    bookLevelUseCase$invoke$1.f115145r = 3;
                    objM106200d = api4.m106200d(str7, str8, str9, bookLevelUseCase$invoke$1);
                    if (objM106200d == objF) {
                        return objF;
                    }
                    String str17 = str7;
                    illegalStateException = e;
                    objM106198b = objM106200d;
                    str4 = str17;
                    String str18 = str9;
                    str5 = str8;
                    str6 = str18;
                    Expects_androidKt.m101040b(illegalStateException, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6 + " (" + ((String) objM106198b) + ")");
                    return null;
                }
            } else if (i4 == 2) {
                ResultKt.m150695b(objM106198b);
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                illegalStateException = (IllegalStateException) bookLevelUseCase$invoke$1.f115142o;
                str6 = (String) bookLevelUseCase$invoke$1.f115141n;
                str5 = (String) bookLevelUseCase$invoke$1.f115140m;
                str4 = (String) bookLevelUseCase$invoke$1.f115139l;
                try {
                    ResultKt.m150695b(objM106198b);
                    Expects_androidKt.m101040b(illegalStateException, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6 + " (" + ((String) objM106198b) + ")");
                } catch (Throwable th2) {
                    th = th2;
                    Expects_androidKt.m101040b(th, "BookLevelUseCase " + str4 + ": " + str5 + " " + str6);
                }
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        return null;
    }
}
