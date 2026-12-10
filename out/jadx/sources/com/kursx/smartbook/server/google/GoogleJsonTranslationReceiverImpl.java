package com.kursx.smartbook.server.google;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.GoogleHttpException;
import com.kursx.smartbook.server.exception.GoogleHttpException429;
import com.kursx.smartbook.server.exception.GoogleHttpException500;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.InterruptibleKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiverImpl;", "Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "Lcom/kursx/smartbook/server/google/GoogleWordApi;", "googleApi", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/server/google/GoogleWordApi;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", "error", "c", "(Ljava/lang/String;)Ljava/lang/String;", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "f", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/google/GoogleWordApi;", "Lcom/kursx/smartbook/shared/NetworkManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleJsonTranslationReceiverImpl implements GoogleJsonTranslationReceiver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final GoogleWordApi googleApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: com.kursx.smartbook.server.google.GoogleJsonTranslationReceiverImpl$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.server.google.GoogleJsonTranslationReceiverImpl", m151441f = "GoogleJsonTranslationReceiver.kt", m151442l = {75, 76}, m151443m = "invoke")
    static final class C153301 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f114772l;

        /* JADX INFO: renamed from: m */
        Object f114773m;

        /* JADX INFO: renamed from: n */
        Object f114774n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f114775o;

        /* JADX INFO: renamed from: q */
        int f114777q;

        C153301(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f114775o = obj;
            this.f114777q |= Integer.MIN_VALUE;
            return GoogleJsonTranslationReceiverImpl.this.invoke(null, null, this);
        }
    }

    public GoogleJsonTranslationReceiverImpl(GoogleWordApi googleApi, NetworkManager networkManager, EncrDataImpl encrData) {
        Intrinsics.m151744j(googleApi, "googleApi");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(encrData, "encrData");
        this.googleApi = googleApi;
        this.networkManager = networkManager;
        this.encrData = encrData;
    }

    /* JADX INFO: renamed from: c */
    private final String m106306c(String error) {
        return StringsKt.m158044o1(new Regex("<style.*<\\/style>").m157912j(StringsKt.m157963J(new Regex("<main [a-zA-Z=\\-\" 0-9,;\\/]+>").m157912j(new Regex("<meta [a-zA-Z=\\-\" 0-9,;\\/]+>").m157912j(new Regex("<html lang=[a-z]+>").m157912j(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(error, "<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">", "", false, 4, null), "<span id=logo aria-label=Google role=img></span></a>", "", false, 4, null), "<span id=logo aria-label=Google></span>", "", false, 4, null), "<!DOCTYPE html>", "", false, 4, null), "<a href=//www.google.com>", "", false, 4, null), "<a href=//www.google.com/>", "", false, 4, null), "!!1", "", false, 4, null), "<ins>", "", false, 4, null), "</ins>", "", false, 4, null), "</ins>", "", false, 4, null), "<p>", " ", false, 4, null), "<b>", " ", false, 4, null), "</b>", " ", false, 4, null), "<title>", "", false, 4, null), "<html>", "", false, 4, null), "<head>", "", false, 4, null), "</title>", "", false, 4, null), ""), ""), ""), "</main>", "", false, 4, null), "")).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final String m106307g(ResponseBody responseBody) {
        return responseBody.string();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x0204  */
    /* JADX WARN: Code duplicated, block: B:130:0x0208  */
    /* JADX WARN: Code duplicated, block: B:132:0x0236  */
    /* JADX WARN: Code duplicated, block: B:134:0x025c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0282  */
    /* JADX WARN: Code duplicated, block: B:76:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a8  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ed, code lost:
    
        r0 = 1800;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x0208, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x0236, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x025c, please report this as an issue */
    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(String str, Direction direction, Continuation continuation) throws GoogleHttpException, CheckInternetConnection {
        C153301 c153301;
        int i3;
        String str2;
        Direction direction2;
        GoogleJsonTranslationReceiverImpl googleJsonTranslationReceiverImpl;
        Object obj;
        Object obj2;
        GoogleJsonTranslationReceiverImpl googleJsonTranslationReceiverImpl2;
        Object obj3;
        Object objM158510c;
        String str3;
        Response responseM165457d;
        String strM106306c;
        int iM165455a;
        ResponseBody responseBodyM165520d;
        String strString;
        if (continuation instanceof C153301) {
            c153301 = (C153301) continuation;
            int i4 = c153301.f114777q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c153301.f114777q = i4 - Integer.MIN_VALUE;
            } else {
                c153301 = new C153301(continuation);
            }
        } else {
            c153301 = new C153301(continuation);
        }
        Object obj4 = c153301.f114775o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = c153301.f114777q;
        if (i5 != 0) {
            if (i5 == 1) {
                direction2 = (Direction) c153301.f114774n;
                str2 = (String) c153301.f114773m;
                googleJsonTranslationReceiverImpl2 = (GoogleJsonTranslationReceiverImpl) c153301.f114772l;
                try {
                    try {
                        ResultKt.m150695b(obj4);
                        obj3 = obj4;
                        obj2 = objF;
                        try {
                            final ResponseBody responseBody = (ResponseBody) obj3;
                            Function0 function0 = new Function0() { // from class: com.kursx.smartbook.server.google.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GoogleJsonTranslationReceiverImpl.m106307g(responseBody);
                                }
                            };
                            c153301.f114772l = googleJsonTranslationReceiverImpl2;
                            c153301.f114773m = str2;
                            c153301.f114774n = direction2;
                            c153301.f114777q = 2;
                            obj = null;
                            try {
                                objM158510c = InterruptibleKt.m158510c(null, function0, c153301, 1, null);
                                if (objM158510c == obj2) {
                                    return obj2;
                                }
                                obj4 = objM158510c;
                                str3 = str2;
                                googleJsonTranslationReceiverImpl = googleJsonTranslationReceiverImpl2;
                                return (String) obj4;
                            } catch (IOException e3) {
                                e = e3;
                                googleJsonTranslationReceiverImpl = googleJsonTranslationReceiverImpl2;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            obj = null;
                        }
                    } catch (HttpException e5) {
                        e = e5;
                        googleJsonTranslationReceiverImpl = googleJsonTranslationReceiverImpl2;
                        responseM165457d = e.m165457d();
                        if (responseM165457d != null) {
                            strM106306c = "";
                        } else {
                            strM106306c = "";
                        }
                        iM165455a = e.m165455a();
                        if (iM165455a == 414) {
                            throw TranslationException.TooLongText.f114765b;
                        }
                        if (iM165455a == 429) {
                            throw new GoogleHttpException429(e, str2.length() + " " + direction2.getValue() + " " + str2);
                        }
                        if (iM165455a == 500) {
                            throw new GoogleHttpException500(e, str2.length() + " " + direction2.getValue() + " " + str2);
                        }
                        GoogleHttpException googleHttpException = new GoogleHttpException(e, "GoogleJsonTranslationReceiver " + str2.length() + " " + direction2.getValue() + " " + str2);
                        LoggerKt.m108355b(googleHttpException, strM106306c);
                        throw googleHttpException;
                    }
                } catch (IOException e6) {
                    e = e6;
                    googleJsonTranslationReceiverImpl = googleJsonTranslationReceiverImpl2;
                    obj = null;
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                direction2 = (Direction) c153301.f114774n;
                str3 = (String) c153301.f114773m;
                googleJsonTranslationReceiverImpl = (GoogleJsonTranslationReceiverImpl) c153301.f114772l;
                try {
                    try {
                        ResultKt.m150695b(obj4);
                        obj = null;
                        try {
                            return (String) obj4;
                        } catch (IOException e7) {
                            e = e7;
                        }
                    } catch (HttpException e8) {
                        e = e8;
                        str2 = str3;
                        responseM165457d = e.m165457d();
                        if (responseM165457d != null || (responseBodyM165520d = responseM165457d.m165520d()) == null || (strString = responseBodyM165520d.string()) == null || (strM106306c = googleJsonTranslationReceiverImpl.m106306c(strString)) == null) {
                            strM106306c = "";
                        }
                        iM165455a = e.m165455a();
                        if (iM165455a == 414) {
                            throw TranslationException.TooLongText.f114765b;
                        }
                        if (iM165455a == 429) {
                            throw new GoogleHttpException429(e, str2.length() + " " + direction2.getValue() + " " + str2);
                        }
                        if (iM165455a == 500) {
                            throw new GoogleHttpException500(e, str2.length() + " " + direction2.getValue() + " " + str2);
                        }
                        GoogleHttpException googleHttpException2 = new GoogleHttpException(e, "GoogleJsonTranslationReceiver " + str2.length() + " " + direction2.getValue() + " " + str2);
                        LoggerKt.m108355b(googleHttpException2, strM106306c);
                        throw googleHttpException2;
                    }
                } catch (IOException e9) {
                    e = e9;
                    obj = null;
                }
            }
            obj = null;
        } else {
            ResultKt.m150695b(obj4);
            EncrDataImpl encrDataImpl = this.encrData;
            if (encrDataImpl.getPreferences().m119169q(ASCIISecrets.f117213a.m108155x(), 0) == ContextExtensionsKt.m101035g(encrDataImpl.getContext())) {
                throw TranslationException.AppUpdateNeeded.f114763b;
            }
            GoogleJsonTranslationReceiver.Companion companion = GoogleJsonTranslationReceiver.INSTANCE;
            String strM106304b = companion.m106304b(direction.getFrom());
            String strM106304b2 = companion.m106304b(direction.getTo());
            if (!companion.m106303a().contains(strM106304b) || !companion.m106303a().contains(strM106304b2)) {
                return null;
            }
            if (Intrinsics.m151739e(strM106304b, strM106304b2)) {
                throw new TranslationException.SameLanguage(strM106304b);
            }
            String from = direction.getFrom();
            int iHashCode = from.hashCode();
            if (iHashCode != 3116) {
                if (iHashCode != 3329) {
                    if (iHashCode != 3383) {
                        if (iHashCode != 3428) {
                            if (iHashCode != 3693) {
                                if (iHashCode != 3886) {
                                    i3 = 2999;
                                } else {
                                    i3 = 2999;
                                }
                            } else if (from.equals("ta")) {
                                i3 = 2600;
                            } else {
                                i3 = 2999;
                            }
                        } else if (from.equals("ko")) {
                            i3 = IronSourceConstants.IS_CAP_PLACEMENT;
                        } else {
                            i3 = 2999;
                        }
                    } else if (from.equals("ja")) {
                        i3 = 1950;
                    } else {
                        i3 = 2999;
                    }
                } else if (from.equals("hi")) {
                    i3 = 2100;
                } else {
                    i3 = 2999;
                }
            } else if (from.equals("am")) {
                i3 = 2900;
            } else {
                i3 = 2999;
            }
            if (str.length() > i3) {
                throw TranslationException.TooLongText.f114765b;
            }
            try {
                try {
                    GoogleWordApi googleWordApi = this.googleApi;
                    String strJ = StringsKt.m157963J(str, C14170v8.i.f104244c, "%26", false, 4, null);
                    c153301.f114772l = this;
                    c153301.f114773m = str;
                    c153301.f114774n = direction;
                    c153301.f114777q = 1;
                    obj2 = objF;
                    try {
                        Object objM106322a = GoogleWordApi.DefaultImpls.m106322a(googleWordApi, strM106304b, strM106304b2, strJ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c153301, 2097144, null);
                        if (objM106322a == obj2) {
                            return obj2;
                        }
                        str2 = str;
                        googleJsonTranslationReceiverImpl2 = this;
                        obj3 = objM106322a;
                        direction2 = direction;
                        final ResponseBody responseBody2 = (ResponseBody) obj3;
                        Function0 function1 = new Function0() { // from class: com.kursx.smartbook.server.google.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GoogleJsonTranslationReceiverImpl.m106307g(responseBody2);
                            }
                        };
                        c153301.f114772l = googleJsonTranslationReceiverImpl2;
                        c153301.f114773m = str2;
                        c153301.f114774n = direction2;
                        c153301.f114777q = 2;
                        obj = null;
                        objM158510c = InterruptibleKt.m158510c(null, function1, c153301, 1, null);
                        if (objM158510c == obj2) {
                            return obj2;
                        }
                        obj4 = objM158510c;
                        str3 = str2;
                        googleJsonTranslationReceiverImpl = googleJsonTranslationReceiverImpl2;
                        return (String) obj4;
                    } catch (IOException e10) {
                        e = e10;
                        obj = null;
                        googleJsonTranslationReceiverImpl = this;
                    }
                } catch (IOException e11) {
                    e = e11;
                    obj = null;
                }
            } catch (HttpException e12) {
                e = e12;
                str2 = str;
                direction2 = direction;
                googleJsonTranslationReceiverImpl = this;
                responseM165457d = e.m165457d();
                if (responseM165457d != null) {
                    strM106306c = "";
                } else {
                    strM106306c = "";
                }
                iM165455a = e.m165455a();
                if (iM165455a == 414) {
                    throw TranslationException.TooLongText.f114765b;
                }
                if (iM165455a == 429) {
                    throw new GoogleHttpException429(e, str2.length() + " " + direction2.getValue() + " " + str2);
                }
                if (iM165455a == 500) {
                    throw new GoogleHttpException500(e, str2.length() + " " + direction2.getValue() + " " + str2);
                }
                GoogleHttpException googleHttpException3 = new GoogleHttpException(e, "GoogleJsonTranslationReceiver " + str2.length() + " " + direction2.getValue() + " " + str2);
                LoggerKt.m108355b(googleHttpException3, strM106306c);
                throw googleHttpException3;
            }
        }
        if (IOExtensionsKt.m106285h(e) || !googleJsonTranslationReceiverImpl.networkManager.m108359b()) {
            throw new CheckInternetConnection(e);
        }
        e.printStackTrace();
        return obj;
    }
}
