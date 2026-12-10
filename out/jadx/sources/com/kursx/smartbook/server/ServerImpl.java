package com.kursx.smartbook.server;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslationRequest;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.AllDomainsException;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.server.security.C15351G;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J8\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00180\u0016H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010'\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0\u0016H\u0016¢\u0006\u0004\b'\u0010(J?\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b/\u00100JJ\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\b\u0010.\u001a\u0004\u0018\u00010\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b\u001f\u00102J#\u00107\u001a\u0004\u0018\u0001062\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b7\u00108J;\u00109\u001a\u0002062\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0\u0016H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u0004\u0018\u0001032\u0006\u0010;\u001a\u00020\u0017H\u0016¢\u0006\u0004\b<\u0010=J1\u0010A\u001a\u0002062\u0006\u0010.\u001a\u00020\u00172\u0006\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010KR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, m150671d2 = {"Lcom/kursx/smartbook/server/ServerImpl;", "Lcom/kursx/smartbook/server/Server;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/Backends;Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "Lkotlin/Function1;", "", "Lretrofit2/Call;", "", "Lcom/kursx/smartbook/server/ServerTranslation;", NotificationCompat.CATEGORY_CALL, "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/IOException;", "e", "", "l", "(Ljava/io/IOException;)V", "Ljava/io/File;", C14170v8.h.f104164b, "", "downloadHandler", "f", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/entities/Direction;", "direction", "wordsList", "book", "a", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Direction;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "text", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Direction;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "type", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;)Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Ljava/io/File;Lkotlin/jvm/functions/Function1;)Z", "hash", "c", "(Ljava/lang/String;)Lcom/kursx/smartbook/db/table/BookEntity;", "time", "clicks", "words", "g", "(Ljava/lang/String;IILjava/lang/Integer;)Z", "Landroid/content/Context;", "Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/shared/NetworkManager;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/server/Backends;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "h", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "i", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ServerImpl implements Server {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    public ServerImpl(Context context, StringResource stringResource, NetworkManager networkManager, Preferences prefs, Backends backends, TranslatorApiProvider translatorApiProvider, AnalyticsImpl analytics, FirebaseRemoteConfig remoteConfig, PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(backends, "backends");
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        this.context = context;
        this.stringResource = stringResource;
        this.networkManager = networkManager;
        this.prefs = prefs;
        this.backends = backends;
        this.translatorApiProvider = translatorApiProvider;
        this.analytics = analytics;
        this.remoteConfig = remoteConfig;
        this.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: l */
    private final void m106084l(IOException e3) {
        if ((!(e3 instanceof UnknownHostException) && !(e3 instanceof SocketException) && !(e3 instanceof SocketTimeoutException) && !(e3 instanceof InterruptedIOException) && !(e3 instanceof EOFException) && !(e3 instanceof ProtocolException) && !(e3 instanceof SSLPeerUnverifiedException) && !(e3 instanceof SSLException) && !(e3.getCause() instanceof EOFException)) || (e3 instanceof SSLHandshakeException) || (e3.getCause() instanceof SSLHandshakeException)) {
            LoggerKt.m108356c(e3, null, 2, null);
        } else {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private final Object m106085m(Function1 function1, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ServerImpl$translate$4(this, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0143  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0161  */
    /* JADX INFO: renamed from: n */
    public static final Call m106086n(ServerImpl serverImpl, Translator translator, List list, String str, Direction direction, String str2, String domain) {
        boolean z2;
        boolean z3;
        boolean z4;
        UserDto userDto;
        boolean zAfter;
        boolean z5;
        String subscriptionEnd;
        String email;
        boolean z6;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(domain, "domain");
        PurchasesChecker purchasesChecker = serverImpl.purchasesChecker;
        final Product product = Product.PREMIUM;
        final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
        boolean zBooleanValue = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$isPurchased$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue();
        final Product product2 = Product.SUBSCRIPTION;
        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
        String str3 = "email";
        boolean z7 = true;
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$hasMonthSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto2 = (UserDto) profile.getUser().getValue();
            if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product2.mo108386d())) {
                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto4 = (UserDto) profile.getUser().getValue();
                        if (userDto4 == null || (email2 = userDto4.getEmail()) == null) {
                            email2 = "email";
                        }
                        LoggerKt.m108355b(e3, email2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            if (z6) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        final Product product3 = Product.YEAR_SUBSCRIPTION;
        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$hasYearSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else {
            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$hasYearSubscription$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z3 = true;
            } else {
                Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product3.mo108386d())) {
                    userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                            if (userDto6 != null && (email = userDto6.getEmail()) != null) {
                                str3 = email;
                            }
                            LoggerKt.m108355b(e4, str3);
                            zAfter = false;
                        }
                    }
                    if (zAfter) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product4.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null) {
                            zAfter = false;
                        } else {
                            zAfter = false;
                        }
                        if (zAfter) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            final Product product5 = Product.HALF_YEAR_SUBSCRIPTION;
            if (product5 == Product.OFFLINE && purchasesChecker.getRegionManager().m108431m()) {
                z4 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z4 = true;
                } else {
                    final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$translate$lambda$7$lambda$6$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto8 = (UserDto) profile3.getUser().getValue();
                            return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                z7 = false;
            }
        }
        return serverImpl.translatorApiProvider.m106259n(translator, domain).m106228h(translator.getId(), new TranslationRequest(list, str, C15351G.f115000a.m106518a(serverImpl.context), zBooleanValue + "-" + z2 + "-" + z7), false, direction.getFrom(), direction.getTo(), serverImpl.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117907x2, new Object[0]), str2);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0288  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x016f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: a */
    public List mo106073a(Translator translator, Direction direction, List wordsList, String book) throws Throwable {
        boolean z2;
        boolean z3;
        boolean z4;
        Object objM150685b;
        boolean z5;
        UserDto userDto;
        boolean zAfter;
        boolean z6;
        String subscriptionEnd;
        String email;
        boolean z7;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(wordsList, "wordsList");
        ArrayList arrayList = new ArrayList();
        for (String str : this.backends.m106046o()) {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            final Product product = Product.PREMIUM;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            boolean zBooleanValue = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$isPurchased$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue();
            final Product product2 = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
            String str2 = "email";
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$hasMonthSubscription$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product2.mo108386d())) {
                    UserDto userDto3 = (UserDto) profile.getUser().getValue();
                    if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
                        zAfter2 = false;
                    } else {
                        try {
                            zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto4 = (UserDto) profile.getUser().getValue();
                            if (userDto4 == null || (email2 = userDto4.getEmail()) == null) {
                                email2 = "email";
                            }
                            LoggerKt.m108355b(e3, email2);
                            zAfter2 = false;
                        }
                    }
                    if (zAfter2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                } else {
                    z7 = false;
                }
                if (z7) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            final Product product3 = Product.YEAR_SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$hasYearSubscription$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z3 = true;
            } else {
                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$hasYearSubscription$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product3.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e4) {
                                UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                                if (userDto6 != null && (email = userDto6.getEmail()) != null) {
                                    str2 = email;
                                }
                                LoggerKt.m108355b(e4, str2);
                                zAfter = false;
                            }
                        }
                        if (zAfter) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                        if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product4.mo108386d())) {
                            userDto = (UserDto) profile2.getUser().getValue();
                            if (userDto != null) {
                                zAfter = false;
                            } else {
                                zAfter = false;
                            }
                            if (zAfter) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                    }
                    if (z6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
            if (z3) {
                z4 = true;
            } else {
                final Product product5 = Product.HALF_YEAR_SUBSCRIPTION;
                if (product5 == Product.OFFLINE && purchasesChecker.getRegionManager().m108431m()) {
                    z5 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$hasAccess$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.ServerImpl$offline$lambda$4$lambda$0$$inlined$hasAccess$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                UserDto userDto8 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                }
                if (z5) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            Call<List<ServerTranslation>> callM106229i = this.translatorApiProvider.m106258m(str).m106229i(translator.getId(), new TranslationRequest(wordsList, null, C15351G.f115000a.m106518a(this.context), zBooleanValue + "-" + z2 + "-" + z4), true, direction.getFrom(), direction.getTo(), this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117907x2, new Object[0]), book);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM150685b = Result.m150685b(callM106229i.execute());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            if (Result.m150691i(objM150685b)) {
                Response response = (Response) objM150685b;
                HttpException httpException = new HttpException(response);
                if (ServerImplKt.m106107d(httpException)) {
                    throw httpException;
                }
                if (response.m165521e()) {
                    return (List) response.m165518a();
                }
                if (!ServerImplKt.m106107d(httpException)) {
                    this.analytics.m108165h(str, response.m165519b());
                }
            }
            Throwable thM150688e = Result.m150688e(objM150685b);
            if (thM150688e != null) {
                if (!(thM150688e instanceof IOException)) {
                    throw thM150688e;
                }
                if (thM150688e instanceof EOFException) {
                    this.backends.m106043l(str);
                } else {
                    IOException iOException = (IOException) thM150688e;
                    if (IOExtensionsKt.m106294q(iOException) || !IOExtensionsKt.m106285h(iOException)) {
                        this.backends.m106043l(str);
                    }
                }
                thM150688e.printStackTrace();
                arrayList.add(TuplesKt.m150704a(str, thM150688e));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((Throwable) ((Pair) it.next()).m150682f());
        }
        throw new AllDomainsException(arrayList2);
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: b */
    public Boolean mo106074b(BookEntity bookEntity, String type) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Boolean bool = null;
        try {
            int iM165519b = TranslationApi.DefaultImpls.m106245d(TranslatorApiProvider.m106249j(this.translatorApiProvider, null, 1, null), bookEntity.m101715t(), this.prefs.m104959v(), bookEntity.m101713r(), type, null, 16, null).execute().m165519b();
            if (iM165519b == 200) {
                bool = Boolean.TRUE;
            } else if (iM165519b == 404) {
                bool = Boolean.FALSE;
            }
        } catch (IOException e3) {
            m106084l(e3);
        }
        return bool;
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: c */
    public BookEntity mo106075c(String hash) {
        Intrinsics.m151744j(hash, "hash");
        return (BookEntity) TranslationApi.DefaultImpls.m106242a(TranslatorApiProvider.m106249j(this.translatorApiProvider, null, 1, null), hash, null, 2, null).execute().m165518a();
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: d */
    public boolean mo106076d(BookEntity bookEntity, String type, File file, Function1 downloadHandler) {
        ResponseBody responseBody;
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(downloadHandler, "downloadHandler");
        Response responseExecute = TranslationApi.DefaultImpls.m106245d(TranslatorApiProvider.m106249j(this.translatorApiProvider, null, 1, null), bookEntity.m101715t(), this.prefs.m104959v(), bookEntity.m101713r(), type, null, 16, null).execute();
        if (!responseExecute.m165521e() || (responseBody = (ResponseBody) responseExecute.m165518a()) == null) {
            return false;
        }
        return ExtensionsKt.m106057d(responseBody, file, downloadHandler);
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: e */
    public Object mo106077e(final Translator translator, final Direction direction, final List list, final String str, final String str2, Continuation continuation) {
        return m106085m(new Function1() { // from class: com.kursx.smartbook.server.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ServerImpl.m106086n(this.f114750b, translator, list, str2, direction, str, (String) obj);
            }
        }, continuation);
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: f */
    public void mo106078f(File file, Function1 downloadHandler) throws IOException {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(downloadHandler, "downloadHandler");
        TranslationApi translationApiM106249j = TranslatorApiProvider.m106249j(this.translatorApiProvider, null, 1, null);
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        Call callM106243b = TranslationApi.DefaultImpls.m106243b(translationApiM106249j, name, null, 2, null);
        Response responseExecute = callM106243b.execute();
        ResponseBody responseBody = (ResponseBody) responseExecute.m165518a();
        if (responseExecute.m165521e()) {
            if (responseBody == null) {
                throw new IOException("The file was not downloaded");
            }
            ExtensionsKt.m106057d(responseBody, file, downloadHandler);
            return;
        }
        if (responseExecute.m165519b() == 503) {
            AnalyticsImpl analyticsImpl = this.analytics;
            String strHost = callM106243b.request().url().host();
            Intrinsics.m151743i(strHost, "host(...)");
            analyticsImpl.m108165h(strHost, PglCryptUtils.COMPRESS_FAILED);
        } else {
            LoggerKt.m108356c(new SmartBookHttpException(new HttpException(responseExecute), "downloadBook " + callM106243b.request().url()), null, 2, null);
        }
        throw new IOException("The file was not downloaded (" + responseExecute.m165519b() + ")\nWrite to " + this.remoteConfig.mo101051a("mail"));
    }

    @Override // com.kursx.smartbook.server.Server
    /* JADX INFO: renamed from: g */
    public boolean mo106079g(String book, int time, int clicks, Integer words) {
        Intrinsics.m151744j(book, "book");
        if (!this.networkManager.m108359b()) {
            return false;
        }
        try {
            return TranslationApi.DefaultImpls.m106244c(TranslatorApiProvider.m106249j(this.translatorApiProvider, null, 1, null), book, time, clicks, words, null, 16, null).execute().m165521e();
        } catch (IOException e3) {
            m106084l(e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TranslatorApiProvider getTranslatorApiProvider() {
        return this.translatorApiProvider;
    }
}
