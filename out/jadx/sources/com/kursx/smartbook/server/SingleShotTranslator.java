package com.kursx.smartbook.server;

import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.GoogleHttpException;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.server.google.GoogleTextTranslator;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/SingleShotTranslator;", "", "Lcom/kursx/smartbook/server/google/GoogleTextTranslator;", "googleTextTranslator", "<init>", "(Lcom/kursx/smartbook/server/google/GoogleTextTranslator;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", NotificationCompat.CATEGORY_SERVICE, "book", "context", "Lcom/kursx/smartbook/server/ServerTranslation;", "a", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/server/TranslationUseCase;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/google/GoogleTextTranslator;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SingleShotTranslator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final GoogleTextTranslator googleTextTranslator;

    public SingleShotTranslator(GoogleTextTranslator googleTextTranslator) {
        Intrinsics.m151744j(googleTextTranslator, "googleTextTranslator");
        this.googleTextTranslator = googleTextTranslator;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m106119a(String str, Direction direction, TranslationUseCase translationUseCase, String str2, String str3, Continuation continuation) throws NoSuchAlgorithmException, CheckInternetConnection {
        SingleShotTranslator$translate$1 singleShotTranslator$translate$1;
        String str4;
        Object objMo106015b;
        String str5;
        TranslationResponse translationResponse;
        if (continuation instanceof SingleShotTranslator$translate$1) {
            singleShotTranslator$translate$1 = (SingleShotTranslator$translate$1) continuation;
            int i3 = singleShotTranslator$translate$1.f114576s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleShotTranslator$translate$1.f114576s = i3 - Integer.MIN_VALUE;
            } else {
                singleShotTranslator$translate$1 = new SingleShotTranslator$translate$1(this, continuation);
            }
        } else {
            singleShotTranslator$translate$1 = new SingleShotTranslator$translate$1(this, continuation);
        }
        SingleShotTranslator$translate$1 singleShotTranslator$translate$2 = singleShotTranslator$translate$1;
        Object objM106314a = singleShotTranslator$translate$2.f114574q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleShotTranslator$translate$2.f114576s;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    str3 = (String) singleShotTranslator$translate$2.f114573p;
                    str2 = (String) singleShotTranslator$translate$2.f114572o;
                    translationUseCase = (TranslationUseCase) singleShotTranslator$translate$2.f114571n;
                    direction = (Direction) singleShotTranslator$translate$2.f114570m;
                    str = (String) singleShotTranslator$translate$2.f114569l;
                    ResultKt.m150695b(objM106314a);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) singleShotTranslator$translate$2.f114569l;
                    ResultKt.m150695b(objM106314a);
                }
                translationResponse = (TranslationResponse) objM106314a;
                if (translationResponse != null) {
                    return new ServerTranslation(str5, translationResponse.getTranslator().getId(), translationResponse);
                }
                return null;
            }
            ResultKt.m150695b(objM106314a);
            if (translationUseCase.type() == TextTranslator.Text) {
                GoogleTextTranslator googleTextTranslator = this.googleTextTranslator;
                singleShotTranslator$translate$2.f114569l = str;
                singleShotTranslator$translate$2.f114570m = direction;
                singleShotTranslator$translate$2.f114571n = translationUseCase;
                singleShotTranslator$translate$2.f114572o = str2;
                singleShotTranslator$translate$2.f114573p = str3;
                singleShotTranslator$translate$2.f114576s = 1;
                objM106314a = googleTextTranslator.m106314a(str, direction, singleShotTranslator$translate$2);
                if (objM106314a == objF) {
                    return objF;
                }
            }
            str4 = str;
            TranslationUseCase translationUseCase2 = translationUseCase;
            Direction direction2 = direction;
            singleShotTranslator$translate$2.f114569l = str4;
            singleShotTranslator$translate$2.f114570m = null;
            singleShotTranslator$translate$2.f114571n = null;
            singleShotTranslator$translate$2.f114572o = null;
            singleShotTranslator$translate$2.f114573p = null;
            singleShotTranslator$translate$2.f114576s = 2;
            objMo106015b = translationUseCase2.mo106015b(str4, direction2, str2, str3, singleShotTranslator$translate$2);
            if (objMo106015b == objF) {
                return objF;
            }
            objM106314a = objMo106015b;
            str5 = str4;
            translationResponse = (TranslationResponse) objM106314a;
            if (translationResponse != null) {
                return new ServerTranslation(str5, translationResponse.getTranslator().getId(), translationResponse);
            }
            return null;
            ServerTranslation serverTranslation = (ServerTranslation) objM106314a;
            if (serverTranslation != null) {
                return serverTranslation;
            }
        } catch (GoogleHttpException unused) {
        } catch (TranslationException.TooLongText e3) {
            e3.printStackTrace();
        }
        str4 = str;
        TranslationUseCase translationUseCase3 = translationUseCase;
        Direction direction3 = direction;
        singleShotTranslator$translate$2.f114569l = str4;
        singleShotTranslator$translate$2.f114570m = null;
        singleShotTranslator$translate$2.f114571n = null;
        singleShotTranslator$translate$2.f114572o = null;
        singleShotTranslator$translate$2.f114573p = null;
        singleShotTranslator$translate$2.f114576s = 2;
        objMo106015b = translationUseCase3.mo106015b(str4, direction3, str2, str3, singleShotTranslator$translate$2);
        if (objMo106015b == objF) {
            return objF;
        }
        objM106314a = objMo106015b;
        str5 = str4;
        translationResponse = (TranslationResponse) objM106314a;
        if (translationResponse != null) {
            return new ServerTranslation(str5, translationResponse.getTranslator().getId(), translationResponse);
        }
        return null;
    }
}
