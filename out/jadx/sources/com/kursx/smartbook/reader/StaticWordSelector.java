package com.kursx.smartbook.reader;

import com.json.C12918ad;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cRb\u0010&\u001aJ\u0012\u0004\u0012\u00020\u000b\u0012@\u0012>\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u001fj\b\u0012\u0004\u0012\u00020\u000b` 0\u001ej\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u001fj\b\u0012\u0004\u0012\u00020\u000b` `!0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%Rb\u0010(\u001aJ\u0012\u0004\u0012\u00020\u000b\u0012@\u0012>\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000f0\u001ej\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000f`!0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b'\u0010%¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/reader/StaticWordSelector;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/dao/WordsDao;)V", "", "f", "()V", "", C12918ad.f95477p, "word", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "text", "translation", "pos", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/HashMap;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "h", "()Ljava/util/concurrent/ConcurrentHashMap;", "words", "g", "phrases", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StaticWordSelector implements WordSelector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConcurrentHashMap words;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ConcurrentHashMap phrases;

    public StaticWordSelector(CoroutineScope applicationScope, WordsDao wordsDao) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        this.applicationScope = applicationScope;
        this.wordsDao = wordsDao;
        this.words = new ConcurrentHashMap();
        this.phrases = new ConcurrentHashMap();
    }

    @Override // com.kursx.smartbook.p211db.dao.WordSelector
    /* JADX INFO: renamed from: a */
    public String mo101472a(String lang, String word) {
        HashSet hashSet;
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(word, "word");
        HashMap map = (HashMap) getWords().get(lang);
        if (map == null || (hashSet = (HashSet) map.get(StringExtensionsKt.m108765d(word))) == null) {
            return null;
        }
        return CollectionsKt.m151091E0(hashSet, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.p211db.dao.WordSelector
    /* JADX INFO: renamed from: b */
    public Object mo101473b(String str, String str2, Continuation continuation) {
        StaticWordSelector$delete$1 staticWordSelector$delete$1;
        StaticWordSelector staticWordSelector;
        HashMap map;
        if (continuation instanceof StaticWordSelector$delete$1) {
            staticWordSelector$delete$1 = (StaticWordSelector$delete$1) continuation;
            int i3 = staticWordSelector$delete$1.f113009q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                staticWordSelector$delete$1.f113009q = i3 - Integer.MIN_VALUE;
            } else {
                staticWordSelector$delete$1 = new StaticWordSelector$delete$1(this, continuation);
            }
        } else {
            staticWordSelector$delete$1 = new StaticWordSelector$delete$1(this, continuation);
        }
        Object objMo101480g = staticWordSelector$delete$1.f113007o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = staticWordSelector$delete$1.f113009q;
        if (i4 == 0) {
            ResultKt.m150695b(objMo101480g);
            HashMap map2 = (HashMap) getWords().get(str);
            if (map2 != null) {
            }
            String str3 = (String) CollectionsKt.m151154x0(StringsKt.m157995O0(str2, new String[]{" "}, false, 0, 6, null), 0);
            if (str3 != null && (map = (HashMap) getPhrases().get(str)) != null) {
            }
            WordsDao wordsDao = this.wordsDao;
            staticWordSelector$delete$1.f113004l = this;
            staticWordSelector$delete$1.f113005m = str;
            staticWordSelector$delete$1.f113006n = str2;
            staticWordSelector$delete$1.f113009q = 1;
            objMo101480g = wordsDao.mo101480g(str, str2, staticWordSelector$delete$1);
            if (objMo101480g == objF) {
                return objF;
            }
            staticWordSelector = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) staticWordSelector$delete$1.f113006n;
            str = (String) staticWordSelector$delete$1.f113005m;
            staticWordSelector = (StaticWordSelector) staticWordSelector$delete$1.f113004l;
            ResultKt.m150695b(objMo101480g);
        }
        for (WordCard wordCard : (List) objMo101480g) {
            Iterator it = wordCard.getTranslations().iterator();
            while (it.hasNext()) {
                staticWordSelector.mo101475e(str2, ((WordCard.Translation) it.next()).getText(), str, Word.INSTANCE.getParts()[wordCard.getPartOfSpeechIndex()]);
            }
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordSelector
    /* JADX INFO: renamed from: d */
    public ArrayList mo101474d(String lang, String word) {
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(word, "word");
        HashMap map = (HashMap) getPhrases().get(lang);
        if (map != null) {
            return (ArrayList) map.get(StringExtensionsKt.m108765d(word));
        }
        return null;
    }

    @Override // com.kursx.smartbook.p211db.dao.WordSelector
    /* JADX INFO: renamed from: e */
    public void mo101475e(String text, String translation, String lang, String pos) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(pos, "pos");
        if (StringsKt.m158007W(text, " ", false, 2, null)) {
            List listO0 = StringsKt.m157995O0(StringExtensionsKt.m108765d(text), new String[]{" "}, false, 0, 6, null);
            ConcurrentHashMap phrases = getPhrases();
            Object map = phrases.get(lang);
            if (map == null && (objPutIfAbsent2 = phrases.putIfAbsent(lang, (map = new HashMap()))) != null) {
                map = objPutIfAbsent2;
            }
            Intrinsics.m151743i(map, "getOrPut(...)");
            Map map2 = (Map) map;
            Object obj = listO0.get(0);
            Object arrayList = map2.get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(obj, arrayList);
            }
            ((ArrayList) arrayList).add(StringExtensionsKt.m108765d(text));
        }
        ConcurrentHashMap words = getWords();
        Object map3 = words.get(lang);
        if (map3 == null && (objPutIfAbsent = words.putIfAbsent(lang, (map3 = new HashMap()))) != null) {
            map3 = objPutIfAbsent;
        }
        Intrinsics.m151743i(map3, "getOrPut(...)");
        Map map4 = (Map) map3;
        String strM108765d = StringExtensionsKt.m108765d(text);
        Object hashSet = map4.get(strM108765d);
        if (hashSet == null) {
            hashSet = new HashSet();
            map4.put(strM108765d, hashSet);
        }
        ((HashSet) hashSet).add(translation);
    }

    @Override // com.kursx.smartbook.p211db.dao.WordSelector
    /* JADX INFO: renamed from: f */
    public void mo101476f() {
        getWords().clear();
        getPhrases().clear();
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new StaticWordSelector$refresh$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public ConcurrentHashMap getPhrases() {
        return this.phrases;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public ConcurrentHashMap getWords() {
        return this.words;
    }
}
