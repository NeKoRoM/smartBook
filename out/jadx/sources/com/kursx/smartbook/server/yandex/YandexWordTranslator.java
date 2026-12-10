package com.kursx.smartbook.server.yandex;

import com.google.gson.Gson;
import com.json.C14330zk;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/server/yandex/YandexWordTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/yandex/YandexWordResponse;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/entities/WordTranslator;", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "text", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "c", "Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/shared/NetworkManager;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class YandexWordTranslator implements TranslationUseCase<YandexWordResponse> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    public YandexWordTranslator(CoroutineScope applicationScope, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        this.applicationScope = applicationScope;
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.server = server;
        this.networkManager = networkManager;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return ExtensionsKt.m106055b(WordTranslator.YandexWord).mo106362a(direction);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws CheckInternetConnection {
        YandexWordTranslator$translate$1 yandexWordTranslator$translate$1;
        String str4;
        String str5;
        String str6;
        Ref.ObjectRef objectRef;
        YandexWordTranslator yandexWordTranslator;
        Direction direction2;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Direction direction3;
        YandexWordTranslator yandexWordTranslator2;
        List list;
        ServerTranslation serverTranslation;
        TranslationResponse translationResponseM106111b;
        YandexWordResponse yandexWordResponse;
        if (continuation instanceof YandexWordTranslator$translate$1) {
            yandexWordTranslator$translate$1 = (YandexWordTranslator$translate$1) continuation;
            int i3 = yandexWordTranslator$translate$1.f115193u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yandexWordTranslator$translate$1.f115193u = i3 - Integer.MIN_VALUE;
            } else {
                yandexWordTranslator$translate$1 = new YandexWordTranslator$translate$1(this, continuation);
            }
        } else {
            yandexWordTranslator$translate$1 = new YandexWordTranslator$translate$1(this, continuation);
        }
        YandexWordTranslator$translate$1 yandexWordTranslator$translate$2 = yandexWordTranslator$translate$1;
        Object objMo106077e = yandexWordTranslator$translate$2.f115191s;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = yandexWordTranslator$translate$2.f115193u;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef = (Ref.ObjectRef) yandexWordTranslator$translate$2.f115190r;
                objectRef2 = (Ref.ObjectRef) yandexWordTranslator$translate$2.f115189q;
                String str7 = (String) yandexWordTranslator$translate$2.f115188p;
                String str8 = (String) yandexWordTranslator$translate$2.f115187o;
                Direction direction4 = (Direction) yandexWordTranslator$translate$2.f115186n;
                str4 = (String) yandexWordTranslator$translate$2.f115185m;
                YandexWordTranslator yandexWordTranslator3 = (YandexWordTranslator) yandexWordTranslator$translate$2.f115184l;
                ResultKt.m150695b(objMo106077e);
                str6 = str7;
                yandexWordTranslator = yandexWordTranslator3;
                str5 = str8;
                direction2 = direction4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef3 = (Ref.ObjectRef) yandexWordTranslator$translate$2.f115186n;
                direction3 = (Direction) yandexWordTranslator$translate$2.f115185m;
                yandexWordTranslator2 = (YandexWordTranslator) yandexWordTranslator$translate$2.f115184l;
                ResultKt.m150695b(objMo106077e);
            }
            list = (List) objMo106077e;
            if (list != null && (serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list)) != null) {
                translationResponseM106111b = serverTranslation.m106111b();
                if (translationResponseM106111b instanceof YandexWordResponse) {
                    yandexWordResponse = (YandexWordResponse) translationResponseM106111b;
                } else {
                    yandexWordResponse = null;
                }
                objectRef3.f175969b = yandexWordResponse;
                BuildersKt__Builders_commonKt.m158294d(yandexWordTranslator2.applicationScope, null, null, new YandexWordTranslator$translate$2$1(yandexWordTranslator2, serverTranslation, direction3, null), 3, null);
            }
            objectRef2 = objectRef3;
            return objectRef2.f175969b;
        }
        ResultKt.m150695b(objMo106077e);
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        OfflineTranslationRepository offlineTranslationRepository = this.offlineTranslationRepository;
        String value = direction.getValue();
        yandexWordTranslator$translate$2.f115184l = this;
        yandexWordTranslator$translate$2.f115185m = str;
        yandexWordTranslator$translate$2.f115186n = direction;
        yandexWordTranslator$translate$2.f115187o = str2;
        yandexWordTranslator$translate$2.f115188p = str3;
        yandexWordTranslator$translate$2.f115189q = objectRef4;
        yandexWordTranslator$translate$2.f115190r = objectRef4;
        yandexWordTranslator$translate$2.f115193u = 1;
        Object objM101323j = offlineTranslationRepository.m101323j(str, value, yandexWordTranslator$translate$2);
        if (objM101323j == objF) {
            return objF;
        }
        str4 = str;
        str5 = str2;
        str6 = str3;
        objectRef = objectRef4;
        yandexWordTranslator = this;
        direction2 = direction;
        objectRef2 = objectRef;
        objMo106077e = objM101323j;
        String str9 = (String) objMo106077e;
        objectRef.f175969b = str9 != null ? (YandexWordResponse) new Gson().m87082m(str9, YandexWordResponse.class) : null;
        if (objectRef2.f175969b == null) {
            if (!yandexWordTranslator.networkManager.m108359b()) {
                throw new CheckInternetConnection(null, 1, null);
            }
            Server server = yandexWordTranslator.server;
            WordTranslator wordTranslator = WordTranslator.YandexWord;
            List listE = CollectionsKt.m151033e(str4);
            yandexWordTranslator$translate$2.f115184l = yandexWordTranslator;
            yandexWordTranslator$translate$2.f115185m = direction2;
            yandexWordTranslator$translate$2.f115186n = objectRef2;
            yandexWordTranslator$translate$2.f115187o = null;
            yandexWordTranslator$translate$2.f115188p = null;
            yandexWordTranslator$translate$2.f115189q = null;
            yandexWordTranslator$translate$2.f115190r = null;
            yandexWordTranslator$translate$2.f115193u = 2;
            objMo106077e = server.mo106077e(wordTranslator, direction2, listE, str5, str6, yandexWordTranslator$translate$2);
            if (objMo106077e == objF) {
                return objF;
            }
            objectRef3 = objectRef2;
            direction3 = direction2;
            yandexWordTranslator2 = yandexWordTranslator;
            list = (List) objMo106077e;
            if (list != null) {
                translationResponseM106111b = serverTranslation.m106111b();
                if (translationResponseM106111b instanceof YandexWordResponse) {
                    yandexWordResponse = (YandexWordResponse) translationResponseM106111b;
                } else {
                    yandexWordResponse = null;
                }
                objectRef3.f175969b = yandexWordResponse;
                BuildersKt__Builders_commonKt.m158294d(yandexWordTranslator2.applicationScope, null, null, new YandexWordTranslator$translate$2$1(yandexWordTranslator2, serverTranslation, direction3, null), 3, null);
            }
            objectRef2 = objectRef3;
        }
        return objectRef2.f175969b;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public WordTranslator type() {
        return WordTranslator.YandexWord;
    }
}
