package com.kursx.smartbook.database.repository;

import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.database.dao.TextTranslationDao;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslationEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tables.Text_translation;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ8\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "", "Lcom/kursx/smartbook/database/dao/TextTranslationDao;", "dao", "<init>", "(Lcom/kursx/smartbook/database/dao/TextTranslationDao;)V", "Ltables/Text_translation;", "textTranslation", "Lcom/kursx/smartbook/entities/TextTranslationEntity;", "f", "(Ltables/Text_translation;)Lcom/kursx/smartbook/entities/TextTranslationEntity;", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "translator", "translation", "", "temporary", "", "e", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFirstDay", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/dao/TextTranslationDao;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextTranslationRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextTranslationDao dao;

    public TextTranslationRepository(TextTranslationDao dao) {
        Intrinsics.m151744j(dao, "dao");
        this.dao = dao;
    }

    /* JADX INFO: renamed from: f */
    private final TextTranslationEntity m101327f(Text_translation textTranslation) {
        TextTranslationEntity textTranslationEntity = new TextTranslationEntity(textTranslation.getHash(), textTranslation.getTranslator(), textTranslation.getDirection(), textTranslation.getTranslation(), textTranslation.getTemporary() == 1);
        textTranslationEntity.m102596a(textTranslation.get_id());
        return textTranslationEntity;
    }

    /* JADX INFO: renamed from: a */
    public final Object m101328a(Continuation continuation) {
        Object objMo101220a = this.dao.mo101220a(continuation);
        return objMo101220a == IntrinsicsKt.m151432f() ? objMo101220a : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m101329b(boolean z2, Continuation continuation) {
        TextTranslationRepository$deleteTemporary$1 textTranslationRepository$deleteTemporary$1;
        if (continuation instanceof TextTranslationRepository$deleteTemporary$1) {
            textTranslationRepository$deleteTemporary$1 = (TextTranslationRepository$deleteTemporary$1) continuation;
            int i3 = textTranslationRepository$deleteTemporary$1.f107615o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationRepository$deleteTemporary$1.f107615o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationRepository$deleteTemporary$1 = new TextTranslationRepository$deleteTemporary$1(this, continuation);
            }
        } else {
            textTranslationRepository$deleteTemporary$1 = new TextTranslationRepository$deleteTemporary$1(this, continuation);
        }
        Object obj = textTranslationRepository$deleteTemporary$1.f107613m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationRepository$deleteTemporary$1.f107615o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                TextTranslationDao textTranslationDao = this.dao;
                textTranslationRepository$deleteTemporary$1.f107612l = z2;
                textTranslationRepository$deleteTemporary$1.f107615o = 1;
                if (textTranslationDao.mo101224e(textTranslationRepository$deleteTemporary$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z3 = textTranslationRepository$deleteTemporary$1.f107612l;
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            Expects_androidKt.m101040b(th, "First day: " + z2);
            return Boxing.m151437e(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m101330c(String str, Direction direction, String str2, Continuation continuation) throws NoSuchAlgorithmException {
        TextTranslationRepository$find$1 textTranslationRepository$find$1;
        TextTranslationRepository textTranslationRepository;
        if (continuation instanceof TextTranslationRepository$find$1) {
            textTranslationRepository$find$1 = (TextTranslationRepository$find$1) continuation;
            int i3 = textTranslationRepository$find$1.f107619o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationRepository$find$1.f107619o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationRepository$find$1 = new TextTranslationRepository$find$1(this, continuation);
            }
        } else {
            textTranslationRepository$find$1 = new TextTranslationRepository$find$1(this, continuation);
        }
        Object objMo101222c = textTranslationRepository$find$1.f107617m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationRepository$find$1.f107619o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101222c);
            TextTranslationDao textTranslationDao = this.dao;
            String strM101055b = StringExtensions_androidKt.m101055b(str);
            String value = direction.getValue();
            textTranslationRepository$find$1.f107616l = this;
            textTranslationRepository$find$1.f107619o = 1;
            objMo101222c = textTranslationDao.mo101222c(strM101055b, value, str2, textTranslationRepository$find$1);
            if (objMo101222c == objF) {
                return objF;
            }
            textTranslationRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textTranslationRepository = (TextTranslationRepository) textTranslationRepository$find$1.f107616l;
            ResultKt.m150695b(objMo101222c);
        }
        Text_translation text_translation = (Text_translation) objMo101222c;
        if (text_translation != null) {
            return textTranslationRepository.m101327f(text_translation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m101331d(String str, Direction direction, Continuation continuation) throws NoSuchAlgorithmException {
        TextTranslationRepository$find$3 textTranslationRepository$find$3;
        TextTranslationRepository textTranslationRepository;
        if (continuation instanceof TextTranslationRepository$find$3) {
            textTranslationRepository$find$3 = (TextTranslationRepository$find$3) continuation;
            int i3 = textTranslationRepository$find$3.f107623o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationRepository$find$3.f107623o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationRepository$find$3 = new TextTranslationRepository$find$3(this, continuation);
            }
        } else {
            textTranslationRepository$find$3 = new TextTranslationRepository$find$3(this, continuation);
        }
        Object objMo101221b = textTranslationRepository$find$3.f107621m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationRepository$find$3.f107623o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101221b);
            TextTranslationDao textTranslationDao = this.dao;
            String strM101055b = StringExtensions_androidKt.m101055b(str);
            String value = direction.getValue();
            textTranslationRepository$find$3.f107620l = this;
            textTranslationRepository$find$3.f107623o = 1;
            objMo101221b = textTranslationDao.mo101221b(strM101055b, value, textTranslationRepository$find$3);
            if (objMo101221b == objF) {
                return objF;
            }
            textTranslationRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textTranslationRepository = (TextTranslationRepository) textTranslationRepository$find$3.f107620l;
            ResultKt.m150695b(objMo101221b);
        }
        Text_translation text_translation = (Text_translation) objMo101221b;
        if (text_translation != null) {
            return textTranslationRepository.m101327f(text_translation);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final Object m101332e(String str, Direction direction, String str2, String str3, boolean z2, Continuation continuation) {
        Object objMo101223d = this.dao.mo101223d(StringExtensions_androidKt.m101055b(str), str2, direction.getValue(), str3, z2, continuation);
        return objMo101223d == IntrinsicsKt.m151432f() ? objMo101223d : Unit.f175455a;
    }
}
