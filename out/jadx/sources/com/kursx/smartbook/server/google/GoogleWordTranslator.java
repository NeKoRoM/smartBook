package com.kursx.smartbook.server.google;

import com.json.C14330zk;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.GoogleHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010$J6\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010\u00172\b\u0010&\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b'\u0010(J\"\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00107R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00108¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", "Lcom/kursx/smartbook/server/TranslationUseCase;", "Lcom/kursx/smartbook/server/google/GoogleWordResponse;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "receiveGoogleTranslation", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "translationRepository", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encryptedPreferences", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "json", "", "h", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", "j", "()Lcom/kursx/smartbook/entities/WordTranslator;", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "book", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "c", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/NetworkManager;", "e", "Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "f", "Lcom/kursx/smartbook/server/Server;", "g", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordTranslator implements TranslationUseCase<GoogleWordResponse> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final GoogleJsonTranslationReceiver receiveGoogleTranslation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final OfflineTranslationRepository translationRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EncrDataImpl encryptedPreferences;

    public GoogleWordTranslator(CoroutineScope applicationScope, TranslatorApiProvider translatorApiProvider, FirebaseRemoteConfig remoteConfig, NetworkManager networkManager, GoogleJsonTranslationReceiver receiveGoogleTranslation, Server server, OfflineTranslationRepository translationRepository, AnalyticsImpl analytics, EncrDataImpl encryptedPreferences) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(receiveGoogleTranslation, "receiveGoogleTranslation");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(translationRepository, "translationRepository");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(encryptedPreferences, "encryptedPreferences");
        this.applicationScope = applicationScope;
        this.translatorApiProvider = translatorApiProvider;
        this.remoteConfig = remoteConfig;
        this.networkManager = networkManager;
        this.receiveGoogleTranslation = receiveGoogleTranslation;
        this.server = server;
        this.translationRepository = translationRepository;
        this.analytics = analytics;
        this.encryptedPreferences = encryptedPreferences;
    }

    /* JADX INFO: renamed from: h */
    private final void m106353h(String text, Direction direction, String json) {
        if (StringUtil.f107087a.m101065h(text)) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new GoogleWordTranslator$sendCache$1(this, text, direction, json, null), 2, null);
        }
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: a */
    public boolean mo106149a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        GoogleJsonTranslationReceiver.Companion companion = GoogleJsonTranslationReceiver.INSTANCE;
        return companion.m106303a().contains(companion.m106304b(direction.getFrom())) && companion.m106303a().contains(companion.m106304b(direction.getTo()));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: b */
    public Object mo106015b(String str, Direction direction, String str2, String str3, Continuation continuation) throws CheckInternetConnection {
        GoogleWordTranslator$translate$1 googleWordTranslator$translate$1;
        String str4;
        String str5;
        GoogleWordTranslator googleWordTranslator;
        Direction direction2;
        String str6;
        GoogleWordTranslator googleWordTranslator2;
        Direction direction3;
        String str7;
        Direction direction4;
        String str8;
        GoogleWordTranslator googleWordTranslator3;
        String str9;
        String str10;
        Object objMo106077e;
        GoogleWordTranslator googleWordTranslator4;
        List list;
        ServerTranslation serverTranslation;
        TranslationResponse translationResponseM106111b;
        GoogleWordResponse googleWordResponse;
        String str11 = str;
        if (continuation instanceof GoogleWordTranslator$translate$1) {
            googleWordTranslator$translate$1 = (GoogleWordTranslator$translate$1) continuation;
            int i3 = googleWordTranslator$translate$1.f114824s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                googleWordTranslator$translate$1.f114824s = i3 - Integer.MIN_VALUE;
            } else {
                googleWordTranslator$translate$1 = new GoogleWordTranslator$translate$1(this, continuation);
            }
        } else {
            googleWordTranslator$translate$1 = new GoogleWordTranslator$translate$1(this, continuation);
        }
        GoogleWordTranslator$translate$1 googleWordTranslator$translate$2 = googleWordTranslator$translate$1;
        Object objM101318e = googleWordTranslator$translate$2.f114822q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = googleWordTranslator$translate$2.f114824s;
        if (i4 == 0) {
            ResultKt.m150695b(objM101318e);
            OfflineTranslationRepository offlineTranslationRepository = this.translationRepository;
            String id = getTranslator().getId();
            String value = direction.getValue();
            googleWordTranslator$translate$2.f114817l = this;
            googleWordTranslator$translate$2.f114818m = str11;
            googleWordTranslator$translate$2.f114819n = direction;
            str4 = str2;
            googleWordTranslator$translate$2.f114820o = str4;
            str5 = str3;
            googleWordTranslator$translate$2.f114821p = str5;
            googleWordTranslator$translate$2.f114824s = 1;
            objM101318e = offlineTranslationRepository.m101318e(id, str11, value, googleWordTranslator$translate$2);
            if (objM101318e == objF) {
                return objF;
            }
            googleWordTranslator = this;
            direction2 = direction;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    direction3 = (Direction) googleWordTranslator$translate$2.f114818m;
                    googleWordTranslator4 = (GoogleWordTranslator) googleWordTranslator$translate$2.f114817l;
                    ResultKt.m150695b(objM101318e);
                    list = (List) objM101318e;
                    if (list != null) {
                        serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list);
                    } else {
                        serverTranslation = null;
                    }
                    if (serverTranslation != null) {
                        translationResponseM106111b = serverTranslation.m106111b();
                    } else {
                        translationResponseM106111b = null;
                    }
                    if (translationResponseM106111b instanceof GoogleWordResponse) {
                        googleWordResponse = (GoogleWordResponse) translationResponseM106111b;
                    } else {
                        googleWordResponse = null;
                    }
                    if (googleWordResponse != null) {
                        BuildersKt__Builders_commonKt.m158294d(googleWordTranslator4.applicationScope, null, null, new GoogleWordTranslator$translate$3(googleWordTranslator4, serverTranslation, direction3, null), 3, null);
                    }
                    return googleWordResponse;
                }
                str8 = (String) googleWordTranslator$translate$2.f114821p;
                str9 = (String) googleWordTranslator$translate$2.f114820o;
                direction4 = (Direction) googleWordTranslator$translate$2.f114819n;
                str6 = (String) googleWordTranslator$translate$2.f114818m;
                googleWordTranslator3 = (GoogleWordTranslator) googleWordTranslator$translate$2.f114817l;
                try {
                    ResultKt.m150695b(objM101318e);
                    return (GoogleWordResponse) objM101318e;
                } catch (GoogleHttpException unused) {
                    str5 = str8;
                    direction3 = direction4;
                    googleWordTranslator2 = googleWordTranslator3;
                    str7 = str9;
                    Server server = googleWordTranslator2.server;
                    WordTranslator wordTranslator = WordTranslator.GoogleWord;
                    List listE = CollectionsKt.m151033e(str6);
                    if (str5 != null) {
                        if (str5.length() >= 3000) {
                            str5 = null;
                        }
                        str10 = str5;
                    } else {
                        str10 = null;
                    }
                    googleWordTranslator$translate$2.f114817l = googleWordTranslator2;
                    googleWordTranslator$translate$2.f114818m = direction3;
                    googleWordTranslator$translate$2.f114819n = null;
                    googleWordTranslator$translate$2.f114820o = null;
                    googleWordTranslator$translate$2.f114821p = null;
                    googleWordTranslator$translate$2.f114824s = 3;
                    objMo106077e = server.mo106077e(wordTranslator, direction3, listE, str7, str10, googleWordTranslator$translate$2);
                    if (objMo106077e == objF) {
                        return objF;
                    }
                    googleWordTranslator4 = googleWordTranslator2;
                    objM101318e = objMo106077e;
                    list = (List) objM101318e;
                    if (list != null) {
                        serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list);
                    } else {
                        serverTranslation = null;
                    }
                    if (serverTranslation != null) {
                        translationResponseM106111b = serverTranslation.m106111b();
                    } else {
                        translationResponseM106111b = null;
                    }
                    if (translationResponseM106111b instanceof GoogleWordResponse) {
                        googleWordResponse = (GoogleWordResponse) translationResponseM106111b;
                    } else {
                        googleWordResponse = null;
                    }
                    if (googleWordResponse != null) {
                        BuildersKt__Builders_commonKt.m158294d(googleWordTranslator4.applicationScope, null, null, new GoogleWordTranslator$translate$3(googleWordTranslator4, serverTranslation, direction3, null), 3, null);
                    }
                    return googleWordResponse;
                }
            }
            String str12 = (String) googleWordTranslator$translate$2.f114821p;
            String str13 = (String) googleWordTranslator$translate$2.f114820o;
            direction2 = (Direction) googleWordTranslator$translate$2.f114819n;
            String str14 = (String) googleWordTranslator$translate$2.f114818m;
            GoogleWordTranslator googleWordTranslator5 = (GoogleWordTranslator) googleWordTranslator$translate$2.f114817l;
            ResultKt.m150695b(objM101318e);
            str5 = str12;
            str11 = str14;
            str4 = str13;
            googleWordTranslator = googleWordTranslator5;
        }
        String str15 = (String) objM101318e;
        if (str15 != null) {
            return new GoogleWordResponse(new GoogleWordResponseWrapper(str11, str15));
        }
        if (!googleWordTranslator.networkManager.m108359b()) {
            throw new CheckInternetConnection(null, 1, null);
        }
        try {
            googleWordTranslator$translate$2.f114817l = googleWordTranslator;
            googleWordTranslator$translate$2.f114818m = str11;
            googleWordTranslator$translate$2.f114819n = direction2;
            googleWordTranslator$translate$2.f114820o = str4;
            googleWordTranslator$translate$2.f114821p = str5;
            googleWordTranslator$translate$2.f114824s = 2;
            objM101318e = googleWordTranslator.m106354i(str11, direction2, googleWordTranslator$translate$2);
            if (objM101318e == objF) {
                return objF;
            }
            str6 = str11;
            direction4 = direction2;
            str8 = str5;
            googleWordTranslator3 = googleWordTranslator;
            str9 = str4;
            return (GoogleWordResponse) objM101318e;
        } catch (GoogleHttpException unused2) {
            str6 = str11;
            googleWordTranslator2 = googleWordTranslator;
            direction3 = direction2;
            str7 = str4;
            Server server2 = googleWordTranslator2.server;
            WordTranslator wordTranslator2 = WordTranslator.GoogleWord;
            List listE2 = CollectionsKt.m151033e(str6);
            if (str5 != null) {
                if (str5.length() >= 3000) {
                    str5 = null;
                }
                str10 = str5;
            } else {
                str10 = null;
            }
            googleWordTranslator$translate$2.f114817l = googleWordTranslator2;
            googleWordTranslator$translate$2.f114818m = direction3;
            googleWordTranslator$translate$2.f114819n = null;
            googleWordTranslator$translate$2.f114820o = null;
            googleWordTranslator$translate$2.f114821p = null;
            googleWordTranslator$translate$2.f114824s = 3;
            objMo106077e = server2.mo106077e(wordTranslator2, direction3, listE2, str7, str10, googleWordTranslator$translate$2);
            if (objMo106077e == objF) {
                return objF;
            }
            googleWordTranslator4 = googleWordTranslator2;
            objM101318e = objMo106077e;
            list = (List) objM101318e;
            if (list != null) {
                serverTranslation = (ServerTranslation) CollectionsKt.m151152w0(list);
            } else {
                serverTranslation = null;
            }
            if (serverTranslation != null) {
                translationResponseM106111b = serverTranslation.m106111b();
            } else {
                translationResponseM106111b = null;
            }
            if (translationResponseM106111b instanceof GoogleWordResponse) {
                googleWordResponse = (GoogleWordResponse) translationResponseM106111b;
            } else {
                googleWordResponse = null;
            }
            if (googleWordResponse != null) {
                BuildersKt__Builders_commonKt.m158294d(googleWordTranslator4.applicationScope, null, null, new GoogleWordTranslator$translate$3(googleWordTranslator4, serverTranslation, direction3, null), 3, null);
            }
            return googleWordResponse;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m106354i(String str, Direction direction, Continuation continuation) {
        GoogleWordTranslator$translateWithGoogleApi$1 googleWordTranslator$translateWithGoogleApi$1;
        GoogleWordTranslator googleWordTranslator;
        if (continuation instanceof GoogleWordTranslator$translateWithGoogleApi$1) {
            googleWordTranslator$translateWithGoogleApi$1 = (GoogleWordTranslator$translateWithGoogleApi$1) continuation;
            int i3 = googleWordTranslator$translateWithGoogleApi$1.f114834q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                googleWordTranslator$translateWithGoogleApi$1.f114834q = i3 - Integer.MIN_VALUE;
            } else {
                googleWordTranslator$translateWithGoogleApi$1 = new GoogleWordTranslator$translateWithGoogleApi$1(this, continuation);
            }
        } else {
            googleWordTranslator$translateWithGoogleApi$1 = new GoogleWordTranslator$translateWithGoogleApi$1(this, continuation);
        }
        Object objInvoke = googleWordTranslator$translateWithGoogleApi$1.f114832o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = googleWordTranslator$translateWithGoogleApi$1.f114834q;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            GoogleJsonTranslationReceiver googleJsonTranslationReceiver = this.receiveGoogleTranslation;
            googleWordTranslator$translateWithGoogleApi$1.f114829l = this;
            googleWordTranslator$translateWithGoogleApi$1.f114830m = str;
            googleWordTranslator$translateWithGoogleApi$1.f114831n = direction;
            googleWordTranslator$translateWithGoogleApi$1.f114834q = 1;
            objInvoke = googleJsonTranslationReceiver.invoke(str, direction, googleWordTranslator$translateWithGoogleApi$1);
            if (objInvoke == objF) {
                return objF;
            }
            googleWordTranslator = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            direction = (Direction) googleWordTranslator$translateWithGoogleApi$1.f114831n;
            str = (String) googleWordTranslator$translateWithGoogleApi$1.f114830m;
            googleWordTranslator = (GoogleWordTranslator) googleWordTranslator$translateWithGoogleApi$1.f114829l;
            ResultKt.m150695b(objInvoke);
        }
        String str2 = (String) objInvoke;
        if (str2 == null) {
            return null;
        }
        GoogleWordResponse googleWordResponse = new GoogleWordResponse(new GoogleWordResponseWrapper(str, str2));
        googleWordTranslator.m106353h(str, direction, str2);
        return googleWordResponse;
    }

    @Override // com.kursx.smartbook.server.TranslationUseCase
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public WordTranslator getTranslator() {
        return WordTranslator.GoogleWord;
    }
}
