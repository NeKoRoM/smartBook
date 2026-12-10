package com.kursx.smartbook.p211db.repository;

import android.database.sqlite.SQLiteConstraintException;
import com.google.android.gms.drive.MetadataChangeSet;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import tables.Recommendation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$insert$1", m151441f = "RecommendationsRepository.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class RecommendationsRepositoryImpl$insert$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f108115l;

    /* JADX INFO: renamed from: m */
    Object f108116m;

    /* JADX INFO: renamed from: n */
    int f108117n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RecommendationEntity f108118o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ RecommendationsRepositoryImpl f108119p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationsRepositoryImpl$insert$1(RecommendationEntity recommendationEntity, RecommendationsRepositoryImpl recommendationsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.f108118o = recommendationEntity;
        this.f108119p = recommendationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RecommendationsRepositoryImpl$insert$1(this.f108118o, this.f108119p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RecommendationsRepositoryImpl$insert$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x013c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String language;
        String str;
        RecommendationsDao recommendationsDao;
        String str2;
        String str3;
        HashMap map;
        Object hashSet;
        MutableSharedFlow mutableSharedFlow;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108117n;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                language = (String) this.f108116m;
                str = (String) this.f108115l;
                try {
                    ResultKt.m150695b(obj);
                    this.f108118o.setId((int) ((Number) obj).longValue());
                } catch (SQLiteConstraintException unused) {
                    recommendationsDao = this.f108119p.dao;
                    this.f108115l = str;
                    this.f108116m = language;
                    this.f108117n = 3;
                    if (recommendationsDao.mo101210c(str, language, this) == objF) {
                        return objF;
                    }
                    str2 = str;
                    RecommendationsDao recommendationsDao2 = this.f108119p.dao;
                    this.f108115l = str2;
                    this.f108116m = language;
                    this.f108117n = 4;
                    obj = recommendationsDao2.mo101216i(str2, language, this);
                    if (obj == objF) {
                        return objF;
                    }
                    str3 = str2;
                    Intrinsics.m151741g(obj);
                    if (((Recommendation) obj).getCount() >= this.f108119p.prefs.m104943d(KeyValue.INSTANCE.m104918r())) {
                        map = this.f108119p.map;
                        hashSet = map.get(language);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(language, hashSet);
                        }
                        ((HashSet) hashSet).add(str3);
                        if (this.f108119p.m101637s()) {
                            this.f108115l = null;
                            this.f108116m = null;
                            this.f108117n = 5;
                            if (mutableSharedFlow.emit(str3, this) == objF) {
                                return objF;
                            }
                        }
                    }
                }
            } else if (i3 == 3) {
                language = (String) this.f108116m;
                str2 = (String) this.f108115l;
                ResultKt.m150695b(obj);
                RecommendationsDao recommendationsDao3 = this.f108119p.dao;
                this.f108115l = str2;
                this.f108116m = language;
                this.f108117n = 4;
                obj = recommendationsDao3.mo101216i(str2, language, this);
                if (obj == objF) {
                    return objF;
                }
                str3 = str2;
                Intrinsics.m151741g(obj);
                if (((Recommendation) obj).getCount() >= this.f108119p.prefs.m104943d(KeyValue.INSTANCE.m104918r())) {
                    map = this.f108119p.map;
                    hashSet = map.get(language);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(language, hashSet);
                    }
                    ((HashSet) hashSet).add(str3);
                    if (this.f108119p.m101637s()) {
                        this.f108115l = null;
                        this.f108116m = null;
                        this.f108117n = 5;
                        if (mutableSharedFlow.emit(str3, this) == objF) {
                            return objF;
                        }
                    }
                }
            } else if (i3 == 4) {
                language = (String) this.f108116m;
                str3 = (String) this.f108115l;
                ResultKt.m150695b(obj);
                Intrinsics.m151741g(obj);
                if (((Recommendation) obj).getCount() >= this.f108119p.prefs.m104943d(KeyValue.INSTANCE.m104918r())) {
                    map = this.f108119p.map;
                    hashSet = map.get(language);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(language, hashSet);
                    }
                    ((HashSet) hashSet).add(str3);
                    if (this.f108119p.m101637s() && (mutableSharedFlow = (MutableSharedFlow) this.f108119p.dataChangedFlow.get(language)) != null) {
                        this.f108115l = null;
                        this.f108116m = null;
                        this.f108117n = 5;
                        if (mutableSharedFlow.emit(str3, this) == objF) {
                            return objF;
                        }
                    }
                }
            } else {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        Direction direction = new Direction(this.f108118o.getLanguage(), this.f108119p.prefs.m104959v());
        KnownWordsDao knownWordsDao = this.f108119p.knowWordsDao;
        String word = this.f108118o.getWord();
        this.f108117n = 1;
        obj = knownWordsDao.mo101169h(direction, word, this);
        if (obj == objF) {
            return objF;
        }
        if (((Boolean) obj).booleanValue()) {
            return Unit.f175455a;
        }
        String word2 = this.f108118o.getWord();
        language = this.f108118o.getLanguage();
        try {
            RecommendationsDao recommendationsDao4 = this.f108119p.dao;
            this.f108115l = word2;
            this.f108116m = language;
            this.f108117n = 2;
            Object objMo101213f = recommendationsDao4.mo101213f(word2, language, this);
            if (objMo101213f == objF) {
                return objF;
            }
            str = word2;
            obj = objMo101213f;
            this.f108118o.setId((int) ((Number) obj).longValue());
            return Unit.f175455a;
        } catch (SQLiteConstraintException unused2) {
            str = word2;
            recommendationsDao = this.f108119p.dao;
            this.f108115l = str;
            this.f108116m = language;
            this.f108117n = 3;
            if (recommendationsDao.mo101210c(str, language, this) == objF) {
                return objF;
            }
            str2 = str;
            RecommendationsDao recommendationsDao5 = this.f108119p.dao;
            this.f108115l = str2;
            this.f108116m = language;
            this.f108117n = 4;
            obj = recommendationsDao5.mo101216i(str2, language, this);
            if (obj == objF) {
                return objF;
            }
            str3 = str2;
            Intrinsics.m151741g(obj);
            if (((Recommendation) obj).getCount() >= this.f108119p.prefs.m104943d(KeyValue.INSTANCE.m104918r())) {
                map = this.f108119p.map;
                hashSet = map.get(language);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(language, hashSet);
                }
                ((HashSet) hashSet).add(str3);
                if (this.f108119p.m101637s()) {
                    this.f108115l = null;
                    this.f108116m = null;
                    this.f108117n = 5;
                    if (mutableSharedFlow.emit(str3, this) == objF) {
                        return objF;
                    }
                }
            }
        }
    }
}
