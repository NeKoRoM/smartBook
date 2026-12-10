package com.kursx.smartbook.database.repository;

import com.json.C13371cr;
import com.json.C13832nb;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.OfflineTranslationEntity;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tables.Offline_translation;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001aJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001f\u0010\u001aJ*\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0004\b#\u0010$J*\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020%2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b&\u0010'J*\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\"H\u0086@¢\u0006\u0004\b)\u0010*J.\u0010-\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020%2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0+2\u0006\u0010\u000e\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b-\u0010.J4\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0/2\u0006\u0010\u000e\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "dao", "<init>", "(Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;)V", "Ltables/Offline_translation;", "offlineTranslation", "Lcom/kursx/smartbook/entities/OfflineTranslationEntity;", C13832nb.f102296q, "(Ltables/Offline_translation;)Lcom/kursx/smartbook/entities/OfflineTranslationEntity;", "", "word", "translator", "direction", C13371cr.f99728n, "", "count", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translatorName", "", "m", "(Ljava/lang/String;)Z", "j", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Lcom/kursx/smartbook/entities/Direction;", "f", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "(Lcom/kursx/smartbook/entities/OfflineTranslationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "words", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/Translator;Ljava/util/List;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(Ljava/lang/Iterable;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OfflineTranslationRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OfflineTranslationDao dao;

    public OfflineTranslationRepository(OfflineTranslationDao dao) {
        Intrinsics.m151744j(dao, "dao");
        this.dao = dao;
    }

    /* JADX INFO: renamed from: n */
    private final OfflineTranslationEntity m101313n(Offline_translation offlineTranslation) {
        OfflineTranslationEntity offlineTranslationEntity = new OfflineTranslationEntity(offlineTranslation.getWord(), offlineTranslation.getTranslator(), offlineTranslation.getDirection(), offlineTranslation.getResponse(), 0, 16, null);
        offlineTranslationEntity.m102596a(offlineTranslation.get_id());
        return offlineTranslationEntity;
    }

    /* JADX INFO: renamed from: a */
    public final Object m101314a(Continuation continuation) {
        Object objMo101184a = this.dao.mo101184a(continuation);
        return objMo101184a == IntrinsicsKt.m151432f() ? objMo101184a : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00cf -> B:39:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m101315b(com.kursx.smartbook.entities.Translator r10, java.util.List r11, com.kursx.smartbook.entities.Direction r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.OfflineTranslationRepository.m101315b(com.kursx.smartbook.entities.Translator, java.util.List, com.kursx.smartbook.entities.Direction, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: c */
    public final Object m101316c(OfflineTranslationEntity offlineTranslationEntity, Continuation continuation) {
        OfflineTranslationRepository$create$1 offlineTranslationRepository$create$1;
        if (continuation instanceof OfflineTranslationRepository$create$1) {
            offlineTranslationRepository$create$1 = (OfflineTranslationRepository$create$1) continuation;
            int i3 = offlineTranslationRepository$create$1.f107594o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationRepository$create$1.f107594o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationRepository$create$1 = new OfflineTranslationRepository$create$1(this, continuation);
            }
        } else {
            offlineTranslationRepository$create$1 = new OfflineTranslationRepository$create$1(this, continuation);
        }
        OfflineTranslationRepository$create$1 offlineTranslationRepository$create$2 = offlineTranslationRepository$create$1;
        Object objM101225a = offlineTranslationRepository$create$2.f107592m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationRepository$create$2.f107594o;
        if (i4 == 0) {
            ResultKt.m150695b(objM101225a);
            if (!m101325m(offlineTranslationEntity.getTranslator())) {
                return Unit.f175455a;
            }
            OfflineTranslationDao offlineTranslationDao = this.dao;
            String word = offlineTranslationEntity.getWord();
            String translator = offlineTranslationEntity.getTranslator();
            String direction = offlineTranslationEntity.getDirection();
            String response = offlineTranslationEntity.getCom.ironsource.cr.n java.lang.String();
            offlineTranslationRepository$create$2.f107591l = offlineTranslationEntity;
            offlineTranslationRepository$create$2.f107594o = 1;
            objM101225a = OfflineTranslationDao.DefaultImpls.m101225a(offlineTranslationDao, word, translator, direction, response, 0, offlineTranslationRepository$create$2, 16, null);
            if (objM101225a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationEntity = (OfflineTranslationEntity) offlineTranslationRepository$create$2.f107591l;
            ResultKt.m150695b(objM101225a);
        }
        offlineTranslationEntity.m102596a(((Number) objM101225a).longValue());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m101317d(Translator translator, String str, String str2, Continuation continuation) {
        return m101318e(translator.getId(), str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m101318e(String str, String str2, String str3, Continuation continuation) {
        OfflineTranslationRepository$getCachedResponse$2 offlineTranslationRepository$getCachedResponse$2;
        if (continuation instanceof OfflineTranslationRepository$getCachedResponse$2) {
            offlineTranslationRepository$getCachedResponse$2 = (OfflineTranslationRepository$getCachedResponse$2) continuation;
            int i3 = offlineTranslationRepository$getCachedResponse$2.f107597n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationRepository$getCachedResponse$2.f107597n = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationRepository$getCachedResponse$2 = new OfflineTranslationRepository$getCachedResponse$2(this, continuation);
            }
        } else {
            offlineTranslationRepository$getCachedResponse$2 = new OfflineTranslationRepository$getCachedResponse$2(this, continuation);
        }
        Object objM101326o = offlineTranslationRepository$getCachedResponse$2.f107595l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationRepository$getCachedResponse$2.f107597n;
        if (i4 == 0) {
            ResultKt.m150695b(objM101326o);
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            offlineTranslationRepository$getCachedResponse$2.f107597n = 1;
            objM101326o = m101326o(lowerCase, str3, str, offlineTranslationRepository$getCachedResponse$2);
            if (objM101326o == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM101326o);
        }
        OfflineTranslationEntity offlineTranslationEntity = (OfflineTranslationEntity) objM101326o;
        if (offlineTranslationEntity != null) {
            return offlineTranslationEntity.getCom.ironsource.cr.n java.lang.String();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Object m101319f(String str, Direction direction, Continuation continuation) {
        return m101317d(WordTranslator.Oxford, str, direction.getValue(), continuation);
    }

    /* JADX INFO: renamed from: g */
    public final Object m101320g(String str, String str2, Continuation continuation) {
        return m101317d(WordTranslator.Reverso, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00dd -> B:40:0x00de). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m101321h(java.lang.Iterable r10, com.kursx.smartbook.entities.Direction r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.database.repository.OfflineTranslationRepository.m101321h(java.lang.Iterable, com.kursx.smartbook.entities.Direction, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public final Object m101322i(String str, String str2, Continuation continuation) {
        return m101317d(TextTranslator.Text, str, str2, continuation);
    }

    /* JADX INFO: renamed from: j */
    public final Object m101323j(String str, String str2, Continuation continuation) {
        return m101317d(WordTranslator.YandexWord, str, str2, continuation);
    }

    /* JADX INFO: renamed from: k */
    public final Object m101324k(String str, String str2, String str3, String str4, int i3, Continuation continuation) {
        return this.dao.mo101186c(str, str2, str3, str4, i3, continuation);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m101325m(String translatorName) {
        Intrinsics.m151744j(translatorName, "translatorName");
        Translator.Companion companion = Translator.INSTANCE;
        List listP0 = CollectionsKt.m151102P0(companion.m102633g(), companion.m102629c());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Translator) it.next()).getId());
        }
        return arrayList.contains(translatorName) || Intrinsics.m151739e(translatorName, TextTranslator.Text.getId());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m101326o(String str, String str2, String str3, Continuation continuation) {
        OfflineTranslationRepository$translation$1 offlineTranslationRepository$translation$1;
        OfflineTranslationRepository offlineTranslationRepository;
        if (continuation instanceof OfflineTranslationRepository$translation$1) {
            offlineTranslationRepository$translation$1 = (OfflineTranslationRepository$translation$1) continuation;
            int i3 = offlineTranslationRepository$translation$1.f107610o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                offlineTranslationRepository$translation$1.f107610o = i3 - Integer.MIN_VALUE;
            } else {
                offlineTranslationRepository$translation$1 = new OfflineTranslationRepository$translation$1(this, continuation);
            }
        } else {
            offlineTranslationRepository$translation$1 = new OfflineTranslationRepository$translation$1(this, continuation);
        }
        Object objMo101187d = offlineTranslationRepository$translation$1.f107608m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = offlineTranslationRepository$translation$1.f107610o;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101187d);
            if (!m101325m(str3)) {
                return null;
            }
            OfflineTranslationDao offlineTranslationDao = this.dao;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            offlineTranslationRepository$translation$1.f107607l = this;
            offlineTranslationRepository$translation$1.f107610o = 1;
            objMo101187d = offlineTranslationDao.mo101187d(lowerCase, str2, str3, offlineTranslationRepository$translation$1);
            if (objMo101187d == objF) {
                return objF;
            }
            offlineTranslationRepository = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offlineTranslationRepository = (OfflineTranslationRepository) offlineTranslationRepository$translation$1.f107607l;
            ResultKt.m150695b(objMo101187d);
        }
        Offline_translation offline_translation = (Offline_translation) objMo101187d;
        if (offline_translation != null) {
            return offlineTranslationRepository.m101313n(offline_translation);
        }
        return null;
    }
}
